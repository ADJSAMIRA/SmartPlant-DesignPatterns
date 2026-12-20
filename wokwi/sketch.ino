#include <WiFi.h>
#include <PubSubClient.h>

const char* ssid = "Wokwi-GUEST";
const char* password = "";
const char* mqtt_server = "broker.hivemq.com";

WiFiClient espClient;
PubSubClient client(espClient);

const int potPin = 34; 
const int ledPin = 2;  

int lastMoisture = -1;

void setup_wifi() {
  WiFi.begin(ssid, password);
  while (WiFi.status() != WL_CONNECTED) { delay(500); }
}

void callback(char* topic, byte* payload, unsigned int length) {
  String msg = "";
  for (int i = 0; i < length; i++) { msg += (char)payload[i]; }
  

  if (msg == "WATER_ON") {
    digitalWrite(ledPin, HIGH); 
    delay(2000); 
    digitalWrite(ledPin, LOW); 
  }
}

void reconnect() {
  while (!client.connected()) {
    if (client.connect("ESP32_SmartPlant_123")) {
      client.subscribe("smartplant/action");
    } else { delay(5000); }
  }
}

void setup() {
  pinMode(potPin, INPUT);
  pinMode(ledPin, OUTPUT);
  setup_wifi();
  client.setServer(mqtt_server, 1883);
  client.setCallback(callback);
}

void loop() {
  if (!client.connected()) reconnect();
  client.loop();

  static unsigned long lastMsg = 0;
  unsigned long now = millis();
  
  if (now - lastMsg > 500) { 
    lastMsg = now;
    int sensorVal = analogRead(potPin);
    int moisture = map(sensorVal, 0, 4095, 0, 100); 
    
    if (abs(moisture - lastMoisture) >= 1) {
      client.publish("smartplant/moisture", String(moisture).c_str());
      lastMoisture = moisture;
    }
  }
}

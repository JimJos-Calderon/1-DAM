#include "ledControl.h"

void setup() {
  pinMode(13, OUTPUT);
}

void loop() {
  encenderLED(13);
  delay(1000);
  apagarLED(13);
  delay(1000);
}
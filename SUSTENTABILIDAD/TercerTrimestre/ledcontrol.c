#include <Arduino.h>
#include "ledControl.h"

void encenderLED(int pin) {
  digitalWrite(pin, HIGH);
}

void apagarLED(int pin) {
  digitalWrite(pin, LOW);
}
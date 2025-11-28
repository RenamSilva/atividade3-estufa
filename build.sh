#!/bin/bash
mkdir -p bin
javac -cp ".:sqlite-jdbc.jar" -d bin src/*.java
jar cfm TemperatureControl.jar manifest.txt -C bin .

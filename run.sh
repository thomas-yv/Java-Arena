#!/bin/bash
javac -d target $(find src -name "*.java") && java -cp target main.Main

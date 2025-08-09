#!/bin/bash

if [ $# -ne 1 ]; then
  echo "Usage: ./compile <file.csh>"
  exit 1
fi

file="$1"

if [ ! -f "$file" ]; then
  echo "File not found: $file"
  exit 2
fi

java CompShMain "$file"

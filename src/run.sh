#!/bin/bash
# Run script: compiles and runs a generated Java file

if [ $# -ne 1 ]; then
  echo "Usage: ./run.sh <file.java>"
  exit 1
fi

file="$1"

if [ ! -f "$file" ]; then
  echo "File not found: $file"
  exit 2
fi

javac "$file"
if [ $? -ne 0 ]; then
  echo "Error while compiling $file"
  exit 3
fi

CLASSNAME=$(basename "$file" .java)
java "$CLASSNAME"

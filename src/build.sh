#!/bin/bash
antlr4 -visitor -no-listener CompSh.g4
javac *.java
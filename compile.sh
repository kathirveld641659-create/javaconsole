#!/bin/bash

# Shell script to compile and run the Quiz Management System

echo ""
echo "================================================"
echo "Quiz Management System - Compiler"
echo "================================================"
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed or not in PATH"
    exit 1
fi

# Compile all Java files
echo "Compiling Java files..."
javac *.java

if [ $? -ne 0 ]; then
    echo ""
    echo "Error: Compilation failed!"
    exit 1
fi

echo ""
echo "================================================"
echo "Compilation successful!"
echo "================================================"
echo ""

# Ask if user wants to run the application
echo "Do you want to run the application now? (y/n)"
read -r choice

if [[ "$choice" == "y" || "$choice" == "Y" ]]; then
    echo ""
    echo "Starting Quiz Management System..."
    echo ""
    java Main
else
    echo ""
    echo "To run the application later, use: java Main"
    echo ""
fi

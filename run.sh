#!/bin/bash

# MediTrack - Compile and Run Script

echo "╔════════════════════════════════════════╗"
echo "║     MediTrack Build & Run Script      ║"
echo "╚════════════════════════════════════════╝"
echo ""

# Colors
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Clean previous build
echo -e "${YELLOW}Cleaning previous build...${NC}"
rm -rf out
mkdir -p out

# Compile
echo -e "${YELLOW}Compiling MediTrack...${NC}"
javac -d out -sourcepath src/main/java \
  src/main/java/com/airtribe/meditrack/**/*.java

if [ $? -eq 0 ]; then
    echo -e "${GREEN}✓ Compilation successful!${NC}"
    echo ""
    
    # Check for command line argument
    if [ "$1" == "test" ]; then
        echo -e "${YELLOW}Running test suite...${NC}"
        echo ""
        java -cp out com.airtribe.meditrack.test.TestRunner
    else
        echo -e "${YELLOW}Running MediTrack application...${NC}"
        echo ""
        java -cp out com.airtribe.meditrack.Main
    fi
else
    echo -e "${RED}✗ Compilation failed!${NC}"
    exit 1
fi

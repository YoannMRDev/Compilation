#!/usr/bin/env bash
RUN_SCRIPT=./run.sh

echo "=== TEST COMPILATION & EXECUTION ==="

CURRENT_DIR=$1
RESULT_DIR=$CURRENT_DIR/results

rm -r $RESULT_DIR
mkdir $RESULT_DIR

RESULT_BASE_FILE=$RESULT_DIR/$2
BASE_FILE=$CURRENT_DIR/$2

CODE_FILE=$BASE_FILE.input
SOURCECODE_FILE=$BASE_FILE.source
BYTECODE_FILE=$BASE_FILE.bytecode
STDIN_FILE=$BASE_FILE.stdin
OUTPUT_FILE=$BASE_FILE.output

echo "Test $BASE_FILE:"

########################################################################## Bytecode
BYTECODE=$(sh $RUN_SCRIPT bytecode $CODE_FILE)

echo -e "$BYTECODE" | java -jar lib/jasmin.jar -d /tmp /dev/stdin > /dev/null
OUTPUT=
if [ -f $STDIN_FILE ]; then
   OUTPUT=$(java -classpath /tmp Program < $STDIN_FILE)
else
   OUTPUT=$(java -classpath /tmp Program)
fi

echo -e "$OUTPUT" > $RESULT_BASE_FILE.output

echo -n "  - Output:   "
echo -en '\n'
echo -e "$OUTPUT" | diff - $OUTPUT_FILE > /dev/null
if [ $? -eq 0 ]; then
    echo -en "1"
else
    echo -en "0"
fi
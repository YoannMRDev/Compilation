#!/usr/bin/env bash
RUN_SCRIPT=./run.sh
TESTS=11

#Param: base dir, fileName, result dir
testCode () {
    RESULT_BASE_FILE=$3/$2

    BASE_FILE=$1/$2
    CODE_FILE=$BASE_FILE.input
    SOURCECODE_FILE=$BASE_FILE.source
    BYTECODE_FILE=$BASE_FILE.bytecode
    STDIN_FILE=$BASE_FILE.stdin
    OUTPUT_FILE=$BASE_FILE.output

    echo "Test $BASE_FILE:"

    ########################################################################## SourceCode
    SOURCECODE=
    SOURCECODE=$(sh $RUN_SCRIPT source $CODE_FILE)

    echo -e "$SOURCECODE" > $RESULT_BASE_FILE.source
    sh $RUN_SCRIPT source $CODE_FILE > $RESULT_BASE_FILE.source

    echo -n "  - SourceCode: "
    echo -e "$SOURCECODE" | diff - $SOURCECODE_FILE > /dev/null
    if [ $? -eq 0 ]; then
        echo -en "OK"
    else
        echo -en "Failed (BUT IT'S MAYBE NORMAL) ! Compare the input file with the xyz.source generated file and see if there is differences in the code or in the order of lines"
    fi
    echo -en '\n'

    ########################################################################## Bytecode
    BYTECODE=
    BYTECODE=$(sh $RUN_SCRIPT bytecode $CODE_FILE)

    echo -e "$BYTECODE" > $RESULT_BASE_FILE.bytecode

    echo -n "  - Bytecode: "
    echo -e "$BYTECODE" | diff - $BYTECODE_FILE > /dev/null
    if [ $? -eq 0 ]; then
        echo -en "OK"
    else
        echo -en "Failed (BUT IT'S MAYBE NORMAL) ! Your bytecode can be different from ours but the output (next test) must be the same !"
    fi
    echo -en '\n'

    ########################################################################## Exec
    echo -e "$BYTECODE" | java -jar lib/jasmin.jar -d /tmp /dev/stdin > /dev/null
    OUTPUT=
    if [ -f $STDIN_FILE ]; then
       OUTPUT=$(java -classpath /tmp Program < $STDIN_FILE)
    else
       OUTPUT=$(java -classpath /tmp Program)
    fi

    echo -e "$OUTPUT" > $RESULT_BASE_FILE.output

    echo -n "  - Output:   "
    echo -e "$OUTPUT" | diff - $OUTPUT_FILE > /dev/null
    if [ $? -eq 0 ]; then
        echo -en "OK"
    else
        echo -en "Failed !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!"
    fi
    echo -en '\n'
}

echo "=== TEST COMPILATION & EXECUTION ==="

CURRENT_DIR=Tests
RESULT_DIR=$CURRENT_DIR/results

rm -r $RESULT_DIR
mkdir $RESULT_DIR

for i in `eval echo {1..$TESTS}`
do
    testCode $CURRENT_DIR test_${i} $RESULT_DIR
done

#Makefile of TCP project
#Author: Michaël Minelli

JAVA=java
JAVAC=javac
JFLEX=bin/jflex
JAVACUP=lib/java-cup-11a.jar
CLASSPATH=$(JAVACUP):.:./TDS:./ArbreAbstrait:./Visitors:./Utils

FILE_FLEX=hepial.flex
FILE_CUP=hepial.cup
FILE_JAVA_NAME=HepialLexer
FILE_TEST_PRG_NAME=Hepial

TEST_CLASS=Hepial

CODE=Tests/test_base_with_sementic_issue.input

all : source

source : build $(CODE)
	./run.sh source $(CODE)

bytecode : build $(CODE)
	./run.sh bytecode $(CODE)

run : build $(CODE)
	./run.sh run $(CODE)

tests: build
	./Tests/run_tests.sh

dojo: build
	./Tests/run_dojo.sh $(ARGS)

build : sym.class parser.class $(FILE_JAVA_NAME).class $(FILE_TEST_PRG_NAME).class

sym.java parser.java : $(FILE_CUP)
	$(JAVA) -jar $(JAVACUP) $(FILE_CUP)

%.class : %.java
	$(JAVAC) -classpath $(CLASSPATH) $<

$(FILE_JAVA_NAME).java : $(FILE_FLEX)
	$(JFLEX) $(FILE_FLEX)

clean :
	rm -rf *class TDS/*class ArbreAbstrait/*class Visitors/*class Utils/*class Tests/results Tests/SemanticErrors/results *~ parser.java sym.java $(FILE_JAVA_NAME).java
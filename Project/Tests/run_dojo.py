import json
import os
import sys
import shutil

TESTS = 11
SEMANTIC_TESTS = 5


test_passed = []
test_failed = []

base_path = os.path.join(os.path.dirname(__file__), '..')

for i in range(1, TESTS+1):
    stream = os.popen(f'cd "{base_path}"; make ARGS="Tests test_{str(i)}" dojo')
    output = stream.read()

    test_name = f"Test {str(i)}"
    if output.split("\n")[-1] == "1":
        test_passed.append(test_name)
    else:
        test_failed.append(test_name)


for i in range(1, SEMANTIC_TESTS+1):
    stream = os.popen(f'cd "{base_path}"; sh ./run.sh bytecode Tests/SemanticErrors/sem_error_{str(i)}.input')
    output = stream.read()

    test_name = f"Semantic error {str(i)}"
    if ".class public" not in output:
        test_passed.append(test_name)
    else:
        test_failed.append(test_name)


result = {
    "successfulTests": len(test_passed),
    "failedTests": len(test_failed),

    "successfulTestsList": test_passed,
    "failedTestsList": test_failed,
}

result_json = json.dumps(result, indent=4)

if len(sys.argv) == 2 and sys.argv[1] == "--docker":
    result_file = open("/logs/results.json", "a")
    result_file.write(result_json)
    result_file.close()

    stream = os.popen(f"cd Project; make tests")
    output = stream.read()

    result_file = open("/logs/detailedResults.txt", "a")
    result_file.write(output)
    result_file.close()

    shutil.copytree("Tests/results", "/logs/TestsResults")
else:
    print(result_json)

exit(0 if len(test_failed) == 0 else 1)

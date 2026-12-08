javac *.java
if errorlevel 1 (
    echo [ERROR] Compilation failed! Fix errors above before running.
    exit /b 1
)
java -ea LabTestRunner
if errorlevel 1 (
    echo [ERROR] Automated tests failed!
    exit /b 1
)
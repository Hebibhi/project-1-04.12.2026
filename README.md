# Student Task Manager (Java Maven)

A small Java console application for practicing Maven builds and Jenkins Continuous Integration.

## Project structure

```text
student-task-manager-maven/
├── pom.xml
├── Jenkinsfile
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   └── java/com/student/
    │       ├── App.java
    │       ├── Task.java
    │       └── TaskManager.java
    └── test/
        └── java/com/student/
            └── TaskManagerTest.java
```

## Requirements
- JDK 17 or later
- Apache Maven 3.8 or later
- Jenkins with Pipeline, Git, and Maven integration as needed

## Run locally

```bash
mvn clean test
mvn package
```

Run the application:

```bash
java -cp target/classes com.student.App
```

## Jenkins setup
1. Push this project folder to a GitHub repository.
2. In Jenkins, create **New Item → Pipeline**.
3. Choose **Pipeline script from SCM**.
4. Select **Git**, enter the repository URL, and set Script Path to `Jenkinsfile`.
5. Configure Jenkins tools under **Manage Jenkins → Tools**:
   - JDK installation name: `JDK17`
   - Maven installation name: `Maven`
   These names must match the names in the Jenkinsfile.
6. Save and select **Build Now**.

If your Jenkins agent is Windows, replace `sh` commands in the Jenkinsfile with `bat` commands.

## What the pipeline does
- Checkout: obtains the source from GitHub.
- Build: compiles the Java source.
- Test: runs JUnit tests.
- Package: creates the JAR in `target/`.

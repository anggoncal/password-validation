# Password Validation

[![Java CI](https://github.com/anggoncal/password-validation/actions/workflows/ci.yml/badge.svg)](https://github.com/anggoncal/password-validation/actions/workflows/ci.yml)

A Java application that checks passwords against a password policy and explains which rules failed. After two invalid attempts, the command-line interface suggests a generated password.

## Password Policy

A valid password must meet all of these requirements:

- Be at least 8 characters long.
- Contain at least one digit from `0` to `9`.
- Contain at least one uppercase letter and one lowercase letter.
- Contain at least one of these special characters: `! @ $ % & * ?`.
- Be absent from the project's list of common passwords. For this check, leading and trailing spaces are trimmed and letter case is ignored.

## Build and Test

Run these commands from the project root, where `pom.xml` is located.

To build the project from scratch and run the JUnit tests:

```powershell
mvn clean verify
```

To build the JAR:

```powershell
mvn package
```

Maven creates the JAR in `target/`.

## Run the Command-Line Interface

After building the project, run:

```powershell
java -cp target/classes PasswordValidator
```

Enter a password when prompted. If it is invalid, the program displays the failed checks and asks you to try again. After two invalid attempts, it suggests a generated password.

Example session:

```text
Enter a password: Abcdefg1
Invalid password. Please try again.
Password must contain at least one allowed special character.
Enter a password: Abcdefg1!
Valid password.
```

## Bonus Features

- Special-character requirement in the password policy
- Password generation with `SecureRandom`
- Parameterized JUnit tests
- Individual messages for failed validation checks
- Interactive command-line interface with a password suggestion after two invalid attempts
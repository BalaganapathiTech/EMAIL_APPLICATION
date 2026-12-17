# Mail Sender

A Java Swing desktop application that sends email through Gmail, with an optional attachment.

## Features

- Send email with a subject, message and one attachment
- Save login details for the next launch
- Log send attempts to `MyEmail.log`

## Requirements

- JDK 17 or 21
- [javax.mail 1.6.2](https://repo1.maven.org/maven2/com/sun/mail/javax.mail/1.6.2/javax.mail-1.6.2.jar)
- [activation 1.1.1](https://repo1.maven.org/maven2/javax/activation/activation/1.1.1/activation-1.1.1.jar)
- A Gmail account with 2-Step Verification and an [App Password](https://myaccount.google.com/apppasswords)

## Setup

Put `MyForm.java` and both JAR files in the same folder, then open a terminal there.

**Windows (Command Prompt or PowerShell)**

```
javac -cp "javax.mail-1.6.2.jar;activation-1.1.1.jar" MyForm.java
java -cp ".;javax.mail-1.6.2.jar;activation-1.1.1.jar" MyForm
```

**macOS or Linux**

```
javac -cp "javax.mail-1.6.2.jar:activation-1.1.1.jar" MyForm.java
java -cp ".:javax.mail-1.6.2.jar:activation-1.1.1.jar" MyForm
```

## Usage

1. Enter your Gmail address in **From** and **Username**.
2. Enter your App Password in **Password**.
3. Fill in **To**, **Subject** and **Description**.
4. Click **Browse...** to attach a file (optional).
5. Tick **Remember credentials** to save your login (optional).
6. Click **Send Email**.

## Troubleshooting

| Problem | What to check |
|---|---|
| `Cannot resolve symbol 'activation'` | Add the activation JAR to your project libraries. |
| `Message not sent. Verify credentials.` | Check the App Password, recipient address, attachment and internet connection. |

## Security

**Remember credentials** stores your password as plain text in `Users.txt`. Never commit or share that file. Add these lines to `.gitignore`:

```
Users.txt
MyEmail.log
*.class
```

## Known limitations

- Login details containing commas are not saved correctly.
- The window may freeze briefly while sending.
- Only Gmail's SMTP server is configured.

## Credits

Based on code downloaded from GitHub, with a redesigned interface by Balaganapathi.

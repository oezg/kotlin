# Encryption-Decryption

A command-line encryption and decryption utility written in Kotlin as part of the JetBrains Academy (Hyperskill) learning track.

The application supports two character-shifting algorithms, configurable encryption keys, and file-based input and output.

## Features

- Encrypt and decrypt text using a configurable key
- Choose between two encryption algorithms:
  - **Shift:** Caesar-style encryption that shifts Latin letters while preserving case and non-alphabetic characters
  - **Unicode:** Shifts the UTF-16 value of each character
- Read input from command-line arguments or a file
- Print results to the console or write them to a file
- Default configuration for optional arguments

## Usage

The application accepts the following command-line arguments:

| Argument | Description | Default |
|----------|-------------|---------|
| `-mode` | `enc` for encryption or `dec` for decryption | `enc` |
| `-key` | Integer encryption key | `0` |
| `-alg` | Encryption algorithm: `shift` or `unicode` | `shift` |
| `-data` | Text to process | None |
| `-in` | Input file path (used when `-data` is absent) | None |
| `-out` | Output file path | Console output |

### Shift Algorithm

Encrypt a message:

```bash
-mode enc -key 5 -alg shift -data "Hello, World!"
```

Output:

```text
Mjqqt, Btwqi!
```

Decrypt the message:

```bash
-mode dec -key 5 -alg shift -data "Mjqqt, Btwqi!"
```

Output:

```text
Hello, World!
```

The shift algorithm wraps letters around the alphabet and preserves non-alphabetic characters.

### Unicode Algorithm

```bash
-mode enc -key 5 -alg unicode -data "Hello"
```

Output:

```text
Mjqqt
```

Unlike the shift algorithm, Unicode shifting operates on UTF-16 character values without restricting transformations to alphabetic characters.

### File Input and Output

Read text from a file, encrypt it, and save the result:

```bash
-mode enc -key 10 -alg shift -in input.txt -out encrypted.txt
```

Decrypt the file:

```bash
-mode dec -key 10 -alg shift -in encrypted.txt -out decrypted.txt
```

If `-out` is omitted, the result is printed to standard output.

If both `-data` and `-in` are provided, `-data` takes precedence.

## Implementation

The application uses Kotlin's higher-order functions to separate character transformation from text processing.

The `shift()` function takes an offset and returns a `(Char) -> Char` transformation.

The selected algorithm is applied to the input using Kotlin's collection operations:

```kotlin
val cipher = text.map(alg).joinToString("")
```

For alphabetic shifting, modular arithmetic handles wraparound and negative offsets.

The implementation deliberately avoids unnecessary abstractions, keeping the application compact and focused.

## Technologies

- Kotlin
- Java standard library for file I/O

## Project Background

Developed as part of the **Encryption-Decryption** project on JetBrains Academy (Hyperskill).

The project provided an opportunity to practice command-line argument handling, file operations, modular arithmetic, and higher-order functions in Kotlin.

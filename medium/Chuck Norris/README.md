# Chuck Norris Cipher Encoder

A Kotlin command-line application that encodes text using the Chuck Norris unary cipher and decodes unary strings back into text. Built as a learning project from **Hyperskill by JetBrains Academy**.

## What it does

The application supports three commands:

- `encode`: Convert text to its unary representation.
- `decode`: Convert a valid unary representation back to text.
- `exit`: Quit the application.

Characters are represented using **7-bit ASCII**. Encoding rejects characters outside that range; decoding rejects malformed unary input and bit streams whose length is not a multiple of seven.

## How the encoding works

Each character is converted into a seven-bit binary string. Consecutive identical bits are grouped into runs, and each run becomes a pair of zero-only blocks:

- `0` identifies a run of binary `1` bits.
- `00` identifies a run of binary `0` bits.
- The second block contains one `0` for each bit in the run.

For example, the character `C` has the seven-bit representation `1000011`:

```text
Binary:  1 0000 11
Unary:   0 0 00 0000 0 00
```

Decoding reverses this process, validating the unary structure before interpreting the recovered bits as seven-bit characters.

## Design

The implementation separates console interaction, character conversion, and cipher representation:

| Component | Responsibility |
| --- | --- |
| `ConsoleUI` | Reads commands and input, and displays results or errors. |
| `Codec` | Converts between text and seven-bit binary data; coordinates encoding and decoding. |
| `Cipher` | Parses binary or unary strings into runs and renders those runs in either representation. |
| `UnaryBlock` | Models one run as a bit value and a positive repetition count. |
| `CodecResult` | Represents success (`Valid`) or expected invalid input (`Invalid`) using a sealed interface. |
| `Main` | Starts the console UI. |

### Notable implementation choices

- **Structured representation:** A run is stored as `UnaryBlock(bit: Boolean, count: Int)` instead of retaining a redundant string of repeated digits.
- **Validated construction:** `UnaryBlock` requires a positive count. `Cipher` factory methods validate their input and return `null` for malformed strings.
- **Separation of concerns:** `Cipher` handles the unary format; `Codec` owns the seven-bit character-width rule.
- **Explicit results:** Invalid user input is represented by `CodecResult.Invalid`, keeping expected validation failures out of the UI's exception-handling path.
- **Stateless codec:** `Codec` is a Kotlin `object` used directly by the console UI.

## Running

Open the project in a Kotlin-capable IDE such as IntelliJ IDEA and run `main()` in `Main.kt`.

Alternatively, if the Kotlin command-line compiler is installed, run the following from the directory containing the `.kt` files:

```bash
kotlinc *.kt -include-runtime -d chuck-norris.jar
java -jar chuck-norris.jar
```

Choose `encode`, `decode`, or `exit` when prompted.

## Input constraints

- Encoding supports ASCII character codes `0` through `127` only.
- Unary input must consist of correctly paired prefixes (`0` or `00`) and nonempty runs of zeros.
- Decoded binary length must be divisible by seven.
- Empty input is rejected by the current implementation.

## About

This is a learning exercise focused on Kotlin, input validation, domain modeling, and keeping responsibilities small and explicit. It is not intended as a general-purpose text encoding format.

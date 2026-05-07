# Running Guide

## Requirements
- Java 17 or newer
- Maven 3.8+

## Build Instructions
From project directory (`ExternalMergeSort`):
```bash
mvn clean package
```

## Run Commands
Run the console app:
```bash
mvn exec:java -Dexec.mainClass="main.ExternalMergeSortApp"
```

## Folder Setup Explanation
The application expects and uses these folders in project root:
- `data/` – generated input files
- `sorted/` – per-file sorted chunk outputs
- `output/` – final merged output (`final_sorted.txt`)

These folders are auto-created at startup if missing.

## Typical Execution
1. Choose `7` to generate dataset files.
2. Choose `8` to sort chunk files.
3. Choose `9` to merge sorted files.
4. Or choose `10` to run full pipeline automatically.
5. Choose `11` to display timing metrics.

## Troubleshooting
### `mvn: command not found`
Install Maven and ensure it is available in your PATH.

### Java version mismatch
Check Java version:
```bash
java -version
```
Ensure Java 17+ is active.

### No sorted files found
Run menu option `8` before option `9`, or run full pipeline with option `10`.

### Permission or path issues
Run commands from the `ExternalMergeSort` directory so relative folders (`data`, `sorted`, `output`) resolve correctly.

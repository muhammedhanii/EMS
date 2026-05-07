# Running Guide

## Requirements
- Java 17 or higher
- Maven 3.8 or higher

## Build Instructions
```bash
cd ExternalMergeSort
mvn clean test
```

## Run Commands
```bash
mvn exec:java
```

## Folder Setup Explanation
The project uses these runtime folders (under `ExternalMergeSort/`):
- `data/` – generated unsorted input files
- `sorted/` – intermediate sorted chunk files
- `output/` – final merged output (`final_sorted.txt`)

Folders are created automatically if missing.

## Typical Usage
1. Select **Generate Data** to create 16 input files.
2. Select **Sort Files** to create sorted chunks.
3. Select **Merge Files** to generate final sorted output.
4. Or select **Run Full Pipeline** to execute all steps.
5. Select **Show Performance** to inspect timing metrics.

## Troubleshooting
- **"No sorted files found"**
  - Run option 2 (Sort Files) before option 3 (Merge Files), or run full pipeline.
- **Build fails with Java version errors**
  - Ensure `java -version` shows Java 17+.
- **Permission errors on folders/files**
  - Confirm write permission for the `ExternalMergeSort/` directory.
- **Empty output file**
  - Ensure data files were generated successfully in `data/`.

# External Merge Sort for Large Employee Records

## Project Overview
This project is a production-ready Java 17 Maven console application that implements **External Merge Sort** for large employee datasets. It generates employee data, sorts records in chunks, and performs a memory-efficient K-way merge into a final sorted output.

## Problem Explanation
The dataset contains:
- 16 input files
- 1000 employee records per file
- 16,000 total records

When a dataset is larger than practical in-memory limits, traditional in-memory sorting is not enough. External sorting solves this by sorting manageable chunks and then merging them.

## Why External Merge Sort
External Merge Sort is designed for large datasets that cannot be loaded fully in memory.

It works in two phases:
1. **Chunk Sorting**: each input file is loaded and sorted independently.
2. **K-way Merge**: all sorted files are merged using a min-heap (`PriorityQueue`) while streaming records line-by-line.

This guarantees efficient memory use and scalable behavior.

## Step-by-Step Algorithm
1. Generate dataset files in `data/`.
2. Read one input file at a time.
3. Parse file records into `Employee` objects.
4. Sort records using `Collections.sort` with comparator (`employeeId` then `lastName`).
5. Write each sorted chunk to `sorted/`.
6. Open all sorted files with `BufferedReader`.
7. Push first record of each file into a `PriorityQueue`.
8. Repeatedly pop the smallest record and write it to `output/final_sorted.txt`.
9. Read next record from the same file and reinsert into the heap.
10. Continue until all files are exhausted.

## Architecture
Packages follow a clean, modular OOP design:
- `model` – domain entity and comparators
- `generator` – synthetic dataset generation
- `io` – buffered file handling services
- `sorting` – chunk sorting phase
- `merge` – K-way merge engine
- `performance` – nano-time tracking/reporting
- `utils` – constants and directory utilities
- `main` – CLI entry point and orchestration

## Complexity Analysis
- **Chunk sorting:** `O(n log n)` per chunk
- **K-way merge:** `O(N log K)` where:
  - `N` = total records
  - `K` = number of sorted files

## Technologies Used
- Java 17+
- Maven
- Console application (no GUI)
- `BufferedReader` / `BufferedWriter`
- `PriorityQueue` (min-heap)

## Setup Instructions
1. Install Java 17+.
2. Install Maven.
3. Navigate to project root (`ExternalMergeSort`).
4. Build the project:
   ```bash
   mvn clean package
   ```

## How to Run
From `ExternalMergeSort/`:
```bash
mvn exec:java -Dexec.mainClass="main.ExternalMergeSortApp"
```

### CLI Menu
- 7. Generate Data
- 8. Sort Files
- 9. Merge Files
- 10. Run Full Pipeline
- 11. Show Performance
- 12. Exit

## Example Output
```text
===== External Merge Sort CLI =====
7. Generate Data
8. Sort Files
9. Merge Files
10. Run Full Pipeline
11. Show Performance
12. Exit
Select option: 10
Generated 16 files in: .../data
Full pipeline completed successfully.
Final output file: .../output/final_sorted.txt
```

## Output Locations
- Input files: `data/`
- Sorted chunks: `sorted/`
- Final merged result: `output/final_sorted.txt`

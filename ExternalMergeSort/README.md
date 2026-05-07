# External Merge Sort for Large Employee Records

## Project Overview
This project is a production-ready Java 17 Maven console application that implements **External Merge Sort** for large employee datasets. It processes employee records across multiple files without loading the entire dataset into memory.

## Problem Explanation
The input consists of:
- 16 input files
- 1000 employee records per file
- 16000 total records

Because the complete dataset may exceed available memory in real-world scenarios, the project uses a disk-based sorting strategy.

## Why External Merge Sort
External Merge Sort is ideal when data is larger than available memory. It works by:
1. Sorting manageable chunks independently in memory.
2. Persisting sorted chunks to disk.
3. Merging chunks via streaming and a min-heap (`PriorityQueue`).

This keeps memory usage bounded while preserving global ordering.

## Step-by-Step Algorithm
1. **Data Generation**
   - Generate realistic employee records.
   - Save 16 files in `data/`.
2. **Chunk Sorting Phase**
   - Read one input file at a time.
   - Parse records into employee objects.
   - Sort in memory using `Collections.sort` with comparator.
   - Write each sorted chunk to `sorted/`.
3. **Multi-Way Merge Phase**
   - Open all sorted files with buffered readers.
   - Push first record from each file into a min-heap.
   - Repeatedly extract smallest record and write to output.
   - Stream next record from the same file into the heap.
   - Produce `output/final_sorted.txt`.

## Architecture
Package-based clean modular architecture:
- `model` – domain model (`Employee`) and comparators
- `generator` – random employee data generation
- `io` – CSV read/write and parsing
- `sorting` – chunk sorting implementation
- `merge` – K-way merge engine
- `performance` – timing and metrics
- `utils` – constants and utilities
- `main` – CLI menu and application orchestration

## Complexity Analysis
Let:
- `N` = total records
- `K` = number of sorted files/chunks

- Chunk sorting total complexity: **O(N log n)** (across in-memory chunks)
- K-way merge complexity: **O(N log K)**
- Space (in-memory merge structures): **O(K)** (+ one record buffered per file)

## Setup Instructions
### Prerequisites
- Java 17+
- Maven 3.8+

### Build
```bash
cd ExternalMergeSort
mvn clean test
```

### Run
```bash
mvn exec:java
```

## CLI Menu
1. Generate Data
2. Sort Files
3. Merge Files
4. Run Full Pipeline
5. Show Performance
6. Exit

## Example Output
```text
===== External Merge Sort - Employee Records =====
1. Generate Data
2. Sort Files
3. Merge Files
4. Run Full Pipeline
5. Show Performance
6. Exit
Select option: 4
Generated 16 files with 1000 records each in .../data
Sorted 16 files into .../sorted
Merged files successfully to: .../output/final_sorted.txt
Full pipeline completed.
```

## Technologies Used
- Java 17
- Maven
- JUnit 5
- Java I/O (`BufferedReader`, `BufferedWriter`)
- `PriorityQueue` for K-way merge

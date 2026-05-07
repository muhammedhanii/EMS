# Slide 1: Title
**External Merge Sort for Large Employee Records**  
Java 17 + Maven Console Application

# Slide 2: Problem Statement
- 16 files, each with 1000 employee records
- Total 16000 records
- Full in-memory load is not scalable
- Need disk-friendly sorting strategy

# Slide 3: Motivation
- Real enterprise data often exceeds memory limits
- Need predictable performance for large files
- External sorting supports scalable and reliable processing

# Slide 4: External Merge Sort Concept
- Phase 1: Sort chunks independently in memory
- Phase 2: Merge sorted chunks with a min-heap
- Uses streaming I/O to minimize memory usage

# Slide 5: System Architecture
- `model` for Employee domain
- `generator` for synthetic data
- `io` for line-by-line file operations
- `sorting` for chunk-level sorting
- `merge` for K-way merge
- `performance` for timing metrics
- `main` for CLI orchestration

# Slide 6: Data Flow
1. Generate input files in `data/`
2. Sort each file and save to `sorted/`
3. Merge sorted files into `output/final_sorted.txt`
4. Display sorting/merging/total timings

# Slide 7: Chunk Sorting
- Read one file at a time
- Parse records to objects
- `Collections.sort` with comparator
- Write sorted file back to disk

# Slide 8: K-Way Merge
- Open all sorted files as streams
- Insert first record of each file in `PriorityQueue`
- Extract minimum, write to output, refill from same file
- Continue until heap is empty

# Slide 9: Complexity Analysis
- Chunk sorting: **O(N log n)**
- Merge phase: **O(N log K)**
- Memory during merge: **O(K)**

# Slide 10: Implementation Summary
- Java 17 Maven project
- Clean modular package design
- SOLID-focused separation of responsibilities
- Robust buffered file handling

# Slide 11: Results
- End-to-end pipeline from generation to sorted output
- Handles large records via streaming merge
- Produces globally sorted `final_sorted.txt`

# Slide 12: Conclusion
- External Merge Sort solves memory-constrained sorting
- Architecture is maintainable and extensible
- Ready for scaling to larger datasets and file counts

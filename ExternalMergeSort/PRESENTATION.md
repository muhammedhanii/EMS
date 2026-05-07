# Slide 1: Title
**External Merge Sort for Large Employee Records**  
Java 17 Maven Console Application

# Slide 2: Problem Statement
- 16 files × 1000 records = 16,000 employee records
- Full dataset should not be processed as one in-memory block
- Need scalable sorting strategy with controlled memory footprint

# Slide 3: Motivation
- Large enterprise datasets often exceed memory budgets
- Standard sort approaches become inefficient or impractical
- External Merge Sort enables reliable, scalable processing

# Slide 4: External Merge Sort Concept
- Phase 1: Sort manageable chunks
- Phase 2: Merge sorted chunks efficiently
- Uses disk for intermediate state and memory only for active records

# Slide 5: System Architecture
- `model`: Employee + comparators
- `generator`: synthetic data creation
- `io`: buffered read/write services
- `sorting`: per-file chunk sort
- `merge`: K-way merge with min-heap
- `performance`: runtime metrics
- `main`: CLI workflow orchestration

# Slide 6: Data Flow
1. Generate source files in `data/`
2. Sort each source file into `sorted/`
3. Merge all sorted files into `output/final_sorted.txt`
4. Track timings for each phase

# Slide 7: Chunk Sorting
- Read one file at a time
- Parse records to Employee objects
- `Collections.sort(...)` using comparator
- Write sorted chunk output to disk

# Slide 8: K-Way Merge
- Open all sorted files with `BufferedReader`
- Push first row from each file into `PriorityQueue`
- Continuously extract minimum and write to final file
- Read next row from same file and reinsert

# Slide 9: Complexity Analysis
- Chunk sorting: `O(n log n)` per chunk
- Merge phase: `O(N log K)`
- Memory usage: bounded by one chunk + K active records

# Slide 10: Implementation Summary
- Java 17, Maven, clean modular package design
- SOLID-oriented service separation
- Streaming merge algorithm for memory efficiency
- Console-driven operational flow

# Slide 11: Results
- Deterministic sorted output in `output/final_sorted.txt`
- Measured sorting, merging, and total runtimes
- End-to-end pipeline available from single menu option

# Slide 12: Conclusion
- External Merge Sort solves large-file sorting safely and efficiently
- Architecture is maintainable and extensible
- Ready for production-like batch processing scenarios

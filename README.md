This is my solution to the problem: Promotion Code Validation

1. Approach 
I think because the files may contain millions of promotion codes and may not fit into memory
-> Read each file line by line using BufferedReader
- The API receives a promotion code from the user
- Search the code in campaign_codes.txt 
- If found, search in membership_codes.txt 
- BufferedReader

2. Data Structures
- BufferedReader for streaming file reading
- String comparison with equals()
Not load all promotion codes into memory (ex: into a HashSet) to avoid memory issues when files very large

3. Performance
- Time complexity: O(N) per file
- Memory usage: O(1)
This is simple and memory-safe, but not optimal for high access or very large files

4. Assumptions
- Each file contains unique promotion codes
- Promotion codes use only lowercase letters (a–z) with length from 1 to 5
- The user enter code has space at beginning or end
- Files are static and do not change during runtime

=====

This solution focuses on correctness and low memory usage by reading large files line by line
It meets the problem requirements and can be improved in the future using faster lookup methods such as a database or caching
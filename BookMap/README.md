
# Java/Kotlin Developer Test

## Your Task

You are given a string `S` of length `n` that contains only the characters `A` and `B`. You need to answer `q` queries, each in the form of a tuple `(l, r, k)`. For each query, you must determine the match for the `k`-th character in the substring `S[l…r]`.

- If the `k`-th character in substring `S[l..r]` is `A` and this is `x`-th occurrence of `A` in the substring, then the match will be the position for `x`-th occurrence of `B`, and vice versa if `k`-th character in `S[l..r]` is `B`.
- If there is no match, print `-1`.

### Task Requirements

- Create an executable `.jar` file. You can use Java version up to 18 inclusive. Be aware that if you use any Java version older than 15, some classes which were included into JRE in previous versions (like javafx) are not available in JRE 15, which may cause the solution to fail with an exception on the first test case.
- Read the input data from a file named `input.txt` located in the current working directory. Please access the file by name, e.g., "input.txt", not "/home/user/input.txt" so it will be resolved to the current working directory automatically.
- As a result of execution, your `.jar` file should create a file containing the output data, named `output.txt` in the same folder (working directory).
- Performance of your solution does not matter until it fits in a time limit. Note that the time limit is set to 2s and memory limit to set to 128 MB (`-Xmx128M`).
- The solution `.jar` file must also contain the source code (files with `.java` or `.kt` extension).
- The solution `.jar` file size must be less than 10 MB. You are free to include any libraries, just make sure their usage is justified.

### Input/Output Data Format

#### Input file
- The first line of the input contains two integers `n` and `q`, where `n` is the length of the string `S` and `q` is the number of queries.
- The second line of the input contains the string `S`, which consists of only the characters `A` and `B`.
- The next `q` lines each contain a query in the form of three integers `l`, `r`, and `k`, representing a tuple `(l, r, k)`.

#### Output file
- The output file should contain the results of each query on a new line.

### Example

#### Input file
```
8 3
ABBABAAB
1 4 4
2 6 1
3 7 5
```

#### Output file
```
3
3
-1
```

### How to Check Your Solution

1. Create a file `input.txt` with the contents described in the section Input/Output data format.
2. Put the `input.txt` into a folder with your `your_solution.jar` file (the name of the jar file doesn't matter).
3. Open the command line in the same folder. Run `java -Xmx128M -jar your_solution.jar`. Use your file name instead of "your_solution".
4. Assuming your solution works correctly, `output.txt` file should appear in the same folder, with the contents identical to what is shown in the Input/Output data format section.

### Frequently Asked Questions

**My solution is rejected**
- Please make sure your `.jar` file also contains source files. You can add source files to your `.jar` archive manually if configuring your building tool makes an issue.

**Test #1 failed**
- Test #1 contains the example data from the task description so it should have passed, right? Please check that your solution meets all the task requirements, especially:
    - Compiler version
    - Correct paths to input/output file. Take into account that your code is executed on another machine, so the paths should not be absolute, and should be cross-platform.

**I can’t pass your performance test but I have no OutOfMemoryException on my PC**
- Performance is not solely limited to memory usage.

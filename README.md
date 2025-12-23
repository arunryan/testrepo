# testrepo

Small Java example project showing how to optimize a slow nested-loop sum into faster approaches (O(n) and O(1)), with simple benchmarking.

## Run

Compile:

```bash
javac InefficientSum.java OptimizedSum.java
```

Run the baseline (slow):

```bash
java InefficientSum 10000
```

Run the optimized comparisons (prints timings and validates results):

```bash
java OptimizedSum 10000
```

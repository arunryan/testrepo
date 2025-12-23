# testrepo

This repo contains a small Java example showing an **inefficient** vs **optimized** way to compute:

\[
S(n) = \sum_{i=1}^{n}\sum_{j=1}^{i} j
\]

## Run

```bash
javac InefficientSum.java OptimizedSum.java

# default n=10000
java InefficientSum
java OptimizedSum

# or provide n
java InefficientSum 5000
java OptimizedSum 5000
```

## Notes

- `InefficientSum` is intentionally **O(n²)**.
- `OptimizedSum` includes multiple approaches, including an **O(1)** arithmetic formula.
- Results are computed using `long` so `n=10000` is correct (it overflows `int`).

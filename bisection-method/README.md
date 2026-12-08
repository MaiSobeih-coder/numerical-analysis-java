# Bisection Method (Numerical Root-Finding)

A clean Java implementation of the **Bisection Method**, a fundamental numerical analysis algorithm used to find approximate roots of continuous functions.

---

## Overview

The Bisection Method relies on the **Intermediate Value Theorem**. If a continuous function $f(x)$ takes values of opposite signs at the endpoints of an interval $[a, b]$ (i.e., $f(a) \cdot f(b) < 0$), then there is at least one root $p \in (a, b)$ such that $f(p) = 0$.

The algorithm repeatedly halves the interval and selects the subinterval in which the sign change occurs until the desired accuracy is achieved.

### Target Function
Currently configured to solve:
$$f(x) = x^3 - x - 2$$

---

## Algorithm Complexity

* **Convergence Rate:** Linear (guaranteed to converge if preconditions are met).
* **Iterations Required:** At least $\lceil \log_2\left(\frac{b - a}{\text{TOL}}\right) \rceil$ iterations to reach tolerance $\text{TOL}$.
* **Space Complexity:** $O(1)$ auxiliary memory.

---

## Inputs & Outputs

### Inputs
| Parameter | Type | Description |
| :--- | :--- | :--- |
| `a` | `double` | Lower bound of the initial interval |
| `b` | `double` | Upper bound of the initial interval ($a < b$) |
| `TOL` | `double` | Error tolerance ($\text{TOL} > 0$) |
| `N0` | `int` | Maximum number of allowed iterations ($N_0 > 0$) |

### Outputs
* **Approximate Root (`p`):** The estimated value where $f(p) \approx 0$.
* **Function Value (`f(p)`):** Residual value at the approximate root.
* **Iterations Used:** Total steps taken to satisfy the stopping criteria.

---

## How to Run

1. **Compile the code:**
   ```bash
   javac BisectionMethod.java
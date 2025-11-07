# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Java project for modeling discrete event systems (Modélisation à événements discrets - MSI TP2). The project implements probability distributions and generates data files for visualization with GnuPlot.

## Core Components

### Binomial.java
Implements the binomial distribution with three approaches:
- **Factorial-based combination** (`combinationFactorial`): Limited to n ≤ 20 due to long overflow
- **Recursive combination** (`combinationRecursive`): More efficient, avoids overflow, uses Pascal's triangle identity (Equation 3)
- **Binomial probability** (`compute`): Calculates P(X=k) for given n, p, k parameters

The `generate` method produces data points for k = 0 to t, and `saveToFile` exports to `.dat` format for GnuPlot.

### Exponential.java
Implements the exponential distribution:
- **Formula**: x = -ln(1-y)/lambda, where y follows uniform distribution [0,1)
- **Edge case**: When y ≥ 1.0, it's clamped to 0.999 to avoid ln(0) singularity
- **Two generation modes**:
  - `generateCurve()`: Deterministic curve from y=0.0 to y=1.0 by steps of 0.1
  - `generateHistogram(nbSamples, maxValue)`: Stochastic sampling using Random.nextDouble()

Both classes include GnuPlot script generation methods that create `.gnu` files for automatic plotting.

## Build and Run

### Compile
```bash
javac -d out/production/msi-tp2 src/*.java
```

### Run Individual Classes
```bash
# Generate binomial distribution data files
java -cp out/production/msi-tp2 Binomial

# Generate exponential distribution data and histograms
java -cp out/production/msi-tp2 Exponential
```

### Output Files
- **Binomial**: `binomial_p_<value>.dat` (e.g., `binomial_p_0.5.dat`)
- **Exponential curves**: `exponential_curve_lambda_<value>.dat`
- **Exponential histograms**: `exponential_histogram_lambda_<value>.dat`
- **GnuPlot scripts**: `binomial_plot.plt`, `plot_exponential_curves.gnu`, `plot_exponential_histograms.gnu`

### Visualize with GnuPlot
```bash
# Binomial distribution
gnuplot binomial_plot.plt

# Exponential curves
gnuplot plot_exponential_curves.gnu

# Exponential histograms
gnuplot plot_exponential_histograms.gnu
```

## File Naming Convention

Note that the code uses both dot (`.`) and comma (`,`) decimal separators in filenames depending on locale settings. Files may appear as either:
- `binomial_p_0.5.dat` or `binomial_p_0,5.dat`
- `exponential_curve_lambda_1.0.dat` or `exponential_curve_lambda_1,0.dat`

The code uses `String.format("%.1f", value).replace('.', '_')` to create filenames with underscores instead of dots.

## Mathematical Context

- **Binomial**: Models n independent trials with success probability p
- **Exponential**: Models time between events in a Poisson process with rate lambda
- The exponential transform uses inverse CDF method: F(x) = 1 - e^(-λx) inverted to x = -ln(1-y)/λ

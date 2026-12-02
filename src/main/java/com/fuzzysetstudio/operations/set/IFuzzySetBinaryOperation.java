package com.fuzzysetstudio.operations.set;

import javax.validation.constraints.NotNull;

import com.fuzzysetstudio.domain.FuzzySet;

public interface IFuzzySetBinaryOperation {
    FuzzySet apply(@NotNull FuzzySet first, @NotNull FuzzySet second, double step);
}

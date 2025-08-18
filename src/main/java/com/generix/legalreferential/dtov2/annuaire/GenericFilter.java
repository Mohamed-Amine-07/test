package com.generix.legalreferential.dtov2.annuaire;

public interface GenericFilter<T> {
    T getValeur();
    Enum<?> getOp();
}

package org.benf.cfr.tests;

/** A varargs overload does not make the canonical constructor variable arity. */
public record RecordNoncanonicalVarargs(String label, int[] values) {
    public RecordNoncanonicalVarargs(int... values) {
        this("default", values);
    }
}

package org.benf.cfr.tests;

/** Canonical varargs must apply only to the final component. */
public record RecordVarargsComponents(String label, int... values) {
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public enum kk0 {
    LESS_THAN("<"),
    LESS_THAN_OR_EQUAL("<="),
    EQUAL("=="),
    NOT_EQUAL("!="),
    GREATER_THAN(">"),
    GREATER_THAN_OR_EQUAL(">="),
    ARRAY_CONTAINS("array_contains"),
    ARRAY_CONTAINS_ANY("array_contains_any"),
    IN("in"),
    NOT_IN("not_in");


    /* JADX INFO: renamed from: a */
    public final String f6824a;

    kk0(String str) {
        this.f6824a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f6824a;
    }
}

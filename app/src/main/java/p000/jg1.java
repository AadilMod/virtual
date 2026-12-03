package p000;

/* JADX INFO: loaded from: classes.dex */
public final class jg1 {

    /* JADX INFO: renamed from: a */
    public final long f6177a;

    public jg1(long j) {
        this.f6177a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jg1) && this.f6177a == ((jg1) obj).f6177a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6177a);
    }

    public final String toString() {
        return "LongValue(value=" + this.f6177a + ')';
    }
}

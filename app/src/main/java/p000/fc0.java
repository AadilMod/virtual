package p000;

/* JADX INFO: loaded from: classes.dex */
public final class fc0 {

    /* JADX INFO: renamed from: a */
    public final double f3880a;

    public fc0(double d) {
        this.f3880a = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fc0) && Double.compare(this.f3880a, ((fc0) obj).f3880a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f3880a);
    }

    public final String toString() {
        return "DoubleValue(value=" + this.f3880a + ')';
    }
}

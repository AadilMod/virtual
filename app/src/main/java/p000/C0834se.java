package p000;

/* JADX INFO: renamed from: se */
/* JADX INFO: loaded from: classes.dex */
public final class C0834se {

    /* JADX INFO: renamed from: a */
    public final int f11932a;

    /* JADX INFO: renamed from: b */
    public final np1 f11933b;

    public C0834se(int i, np1 np1Var) {
        this.f11932a = i;
        this.f11933b = np1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0834se)) {
            return false;
        }
        C0834se c0834se = (C0834se) obj;
        return this.f11932a == c0834se.f11932a && this.f11933b.equals(c0834se.f11933b);
    }

    public final int hashCode() {
        return this.f11933b.hashCode() ^ ((this.f11932a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Overlay{largestBatchId=" + this.f11932a + ", mutation=" + this.f11933b + "}";
    }
}

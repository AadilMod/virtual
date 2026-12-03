package p000;

/* JADX INFO: loaded from: classes.dex */
public final class n61 {

    /* JADX INFO: renamed from: a */
    public final int f8245a;

    public n61(int i) {
        this.f8245a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n61) && this.f8245a == ((n61) obj).f8245a;
    }

    public final int hashCode() {
        return this.f8245a;
    }

    public final String toString() {
        return li2.m5070k(new StringBuilder("Int32Value{value="), this.f8245a, "}");
    }
}

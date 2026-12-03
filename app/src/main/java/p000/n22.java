package p000;

/* JADX INFO: loaded from: classes.dex */
public final class n22 extends o22 {

    /* JADX INFO: renamed from: a */
    public final i22 f8147a;

    public n22(i22 i22Var) {
        this.f8147a = i22Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n22) && this.f8147a.equals(((n22) obj).f8147a);
    }

    public final int hashCode() {
        return this.f8147a.hashCode();
    }

    @Override // p000.o22
    public final String toString() {
        return "QueryWrapper(query=" + this.f8147a + ')';
    }
}

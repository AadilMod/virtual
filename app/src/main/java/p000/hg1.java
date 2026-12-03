package p000;

/* JADX INFO: loaded from: classes.dex */
public final class hg1 extends fg1 {

    /* JADX INFO: renamed from: d */
    public static final hg1 f4964d = new hg1(1, 0);

    public hg1(long j, long j2) {
        super(j, j2, 1L);
    }

    @Override // p000.fg1
    public final boolean equals(Object obj) {
        if (!(obj instanceof hg1)) {
            return false;
        }
        if (isEmpty() && ((hg1) obj).isEmpty()) {
            return true;
        }
        hg1 hg1Var = (hg1) obj;
        return this.f3940a == hg1Var.f3940a && this.f3941b == hg1Var.f3941b;
    }

    @Override // p000.fg1
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Long.hashCode(this.f3941b) + (Long.hashCode(this.f3940a) * 31);
    }

    @Override // p000.fg1
    public final boolean isEmpty() {
        return this.f3940a > this.f3941b;
    }

    @Override // p000.fg1
    public final String toString() {
        return this.f3940a + ".." + this.f3941b;
    }
}

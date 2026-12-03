package p000;

/* JADX INFO: loaded from: classes.dex */
public final class t61 extends r61 {

    /* JADX INFO: renamed from: d */
    public static final t61 f12264d = new t61(1, 0, 1);

    @Override // p000.r61
    public final boolean equals(Object obj) {
        if (!(obj instanceof t61)) {
            return false;
        }
        if (isEmpty() && ((t61) obj).isEmpty()) {
            return true;
        }
        t61 t61Var = (t61) obj;
        return this.f11380a == t61Var.f11380a && this.f11381b == t61Var.f11381b;
    }

    @Override // p000.r61
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f11380a * 31) + this.f11381b;
    }

    @Override // p000.r61
    public final boolean isEmpty() {
        return this.f11380a > this.f11381b;
    }

    @Override // p000.r61
    public final String toString() {
        return this.f11380a + ".." + this.f11381b;
    }
}

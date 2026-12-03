package p000;

/* JADX INFO: loaded from: classes.dex */
public final class oe1 extends se1 {

    /* JADX INFO: renamed from: a */
    public final qe1 f8966a;

    public oe1(qe1 qe1Var) {
        wx0.m8388l(qe1Var, "result");
        this.f8966a = qe1Var;
    }

    @Override // p000.se1
    /* JADX INFO: renamed from: a */
    public final qe1 mo5478a(ux1 ux1Var) {
        return this.f8966a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oe1) {
            return this.f8966a.equals(((oe1) obj).f8966a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8966a.hashCode();
    }

    public final String toString() {
        return "FixedResultPicker(" + this.f8966a + ")";
    }
}

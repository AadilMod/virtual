package p000;

/* JADX INFO: loaded from: classes.dex */
public final class be1 extends ge0 {
    public be1(su1 su1Var, iw1 iw1Var) {
        super(4, su1Var, iw1Var);
        mb1.m5310r("Can't have a listen complete from a user source", !(su1Var.f12114a == 1));
    }

    @Override // p000.ge0
    /* JADX INFO: renamed from: p */
    public final ge0 mo1026p(C1067yo c1067yo) {
        iw1 iw1Var = (iw1) this.f4456c;
        boolean zIsEmpty = iw1Var.isEmpty();
        su1 su1Var = (su1) this.f4455b;
        return zIsEmpty ? new be1(su1Var, iw1.f5843d) : new be1(su1Var, iw1Var.m4228y());
    }

    public final String toString() {
        return "ListenComplete { path=" + ((iw1) this.f4456c) + ", source=" + ((su1) this.f4455b) + " }";
    }
}

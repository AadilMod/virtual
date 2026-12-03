package p000;

/* JADX INFO: loaded from: classes.dex */
public final class la2 extends AbstractC0878tk {

    /* JADX INFO: renamed from: b */
    public final r22 f7159b;

    /* JADX INFO: renamed from: c */
    public AbstractC0878tk f7160c;

    public la2(ma2 ma2Var) {
        super(0);
        this.f7159b = new r22(ma2Var);
        this.f7160c = m5003b();
    }

    @Override // p000.AbstractC0878tk
    /* JADX INFO: renamed from: a */
    public final byte mo5002a() {
        AbstractC0878tk abstractC0878tk = this.f7160c;
        if (abstractC0878tk == null) {
            p41.m6411k();
            return (byte) 0;
        }
        byte bMo5002a = abstractC0878tk.mo5002a();
        if (!this.f7160c.hasNext()) {
            this.f7160c = m5003b();
        }
        return bMo5002a;
    }

    /* JADX INFO: renamed from: b */
    public final C0803rk m5003b() {
        r22 r22Var = this.f7159b;
        if (r22Var.hasNext()) {
            return new C0803rk(r22Var.m6891a());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7160c != null;
    }
}

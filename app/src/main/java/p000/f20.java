package p000;

/* JADX INFO: loaded from: classes.dex */
public final class f20 implements vg0 {

    /* JADX INFO: renamed from: a */
    public final kx2 f3745a;

    /* JADX INFO: renamed from: b */
    public final t20 f3746b;

    public f20(kx2 kx2Var, t20 t20Var) {
        this.f3745a = kx2Var;
        this.f3746b = t20Var;
    }

    @Override // p000.vg0
    /* JADX INFO: renamed from: a */
    public final void mo1446a() {
        kx2 kx2Var = this.f3745a;
        if (kx2Var.f4513a.get()) {
            return;
        }
        kx2Var.f6993e.mo4613w(this.f3746b);
    }

    @Override // p000.vg0
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        t20 t20Var = this.f3746b;
        sb.append(t20Var.f12208b.f14709b);
        sb.append(": ");
        sb.append(li2.m5081v(5));
        sb.append(": ");
        sb.append(t20Var.f12207a.f5391a.mo1777n(true));
        return sb.toString();
    }
}

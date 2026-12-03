package p000;

import android.view.ViewGroup;

/* JADX INFO: renamed from: fn */
/* JADX INFO: loaded from: classes.dex */
public final class C0355fn extends ps2 {

    /* JADX INFO: renamed from: a */
    public boolean f4061a = false;

    /* JADX INFO: renamed from: b */
    public final ViewGroup f4062b;

    public C0355fn(ViewGroup viewGroup) {
        this.f4062b = viewGroup;
    }

    @Override // p000.ps2, p000.ns2
    /* JADX INFO: renamed from: b */
    public final void mo1404b() {
        by0.m1259z(this.f4062b, false);
    }

    @Override // p000.ps2, p000.ns2
    /* JADX INFO: renamed from: c */
    public final void mo1405c() {
        by0.m1259z(this.f4062b, true);
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: d */
    public final void mo1406d(os2 os2Var) {
        if (!this.f4061a) {
            by0.m1259z(this.f4062b, false);
        }
        os2Var.mo6331y(this);
    }

    @Override // p000.ps2, p000.ns2
    /* JADX INFO: renamed from: f */
    public final void mo1408f(os2 os2Var) {
        by0.m1259z(this.f4062b, false);
        this.f4061a = true;
    }
}

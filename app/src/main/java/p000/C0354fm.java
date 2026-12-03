package p000;

import android.graphics.Typeface;

/* JADX INFO: renamed from: fm */
/* JADX INFO: loaded from: classes.dex */
public final class C0354fm extends f40 {

    /* JADX INFO: renamed from: s */
    public final Typeface f4032s;

    /* JADX INFO: renamed from: t */
    public final w73 f4033t;

    /* JADX INFO: renamed from: u */
    public boolean f4034u;

    public C0354fm(w73 w73Var, Typeface typeface) {
        this.f4032s = typeface;
        this.f4033t = w73Var;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: q */
    public final void mo2970q(int i) {
        if (this.f4034u) {
            return;
        }
        C0470is c0470is = (C0470is) this.f4033t.f13766a;
        if (c0470is.m4212l(this.f4032s)) {
            c0470is.m4210j(false);
        }
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: r */
    public final void mo2971r(Typeface typeface, boolean z) {
        if (this.f4034u) {
            return;
        }
        C0470is c0470is = (C0470is) this.f4033t.f13766a;
        if (c0470is.m4212l(typeface)) {
            c0470is.m4210j(false);
        }
    }
}

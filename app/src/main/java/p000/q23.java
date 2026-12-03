package p000;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class q23 extends p23 {

    /* JADX INFO: renamed from: s */
    public a61 f10644s;

    /* JADX INFO: renamed from: t */
    public a61 f10645t;

    /* JADX INFO: renamed from: u */
    public a61 f10646u;

    public q23(y23 y23Var, WindowInsets windowInsets) {
        super(y23Var, windowInsets);
        this.f10644s = null;
        this.f10645t = null;
        this.f10646u = null;
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: j */
    public a61 mo6633j() {
        if (this.f10645t == null) {
            this.f10645t = a61.m97d(this.f8153c.getMandatorySystemGestureInsets());
        }
        return this.f10645t;
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: l */
    public a61 mo6634l() {
        if (this.f10644s == null) {
            this.f10644s = a61.m97d(this.f8153c.getSystemGestureInsets());
        }
        return this.f10644s;
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: n */
    public a61 mo6635n() {
        if (this.f10646u == null) {
            this.f10646u = a61.m97d(this.f8153c.getTappableElementInsets());
        }
        return this.f10646u;
    }

    @Override // p000.n23, p000.v23
    /* JADX INFO: renamed from: q */
    public y23 mo5532q(int i, int i2, int i3, int i4) {
        return y23.m8716g(this.f8153c.inset(i, i2, i3, i4), null);
    }

    @Override // p000.o23, p000.v23
    /* JADX INFO: renamed from: w */
    public void mo5765w(a61 a61Var) {
    }
}

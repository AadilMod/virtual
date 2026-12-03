package p000;

/* JADX INFO: renamed from: qh */
/* JADX INFO: loaded from: classes.dex */
public final class C0763qh implements zd1 {

    /* JADX INFO: renamed from: a */
    public final zd1 f10916a;

    /* JADX INFO: renamed from: b */
    public int f10917b = 0;

    /* JADX INFO: renamed from: c */
    public int f10918c = -1;

    /* JADX INFO: renamed from: d */
    public int f10919d = -1;

    public C0763qh(C0777qv c0777qv) {
        this.f10916a = c0777qv;
    }

    /* JADX INFO: renamed from: a */
    public final void m6759a() {
        int i = this.f10917b;
        if (i == 0) {
            return;
        }
        zd1 zd1Var = this.f10916a;
        if (i == 1) {
            zd1Var.mo6763u(this.f10918c, this.f10919d);
        } else if (i == 2) {
            zd1Var.mo6760c(this.f10918c, this.f10919d);
        } else if (i == 3) {
            zd1Var.mo6762t(this.f10918c, this.f10919d);
        }
        this.f10917b = 0;
    }

    @Override // p000.zd1
    /* JADX INFO: renamed from: c */
    public final void mo6760c(int i, int i2) {
        int i3;
        if (this.f10917b == 2 && (i3 = this.f10918c) >= i && i3 <= i + i2) {
            this.f10919d += i2;
            this.f10918c = i;
        } else {
            m6759a();
            this.f10918c = i;
            this.f10919d = i2;
            this.f10917b = 2;
        }
    }

    @Override // p000.zd1
    /* JADX INFO: renamed from: f */
    public final void mo6761f(int i, int i2) {
        m6759a();
        this.f10916a.mo6761f(i, i2);
    }

    @Override // p000.zd1
    /* JADX INFO: renamed from: t */
    public final void mo6762t(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (this.f10917b == 3 && i <= (i4 = this.f10919d + (i3 = this.f10918c)) && (i5 = i + i2) >= i3) {
            this.f10918c = Math.min(i, i3);
            this.f10919d = Math.max(i4, i5) - this.f10918c;
        } else {
            m6759a();
            this.f10918c = i;
            this.f10919d = i2;
            this.f10917b = 3;
        }
    }

    @Override // p000.zd1
    /* JADX INFO: renamed from: u */
    public final void mo6763u(int i, int i2) {
        int i3;
        if (this.f10917b == 1 && i >= (i3 = this.f10918c)) {
            int i4 = this.f10919d;
            if (i <= i3 + i4) {
                this.f10919d = i4 + i2;
                this.f10918c = Math.min(i, i3);
                return;
            }
        }
        m6759a();
        this.f10918c = i;
        this.f10919d = i2;
        this.f10917b = 1;
    }
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public final class de2 {

    /* JADX INFO: renamed from: a */
    public final byte[] f2964a;

    /* JADX INFO: renamed from: b */
    public int f2965b;

    /* JADX INFO: renamed from: c */
    public int f2966c;

    /* JADX INFO: renamed from: d */
    public boolean f2967d;

    /* JADX INFO: renamed from: e */
    public final boolean f2968e;

    /* JADX INFO: renamed from: f */
    public de2 f2969f;

    /* JADX INFO: renamed from: g */
    public de2 f2970g;

    public de2(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.f2964a = bArr;
        this.f2965b = i;
        this.f2966c = i2;
        this.f2967d = z;
        this.f2968e = z2;
    }

    /* JADX INFO: renamed from: a */
    public final de2 m2233a() {
        de2 de2Var = this.f2969f;
        if (de2Var == this) {
            de2Var = null;
        }
        de2 de2Var2 = this.f2970g;
        de2Var2.getClass();
        de2Var2.f2969f = this.f2969f;
        de2 de2Var3 = this.f2969f;
        de2Var3.getClass();
        de2Var3.f2970g = this.f2970g;
        this.f2969f = null;
        this.f2970g = null;
        return de2Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m2234b(de2 de2Var) {
        de2Var.getClass();
        de2Var.f2970g = this;
        de2Var.f2969f = this.f2969f;
        de2 de2Var2 = this.f2969f;
        de2Var2.getClass();
        de2Var2.f2970g = de2Var;
        this.f2969f = de2Var;
    }

    /* JADX INFO: renamed from: c */
    public final de2 m2235c() {
        this.f2967d = true;
        return new de2(this.f2964a, this.f2965b, this.f2966c, true, false);
    }

    /* JADX INFO: renamed from: d */
    public final void m2236d(de2 de2Var, int i) {
        de2Var.getClass();
        byte[] bArr = de2Var.f2964a;
        if (!de2Var.f2968e) {
            C0933v1.m7860g("only owner can write");
            return;
        }
        int i2 = de2Var.f2966c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (de2Var.f2967d) {
                pt1.m6578l();
                return;
            }
            int i4 = de2Var.f2965b;
            if (i3 - i4 > 8192) {
                pt1.m6578l();
                return;
            } else {
                AbstractC0380gb.m3308R(0, i4, i2, bArr, bArr);
                de2Var.f2966c -= de2Var.f2965b;
                de2Var.f2965b = 0;
            }
        }
        int i5 = de2Var.f2966c;
        int i6 = this.f2965b;
        AbstractC0380gb.m3308R(i5, i6, i6 + i, this.f2964a, bArr);
        de2Var.f2966c += i;
        this.f2965b += i;
    }

    public de2() {
        this.f2964a = new byte[8192];
        this.f2968e = true;
        this.f2967d = false;
    }
}

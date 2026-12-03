package p000;

/* JADX INFO: loaded from: classes.dex */
public final class cd1 extends AbstractC1059yg {

    /* JADX INFO: renamed from: q */
    public int f1652q;

    /* JADX INFO: renamed from: r */
    public int f1653r;

    /* JADX INFO: renamed from: s */
    public boolean f1654s;

    /* JADX INFO: renamed from: t */
    public int f1655t;

    /* JADX INFO: renamed from: u */
    public Integer f1656u;

    /* JADX INFO: renamed from: v */
    public int f1657v;

    /* JADX INFO: renamed from: w */
    public float f1658w;

    /* JADX INFO: renamed from: x */
    public boolean f1659x;

    /* JADX INFO: renamed from: y */
    public boolean f1660y;

    @Override // p000.AbstractC1059yg
    /* JADX INFO: renamed from: c */
    public final boolean mo1376c() {
        return super.mo1376c() && m1378e() == m8854a();
    }

    @Override // p000.AbstractC1059yg
    /* JADX INFO: renamed from: d */
    public final void mo1377d() {
        super.mo1377d();
        if (this.f1655t < 0) {
            pt1.m6581o("Stop indicator size must be >= 0.");
            return;
        }
        if (this.f1652q == 0) {
            if ((m8854a() > 0 || (this.f1660y && m1378e() > 0)) && this.f14955i == 0) {
                pt1.m6581o("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            } else {
                if (this.f14951e.length >= 3) {
                    return;
                }
                pt1.m6581o("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m1378e() {
        if (this.f1660y) {
            return this.f1659x ? (int) (this.f14947a * this.f1658w) : this.f1657v;
        }
        return m8854a();
    }
}

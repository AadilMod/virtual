package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ed3 extends fd3 {

    /* JADX INFO: renamed from: c */
    public final byte[] f3463c;

    /* JADX INFO: renamed from: d */
    public final int f3464d;

    /* JADX INFO: renamed from: e */
    public final int f3465e;

    public ed3(byte[] bArr, int i, int i2) {
        hd3.m3684x(i, i + i2, bArr.length);
        this.f3463c = bArr;
        this.f3464d = i;
        this.f3465e = i2;
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: a */
    public final byte mo2672a(int i) {
        return this.f3463c[this.f3464d + i];
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: d */
    public final int mo2673d(int i, int i2) {
        return td3.m7497a(i, this.f3463c, this.f3464d, i2);
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: q */
    public final int mo2674q() {
        return this.f3465e;
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: s */
    public final fd3 mo2675s(int i, int i2) {
        int iM3684x = hd3.m3684x(i, i2, this.f3465e);
        if (iM3684x == 0) {
            return hd3.f4940b;
        }
        return new ed3(this.f3463c, this.f3464d + i, iM3684x);
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: t */
    public final id3 mo2676t() {
        return AbstractC0370g1.m3224d(this.f3463c, this.f3464d, this.f3465e);
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: u */
    public final void mo2677u(byte[] bArr, int i) {
        System.arraycopy(this.f3463c, this.f3464d, bArr, 0, i);
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: v */
    public final void mo2678v(oe3 oe3Var) {
        oe3Var.mo4720O(this.f3463c, this.f3464d, this.f3465e);
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: w */
    public final boolean mo2679w(hd3 hd3Var) {
        boolean z = hd3Var instanceof gd3;
        if (!z && !(hd3Var instanceof ed3)) {
            return hd3Var.mo2679w(this);
        }
        int iMo2674q = hd3Var.mo2674q();
        int i = this.f3465e;
        if (i > iMo2674q) {
            throw new IllegalArgumentException("Length too large: " + i + i);
        }
        if (i > hd3Var.mo2674q()) {
            pt1.m6581o(li2.m5065f("Ran off end of other: 0, ", i, hd3Var.mo2674q(), ", "));
            return false;
        }
        byte[] bArr = this.f3463c;
        int i2 = this.f3464d;
        if (z) {
            return hd3.m3683A(i2, 0, i, bArr, ((gd3) hd3Var).f4451c);
        }
        if (!(hd3Var instanceof ed3)) {
            return hd3Var.mo2675s(0, i).equals(mo2675s(i2, i + i2));
        }
        ed3 ed3Var = (ed3) hd3Var;
        return hd3.m3683A(i2, ed3Var.f3464d, i, bArr, ed3Var.f3463c);
    }
}

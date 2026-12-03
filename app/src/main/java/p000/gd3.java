package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class gd3 extends fd3 {

    /* JADX INFO: renamed from: c */
    public final byte[] f4451c;

    public gd3(byte[] bArr) {
        bArr.getClass();
        this.f4451c = bArr;
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: a */
    public final byte mo2672a(int i) {
        return this.f4451c[i];
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: d */
    public final int mo2673d(int i, int i2) {
        return td3.m7497a(i, this.f4451c, 0, i2);
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: q */
    public final int mo2674q() {
        return this.f4451c.length;
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: s */
    public final fd3 mo2675s(int i, int i2) {
        byte[] bArr = this.f4451c;
        int iM3684x = hd3.m3684x(0, i2, bArr.length);
        return iM3684x == 0 ? hd3.f4940b : new ed3(bArr, 0, iM3684x);
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: t */
    public final id3 mo2676t() {
        byte[] bArr = this.f4451c;
        return AbstractC0370g1.m3224d(bArr, 0, bArr.length);
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: u */
    public final void mo2677u(byte[] bArr, int i) {
        System.arraycopy(this.f4451c, 0, bArr, 0, i);
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: v */
    public final void mo2678v(oe3 oe3Var) {
        byte[] bArr = this.f4451c;
        oe3Var.mo4720O(bArr, 0, bArr.length);
    }

    @Override // p000.hd3
    /* JADX INFO: renamed from: w */
    public final boolean mo2679w(hd3 hd3Var) {
        boolean z = hd3Var instanceof gd3;
        byte[] bArr = this.f4451c;
        if (z) {
            return Arrays.equals(bArr, ((gd3) hd3Var).f4451c);
        }
        boolean z2 = hd3Var instanceof ed3;
        if (!z2) {
            return hd3Var.mo2679w(this);
        }
        ed3 ed3Var = (ed3) hd3Var;
        int i = ed3Var.f3465e;
        int length = bArr.length;
        if (length > i) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length > i) {
            pt1.m6581o(li2.m5065f("Ran off end of other: 0, ", length, i, ", "));
            return false;
        }
        if (z) {
            return hd3.m3683A(0, 0, length, bArr, ((gd3) hd3Var).f4451c);
        }
        if (!z2) {
            return hd3Var.mo2675s(0, length).equals(mo2675s(0, length));
        }
        return hd3.m3683A(0, ed3Var.f3464d, length, bArr, ed3Var.f3463c);
    }
}

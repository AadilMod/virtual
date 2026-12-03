package p000;

/* JADX INFO: loaded from: classes.dex */
public final class zi3 extends bj3 {

    /* JADX INFO: renamed from: e */
    public final char[] f15560e;

    public zi3(yi3 yi3Var) {
        super(yi3Var, (Character) null);
        this.f15560e = new char[512];
        char[] cArr = yi3Var.f14994b;
        if (cArr.length != 16) {
            pt1.m6578l();
            throw null;
        }
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.f15560e;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override // p000.bj3
    /* JADX INFO: renamed from: a */
    public final void mo233a(StringBuilder sb, byte[] bArr, int i) {
        AbstractC0694on.m6258z(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.f15560e;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}

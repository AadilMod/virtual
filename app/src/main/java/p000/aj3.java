package p000;

/* JADX INFO: loaded from: classes.dex */
public final class aj3 extends bj3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public aj3(String str, String str2) {
        char[] charArray = str2.toCharArray();
        super(new yi3(str, charArray), (Character) '=');
        if (charArray.length == 64) {
            return;
        }
        pt1.m6578l();
        throw null;
    }

    @Override // p000.bj3
    /* JADX INFO: renamed from: a */
    public final void mo233a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        AbstractC0694on.m6258z(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16) | (bArr[i2 + 2] & 255);
            yi3 yi3Var = this.f1316a;
            char[] cArr = yi3Var.f14994b;
            char[] cArr2 = yi3Var.f14994b;
            sb.append(cArr[i4 >>> 18]);
            sb.append(cArr2[(i4 >>> 12) & 63]);
            sb.append(cArr2[(i4 >>> 6) & 63]);
            sb.append(cArr2[i4 & 63]);
            i2 += 3;
        }
        if (i2 < i) {
            m1068b(sb, bArr, i2, i - i2);
        }
    }
}

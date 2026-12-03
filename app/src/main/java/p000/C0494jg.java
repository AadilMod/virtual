package p000;

/* JADX INFO: renamed from: jg */
/* JADX INFO: loaded from: classes.dex */
public final class C0494jg extends C0605mg {

    /* JADX INFO: renamed from: f */
    public final char[] f6175f;

    public C0494jg(C0458ig c0458ig) {
        super(c0458ig, (Character) null);
        this.f6175f = new char[512];
        char[] cArr = c0458ig.f5513b;
        wx0.m8384h(cArr.length == 16);
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.f6175f;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override // p000.C0605mg
    /* JADX INFO: renamed from: b */
    public final int mo4472b(byte[] bArr, CharSequence charSequence) throws C0568lg {
        if (charSequence.length() % 2 == 1) {
            throw new C0568lg("Invalid input length " + charSequence.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            C0458ig c0458ig = this.f7765a;
            bArr[i2] = (byte) ((c0458ig.m4087a(cCharAt) << 4) | c0458ig.m4087a(charSequence.charAt(i + 1)));
            i += 2;
            i2++;
        }
        return i2;
    }

    @Override // p000.C0605mg
    /* JADX INFO: renamed from: e */
    public final void mo4473e(StringBuilder sb, byte[] bArr, int i) {
        wx0.m8390n(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.f6175f;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }

    @Override // p000.C0605mg
    /* JADX INFO: renamed from: f */
    public final C0605mg mo4474f(C0458ig c0458ig, Character ch) {
        return new C0494jg(c0458ig);
    }
}

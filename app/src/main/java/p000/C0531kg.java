package p000;

/* JADX INFO: renamed from: kg */
/* JADX INFO: loaded from: classes.dex */
public final class C0531kg extends C0605mg {
    public C0531kg(String str, String str2) {
        this(new C0458ig(str, str2.toCharArray()), (Character) '=');
    }

    @Override // p000.C0605mg
    /* JADX INFO: renamed from: b */
    public final int mo4472b(byte[] bArr, CharSequence charSequence) throws C0568lg {
        CharSequence charSequenceM5336g = m5336g(charSequence);
        int length = charSequenceM5336g.length();
        C0458ig c0458ig = this.f7765a;
        if (!c0458ig.f5519h[length % c0458ig.f5516e]) {
            throw new C0568lg("Invalid input length " + charSequenceM5336g.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequenceM5336g.length()) {
            int i3 = i + 2;
            int iM4087a = (c0458ig.m4087a(charSequenceM5336g.charAt(i + 1)) << 12) | (c0458ig.m4087a(charSequenceM5336g.charAt(i)) << 18);
            int i4 = i2 + 1;
            bArr[i2] = (byte) (iM4087a >>> 16);
            if (i3 < charSequenceM5336g.length()) {
                int i5 = i + 3;
                int iM4087a2 = iM4087a | (c0458ig.m4087a(charSequenceM5336g.charAt(i3)) << 6);
                int i6 = i2 + 2;
                bArr[i4] = (byte) ((iM4087a2 >>> 8) & 255);
                if (i5 < charSequenceM5336g.length()) {
                    i += 4;
                    i2 += 3;
                    bArr[i6] = (byte) ((iM4087a2 | c0458ig.m4087a(charSequenceM5336g.charAt(i5))) & 255);
                } else {
                    i2 = i6;
                    i = i5;
                }
            } else {
                i2 = i4;
                i = i3;
            }
        }
        return i2;
    }

    @Override // p000.C0605mg
    /* JADX INFO: renamed from: e */
    public final void mo4473e(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        wx0.m8390n(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            C0458ig c0458ig = this.f7765a;
            char[] cArr = c0458ig.f5513b;
            char[] cArr2 = c0458ig.f5513b;
            sb.append(cArr[i6 >>> 18]);
            sb.append(cArr2[(i6 >>> 12) & 63]);
            sb.append(cArr2[(i6 >>> 6) & 63]);
            sb.append(cArr2[i6 & 63]);
        }
        if (i2 < i) {
            m5335d(sb, bArr, i2, i - i2);
        }
    }

    @Override // p000.C0605mg
    /* JADX INFO: renamed from: f */
    public final C0605mg mo4474f(C0458ig c0458ig, Character ch) {
        return new C0531kg(c0458ig, ch);
    }

    public C0531kg(C0458ig c0458ig, Character ch) {
        super(c0458ig, ch);
        wx0.m8384h(c0458ig.f5513b.length == 64);
    }
}

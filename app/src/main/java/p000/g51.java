package p000;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes.dex */
public final class g51 extends f40 {

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f4370s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ h51 f4371t;

    public /* synthetic */ g51(h51 h51Var, int i) {
        this.f4370s = i;
        this.f4371t = h51Var;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: B */
    public final void mo2960B(AbstractC0074bl abstractC0074bl) {
        int i = this.f4370s;
        h51 h51Var = this.f4371t;
        switch (i) {
            case 0:
                ug1 ug1Var = h51Var.f4838a;
                for (int i2 = 0; i2 < abstractC0074bl.size(); i2++) {
                    ug1Var.m7707t(abstractC0074bl.mo1090s(i2));
                }
                ug1Var.m7709v((byte) 0);
                ug1Var.m7709v((byte) 1);
                break;
            default:
                ug1 ug1Var2 = h51Var.f4838a;
                for (int i3 = 0; i3 < abstractC0074bl.size(); i3++) {
                    ug1Var2.m7708u(abstractC0074bl.mo1090s(i3));
                }
                ug1Var2.m7710w((byte) 0);
                ug1Var2.m7710w((byte) 1);
                break;
        }
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: C */
    public final void mo2961C(double d) {
        int i = this.f4370s;
        h51 h51Var = this.f4371t;
        switch (i) {
            case 0:
                ug1 ug1Var = h51Var.f4838a;
                long jDoubleToLongBits = Double.doubleToLongBits(d);
                long j = jDoubleToLongBits ^ (jDoubleToLongBits < 0 ? -1L : Long.MIN_VALUE);
                int iNumberOfLeadingZeros = 64 - Long.numberOfLeadingZeros(j);
                RoundingMode roundingMode = RoundingMode.UP;
                int iM2311n = do0.m2311n(iNumberOfLeadingZeros, 8);
                ug1Var.m7694e(iM2311n + 1);
                byte[] bArr = (byte[]) ug1Var.f12786c;
                int i2 = ug1Var.f12785b;
                int i3 = i2 + 1;
                ug1Var.f12785b = i3;
                bArr[i2] = (byte) iM2311n;
                int i4 = i3 + iM2311n;
                while (true) {
                    i4--;
                    int i5 = ug1Var.f12785b;
                    if (i4 < i5) {
                        ug1Var.f12785b = i5 + iM2311n;
                    } else {
                        ((byte[]) ug1Var.f12786c)[i4] = (byte) (j & 255);
                        j >>>= 8;
                    }
                    break;
                }
                break;
            default:
                ug1 ug1Var2 = h51Var.f4838a;
                long jDoubleToLongBits2 = Double.doubleToLongBits(d);
                long j2 = jDoubleToLongBits2 ^ (jDoubleToLongBits2 < 0 ? -1L : Long.MIN_VALUE);
                int iNumberOfLeadingZeros2 = 64 - Long.numberOfLeadingZeros(j2);
                RoundingMode roundingMode2 = RoundingMode.UP;
                int iM2311n2 = do0.m2311n(iNumberOfLeadingZeros2, 8);
                ug1Var2.m7694e(iM2311n2 + 1);
                byte[] bArr2 = (byte[]) ug1Var2.f12786c;
                int i6 = ug1Var2.f12785b;
                int i7 = i6 + 1;
                ug1Var2.f12785b = i7;
                bArr2[i6] = (byte) (~iM2311n2);
                int i8 = i7 + iM2311n2;
                while (true) {
                    i8--;
                    int i9 = ug1Var2.f12785b;
                    if (i8 < i9) {
                        ug1Var2.f12785b = i9 + iM2311n2;
                    } else {
                        ((byte[]) ug1Var2.f12786c)[i8] = (byte) (~(j2 & 255));
                        j2 >>>= 8;
                    }
                    break;
                }
                break;
        }
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: E */
    public final void mo2962E() {
        int i = this.f4370s;
        h51 h51Var = this.f4371t;
        switch (i) {
            case 0:
                ug1 ug1Var = h51Var.f4838a;
                ug1Var.m7709v((byte) -1);
                ug1Var.m7709v((byte) -1);
                break;
            default:
                ug1 ug1Var2 = h51Var.f4838a;
                ug1Var2.m7710w((byte) -1);
                ug1Var2.m7710w((byte) -1);
                break;
        }
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: F */
    public final void mo2963F(long j) {
        int i = this.f4370s;
        h51 h51Var = this.f4371t;
        switch (i) {
            case 0:
                h51Var.f4838a.m7711x(j);
                break;
            default:
                h51Var.f4838a.m7711x(~j);
                break;
        }
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: J */
    public final void mo2964J(String str) {
        int i = this.f4370s;
        h51 h51Var = this.f4371t;
        switch (i) {
            case 0:
                ug1 ug1Var = h51Var.f4838a;
                int length = str.length();
                int i2 = 0;
                while (i2 < length) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt < 128) {
                        ug1Var.m7707t((byte) cCharAt);
                    } else if (cCharAt < 2048) {
                        ug1Var.m7707t((byte) ((cCharAt >>> 6) | 960));
                        ug1Var.m7707t((byte) ((cCharAt & '?') | 128));
                    } else if (cCharAt < 55296 || 57343 < cCharAt) {
                        ug1Var.m7707t((byte) ((cCharAt >>> '\f') | 480));
                        ug1Var.m7707t((byte) (((cCharAt >>> 6) & 63) | 128));
                        ug1Var.m7707t((byte) ((cCharAt & '?') | 128));
                    } else {
                        int iCodePointAt = Character.codePointAt(str, i2);
                        i2++;
                        ug1Var.m7707t((byte) ((iCodePointAt >>> 18) | 240));
                        ug1Var.m7707t((byte) (((iCodePointAt >>> 12) & 63) | 128));
                        ug1Var.m7707t((byte) (((iCodePointAt >>> 6) & 63) | 128));
                        ug1Var.m7707t((byte) ((iCodePointAt & 63) | 128));
                    }
                    i2++;
                }
                ug1Var.m7709v((byte) 0);
                ug1Var.m7709v((byte) 1);
                break;
            default:
                ug1 ug1Var2 = h51Var.f4838a;
                int length2 = str.length();
                int i3 = 0;
                while (i3 < length2) {
                    char cCharAt2 = str.charAt(i3);
                    if (cCharAt2 < 128) {
                        ug1Var2.m7708u((byte) cCharAt2);
                    } else if (cCharAt2 < 2048) {
                        ug1Var2.m7708u((byte) ((cCharAt2 >>> 6) | 960));
                        ug1Var2.m7708u((byte) ((cCharAt2 & '?') | 128));
                    } else if (cCharAt2 < 55296 || 57343 < cCharAt2) {
                        ug1Var2.m7708u((byte) ((cCharAt2 >>> '\f') | 480));
                        ug1Var2.m7708u((byte) (((cCharAt2 >>> 6) & 63) | 128));
                        ug1Var2.m7708u((byte) ((cCharAt2 & '?') | 128));
                    } else {
                        int iCodePointAt2 = Character.codePointAt(str, i3);
                        i3++;
                        ug1Var2.m7708u((byte) ((iCodePointAt2 >>> 18) | 240));
                        ug1Var2.m7708u((byte) (((iCodePointAt2 >>> 12) & 63) | 128));
                        ug1Var2.m7708u((byte) (((iCodePointAt2 >>> 6) & 63) | 128));
                        ug1Var2.m7708u((byte) ((iCodePointAt2 & 63) | 128));
                    }
                    i3++;
                }
                ug1Var2.m7710w((byte) 0);
                ug1Var2.m7710w((byte) 1);
                break;
        }
    }
}

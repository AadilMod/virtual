package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class yj3 extends ek3 {

    /* JADX INFO: renamed from: a */
    public final pj3 f15007a;

    public yj3(pj3 pj3Var) {
        this.f15007a = pj3Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ek3 ek3Var = (ek3) obj;
        int iZza = ek3Var.zza();
        int iM2748d = ek3.m2748d((byte) 64);
        if (iM2748d != iZza) {
            return iM2748d - ek3Var.zza();
        }
        pj3 pj3Var = ((yj3) ek3Var).f15007a;
        pj3 pj3Var2 = this.f15007a;
        byte[] bArr = pj3Var2.f10362b;
        int length = bArr.length;
        byte[] bArr2 = pj3Var.f10362b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return ij3.f5628a.compare(pj3Var2.m6500x(), pj3Var.m6500x());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yj3.class == obj.getClass()) {
            return this.f15007a.equals(((yj3) obj).f15007a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ek3.m2748d((byte) 64)), this.f15007a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        yi3 yi3Var;
        int i;
        boolean z;
        zi3 zi3Var = bj3.f1315d;
        bj3 zi3Var2 = zi3Var.f1318c;
        if (zi3Var2 == null) {
            yi3 yi3Var2 = zi3Var.f1316a;
            char[] cArr = yi3Var2.f14994b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    yi3Var = yi3Var2;
                    break;
                }
                char c = cArr[i2];
                if (c >= 'a' && c <= 'z') {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= cArr.length) {
                            z = false;
                            break;
                        }
                        char c2 = cArr[i3];
                        if (c2 >= 'A' && c2 <= 'Z') {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    if (!z) {
                        char[] cArr2 = new char[cArr.length];
                        for (int i4 = 0; i4 < cArr.length; i4++) {
                            char c3 = cArr[i4];
                            if (c3 >= 97 && c3 <= 122) {
                                c3 ^= 32;
                            }
                            cArr2[i4] = (char) c3;
                        }
                        yi3Var = new yi3(yi3Var2.f14993a.concat(".upperCase()"), cArr2);
                        byte[] bArr = yi3Var.f14999g;
                        if (!yi3Var2.f15000h || yi3Var.f15000h) {
                            break;
                            break;
                        }
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        for (i = 65; i <= 90; i++) {
                            int i5 = i | 32;
                            byte b = bArr[i];
                            byte b2 = bArr[i5];
                            if (b == -1) {
                                bArrCopyOf[i] = b2;
                            } else {
                                char c4 = (char) i;
                                char c5 = (char) i5;
                                if (b2 != -1) {
                                    C0933v1.m7860g(e20.m2542e0("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                bArrCopyOf[i5] = b;
                            }
                        }
                        yi3Var = new yi3(yi3Var.f14993a.concat(".ignoreCase()"), yi3Var.f14994b, bArrCopyOf, true);
                        break;
                    }
                    C0933v1.m7860g("Cannot call upperCase() on a mixed-case alphabet");
                    return null;
                }
                i2++;
            }
            zi3Var2 = yi3Var == yi3Var2 ? zi3Var : new zi3(yi3Var);
            zi3Var.f1318c = zi3Var2;
        }
        byte[] bArrM6500x = this.f15007a.m6500x();
        return hl0.m3742g("h'", zi3Var2.m1069c(bArrM6500x, bArrM6500x.length), "'");
    }

    @Override // p000.ek3
    public final int zza() {
        return ek3.m2748d((byte) 64);
    }
}

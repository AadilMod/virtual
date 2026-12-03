package p000;

import com.aadil.virtual.helper.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class pk0 {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f10365c = 0;

    /* JADX INFO: renamed from: a */
    public final bi2 f10366a = new bi2();

    /* JADX INFO: renamed from: b */
    public boolean f10367b;

    static {
        new pk0(0);
    }

    public pk0(int i) {
        m6502a();
        m6502a();
    }

    /* JADX INFO: renamed from: b */
    public static void m6501b(oe3 oe3Var, n33 n33Var, int i, Object obj) {
        if (n33Var == n33.f8183d) {
            oe3Var.mo2371I(i, 3);
            ((AbstractC0783r0) obj).mo4885e(oe3Var);
            oe3Var.mo2371I(i, 4);
        }
        oe3Var.mo2371I(i, n33Var.f8187b);
        switch (n33Var.ordinal()) {
            case 0:
                oe3Var.mo2364B(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                oe3Var.mo2384z(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                oe3Var.mo2375M(((Long) obj).longValue());
                break;
            case 3:
                oe3Var.mo2375M(((Long) obj).longValue());
                break;
            case 4:
                oe3Var.mo2366D(((Integer) obj).intValue());
                break;
            case 5:
                oe3Var.mo2364B(((Long) obj).longValue());
                break;
            case 6:
                oe3Var.mo2384z(((Integer) obj).intValue());
                break;
            case 7:
                oe3Var.mo2378t(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC0074bl)) {
                    oe3Var.mo2370H((String) obj);
                } else {
                    oe3Var.mo2382x((AbstractC0074bl) obj);
                }
                break;
            case 9:
                ((AbstractC0783r0) obj).mo4885e(oe3Var);
                break;
            case 10:
                oe3Var.mo2368F((AbstractC0783r0) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC0074bl)) {
                    byte[] bArr = (byte[]) obj;
                    oe3Var.mo2380v(bArr, bArr.length);
                } else {
                    oe3Var.mo2382x((AbstractC0074bl) obj);
                }
                break;
            case 12:
                oe3Var.mo2373K(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof v61)) {
                    oe3Var.mo2366D(((Integer) obj).intValue());
                } else {
                    oe3Var.mo2366D(((v61) obj).mo928a());
                }
                break;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                oe3Var.mo2384z(((Integer) obj).intValue());
                break;
            case 15:
                oe3Var.mo2364B(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                oe3Var.mo2373K((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                long jLongValue = ((Long) obj).longValue();
                oe3Var.mo2375M((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6502a() {
        if (this.f10367b) {
            return;
        }
        bi2 bi2Var = this.f10366a;
        bi2Var.m1063e();
        if (bi2Var.f1301b > 0) {
            bi2Var.m1064f();
            throw null;
        }
        if (!bi2Var.f1302c) {
            bi2Var.m1063e();
            Object[] objArr = bi2Var.f1300a;
            if (objArr != null && bi2Var.f1301b > 0) {
                throw li2.m5064e(objArr[0]);
            }
            bi2Var.f1302c = true;
        }
        this.f10367b = true;
    }

    public final Object clone() {
        pk0 pk0Var = new pk0();
        bi2 bi2Var = this.f10366a;
        bi2Var.m1063e();
        if (bi2Var.f1301b <= 0) {
            return pk0Var;
        }
        bi2Var.m1064f();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pk0)) {
            return false;
        }
        bi2 bi2Var = ((pk0) obj).f10366a;
        bi2 bi2Var2 = this.f10366a;
        bi2Var2.m1063e();
        int i = bi2Var2.f1301b;
        bi2Var.m1063e();
        if (i != bi2Var.f1301b || !bi2Var2.keySet().equals(bi2Var.keySet())) {
            return false;
        }
        zh2 zh2Var = (zh2) ((C0756qa) bi2Var2.entrySet()).iterator();
        if (!zh2Var.hasNext()) {
            return true;
        }
        zh2Var.next();
        throw null;
    }

    public final int hashCode() {
        return this.f10366a.hashCode();
    }

    public pk0() {
    }
}

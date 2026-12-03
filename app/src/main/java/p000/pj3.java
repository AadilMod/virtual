package p000;

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class pj3 implements Iterable, Serializable {

    /* JADX INFO: renamed from: c */
    public static final pj3 f10360c = new pj3(uj3.f12845a);

    /* JADX INFO: renamed from: a */
    public int f10361a = 0;

    /* JADX INFO: renamed from: b */
    public final byte[] f10362b;

    static {
        int i = jj3.f6227a;
    }

    public pj3(byte[] bArr) {
        bArr.getClass();
        this.f10362b = bArr;
    }

    /* JADX INFO: renamed from: v */
    public static int m6497v(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            p41.m6406e(li2.m5066g("Beginning index: ", i, " < 0"));
            return 0;
        }
        if (i2 < i) {
            p41.m6406e(li2.m5065f("Beginning index larger than ending index: ", i, i2, ", "));
            return 0;
        }
        p41.m6406e(li2.m5065f("End index: ", i2, i3, " >= "));
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public static pj3 m6498w(byte[] bArr, int i) {
        m6497v(0, i, bArr.length);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return new pj3(bArr2);
    }

    /* JADX INFO: renamed from: a */
    public byte mo5371a(int i) {
        return this.f10362b[i];
    }

    /* JADX INFO: renamed from: d */
    public byte mo5372d(int i) {
        return this.f10362b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof pj3) && mo5374s() == ((pj3) obj).mo5374s()) {
            if (mo5374s() == 0) {
                return true;
            }
            if (!(obj instanceof pj3)) {
                return obj.equals(this);
            }
            pj3 pj3Var = (pj3) obj;
            int i = this.f10361a;
            int i2 = pj3Var.f10361a;
            if (i == 0 || i2 == 0 || i == i2) {
                int iMo5374s = mo5374s();
                if (iMo5374s > pj3Var.mo5374s()) {
                    xv2.m8659b(iMo5374s, mo5374s());
                    return false;
                }
                if (iMo5374s > pj3Var.mo5374s()) {
                    pt1.m6581o(li2.m5065f("Ran off end of other: 0, ", iMo5374s, pj3Var.mo5374s(), ", "));
                    return false;
                }
                byte[] bArr = pj3Var.f10362b;
                int iMo5373q = mo5373q() + iMo5374s;
                int iMo5373q2 = mo5373q();
                int iMo5373q3 = pj3Var.mo5373q();
                while (iMo5373q2 < iMo5373q) {
                    if (this.f10362b[iMo5373q2] == bArr[iMo5373q3]) {
                        iMo5373q2++;
                        iMo5373q3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f10361a;
        if (i != 0) {
            return i;
        }
        int iMo5374s = mo5374s();
        int iMo5373q = mo5373q();
        byte[] bArr = uj3.f12845a;
        int i2 = iMo5374s;
        for (int i3 = iMo5373q; i3 < iMo5373q + iMo5374s; i3++) {
            i2 = (i2 * 31) + this.f10362b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.f10361a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C0840sk(this);
    }

    /* JADX INFO: renamed from: q */
    public int mo5373q() {
        return 0;
    }

    /* JADX INFO: renamed from: s */
    public int mo5374s() {
        return this.f10362b.length;
    }

    /* JADX INFO: renamed from: t */
    public void mo5375t(byte[] bArr, int i) {
        System.arraycopy(this.f10362b, 0, bArr, 0, i);
    }

    public final String toString() {
        pj3 mj3Var;
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iMo5374s = mo5374s();
        if (mo5374s() <= 50) {
            strConcat = cy0.m2066H(this);
        } else {
            int iM6497v = m6497v(0, 47, mo5374s());
            if (iM6497v == 0) {
                mj3Var = f10360c;
            } else {
                mj3Var = new mj3(this.f10362b, mo5373q(), iM6497v);
            }
            strConcat = cy0.m2066H(mj3Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iMo5374s);
        sb.append(" contents=\"");
        return li2.m5071l(sb, strConcat, "\">");
    }

    /* JADX INFO: renamed from: u */
    public final ByteArrayInputStream m6499u() {
        return new ByteArrayInputStream(this.f10362b, mo5373q(), mo5374s());
    }

    /* JADX INFO: renamed from: x */
    public final byte[] m6500x() {
        int iMo5374s = mo5374s();
        if (iMo5374s == 0) {
            return uj3.f12845a;
        }
        byte[] bArr = new byte[iMo5374s];
        mo5375t(bArr, iMo5374s);
        return bArr;
    }
}

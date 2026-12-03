package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class hd3 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final gd3 f4940b = new gd3(td3.f12354a);

    /* JADX INFO: renamed from: a */
    public int f4941a;

    static {
        int i = dd3.f2952a;
    }

    /* JADX INFO: renamed from: A */
    public static /* bridge */ /* synthetic */ boolean m3683A(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        m3684x(i, i4, bArr.length);
        m3684x(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    /* JADX INFO: renamed from: x */
    public static int m3684x(int i, int i2, int i3) {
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

    /* JADX INFO: renamed from: y */
    public static gd3 m3685y(byte[] bArr, int i, int i2) {
        try {
            return m3686z(bArr, i, i2);
        } catch (vd3 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    /* JADX INFO: renamed from: z */
    public static gd3 m3686z(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return f4940b;
        }
        m3684x(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new gd3(bArr2);
    }

    /* JADX INFO: renamed from: B */
    public final byte[] m3687B() {
        int iMo2674q = mo2674q();
        if (iMo2674q == 0) {
            return td3.f12354a;
        }
        byte[] bArr = new byte[iMo2674q];
        mo2677u(bArr, iMo2674q);
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public abstract byte mo2672a(int i);

    /* JADX INFO: renamed from: d */
    public abstract int mo2673d(int i, int i2);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hd3)) {
            return false;
        }
        hd3 hd3Var = (hd3) obj;
        int iMo2674q = mo2674q();
        if (iMo2674q != hd3Var.mo2674q()) {
            return false;
        }
        if (iMo2674q == 0) {
            return true;
        }
        int i = this.f4941a;
        int i2 = hd3Var.f4941a;
        if (i == 0 || i2 == 0 || i == i2) {
            return mo2679w(hd3Var);
        }
        return false;
    }

    public final int hashCode() {
        int iMo2673d = this.f4941a;
        if (iMo2673d == 0) {
            int iMo2674q = mo2674q();
            iMo2673d = mo2673d(iMo2674q, iMo2674q);
            if (iMo2673d == 0) {
                iMo2673d = 1;
            }
            this.f4941a = iMo2673d;
        }
        return iMo2673d;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C0840sk(this);
    }

    /* JADX INFO: renamed from: q */
    public abstract int mo2674q();

    /* JADX INFO: renamed from: s */
    public abstract fd3 mo2675s(int i, int i2);

    /* JADX INFO: renamed from: t */
    public abstract id3 mo2676t();

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iMo2674q = mo2674q();
        if (mo2674q() <= 50) {
            String[] strArr = ge3.f4459a;
            strConcat = ge3.m3335a(m3687B());
        } else {
            fd3 fd3VarMo2675s = mo2675s(0, 47);
            String[] strArr2 = ge3.f4459a;
            strConcat = ge3.m3335a(fd3VarMo2675s.m3687B()).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iMo2674q);
        sb.append(" contents=\"");
        return li2.m5071l(sb, strConcat, "\">");
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo2677u(byte[] bArr, int i);

    /* JADX INFO: renamed from: v */
    public abstract void mo2678v(oe3 oe3Var);

    /* JADX INFO: renamed from: w */
    public abstract boolean mo2679w(hd3 hd3Var);
}

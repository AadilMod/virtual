package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: al */
/* JADX INFO: loaded from: classes.dex */
public class C0022al implements Iterable, Serializable {

    /* JADX INFO: renamed from: c */
    public static final C0022al f316c = new C0022al(a71.f93b);

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1026xk f317d;

    /* JADX INFO: renamed from: a */
    public int f318a = 0;

    /* JADX INFO: renamed from: b */
    public final byte[] f319b;

    static {
        f317d = AbstractC1047y4.m8733a() ? new ae0(13) : new w11(12);
    }

    public C0022al(byte[] bArr) {
        bArr.getClass();
        this.f319b = bArr;
    }

    /* JADX INFO: renamed from: d */
    public static int m243d(int i, int i2, int i3) {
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

    /* JADX INFO: renamed from: q */
    public static C0022al m244q(byte[] bArr, int i, int i2) {
        m243d(i, i + i2, bArr.length);
        return new C0022al(f317d.mo164c(bArr, i, i2));
    }

    /* JADX INFO: renamed from: a */
    public byte mo245a(int i) {
        return this.f319b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C0022al) && size() == ((C0022al) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof C0022al)) {
                return obj.equals(this);
            }
            C0022al c0022al = (C0022al) obj;
            int i = this.f318a;
            int i2 = c0022al.f318a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > c0022al.size()) {
                    xv2.m8659b(size, size());
                    return false;
                }
                if (size > c0022al.size()) {
                    StringBuilder sbM5072m = li2.m5072m("Ran off end of other: 0, ", size, ", ");
                    sbM5072m.append(c0022al.size());
                    throw new IllegalArgumentException(sbM5072m.toString());
                }
                byte[] bArr = c0022al.f319b;
                int iMo247t = mo247t() + size;
                int iMo247t2 = mo247t();
                int iMo247t3 = c0022al.mo247t();
                while (iMo247t2 < iMo247t) {
                    if (this.f319b[iMo247t2] == bArr[iMo247t3]) {
                        iMo247t2++;
                        iMo247t3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f318a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int iMo247t = mo247t();
        int i2 = size;
        for (int i3 = iMo247t; i3 < iMo247t + size; i3++) {
            i2 = (i2 * 31) + this.f319b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.f318a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0840sk(this);
    }

    /* JADX INFO: renamed from: s */
    public void mo246s(byte[] bArr, int i) {
        System.arraycopy(this.f319b, 0, bArr, 0, i);
    }

    public int size() {
        return this.f319b.length;
    }

    /* JADX INFO: renamed from: t */
    public int mo247t() {
        return 0;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = wx0.m8401y(this);
        } else {
            int iM243d = m243d(0, 47, size());
            strConcat = wx0.m8401y(iM243d == 0 ? f316c : new C0952vk(this.f319b, mo247t(), iM243d)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return li2.m5071l(sb, strConcat, "\">");
    }

    /* JADX INFO: renamed from: u */
    public byte mo248u(int i) {
        return this.f319b[i];
    }
}

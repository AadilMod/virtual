package p000;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: bl */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0074bl implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final C1100zk f1327b = new C1100zk(z61.f15270a);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC0989wk f1328c;

    /* JADX INFO: renamed from: a */
    public int f1329a = 0;

    static {
        int i = 12;
        f1328c = AbstractC1010x4.m8471a() ? new vg3(i) : new ae0(i);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1074a(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        m1077u(i, i4, bArr.length);
        m1077u(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC0074bl m1075q(int i, Iterator it) {
        if (i < 1) {
            Locale locale = Locale.ROOT;
            pt1.m6581o(li2.m5066g("length (", i, ") must be >= 1"));
            return null;
        }
        if (i == 1) {
            return (AbstractC0074bl) it.next();
        }
        int i2 = i >>> 1;
        return m1075q(i2, it).m1091v(m1075q(i - i2, it));
    }

    /* JADX INFO: renamed from: t */
    public static void m1076t(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i >= 0) {
                throw new ArrayIndexOutOfBoundsException(li2.m5065f("Index > length: ", i, i2, ", "));
            }
            throw new ArrayIndexOutOfBoundsException(hl0.m3740e(i, "Index < 0: "));
        }
    }

    /* JADX INFO: renamed from: u */
    public static int m1077u(int i, int i2, int i3) {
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
    public static C1100zk m1078w(byte[] bArr, int i, int i2) {
        try {
            return m1079x(bArr, i, i2);
        } catch (f81 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    /* JADX INFO: renamed from: x */
    public static C1100zk m1079x(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return f1327b;
        }
        m1077u(i, i + i2, bArr.length);
        return new C1100zk(f1328c.mo164c(bArr, i, i2));
    }

    /* JADX INFO: renamed from: A */
    public abstract int mo1080A();

    /* JADX INFO: renamed from: B */
    public abstract byte mo1081B(int i);

    /* JADX INFO: renamed from: C */
    public abstract boolean mo1082C();

    /* JADX INFO: renamed from: D */
    public abstract AbstractC0044as mo1083D();

    /* JADX INFO: renamed from: E */
    public abstract int mo1084E(int i, int i2, int i3);

    /* JADX INFO: renamed from: F */
    public abstract AbstractC0074bl mo1085F(int i, int i2);

    /* JADX INFO: renamed from: G */
    public abstract AbstractC0074bl mo1086G(int i, int i2);

    /* JADX INFO: renamed from: H */
    public final byte[] m1087H() {
        int size = size();
        if (size == 0) {
            return z61.f15270a;
        }
        byte[] bArr = new byte[size];
        mo1092y(0, bArr, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: I */
    public abstract void mo1088I(oe3 oe3Var);

    /* JADX INFO: renamed from: d */
    public abstract ByteBuffer mo1089d();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0074bl)) {
            return false;
        }
        AbstractC0074bl abstractC0074bl = (AbstractC0074bl) obj;
        int size = size();
        if (size != abstractC0074bl.size()) {
            return false;
        }
        if (size == 0) {
            return true;
        }
        int i = this.f1329a;
        int i2 = abstractC0074bl.f1329a;
        if (i == 0 || i2 == 0 || i == i2) {
            return mo1093z(abstractC0074bl);
        }
        return false;
    }

    public final int hashCode() {
        int iMo1084E = this.f1329a;
        if (iMo1084E == 0) {
            int size = size();
            iMo1084E = mo1084E(size, 0, size);
            if (iMo1084E == 0) {
                iMo1084E = 1;
            }
            this.f1329a = iMo1084E;
        }
        return iMo1084E;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: s */
    public abstract byte mo1090s(int i);

    public abstract int size();

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        String strM2315r = size() <= 50 ? do0.m2315r(m1087H()) : do0.m2315r(mo1086G(0, 47).m1087H()).concat("...");
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return li2.m5071l(sb, strM2315r, "\">");
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC0074bl m1091v(AbstractC0074bl abstractC0074bl) {
        if (Integer.MAX_VALUE - size() < abstractC0074bl.size()) {
            throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + abstractC0074bl.size());
        }
        if (abstractC0074bl.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return abstractC0074bl;
        }
        int size = abstractC0074bl.size() + size();
        C1100zk c1100zk = f1327b;
        if (size < 128) {
            int size2 = size();
            int size3 = abstractC0074bl.size();
            int i = size2 + size3;
            byte[] bArr = new byte[i];
            m1077u(0, size2, size());
            m1077u(0, size2, i);
            if (size2 > 0) {
                mo1092y(0, bArr, 0, size2);
            }
            m1077u(0, size3, abstractC0074bl.size());
            m1077u(size2, i, i);
            if (size3 > 0) {
                abstractC0074bl.mo1092y(0, bArr, size2, size3);
            }
            if (i == 0) {
                return c1100zk;
            }
            try {
                return new C1100zk(bArr);
            } catch (f81 e) {
                throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
            }
        }
        if (this instanceof ma2) {
            ma2 ma2Var = (ma2) this;
            AbstractC0074bl abstractC0074bl2 = ma2Var.f7684f;
            int size4 = abstractC0074bl.size() + abstractC0074bl2.size();
            AbstractC0074bl abstractC0074bl3 = ma2Var.f7683e;
            if (size4 < 128) {
                int size5 = abstractC0074bl2.size();
                int size6 = abstractC0074bl.size();
                int i2 = size5 + size6;
                byte[] bArr2 = new byte[i2];
                m1077u(0, size5, abstractC0074bl2.size());
                m1077u(0, size5, i2);
                if (size5 > 0) {
                    abstractC0074bl2.mo1092y(0, bArr2, 0, size5);
                }
                m1077u(0, size6, abstractC0074bl.size());
                m1077u(size5, i2, i2);
                if (size6 > 0) {
                    abstractC0074bl.mo1092y(0, bArr2, size5, size6);
                }
                if (i2 != 0) {
                    try {
                        c1100zk = new C1100zk(bArr2);
                    } catch (f81 e2) {
                        throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e2);
                    }
                }
                return new ma2(abstractC0074bl3, c1100zk);
            }
            if (abstractC0074bl3.mo1080A() > abstractC0074bl2.mo1080A() && ma2Var.f7686n > abstractC0074bl.mo1080A()) {
                return new ma2(abstractC0074bl3, new ma2(abstractC0074bl2, abstractC0074bl));
            }
        }
        if (size >= ma2.m5283J(Math.max(mo1080A(), abstractC0074bl.mo1080A()) + 1)) {
            return new ma2(this, abstractC0074bl);
        }
        v90 v90Var = new v90(1);
        v90Var.m7951a(this);
        v90Var.m7951a(abstractC0074bl);
        ArrayDeque arrayDeque = v90Var.f13208a;
        AbstractC0074bl ma2Var2 = (AbstractC0074bl) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            ma2Var2 = new ma2((AbstractC0074bl) arrayDeque.pop(), ma2Var2);
        }
        return ma2Var2;
    }

    /* JADX INFO: renamed from: y */
    public abstract void mo1092y(int i, byte[] bArr, int i2, int i3);

    /* JADX INFO: renamed from: z */
    public abstract boolean mo1093z(AbstractC0074bl abstractC0074bl);
}

package p000;

import android.os.Build;
import android.view.View;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* JADX INFO: renamed from: as */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0044as {

    /* JADX INFO: renamed from: a */
    public int f946a;

    /* JADX INFO: renamed from: b */
    public int f947b;

    /* JADX INFO: renamed from: c */
    public int f948c;

    /* JADX INFO: renamed from: d */
    public Object f949d;

    public AbstractC0044as(int i) {
        switch (i) {
            case 2:
                if (eh1.f3500c == null) {
                    eh1.f3500c = new eh1(14);
                }
                break;
            default:
                this.f948c = 100;
                break;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m612e(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    /* JADX INFO: renamed from: f */
    public static long m613f(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* JADX INFO: renamed from: l */
    public static C1033xr m614l(byte[] bArr, int i, int i2, boolean z) {
        C1033xr c1033xr = new C1033xr(bArr, i, i2, z);
        try {
            c1033xr.mo636o(i2);
            return c1033xr;
        } catch (f81 e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC0044as m615m(InputStream inputStream) {
        return inputStream == null ? m614l(z61.f15270a, 0, 0, false) : new C1070yr(inputStream);
    }

    /* JADX INFO: renamed from: A */
    public abstract int mo616A();

    /* JADX INFO: renamed from: B */
    public abstract long mo617B();

    /* JADX INFO: renamed from: C */
    public abstract String mo618C();

    /* JADX INFO: renamed from: D */
    public abstract String mo619D();

    /* JADX INFO: renamed from: E */
    public abstract int mo620E();

    /* JADX INFO: renamed from: F */
    public abstract int mo621F();

    /* JADX INFO: renamed from: G */
    public abstract long mo622G();

    /* JADX INFO: renamed from: H */
    public void m623H(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f947b) {
            mo631h(view, obj);
            return;
        }
        C1044y1 c1044y1 = null;
        if (Build.VERSION.SDK_INT >= this.f947b) {
            tag = mo630g(view);
        } else {
            tag = view.getTag(this.f946a);
            if (!((Class) this.f949d).isInstance(tag)) {
                tag = null;
            }
        }
        if (mo624I(tag, obj)) {
            View.AccessibilityDelegate accessibilityDelegateM3204d = fz2.m3204d(view);
            if (accessibilityDelegateM3204d != null) {
                c1044y1 = accessibilityDelegateM3204d instanceof C1007x1 ? ((C1007x1) accessibilityDelegateM3204d).f14191a : new C1044y1(accessibilityDelegateM3204d);
            }
            if (c1044y1 == null) {
                c1044y1 = new C1044y1();
            }
            fz2.m3213m(view, c1044y1);
            view.setTag(this.f946a, obj);
            fz2.m3208h(view, this.f948c);
        }
    }

    /* JADX INFO: renamed from: I */
    public abstract boolean mo624I(Object obj, Object obj2);

    /* JADX INFO: renamed from: J */
    public abstract boolean mo625J(int i);

    /* JADX INFO: renamed from: K */
    public void m626K() throws f81 {
        boolean zMo625J;
        do {
            int iMo620E = mo620E();
            if (iMo620E == 0) {
                return;
            }
            int i = this.f946a;
            int i2 = this.f947b;
            if (i + i2 >= this.f948c) {
                throw new f81("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f947b = i2 + 1;
            zMo625J = mo625J(iMo620E);
            this.f947b--;
        } while (zMo625J);
    }

    /* JADX INFO: renamed from: b */
    public int m627b(int i) {
        if (i < this.f948c) {
            return ((ByteBuffer) this.f949d).getShort(this.f947b + i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public void m628c() {
        if (((gi1) this.f949d).f4535n != this.f948c) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo629d(int i);

    /* JADX INFO: renamed from: g */
    public abstract Object mo630g(View view);

    /* JADX INFO: renamed from: h */
    public abstract void mo631h(View view, Object obj);

    public boolean hasNext() {
        return this.f946a < ((gi1) this.f949d).f4533f;
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo632i();

    /* JADX INFO: renamed from: j */
    public void m633j() {
        while (true) {
            int i = this.f946a;
            gi1 gi1Var = (gi1) this.f949d;
            if (i >= gi1Var.f4533f || gi1Var.f4530c[i] >= 0) {
                return;
            } else {
                this.f946a = i + 1;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo634k();

    /* JADX INFO: renamed from: n */
    public abstract void mo635n(int i);

    /* JADX INFO: renamed from: o */
    public abstract int mo636o(int i);

    /* JADX INFO: renamed from: p */
    public abstract boolean mo637p();

    /* JADX INFO: renamed from: q */
    public abstract C1100zk mo638q();

    /* JADX INFO: renamed from: r */
    public abstract double mo639r();

    public void remove() {
        gi1 gi1Var = (gi1) this.f949d;
        m628c();
        if (this.f947b == -1) {
            C0933v1.m7860g("Call next() before removing element from the iterator.");
            return;
        }
        gi1Var.m3395c();
        gi1Var.m3403k(this.f947b);
        this.f947b = -1;
        this.f948c = gi1Var.f4535n;
    }

    /* JADX INFO: renamed from: s */
    public abstract int mo640s();

    /* JADX INFO: renamed from: t */
    public abstract int mo641t();

    /* JADX INFO: renamed from: u */
    public abstract long mo642u();

    /* JADX INFO: renamed from: v */
    public abstract float mo643v();

    /* JADX INFO: renamed from: w */
    public abstract int mo644w();

    /* JADX INFO: renamed from: x */
    public abstract long mo645x();

    /* JADX INFO: renamed from: y */
    public abstract int mo646y();

    /* JADX INFO: renamed from: z */
    public abstract long mo647z();
}

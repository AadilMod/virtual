package p000;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class oe3 implements fo1 {

    /* JADX INFO: renamed from: a */
    public Object f8967a;

    public oe3(int i) {
        switch (i) {
            case 4:
                this.f8967a = Collections.newSetFromMap(new IdentityHashMap());
                break;
            default:
                this.f8967a = new ArrayDeque(20);
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m5858c(int i, AbstractC0074bl abstractC0074bl) {
        int iM5861f = m5861f(i);
        int size = abstractC0074bl.size();
        return m5862g(size) + size + iM5861f;
    }

    /* JADX INFO: renamed from: d */
    public static int m5859d(int i) {
        return m5862g((i >> 31) ^ (i << 1));
    }

    /* JADX INFO: renamed from: e */
    public static int m5860e(long j) {
        return m5863h((j >> 63) ^ (j << 1));
    }

    /* JADX INFO: renamed from: f */
    public static int m5861f(int i) {
        return m5862g(i << 3);
    }

    /* JADX INFO: renamed from: g */
    public static int m5862g(int i) {
        return li2.m5062c(i, 9, 352) >>> 6;
    }

    /* JADX INFO: renamed from: h */
    public static int m5863h(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo2363A(int i, long j);

    /* JADX INFO: renamed from: B */
    public abstract void mo2364B(long j);

    /* JADX INFO: renamed from: C */
    public abstract void mo2365C(int i, int i2);

    /* JADX INFO: renamed from: D */
    public abstract void mo2366D(int i);

    /* JADX INFO: renamed from: E */
    public abstract void mo2367E(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: F */
    public abstract void mo2368F(AbstractC0783r0 abstractC0783r0);

    /* JADX INFO: renamed from: G */
    public abstract void mo2369G(int i, String str);

    /* JADX INFO: renamed from: H */
    public abstract void mo2370H(String str);

    /* JADX INFO: renamed from: I */
    public abstract void mo2371I(int i, int i2);

    /* JADX INFO: renamed from: J */
    public abstract void mo2372J(int i, int i2);

    /* JADX INFO: renamed from: K */
    public abstract void mo2373K(int i);

    /* JADX INFO: renamed from: L */
    public abstract void mo2374L(int i, long j);

    /* JADX INFO: renamed from: M */
    public abstract void mo2375M(long j);

    /* JADX INFO: renamed from: N */
    public abstract double mo5327N(Object obj, long j);

    /* JADX INFO: renamed from: O */
    public abstract void mo4720O(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: P */
    public abstract float mo5328P(Object obj, long j);

    /* JADX INFO: renamed from: Q */
    public abstract void mo5329Q(Object obj, long j, boolean z);

    /* JADX INFO: renamed from: R */
    public abstract void mo4721R(byte b);

    /* JADX INFO: renamed from: S */
    public abstract void mo5330S(Object obj, long j, double d);

    /* JADX INFO: renamed from: T */
    public abstract void mo5331T(Object obj, long j, float f);

    /* JADX INFO: renamed from: U */
    public abstract void mo4722U(int i, boolean z);

    /* JADX INFO: renamed from: V */
    public abstract boolean mo5332V(Object obj, long j);

    /* JADX INFO: renamed from: W */
    public abstract void mo4723W(int i, hd3 hd3Var);

    /* JADX INFO: renamed from: X */
    public abstract void mo4724X(int i, int i2);

    /* JADX INFO: renamed from: Y */
    public abstract void mo4725Y(int i);

    /* JADX INFO: renamed from: Z */
    public abstract void mo4726Z(int i, long j);

    /* JADX INFO: renamed from: a */
    public abstract void mo1880a(if2 if2Var);

    /* JADX INFO: renamed from: a0 */
    public abstract void mo4727a0(long j);

    /* JADX INFO: renamed from: b */
    public void m5864b() {
        if (mo2377q() > 0) {
            C0933v1.m7860g("Did not write as much data as expected.");
        } else {
            if (mo2377q() >= 0) {
                return;
            }
            C0933v1.m7860g("Wrote more data than expected.");
        }
    }

    /* JADX INFO: renamed from: b0 */
    public abstract void mo4728b0(int i, int i2);

    /* JADX INFO: renamed from: c0 */
    public abstract void mo4729c0(int i);

    /* JADX INFO: renamed from: d0 */
    public abstract void mo4730d0(int i, String str);

    /* JADX INFO: renamed from: e0 */
    public abstract void mo4731e0(int i, int i2);

    /* JADX INFO: renamed from: f0 */
    public abstract void mo4732f0(int i, int i2);

    /* JADX INFO: renamed from: g0 */
    public abstract void mo4733g0(int i);

    /* JADX INFO: renamed from: h0 */
    public abstract void mo4734h0(int i, long j);

    /* JADX INFO: renamed from: i */
    public abstract String mo1881i();

    /* JADX INFO: renamed from: i0 */
    public abstract void mo4735i0(long j);

    /* JADX INFO: renamed from: j */
    public abstract void mo5813j();

    /* JADX INFO: renamed from: k */
    public abstract void mo5814k();

    /* JADX INFO: renamed from: l */
    public void m5865l(ly1 ly1Var) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f8967a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(ly1Var);
        }
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo970m(d23 d23Var);

    /* JADX INFO: renamed from: n */
    public abstract void mo971n(d23 d23Var);

    /* JADX INFO: renamed from: o */
    public abstract y23 mo972o(y23 y23Var, List list);

    /* JADX INFO: renamed from: p */
    public abstract sy2 mo973p(d23 d23Var, sy2 sy2Var);

    /* JADX INFO: renamed from: q */
    public abstract int mo2377q();

    /* JADX INFO: renamed from: r */
    public void m5866r(Object obj, boolean z) {
        Set set = (Set) this.f8967a;
        int size = set.size();
        if (z) {
            set.add(obj);
            if (size == 0) {
                mo5813j();
                return;
            }
            return;
        }
        if (set.remove(obj) && size == 1) {
            mo5814k();
        }
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return new C0352fk((el0) this.f8967a, 2);
    }

    /* JADX INFO: renamed from: t */
    public abstract void mo2378t(byte b);

    /* JADX INFO: renamed from: u */
    public abstract void mo2379u(int i, boolean z);

    /* JADX INFO: renamed from: v */
    public abstract void mo2380v(byte[] bArr, int i);

    /* JADX INFO: renamed from: w */
    public abstract void mo2381w(int i, AbstractC0074bl abstractC0074bl);

    /* JADX INFO: renamed from: x */
    public abstract void mo2382x(AbstractC0074bl abstractC0074bl);

    /* JADX INFO: renamed from: y */
    public abstract void mo2383y(int i, int i2);

    /* JADX INFO: renamed from: z */
    public abstract void mo2384z(int i);

    public /* synthetic */ oe3(Object obj) {
        this.f8967a = obj;
    }
}

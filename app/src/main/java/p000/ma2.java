package p000;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ma2 extends AbstractC0074bl {

    /* JADX INFO: renamed from: o */
    public static final int[] f7681o = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: d */
    public final int f7682d;

    /* JADX INFO: renamed from: e */
    public final AbstractC0074bl f7683e;

    /* JADX INFO: renamed from: f */
    public final AbstractC0074bl f7684f;

    /* JADX INFO: renamed from: m */
    public final int f7685m;

    /* JADX INFO: renamed from: n */
    public final int f7686n;

    public ma2(AbstractC0074bl abstractC0074bl, AbstractC0074bl abstractC0074bl2) {
        this.f7683e = abstractC0074bl;
        this.f7684f = abstractC0074bl2;
        int size = abstractC0074bl.size();
        this.f7685m = size;
        this.f7682d = abstractC0074bl2.size() + size;
        this.f7686n = Math.max(abstractC0074bl.mo1080A(), abstractC0074bl2.mo1080A()) + 1;
    }

    /* JADX INFO: renamed from: J */
    public static int m5283J(int i) {
        if (i >= 47) {
            return Integer.MAX_VALUE;
        }
        return f7681o[i];
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: A */
    public final int mo1080A() {
        return this.f7686n;
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: B */
    public final byte mo1081B(int i) {
        int i2 = this.f7685m;
        return i < i2 ? this.f7683e.mo1081B(i) : this.f7684f.mo1081B(i - i2);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: C */
    public final boolean mo1082C() {
        return this.f7682d >= m5283J(this.f7686n);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: D */
    public final AbstractC0044as mo1083D() {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(this.f7686n);
        arrayDeque.push(this);
        AbstractC0074bl abstractC0074bl = this.f7683e;
        while (abstractC0074bl instanceof ma2) {
            ma2 ma2Var = (ma2) abstractC0074bl;
            arrayDeque.push(ma2Var);
            abstractC0074bl = ma2Var.f7683e;
        }
        AbstractC1063yk abstractC1063yk = (AbstractC1063yk) abstractC0074bl;
        while (true) {
            if (!(abstractC1063yk != null)) {
                p81 p81Var = new p81();
                p81Var.f10213a = arrayList.iterator();
                p81Var.f10215c = 0;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    p81Var.f10215c++;
                }
                p81Var.f10216d = -1;
                if (!p81Var.m6424f()) {
                    p81Var.f10214b = z61.f15271b;
                    p81Var.f10217e = 0;
                }
                return AbstractC0044as.m615m(p81Var);
            }
            AbstractC1063yk abstractC1063yk2 = null;
            if (abstractC1063yk == null) {
                p41.m6411k();
                return null;
            }
            while (!arrayDeque.isEmpty()) {
                AbstractC0074bl abstractC0074bl2 = ((ma2) arrayDeque.pop()).f7684f;
                while (abstractC0074bl2 instanceof ma2) {
                    ma2 ma2Var2 = (ma2) abstractC0074bl2;
                    arrayDeque.push(ma2Var2);
                    abstractC0074bl2 = ma2Var2.f7683e;
                }
                AbstractC1063yk abstractC1063yk3 = (AbstractC1063yk) abstractC0074bl2;
                if (!abstractC1063yk3.isEmpty()) {
                    abstractC1063yk2 = abstractC1063yk3;
                    break;
                }
            }
            arrayList.add(abstractC1063yk.mo1089d());
            abstractC1063yk = abstractC1063yk2;
        }
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: E */
    public final int mo1084E(int i, int i2, int i3) {
        int i4 = i2 + i3;
        AbstractC0074bl abstractC0074bl = this.f7683e;
        int i5 = this.f7685m;
        if (i4 <= i5) {
            return abstractC0074bl.mo1084E(i, i2, i3);
        }
        AbstractC0074bl abstractC0074bl2 = this.f7684f;
        if (i2 >= i5) {
            return abstractC0074bl2.mo1084E(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return abstractC0074bl2.mo1084E(abstractC0074bl.mo1084E(i, i2, i6), 0, i3 - i6);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: F */
    public final AbstractC0074bl mo1085F(int i, int i2) {
        return mo1086G(i, i2);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: G */
    public final AbstractC0074bl mo1086G(int i, int i2) {
        int i3 = this.f7682d;
        int iM1077u = AbstractC0074bl.m1077u(i, i2, i3);
        if (iM1077u == 0) {
            return AbstractC0074bl.f1327b;
        }
        if (iM1077u == i3) {
            return this;
        }
        AbstractC0074bl abstractC0074bl = this.f7683e;
        int i4 = this.f7685m;
        if (i2 <= i4) {
            return abstractC0074bl.mo1085F(i, i2);
        }
        AbstractC0074bl abstractC0074bl2 = this.f7684f;
        return i >= i4 ? abstractC0074bl2.mo1085F(i - i4, i2 - i4) : new ma2(abstractC0074bl.mo1085F(i, abstractC0074bl.size()), abstractC0074bl2.mo1085F(0, i2 - i4));
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: I */
    public final void mo1088I(oe3 oe3Var) {
        this.f7683e.mo1088I(oe3Var);
        this.f7684f.mo1088I(oe3Var);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new la2(this);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: s */
    public final byte mo1090s(int i) {
        AbstractC0074bl.m1076t(i, this.f7682d);
        return mo1081B(i);
    }

    @Override // p000.AbstractC0074bl
    public final int size() {
        return this.f7682d;
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: y */
    public final void mo1092y(int i, byte[] bArr, int i2, int i3) {
        int i4 = i + i3;
        AbstractC0074bl abstractC0074bl = this.f7683e;
        int i5 = this.f7685m;
        if (i4 <= i5) {
            abstractC0074bl.mo1092y(i, bArr, i2, i3);
            return;
        }
        AbstractC0074bl abstractC0074bl2 = this.f7684f;
        if (i >= i5) {
            abstractC0074bl2.mo1092y(i - i5, bArr, i2, i3);
            return;
        }
        int i6 = i5 - i;
        abstractC0074bl.mo1092y(i, bArr, i2, i6);
        abstractC0074bl2.mo1092y(0, bArr, i2 + i6, i3 - i6);
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: z */
    public final boolean mo1093z(AbstractC0074bl abstractC0074bl) {
        r22 r22Var = new r22(this);
        AbstractC1063yk abstractC1063ykM6891a = r22Var.m6891a();
        r22 r22Var2 = new r22(abstractC0074bl);
        AbstractC1063yk abstractC1063ykM6891a2 = r22Var2.m6891a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = abstractC1063ykM6891a.size() - i;
            int size2 = abstractC1063ykM6891a2.size() - i2;
            int iMin = Math.min(size, size2);
            if (!(i == 0 ? abstractC1063ykM6891a.mo7766J(abstractC1063ykM6891a2, i2, iMin) : abstractC1063ykM6891a2.mo7766J(abstractC1063ykM6891a, i, iMin))) {
                return false;
            }
            i3 += iMin;
            int i4 = this.f7682d;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                i = 0;
                abstractC1063ykM6891a = r22Var.m6891a();
            } else {
                i += iMin;
                abstractC1063ykM6891a = abstractC1063ykM6891a;
            }
            if (iMin == size2) {
                abstractC1063ykM6891a2 = r22Var2.m6891a();
                i2 = 0;
            } else {
                i2 += iMin;
            }
        }
    }
}

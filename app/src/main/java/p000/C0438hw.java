package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: hw */
/* JADX INFO: loaded from: classes.dex */
public final class C0438hw {

    /* JADX INFO: renamed from: b */
    public int f5252b;

    /* JADX INFO: renamed from: c */
    public boolean f5253c;

    /* JADX INFO: renamed from: d */
    public final C0964vw f5254d;

    /* JADX INFO: renamed from: e */
    public final int f5255e;

    /* JADX INFO: renamed from: f */
    public C0438hw f5256f;

    /* JADX INFO: renamed from: i */
    public mi2 f5259i;

    /* JADX INFO: renamed from: a */
    public HashSet f5251a = null;

    /* JADX INFO: renamed from: g */
    public int f5257g = 0;

    /* JADX INFO: renamed from: h */
    public int f5258h = Integer.MIN_VALUE;

    public C0438hw(C0964vw c0964vw, int i) {
        this.f5254d = c0964vw;
        this.f5255e = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m3892a(C0438hw c0438hw, int i, int i2) {
        if (c0438hw == null) {
            m3898g();
            return;
        }
        this.f5256f = c0438hw;
        if (c0438hw.f5251a == null) {
            c0438hw.f5251a = new HashSet();
        }
        HashSet hashSet = this.f5256f.f5251a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f5257g = i;
        this.f5258h = i2;
    }

    /* JADX INFO: renamed from: b */
    public final void m3893b(int i, r13 r13Var, ArrayList arrayList) {
        HashSet hashSet = this.f5251a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                xk1.m8589g(((C0438hw) it.next()).f5254d, i, arrayList, r13Var);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m3894c() {
        if (this.f5253c) {
            return this.f5252b;
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m3895d() {
        C0438hw c0438hw;
        if (this.f5254d.f13599f0 == 8) {
            return 0;
        }
        int i = this.f5258h;
        return (i == Integer.MIN_VALUE || (c0438hw = this.f5256f) == null || c0438hw.f5254d.f13599f0 != 8) ? this.f5257g : i;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3896e() {
        C0438hw c0438hw;
        HashSet<C0438hw> hashSet = this.f5251a;
        if (hashSet != null) {
            for (C0438hw c0438hw2 : hashSet) {
                C0964vw c0964vw = c0438hw2.f5254d;
                int i = c0438hw2.f5255e;
                switch (li2.m5079t(i)) {
                    case 0:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        c0438hw = null;
                        break;
                    case 1:
                        c0438hw = c0964vw.f13571J;
                        break;
                    case 2:
                        c0438hw = c0964vw.f13572K;
                        break;
                    case 3:
                        c0438hw = c0964vw.f13569H;
                        break;
                    case 4:
                        c0438hw = c0964vw.f13570I;
                        break;
                    default:
                        C0933v1.m7857d(li2.m5078s(i));
                        return false;
                }
                if (c0438hw.m3897f()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3897f() {
        return this.f5256f != null;
    }

    /* JADX INFO: renamed from: g */
    public final void m3898g() {
        HashSet hashSet;
        C0438hw c0438hw = this.f5256f;
        if (c0438hw != null && (hashSet = c0438hw.f5251a) != null) {
            hashSet.remove(this);
            if (this.f5256f.f5251a.size() == 0) {
                this.f5256f.f5251a = null;
            }
        }
        this.f5251a = null;
        this.f5256f = null;
        this.f5257g = 0;
        this.f5258h = Integer.MIN_VALUE;
        this.f5253c = false;
        this.f5252b = 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m3899h() {
        mi2 mi2Var = this.f5259i;
        if (mi2Var == null) {
            this.f5259i = new mi2(1);
        } else {
            mi2Var.m5349d();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3900i(int i) {
        this.f5252b = i;
        this.f5253c = true;
    }

    public final String toString() {
        return this.f5254d.f13601g0 + ":" + li2.m5078s(this.f5255e);
    }
}

package p000;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ed1 {

    /* JADX INFO: renamed from: q */
    public static boolean f3442q = false;

    /* JADX INFO: renamed from: d */
    public final pz1 f3446d;

    /* JADX INFO: renamed from: m */
    public final o51 f3455m;

    /* JADX INFO: renamed from: p */
    public C0979wa f3458p;

    /* JADX INFO: renamed from: a */
    public int f3443a = 1000;

    /* JADX INFO: renamed from: b */
    public boolean f3444b = false;

    /* JADX INFO: renamed from: c */
    public int f3445c = 0;

    /* JADX INFO: renamed from: e */
    public int f3447e = 32;

    /* JADX INFO: renamed from: f */
    public int f3448f = 32;

    /* JADX INFO: renamed from: h */
    public boolean f3450h = false;

    /* JADX INFO: renamed from: i */
    public boolean[] f3451i = new boolean[32];

    /* JADX INFO: renamed from: j */
    public int f3452j = 1;

    /* JADX INFO: renamed from: k */
    public int f3453k = 0;

    /* JADX INFO: renamed from: l */
    public int f3454l = 32;

    /* JADX INFO: renamed from: n */
    public mi2[] f3456n = new mi2[1000];

    /* JADX INFO: renamed from: o */
    public int f3457o = 0;

    /* JADX INFO: renamed from: g */
    public C0979wa[] f3449g = new C0979wa[32];

    public ed1() {
        m2670s();
        o51 o51Var = new o51(10);
        o51Var.f8859b = new ny1();
        o51Var.f8860c = new ny1();
        o51Var.f8861d = new mi2[32];
        this.f3455m = o51Var;
        pz1 pz1Var = new pz1(o51Var);
        pz1Var.f10599f = new mi2[128];
        pz1Var.f10600g = new mi2[128];
        pz1Var.f10601h = 0;
        pz1Var.f10602i = new ev1(pz1Var, 3);
        this.f3446d = pz1Var;
        this.f3458p = new C0979wa(o51Var);
    }

    /* JADX INFO: renamed from: n */
    public static int m2652n(Object obj) {
        mi2 mi2Var = ((C0438hw) obj).f5259i;
        if (mi2Var != null) {
            return (int) (mi2Var.f7820e + 0.5f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final mi2 m2653a(int i) {
        ny1 ny1Var = (ny1) this.f3455m.f8860c;
        int i2 = ny1Var.f8734b;
        Object obj = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = ny1Var.f8733a;
            Object obj2 = objArr[i3];
            objArr[i3] = null;
            ny1Var.f8734b = i3;
            obj = obj2;
        }
        mi2 mi2Var = (mi2) obj;
        if (mi2Var == null) {
            mi2Var = new mi2(i);
            mi2Var.f7827r = i;
        } else {
            mi2Var.m5349d();
            mi2Var.f7827r = i;
        }
        int i4 = this.f3457o;
        int i5 = this.f3443a;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            this.f3443a = i6;
            this.f3456n = (mi2[]) Arrays.copyOf(this.f3456n, i6);
        }
        mi2[] mi2VarArr = this.f3456n;
        int i7 = this.f3457o;
        this.f3457o = i7 + 1;
        mi2VarArr[i7] = mi2Var;
        return mi2Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m2654b(mi2 mi2Var, mi2 mi2Var2, int i, float f, mi2 mi2Var3, mi2 mi2Var4, int i2, int i3) {
        C0979wa c0979waM2664l = m2664l();
        if (mi2Var2 == mi2Var3) {
            c0979waM2664l.f13786d.m5828g(mi2Var, 1.0f);
            c0979waM2664l.f13786d.m5828g(mi2Var4, 1.0f);
            c0979waM2664l.f13786d.m5828g(mi2Var2, -2.0f);
        } else {
            C0673oa c0673oa = c0979waM2664l.f13786d;
            if (f == 0.5f) {
                c0673oa.m5828g(mi2Var, 1.0f);
                c0979waM2664l.f13786d.m5828g(mi2Var2, -1.0f);
                c0979waM2664l.f13786d.m5828g(mi2Var3, -1.0f);
                c0979waM2664l.f13786d.m5828g(mi2Var4, 1.0f);
                if (i > 0 || i2 > 0) {
                    c0979waM2664l.f13784b = (-i) + i2;
                }
            } else if (f <= 0.0f) {
                c0673oa.m5828g(mi2Var, -1.0f);
                c0979waM2664l.f13786d.m5828g(mi2Var2, 1.0f);
                c0979waM2664l.f13784b = i;
            } else if (f >= 1.0f) {
                c0673oa.m5828g(mi2Var4, -1.0f);
                c0979waM2664l.f13786d.m5828g(mi2Var3, 1.0f);
                c0979waM2664l.f13784b = -i2;
            } else {
                float f2 = 1.0f - f;
                c0673oa.m5828g(mi2Var, f2 * 1.0f);
                c0979waM2664l.f13786d.m5828g(mi2Var2, f2 * (-1.0f));
                c0979waM2664l.f13786d.m5828g(mi2Var3, (-1.0f) * f);
                c0979waM2664l.f13786d.m5828g(mi2Var4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    c0979waM2664l.f13784b = (i2 * f) + ((-i) * f2);
                }
            }
        }
        if (i3 != 8) {
            c0979waM2664l.m8210a(this, i3);
        }
        m2655c(c0979waM2664l);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f5  */
    /* JADX INFO: renamed from: c */
    public final void m2655c(C0979wa c0979wa) {
        boolean z;
        boolean z2;
        mi2 mi2VarM8213f;
        if (this.f3453k + 1 >= this.f3454l || this.f3452j + 1 >= this.f3448f) {
            m2666o();
        }
        if (c0979wa.f13787e) {
            z = false;
        } else {
            ArrayList arrayList = c0979wa.f13785c;
            if (this.f3449g.length != 0) {
                boolean z3 = false;
                while (!z3) {
                    int iM5825d = c0979wa.f13786d.m5825d();
                    for (int i = 0; i < iM5825d; i++) {
                        mi2 mi2VarM5826e = c0979wa.f13786d.m5826e(i);
                        if (mi2VarM5826e.f7818c != -1 || mi2VarM5826e.f7821f) {
                            arrayList.add(mi2VarM5826e);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i2 = 0; i2 < size; i2++) {
                            mi2 mi2Var = (mi2) arrayList.get(i2);
                            if (mi2Var.f7821f) {
                                c0979wa.m8215h(this, mi2Var, true);
                            } else {
                                c0979wa.mo6612i(this, this.f3449g[mi2Var.f7818c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z3 = true;
                    }
                }
                if (c0979wa.f13783a != null && c0979wa.f13786d.m5825d() == 0) {
                    c0979wa.f13787e = true;
                    this.f3444b = true;
                }
            }
            if (c0979wa.mo6611e()) {
                return;
            }
            float f = c0979wa.f13784b;
            float f2 = 0.0f;
            if (f < 0.0f) {
                c0979wa.f13784b = f * (-1.0f);
                C0673oa c0673oa = c0979wa.f13786d;
                int i3 = c0673oa.f8911h;
                for (int i4 = 0; i3 != -1 && i4 < c0673oa.f8904a; i4++) {
                    float[] fArr = c0673oa.f8910g;
                    fArr[i3] = fArr[i3] * (-1.0f);
                    i3 = c0673oa.f8909f[i3];
                }
            }
            int iM5825d2 = c0979wa.f13786d.m5825d();
            float f3 = 0.0f;
            float f4 = 0.0f;
            mi2 mi2Var2 = null;
            mi2 mi2Var3 = null;
            int i5 = 0;
            boolean z4 = false;
            boolean z5 = false;
            while (i5 < iM5825d2) {
                float fM5827f = c0979wa.f13786d.m5827f(i5);
                mi2 mi2VarM5826e2 = c0979wa.f13786d.m5826e(i5);
                float f5 = f2;
                if (mi2VarM5826e2.f7827r == 1) {
                    if (mi2Var2 == null) {
                        if (mi2VarM5826e2.f7826q <= 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        mi2Var2 = mi2VarM5826e2;
                        f3 = fM5827f;
                    } else {
                        if (f3 > fM5827f) {
                            if (mi2VarM5826e2.f7826q > 1) {
                                z4 = false;
                            }
                            mi2Var2 = mi2VarM5826e2;
                            f3 = fM5827f;
                        } else if (z4 || mi2VarM5826e2.f7826q > 1) {
                        }
                        z4 = true;
                        mi2Var2 = mi2VarM5826e2;
                        f3 = fM5827f;
                    }
                } else if (mi2Var2 == null && fM5827f < f5) {
                    if (mi2Var3 == null) {
                        if (mi2VarM5826e2.f7826q <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        mi2Var3 = mi2VarM5826e2;
                        f4 = fM5827f;
                    } else {
                        if (f4 > fM5827f) {
                            if (mi2VarM5826e2.f7826q > 1) {
                                z5 = false;
                            }
                            mi2Var3 = mi2VarM5826e2;
                            f4 = fM5827f;
                        } else if (z5 || mi2VarM5826e2.f7826q > 1) {
                        }
                        z5 = true;
                        mi2Var3 = mi2VarM5826e2;
                        f4 = fM5827f;
                    }
                }
                i5++;
                f2 = f5;
            }
            float f6 = f2;
            if (mi2Var2 == null) {
                mi2Var2 = mi2Var3;
            }
            if (mi2Var2 == null) {
                z2 = true;
            } else {
                c0979wa.m8214g(mi2Var2);
                z2 = false;
            }
            if (c0979wa.f13786d.m5825d() == 0) {
                c0979wa.f13787e = true;
            }
            if (z2) {
                if (this.f3452j + 1 >= this.f3448f) {
                    m2666o();
                }
                mi2 mi2VarM2653a = m2653a(3);
                int i6 = this.f3445c + 1;
                this.f3445c = i6;
                this.f3452j++;
                mi2VarM2653a.f7817b = i6;
                o51 o51Var = this.f3455m;
                ((mi2[]) o51Var.f8861d)[i6] = mi2VarM2653a;
                c0979wa.f13783a = mi2VarM2653a;
                int i7 = this.f3453k;
                m2660h(c0979wa);
                if (this.f3453k == i7 + 1) {
                    C0979wa c0979wa2 = this.f3458p;
                    c0979wa2.f13783a = null;
                    c0979wa2.f13786d.m5823b();
                    for (int i8 = 0; i8 < c0979wa.f13786d.m5825d(); i8++) {
                        c0979wa2.f13786d.m5822a(c0979wa.f13786d.m5826e(i8), c0979wa.f13786d.m5827f(i8), true);
                    }
                    m2669r(this.f3458p);
                    if (mi2VarM2653a.f7818c == -1) {
                        if (c0979wa.f13783a == mi2VarM2653a && (mi2VarM8213f = c0979wa.m8213f(null, mi2VarM2653a)) != null) {
                            c0979wa.m8214g(mi2VarM8213f);
                        }
                        if (!c0979wa.f13787e) {
                            c0979wa.f13783a.m5351s(this, c0979wa);
                        }
                        ((ny1) o51Var.f8859b).m5701a(c0979wa);
                        this.f3453k--;
                    }
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            mi2 mi2Var4 = c0979wa.f13783a;
            if (mi2Var4 == null) {
                return;
            }
            if (mi2Var4.f7827r != 1 && c0979wa.f13784b < f6) {
                return;
            }
        }
        if (z) {
            return;
        }
        m2660h(c0979wa);
    }

    /* JADX INFO: renamed from: d */
    public final void m2656d(mi2 mi2Var, int i) {
        int i2 = mi2Var.f7818c;
        if (i2 == -1) {
            mi2Var.m5350q(this, i);
            for (int i3 = 0; i3 < this.f3445c + 1; i3++) {
                mi2 mi2Var2 = ((mi2[]) this.f3455m.f8861d)[i3];
            }
            return;
        }
        if (i2 == -1) {
            C0979wa c0979waM2664l = m2664l();
            c0979waM2664l.f13783a = mi2Var;
            float f = i;
            mi2Var.f7820e = f;
            c0979waM2664l.f13784b = f;
            c0979waM2664l.f13787e = true;
            m2655c(c0979waM2664l);
            return;
        }
        C0979wa c0979wa = this.f3449g[i2];
        if (c0979wa.f13787e) {
            c0979wa.f13784b = i;
            return;
        }
        if (c0979wa.f13786d.m5825d() == 0) {
            c0979wa.f13787e = true;
            c0979wa.f13784b = i;
            return;
        }
        C0979wa c0979waM2664l2 = m2664l();
        if (i < 0) {
            c0979waM2664l2.f13784b = i * (-1);
            c0979waM2664l2.f13786d.m5828g(mi2Var, 1.0f);
        } else {
            c0979waM2664l2.f13784b = i;
            c0979waM2664l2.f13786d.m5828g(mi2Var, -1.0f);
        }
        m2655c(c0979waM2664l2);
    }

    /* JADX INFO: renamed from: e */
    public final void m2657e(mi2 mi2Var, mi2 mi2Var2, int i, int i2) {
        if (i2 == 8 && mi2Var2.f7821f && mi2Var.f7818c == -1) {
            mi2Var.m5350q(this, mi2Var2.f7820e + i);
            return;
        }
        C0979wa c0979waM2664l = m2664l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            c0979waM2664l.f13784b = i;
        }
        C0673oa c0673oa = c0979waM2664l.f13786d;
        if (z) {
            c0673oa.m5828g(mi2Var, 1.0f);
            c0979waM2664l.f13786d.m5828g(mi2Var2, -1.0f);
        } else {
            c0673oa.m5828g(mi2Var, -1.0f);
            c0979waM2664l.f13786d.m5828g(mi2Var2, 1.0f);
        }
        if (i2 != 8) {
            c0979waM2664l.m8210a(this, i2);
        }
        m2655c(c0979waM2664l);
    }

    /* JADX INFO: renamed from: f */
    public final void m2658f(mi2 mi2Var, mi2 mi2Var2, int i, int i2) {
        C0979wa c0979waM2664l = m2664l();
        mi2 mi2VarM2665m = m2665m();
        mi2VarM2665m.f7819d = 0;
        c0979waM2664l.m8211b(mi2Var, mi2Var2, mi2VarM2665m, i);
        if (i2 != 8) {
            c0979waM2664l.f13786d.m5828g(m2662j(i2), (int) (c0979waM2664l.f13786d.m5824c(mi2VarM2665m) * (-1.0f)));
        }
        m2655c(c0979waM2664l);
    }

    /* JADX INFO: renamed from: g */
    public final void m2659g(mi2 mi2Var, mi2 mi2Var2, int i, int i2) {
        C0979wa c0979waM2664l = m2664l();
        mi2 mi2VarM2665m = m2665m();
        mi2VarM2665m.f7819d = 0;
        c0979waM2664l.m8212c(mi2Var, mi2Var2, mi2VarM2665m, i);
        if (i2 != 8) {
            c0979waM2664l.f13786d.m5828g(m2662j(i2), (int) (c0979waM2664l.f13786d.m5824c(mi2VarM2665m) * (-1.0f)));
        }
        m2655c(c0979waM2664l);
    }

    /* JADX INFO: renamed from: h */
    public final void m2660h(C0979wa c0979wa) {
        int i;
        if (c0979wa.f13787e) {
            c0979wa.f13783a.m5350q(this, c0979wa.f13784b);
        } else {
            C0979wa[] c0979waArr = this.f3449g;
            int i2 = this.f3453k;
            c0979waArr[i2] = c0979wa;
            mi2 mi2Var = c0979wa.f13783a;
            mi2Var.f7818c = i2;
            this.f3453k = i2 + 1;
            mi2Var.m5351s(this, c0979wa);
        }
        if (this.f3444b) {
            int i3 = 0;
            while (i3 < this.f3453k) {
                if (this.f3449g[i3] == null) {
                    System.out.println("WTF");
                }
                C0979wa c0979wa2 = this.f3449g[i3];
                if (c0979wa2 != null && c0979wa2.f13787e) {
                    c0979wa2.f13783a.m5350q(this, c0979wa2.f13784b);
                    ((ny1) this.f3455m.f8859b).m5701a(c0979wa2);
                    this.f3449g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.f3453k;
                        if (i4 >= i) {
                            break;
                        }
                        C0979wa[] c0979waArr2 = this.f3449g;
                        int i6 = i4 - 1;
                        C0979wa c0979wa3 = c0979waArr2[i4];
                        c0979waArr2[i6] = c0979wa3;
                        mi2 mi2Var2 = c0979wa3.f13783a;
                        if (mi2Var2.f7818c == i4) {
                            mi2Var2.f7818c = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.f3449g[i5] = null;
                    }
                    this.f3453k = i - 1;
                    i3--;
                }
                i3++;
            }
            this.f3444b = false;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m2661i() {
        for (int i = 0; i < this.f3453k; i++) {
            C0979wa c0979wa = this.f3449g[i];
            c0979wa.f13783a.f7820e = c0979wa.f13784b;
        }
    }

    /* JADX INFO: renamed from: j */
    public final mi2 m2662j(int i) {
        if (this.f3452j + 1 >= this.f3448f) {
            m2666o();
        }
        mi2 mi2VarM2653a = m2653a(4);
        float[] fArr = mi2VarM2653a.f7823n;
        int i2 = this.f3445c + 1;
        this.f3445c = i2;
        this.f3452j++;
        mi2VarM2653a.f7817b = i2;
        mi2VarM2653a.f7819d = i;
        ((mi2[]) this.f3455m.f8861d)[i2] = mi2VarM2653a;
        pz1 pz1Var = this.f3446d;
        pz1Var.f10602i.f3682b = mi2VarM2653a;
        Arrays.fill(fArr, 0.0f);
        fArr[mi2VarM2653a.f7819d] = 1.0f;
        pz1Var.m6613j(mi2VarM2653a);
        return mi2VarM2653a;
    }

    /* JADX INFO: renamed from: k */
    public final mi2 m2663k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f3452j + 1 >= this.f3448f) {
            m2666o();
        }
        if (!(obj instanceof C0438hw)) {
            return null;
        }
        C0438hw c0438hw = (C0438hw) obj;
        mi2 mi2Var = c0438hw.f5259i;
        if (mi2Var == null) {
            c0438hw.m3899h();
            mi2Var = c0438hw.f5259i;
        }
        int i = mi2Var.f7817b;
        o51 o51Var = this.f3455m;
        if (i != -1 && i <= this.f3445c && ((mi2[]) o51Var.f8861d)[i] != null) {
            return mi2Var;
        }
        if (i != -1) {
            mi2Var.m5349d();
        }
        int i2 = this.f3445c + 1;
        this.f3445c = i2;
        this.f3452j++;
        mi2Var.f7817b = i2;
        mi2Var.f7827r = 1;
        ((mi2[]) o51Var.f8861d)[i2] = mi2Var;
        return mi2Var;
    }

    /* JADX INFO: renamed from: l */
    public final C0979wa m2664l() {
        Object obj;
        o51 o51Var = this.f3455m;
        ny1 ny1Var = (ny1) o51Var.f8859b;
        int i = ny1Var.f8734b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = ny1Var.f8733a;
            obj = objArr[i2];
            objArr[i2] = null;
            ny1Var.f8734b = i2;
        } else {
            obj = null;
        }
        C0979wa c0979wa = (C0979wa) obj;
        if (c0979wa == null) {
            return new C0979wa(o51Var);
        }
        c0979wa.f13783a = null;
        c0979wa.f13786d.m5823b();
        c0979wa.f13784b = 0.0f;
        c0979wa.f13787e = false;
        return c0979wa;
    }

    /* JADX INFO: renamed from: m */
    public final mi2 m2665m() {
        if (this.f3452j + 1 >= this.f3448f) {
            m2666o();
        }
        mi2 mi2VarM2653a = m2653a(3);
        int i = this.f3445c + 1;
        this.f3445c = i;
        this.f3452j++;
        mi2VarM2653a.f7817b = i;
        ((mi2[]) this.f3455m.f8861d)[i] = mi2VarM2653a;
        return mi2VarM2653a;
    }

    /* JADX INFO: renamed from: o */
    public final void m2666o() {
        int i = this.f3447e * 2;
        this.f3447e = i;
        this.f3449g = (C0979wa[]) Arrays.copyOf(this.f3449g, i);
        o51 o51Var = this.f3455m;
        o51Var.f8861d = (mi2[]) Arrays.copyOf((mi2[]) o51Var.f8861d, this.f3447e);
        int i2 = this.f3447e;
        this.f3451i = new boolean[i2];
        this.f3448f = i2;
        this.f3454l = i2;
    }

    /* JADX INFO: renamed from: p */
    public final void m2667p() {
        pz1 pz1Var = this.f3446d;
        if (pz1Var.mo6611e()) {
            m2661i();
            return;
        }
        if (!this.f3450h) {
            m2668q(pz1Var);
            return;
        }
        for (int i = 0; i < this.f3453k; i++) {
            if (!this.f3449g[i].f13787e) {
                m2668q(pz1Var);
                return;
            }
        }
        m2661i();
    }

    /* JADX INFO: renamed from: q */
    public final void m2668q(pz1 pz1Var) {
        for (int i = 0; i < this.f3453k; i++) {
            C0979wa c0979wa = this.f3449g[i];
            int i2 = 1;
            if (c0979wa.f13783a.f7827r != 1) {
                float f = 0.0f;
                if (c0979wa.f13784b < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f2 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.f3453k) {
                            C0979wa c0979wa2 = this.f3449g[i6];
                            if (c0979wa2.f13783a.f7827r != i2 && !c0979wa2.f13787e && c0979wa2.f13784b < f) {
                                int iM5825d = c0979wa2.f13786d.m5825d();
                                int i8 = 0;
                                while (i8 < iM5825d) {
                                    mi2 mi2VarM5826e = c0979wa2.f13786d.m5826e(i8);
                                    float fM5824c = c0979wa2.f13786d.m5824c(mi2VarM5826e);
                                    if (fM5824c > f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f3 = mi2VarM5826e.f7822m[i9] / fM5824c;
                                            if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = mi2VarM5826e.f7817b;
                                                i4 = i6;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i8++;
                                    f = 0.0f;
                                }
                            }
                            i6++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            C0979wa c0979wa3 = this.f3449g[i4];
                            c0979wa3.f13783a.f7818c = -1;
                            c0979wa3.m8214g(((mi2[]) this.f3455m.f8861d)[i5]);
                            mi2 mi2Var = c0979wa3.f13783a;
                            mi2Var.f7818c = i4;
                            mi2Var.m5351s(this, c0979wa3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.f3452j / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i2 = 1;
                    }
                    break;
                }
            }
        }
        m2669r(pz1Var);
        m2661i();
    }

    /* JADX INFO: renamed from: r */
    public final void m2669r(C0979wa c0979wa) {
        boolean z;
        int i = 0;
        for (int i2 = 0; i2 < this.f3452j; i2++) {
            this.f3451i[i2] = false;
        }
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            i3++;
            if (i3 >= this.f3452j * 2) {
                return;
            }
            mi2 mi2Var = c0979wa.f13783a;
            if (mi2Var != null) {
                this.f3451i[mi2Var.f7817b] = true;
            }
            mi2 mi2VarMo6610d = c0979wa.mo6610d(this.f3451i);
            if (mi2VarMo6610d != null) {
                boolean[] zArr = this.f3451i;
                int i4 = mi2VarMo6610d.f7817b;
                if (zArr[i4]) {
                    return;
                } else {
                    zArr[i4] = true;
                }
            }
            if (mi2VarMo6610d != null) {
                float f = Float.MAX_VALUE;
                int i5 = i;
                int i6 = -1;
                while (i5 < this.f3453k) {
                    C0979wa c0979wa2 = this.f3449g[i5];
                    if (c0979wa2.f13783a.f7827r != 1 && !c0979wa2.f13787e) {
                        C0673oa c0673oa = c0979wa2.f13786d;
                        int i7 = c0673oa.f8911h;
                        if (i7 == -1) {
                            z = false;
                            break;
                        }
                        int i8 = i;
                        while (true) {
                            if (i7 == -1 || i8 >= c0673oa.f8904a) {
                                z = false;
                                break;
                            } else if (c0673oa.f8908e[i7] == mi2VarMo6610d.f7817b) {
                                z = true;
                                break;
                            } else {
                                i7 = c0673oa.f8909f[i7];
                                i8++;
                            }
                        }
                        if (z) {
                            float fM5824c = c0979wa2.f13786d.m5824c(mi2VarMo6610d);
                            if (fM5824c < 0.0f) {
                                float f2 = (-c0979wa2.f13784b) / fM5824c;
                                if (f2 < f) {
                                    i6 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    i5++;
                    i = 0;
                }
                if (i6 > -1) {
                    C0979wa c0979wa3 = this.f3449g[i6];
                    c0979wa3.f13783a.f7818c = -1;
                    c0979wa3.m8214g(mi2VarMo6610d);
                    mi2 mi2Var2 = c0979wa3.f13783a;
                    mi2Var2.f7818c = i6;
                    mi2Var2.m5351s(this, c0979wa3);
                }
            } else {
                z2 = true;
            }
            i = 0;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m2670s() {
        for (int i = 0; i < this.f3453k; i++) {
            C0979wa c0979wa = this.f3449g[i];
            if (c0979wa != null) {
                ((ny1) this.f3455m.f8859b).m5701a(c0979wa);
            }
            this.f3449g[i] = null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m2671t() {
        o51 o51Var;
        int i = 0;
        while (true) {
            o51Var = this.f3455m;
            mi2[] mi2VarArr = (mi2[]) o51Var.f8861d;
            if (i >= mi2VarArr.length) {
                break;
            }
            mi2 mi2Var = mi2VarArr[i];
            if (mi2Var != null) {
                mi2Var.m5349d();
            }
            i++;
        }
        ny1 ny1Var = (ny1) o51Var.f8860c;
        mi2[] mi2VarArr2 = this.f3456n;
        int length = this.f3457o;
        ny1Var.getClass();
        if (length > mi2VarArr2.length) {
            length = mi2VarArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            mi2 mi2Var2 = mi2VarArr2[i2];
            int i3 = ny1Var.f8734b;
            Object[] objArr = ny1Var.f8733a;
            if (i3 < objArr.length) {
                objArr[i3] = mi2Var2;
                ny1Var.f8734b = i3 + 1;
            }
        }
        this.f3457o = 0;
        Arrays.fill((mi2[]) o51Var.f8861d, (Object) null);
        this.f3445c = 0;
        pz1 pz1Var = this.f3446d;
        pz1Var.f10601h = 0;
        pz1Var.f13784b = 0.0f;
        this.f3452j = 1;
        for (int i4 = 0; i4 < this.f3453k; i4++) {
            C0979wa c0979wa = this.f3449g[i4];
        }
        m2670s();
        this.f3453k = 0;
        this.f3458p = new C0979wa(o51Var);
    }
}

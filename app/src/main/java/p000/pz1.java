package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class pz1 extends C0979wa {

    /* JADX INFO: renamed from: f */
    public mi2[] f10599f;

    /* JADX INFO: renamed from: g */
    public mi2[] f10600g;

    /* JADX INFO: renamed from: h */
    public int f10601h;

    /* JADX INFO: renamed from: i */
    public ev1 f10602i;

    @Override // p000.C0979wa
    /* JADX INFO: renamed from: d */
    public final mi2 mo6610d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.f10601h; i2++) {
            mi2[] mi2VarArr = this.f10599f;
            mi2 mi2Var = mi2VarArr[i2];
            if (!zArr[mi2Var.f7817b]) {
                ev1 ev1Var = this.f10602i;
                ev1Var.f3682b = mi2Var;
                int i3 = 8;
                if (i != -1) {
                    mi2 mi2Var2 = mi2VarArr[i];
                    while (i3 >= 0) {
                        float f = mi2Var2.f7823n[i3];
                        float f2 = ((mi2) ev1Var.f3682b).f7823n[i3];
                        if (f2 != f) {
                            if (f2 >= f) {
                                break;
                            }
                            i = i2;
                            break;
                            break;
                        }
                        i3--;
                    }
                } else {
                    while (i3 >= 0) {
                        float f3 = ((mi2) ev1Var.f3682b).f7823n[i3];
                        if (f3 > 0.0f) {
                            break;
                        }
                        if (f3 < 0.0f) {
                            i = i2;
                            break;
                        }
                        i3--;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f10599f[i];
    }

    @Override // p000.C0979wa
    /* JADX INFO: renamed from: e */
    public final boolean mo6611e() {
        return this.f10601h == 0;
    }

    @Override // p000.C0979wa
    /* JADX INFO: renamed from: i */
    public final void mo6612i(ed1 ed1Var, C0979wa c0979wa, boolean z) {
        mi2 mi2Var = c0979wa.f13783a;
        if (mi2Var == null) {
            return;
        }
        float[] fArr = mi2Var.f7823n;
        C0673oa c0673oa = c0979wa.f13786d;
        int iM5825d = c0673oa.m5825d();
        for (int i = 0; i < iM5825d; i++) {
            mi2 mi2VarM5826e = c0673oa.m5826e(i);
            float fM5827f = c0673oa.m5827f(i);
            ev1 ev1Var = this.f10602i;
            ev1Var.f3682b = mi2VarM5826e;
            if (mi2VarM5826e.f7816a) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((mi2) ev1Var.f3682b).f7823n;
                    float f = (fArr[i2] * fM5827f) + fArr2[i2];
                    fArr2[i2] = f;
                    if (Math.abs(f) < 1.0E-4f) {
                        ((mi2) ev1Var.f3682b).f7823n[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((pz1) ev1Var.f3683c).m6614k((mi2) ev1Var.f3682b);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f2 = fArr[i3];
                    if (f2 != 0.0f) {
                        float f3 = f2 * fM5827f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        ((mi2) ev1Var.f3682b).f7823n[i3] = f3;
                    } else {
                        ((mi2) ev1Var.f3682b).f7823n[i3] = 0.0f;
                    }
                }
                m6613j(mi2VarM5826e);
            }
            this.f13784b = (c0979wa.f13784b * fM5827f) + this.f13784b;
        }
        m6614k(mi2Var);
    }

    /* JADX INFO: renamed from: j */
    public final void m6613j(mi2 mi2Var) {
        int i;
        mi2[] mi2VarArr;
        int i2 = this.f10601h + 1;
        mi2[] mi2VarArr2 = this.f10599f;
        if (i2 > mi2VarArr2.length) {
            mi2[] mi2VarArr3 = (mi2[]) Arrays.copyOf(mi2VarArr2, mi2VarArr2.length * 2);
            this.f10599f = mi2VarArr3;
            this.f10600g = (mi2[]) Arrays.copyOf(mi2VarArr3, mi2VarArr3.length * 2);
        }
        mi2[] mi2VarArr4 = this.f10599f;
        int i3 = this.f10601h;
        mi2VarArr4[i3] = mi2Var;
        int i4 = i3 + 1;
        this.f10601h = i4;
        if (i4 > 1 && mi2VarArr4[i3].f7817b > mi2Var.f7817b) {
            int i5 = 0;
            while (true) {
                i = this.f10601h;
                mi2VarArr = this.f10600g;
                if (i5 >= i) {
                    break;
                }
                mi2VarArr[i5] = this.f10599f[i5];
                i5++;
            }
            Arrays.sort(mi2VarArr, 0, i, new kj2(15));
            for (int i6 = 0; i6 < this.f10601h; i6++) {
                this.f10599f[i6] = this.f10600g[i6];
            }
        }
        mi2Var.f7816a = true;
        mi2Var.m5347a(this);
    }

    /* JADX INFO: renamed from: k */
    public final void m6614k(mi2 mi2Var) {
        int i = 0;
        while (i < this.f10601h) {
            if (this.f10599f[i] == mi2Var) {
                while (true) {
                    int i2 = this.f10601h;
                    if (i >= i2 - 1) {
                        this.f10601h = i2 - 1;
                        mi2Var.f7816a = false;
                        return;
                    } else {
                        mi2[] mi2VarArr = this.f10599f;
                        int i3 = i + 1;
                        mi2VarArr[i] = mi2VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // p000.C0979wa
    public final String toString() {
        ev1 ev1Var = this.f10602i;
        String str = " goal -> (" + this.f13784b + ") : ";
        for (int i = 0; i < this.f10601h; i++) {
            ev1Var.f3682b = this.f10599f[i];
            str = str + ev1Var + " ";
        }
        return str;
    }
}

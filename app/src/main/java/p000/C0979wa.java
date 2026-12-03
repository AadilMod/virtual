package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: wa */
/* JADX INFO: loaded from: classes.dex */
public class C0979wa {

    /* JADX INFO: renamed from: d */
    public final C0673oa f13786d;

    /* JADX INFO: renamed from: a */
    public mi2 f13783a = null;

    /* JADX INFO: renamed from: b */
    public float f13784b = 0.0f;

    /* JADX INFO: renamed from: c */
    public final ArrayList f13785c = new ArrayList();

    /* JADX INFO: renamed from: e */
    public boolean f13787e = false;

    public C0979wa(o51 o51Var) {
        this.f13786d = new C0673oa(this, o51Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m8210a(ed1 ed1Var, int i) {
        mi2 mi2VarM2662j = ed1Var.m2662j(i);
        C0673oa c0673oa = this.f13786d;
        c0673oa.m5828g(mi2VarM2662j, 1.0f);
        c0673oa.m5828g(ed1Var.m2662j(i), -1.0f);
    }

    /* JADX INFO: renamed from: b */
    public final void m8211b(mi2 mi2Var, mi2 mi2Var2, mi2 mi2Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f13784b = i;
        }
        C0673oa c0673oa = this.f13786d;
        if (z) {
            c0673oa.m5828g(mi2Var, 1.0f);
            c0673oa.m5828g(mi2Var2, -1.0f);
            c0673oa.m5828g(mi2Var3, -1.0f);
        } else {
            c0673oa.m5828g(mi2Var, -1.0f);
            c0673oa.m5828g(mi2Var2, 1.0f);
            c0673oa.m5828g(mi2Var3, 1.0f);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8212c(mi2 mi2Var, mi2 mi2Var2, mi2 mi2Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f13784b = i;
        }
        C0673oa c0673oa = this.f13786d;
        if (z) {
            c0673oa.m5828g(mi2Var, 1.0f);
            c0673oa.m5828g(mi2Var2, -1.0f);
            c0673oa.m5828g(mi2Var3, 1.0f);
        } else {
            c0673oa.m5828g(mi2Var, -1.0f);
            c0673oa.m5828g(mi2Var2, 1.0f);
            c0673oa.m5828g(mi2Var3, -1.0f);
        }
    }

    /* JADX INFO: renamed from: d */
    public mi2 mo6610d(boolean[] zArr) {
        return m8213f(zArr, null);
    }

    /* JADX INFO: renamed from: e */
    public boolean mo6611e() {
        return this.f13783a == null && this.f13784b == 0.0f && this.f13786d.m5825d() == 0;
    }

    /* JADX INFO: renamed from: f */
    public final mi2 m8213f(boolean[] zArr, mi2 mi2Var) {
        int i;
        C0673oa c0673oa = this.f13786d;
        int iM5825d = c0673oa.m5825d();
        mi2 mi2Var2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < iM5825d; i2++) {
            float fM5827f = c0673oa.m5827f(i2);
            if (fM5827f < 0.0f) {
                mi2 mi2VarM5826e = c0673oa.m5826e(i2);
                if ((zArr == null || !zArr[mi2VarM5826e.f7817b]) && mi2VarM5826e != mi2Var && (((i = mi2VarM5826e.f7827r) == 3 || i == 4) && fM5827f < f)) {
                    f = fM5827f;
                    mi2Var2 = mi2VarM5826e;
                }
            }
        }
        return mi2Var2;
    }

    /* JADX INFO: renamed from: g */
    public final void m8214g(mi2 mi2Var) {
        mi2 mi2Var2 = this.f13783a;
        C0673oa c0673oa = this.f13786d;
        if (mi2Var2 != null) {
            c0673oa.m5828g(mi2Var2, -1.0f);
            this.f13783a.f7818c = -1;
            this.f13783a = null;
        }
        float fM5829h = c0673oa.m5829h(mi2Var, true) * (-1.0f);
        this.f13783a = mi2Var;
        if (fM5829h == 1.0f) {
            return;
        }
        this.f13784b /= fM5829h;
        int i = c0673oa.f8911h;
        for (int i2 = 0; i != -1 && i2 < c0673oa.f8904a; i2++) {
            float[] fArr = c0673oa.f8910g;
            fArr[i] = fArr[i] / fM5829h;
            i = c0673oa.f8909f[i];
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m8215h(ed1 ed1Var, mi2 mi2Var, boolean z) {
        if (mi2Var.f7821f) {
            C0673oa c0673oa = this.f13786d;
            float fM5824c = c0673oa.m5824c(mi2Var);
            this.f13784b = (mi2Var.f7820e * fM5824c) + this.f13784b;
            c0673oa.m5829h(mi2Var, z);
            if (z) {
                mi2Var.m5348c(this);
            }
            if (c0673oa.m5825d() == 0) {
                this.f13787e = true;
                ed1Var.f3444b = true;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo6612i(ed1 ed1Var, C0979wa c0979wa, boolean z) {
        C0673oa c0673oa = this.f13786d;
        c0673oa.getClass();
        float fM5824c = c0673oa.m5824c(c0979wa.f13783a);
        c0673oa.m5829h(c0979wa.f13783a, z);
        C0673oa c0673oa2 = c0979wa.f13786d;
        int iM5825d = c0673oa2.m5825d();
        for (int i = 0; i < iM5825d; i++) {
            mi2 mi2VarM5826e = c0673oa2.m5826e(i);
            c0673oa.m5822a(mi2VarM5826e, c0673oa2.m5824c(mi2VarM5826e) * fM5824c, z);
        }
        this.f13784b = (c0979wa.f13784b * fM5824c) + this.f13784b;
        if (z) {
            c0979wa.f13783a.m5348c(this);
        }
        if (this.f13783a == null || c0673oa.m5825d() != 0) {
            return;
        }
        this.f13787e = true;
        ed1Var.f3444b = true;
    }

    public String toString() {
        boolean z;
        String strConcat = (this.f13783a == null ? "0" : "" + this.f13783a).concat(" = ");
        if (this.f13784b != 0.0f) {
            strConcat = strConcat + this.f13784b;
            z = true;
        } else {
            z = false;
        }
        C0673oa c0673oa = this.f13786d;
        int iM5825d = c0673oa.m5825d();
        for (int i = 0; i < iM5825d; i++) {
            mi2 mi2VarM5826e = c0673oa.m5826e(i);
            if (mi2VarM5826e != null) {
                float fM5827f = c0673oa.m5827f(i);
                if (fM5827f != 0.0f) {
                    String string = mi2VarM5826e.toString();
                    if (z) {
                        if (fM5827f > 0.0f) {
                            strConcat = strConcat.concat(" + ");
                        } else {
                            strConcat = strConcat.concat(" - ");
                            fM5827f *= -1.0f;
                        }
                    } else if (fM5827f < 0.0f) {
                        strConcat = strConcat.concat("- ");
                        fM5827f *= -1.0f;
                    }
                    strConcat = fM5827f == 1.0f ? strConcat.concat(string) : strConcat + fM5827f + " " + string;
                    z = true;
                }
            }
        }
        return !z ? strConcat.concat("0.0") : strConcat;
    }
}

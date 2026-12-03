package p000;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vu0 implements ju0, uu0, Serializable {

    /* JADX INFO: renamed from: a */
    public final gw0 f13543a;

    /* JADX INFO: renamed from: b */
    public final Class f13544b;

    /* JADX INFO: renamed from: c */
    public final String f13545c;

    /* JADX INFO: renamed from: d */
    public final boolean f13546d = false;

    /* JADX INFO: renamed from: e */
    public final int f13547e = 4;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f13548f;

    public vu0(gw0 gw0Var, Class cls, String str, int i) {
        this.f13548f = i;
        this.f13543a = gw0Var;
        this.f13544b = cls;
        this.f13545c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vu0)) {
            return false;
        }
        vu0 vu0Var = (vu0) obj;
        return this.f13546d == vu0Var.f13546d && this.f13547e == vu0Var.f13547e && this.f13543a.equals(vu0Var.f13543a) && this.f13544b.equals(vu0Var.f13544b) && this.f13545c.equals(vu0Var.f13545c);
    }

    @Override // p000.uu0
    public final int getArity() {
        return 2;
    }

    public final int hashCode() {
        return ((((li2.m5063d((((this.f13544b.hashCode() + (this.f13543a.hashCode() * 31)) * 31) - 835736433) * 31, 31, this.f13545c) + (this.f13546d ? 1231 : 1237)) * 31) + 2) * 31) + this.f13547e;
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f13548f;
        fu2 fu2Var = fu2.f4218a;
        gw0 gw0Var = this.f13543a;
        switch (i) {
            case 0:
                String str = (String) obj;
                gx2 gx2Var = (gx2) obj2;
                rt0 rt0Var = (rt0) gw0Var;
                Objects.requireNonNull(str);
                Objects.requireNonNull(gx2Var);
                rt0Var.m3527d();
                fu0.m3151u((fu0) rt0Var.f4710b).put(str, gx2Var);
                break;
            default:
                String str2 = (String) obj;
                gx2 gx2Var2 = (gx2) obj2;
                yx1 yx1Var = (yx1) gw0Var;
                Objects.requireNonNull(str2);
                Objects.requireNonNull(gx2Var2);
                yx1Var.m3527d();
                ay1.m788u((ay1) yx1Var.f4710b).put(str2, gx2Var2);
                break;
        }
        return fu2Var;
    }

    public final String toString() {
        y52.f14739a.getClass();
        return z52.m9076a(this);
    }
}

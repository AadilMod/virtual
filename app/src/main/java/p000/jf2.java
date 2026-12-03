package p000;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class jf2 extends np1 {

    /* JADX INFO: renamed from: d */
    public final zs1 f6171d;

    public jf2(jb0 jb0Var, zs1 zs1Var, uy1 uy1Var, List list) {
        super(jb0Var, uy1Var, list);
        this.f6171d = zs1Var;
    }

    @Override // p000.np1
    /* JADX INFO: renamed from: a */
    public final mk0 mo2191a(kp1 kp1Var, mk0 mk0Var, fr2 fr2Var) {
        m5673j(kp1Var);
        if (!this.f8637b.m7852a(kp1Var)) {
            return mk0Var;
        }
        HashMap mapM5671h = m5671h(fr2Var, kp1Var);
        zs1 zs1Var = new zs1(this.f6171d.m9254b());
        zs1Var.m9257g(mapM5671h);
        kp1Var.m4848a(kp1Var.f6892c, zs1Var);
        kp1Var.f6895f = 1;
        kp1Var.f6892c = gi2.f4541b;
        return null;
    }

    @Override // p000.np1
    /* JADX INFO: renamed from: b */
    public final void mo2192b(kp1 kp1Var, pp1 pp1Var) {
        m5673j(kp1Var);
        zs1 zs1Var = new zs1(this.f6171d.m9254b());
        zs1Var.m9257g(m5672i(kp1Var, pp1Var.f10434b));
        kp1Var.m4848a(pp1Var.f10433a, zs1Var);
        kp1Var.f6895f = 2;
    }

    @Override // p000.np1
    /* JADX INFO: renamed from: d */
    public final mk0 mo2193d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jf2.class == obj.getClass()) {
            jf2 jf2Var = (jf2) obj;
            if (m5668e(jf2Var) && this.f6171d.equals(jf2Var.f6171d) && this.f8638c.equals(jf2Var.f8638c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6171d.hashCode() + (m5669f() * 31);
    }

    public final String toString() {
        return "SetMutation{" + m5670g() + ", value=" + this.f6171d + "}";
    }
}

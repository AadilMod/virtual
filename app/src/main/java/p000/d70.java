package p000;

/* JADX INFO: loaded from: classes.dex */
public final class d70 extends np1 {
    @Override // p000.np1
    /* JADX INFO: renamed from: a */
    public final mk0 mo2191a(kp1 kp1Var, mk0 mk0Var, fr2 fr2Var) {
        m5673j(kp1Var);
        if (!this.f8637b.m7852a(kp1Var)) {
            return mk0Var;
        }
        kp1Var.m4849b(kp1Var.f6892c);
        kp1Var.f6895f = 1;
        kp1Var.f6892c = gi2.f4541b;
        return null;
    }

    @Override // p000.np1
    /* JADX INFO: renamed from: b */
    public final void mo2192b(kp1 kp1Var, pp1 pp1Var) {
        m5673j(kp1Var);
        iw2.m4271v(pp1Var.f10434b.isEmpty(), "Transform results received by DeleteMutation.", new Object[0]);
        kp1Var.m4849b(pp1Var.f10433a);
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
        if (obj == null || d70.class != obj.getClass()) {
            return false;
        }
        return m5668e((d70) obj);
    }

    public final int hashCode() {
        return m5669f();
    }

    public final String toString() {
        return "DeleteMutation{" + m5670g() + "}";
    }
}

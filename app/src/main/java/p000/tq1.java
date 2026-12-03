package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class tq1 {

    /* JADX INFO: renamed from: a */
    public if2 f12501a;

    /* JADX INFO: renamed from: b */
    public boolean f12502b;

    /* JADX INFO: renamed from: a */
    public final void m7579a() {
        if2 if2Var = this.f12501a;
        if (if2Var == null) {
            C0933v1.m7860g("This input is not added to any dispatcher.");
            return;
        }
        if (!this.f12502b) {
            if2Var.m4083v(this, null);
        }
        uq1 uq1Var = (uq1) if2Var.f5507c;
        ij1 ij1Var = (ij1) if2Var.f5506b;
        uq1Var.getClass();
        if (equals(uq1Var.f12941h) && -1 == uq1Var.f12940g) {
            hu1 hu1VarM7792c = uq1Var.f12939f;
            if (hu1VarM7792c == null) {
                hu1VarM7792c = uq1Var.m7792c(-1);
            }
            uq1Var.f12939f = null;
            uq1Var.f12940g = 0;
            uq1Var.f12941h = null;
            if (hu1VarM7792c == null) {
                ((mu1) ij1Var.f5621b).f8055a.run();
            } else {
                at0 at0Var = (at0) hu1VarM7792c.f5230d.f14798e;
                at0Var.m720y(true);
                if (at0Var.f986h.f14795b) {
                    at0Var.m682O();
                } else {
                    at0Var.f985g.m5468a().m7579a();
                }
            }
            rj2 rj2Var = uq1Var.f12934a;
            vq1 vq1Var = vq1.f13519A;
            rj2Var.getClass();
            rj2Var.m7039F(null, vq1Var);
        }
        this.f12502b = false;
    }

    /* JADX INFO: renamed from: b */
    public void mo3157b(boolean z) {
    }
}

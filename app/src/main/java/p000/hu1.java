package p000;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class hu1 {

    /* JADX INFO: renamed from: a */
    public final iu1 f5227a;

    /* JADX INFO: renamed from: b */
    public boolean f5228b;

    /* JADX INFO: renamed from: c */
    public if2 f5229c;

    /* JADX INFO: renamed from: d */
    public final y90 f5230d;

    /* JADX INFO: renamed from: e */
    public boolean f5231e;

    public hu1(y90 y90Var, iu1 iu1Var) {
        y90Var.getClass();
        boolean z = y90Var.f14795b;
        this.f5227a = iu1Var;
        this.f5228b = z;
        this.f5230d = y90Var;
        this.f5231e = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m3883a() {
        if2 if2Var = this.f5229c;
        if (if2Var == null || !((LinkedHashSet) if2Var.f5508d).remove(this)) {
            return;
        }
        uq1 uq1Var = (uq1) if2Var.f5507c;
        uq1Var.getClass();
        if (this == uq1Var.f12939f) {
            if (uq1Var.f12940g == -1) {
                this.f5230d.getClass();
            }
            uq1Var.f12939f = null;
            uq1Var.f12940g = 0;
            uq1Var.f12941h = null;
        }
        uq1Var.f12937d.remove(this);
        uq1Var.f12938e.remove(this);
        this.f5229c = null;
        uq1Var.m7791b();
    }

    /* JADX INFO: renamed from: b */
    public final void m3884b(boolean z) {
        uq1 uq1Var;
        this.f5231e = z;
        boolean z2 = z && this.f5230d.f14795b;
        if (this.f5228b == z2) {
            return;
        }
        this.f5228b = z2;
        if2 if2Var = this.f5229c;
        if (if2Var == null || (uq1Var = (uq1) if2Var.f5507c) == null) {
            return;
        }
        uq1Var.m7791b();
    }
}

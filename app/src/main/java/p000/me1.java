package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class me1 {

    /* JADX INFO: renamed from: a */
    public final kt1 f7738a;

    /* JADX INFO: renamed from: b */
    public boolean f7739b;

    /* JADX INFO: renamed from: c */
    public int f7740c = -1;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ lp1 f7741d;

    public me1(lp1 lp1Var, kt1 kt1Var) {
        this.f7741d = lp1Var;
        this.f7738a = kt1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m5326a(boolean z) {
        if (z == this.f7739b) {
            return;
        }
        this.f7739b = z;
        int i = z ? 1 : -1;
        lp1 lp1Var = this.f7741d;
        int i2 = lp1Var.f7391c;
        lp1Var.f7391c = i + i2;
        if (!lp1Var.f7392d) {
            lp1Var.f7392d = true;
            while (true) {
                try {
                    int i3 = lp1Var.f7391c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        lp1Var.mo5119e();
                    } else if (z3) {
                        lp1Var.mo5120f();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    lp1Var.f7392d = false;
                    throw th;
                }
            }
            lp1Var.f7392d = false;
        }
        if (this.f7739b) {
            lp1Var.m5117c(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean mo5031c(hc1 hc1Var) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo4737d();

    /* JADX INFO: renamed from: b */
    public void mo5030b() {
    }
}

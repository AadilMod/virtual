package p000;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: loaded from: classes.dex */
public final class gu1 implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ fu1 f4694a;

    public gu1(fu1 fu1Var) {
        this.f4694a = fu1Var;
    }

    public final void onBackCancelled() {
        fu1 fu1Var = this.f4694a;
        if2 if2Var = fu1Var.f12501a;
        if (if2Var == null) {
            C0933v1.m7860g("This input is not added to any dispatcher.");
            return;
        }
        if (!fu1Var.f12502b) {
            if2Var.m4083v(fu1Var, null);
        }
        uq1 uq1Var = (uq1) if2Var.f5507c;
        uq1Var.getClass();
        if (fu1Var.equals(uq1Var.f12941h) && -1 == uq1Var.f12940g) {
            hu1 hu1VarM7792c = uq1Var.f12939f;
            if (hu1VarM7792c == null) {
                hu1VarM7792c = uq1Var.m7792c(-1);
            }
            uq1Var.f12939f = null;
            uq1Var.f12940g = 0;
            uq1Var.f12941h = null;
            if (hu1VarM7792c != null) {
                hu1VarM7792c.f5230d.getClass();
            }
            rj2 rj2Var = uq1Var.f12934a;
            vq1 vq1Var = vq1.f13519A;
            rj2Var.getClass();
            rj2Var.m7039F(null, vq1Var);
        }
        fu1Var.f12502b = false;
    }

    public final void onBackInvoked() {
        this.f4694a.m7579a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        rq1 rq1VarM2450a = dy0.m2450a(backEvent);
        fu1 fu1Var = this.f4694a;
        if2 if2Var = fu1Var.f12501a;
        if (if2Var == null) {
            C0933v1.m7860g("This input is not added to any dispatcher.");
            return;
        }
        if (fu1Var.f12502b) {
            uq1 uq1Var = (uq1) if2Var.f5507c;
            uq1Var.getClass();
            if (fu1Var.equals(uq1Var.f12941h) && -1 == uq1Var.f12940g) {
                hu1 hu1VarM7792c = uq1Var.f12939f;
                if (hu1VarM7792c == null) {
                    hu1VarM7792c = uq1Var.m7792c(-1);
                }
                if (hu1VarM7792c != null) {
                    hu1VarM7792c.f5230d.getClass();
                }
                rj2 rj2Var = uq1Var.f12934a;
                wq1 wq1Var = new wq1(rq1VarM2450a);
                rj2Var.getClass();
                rj2Var.m7039F(null, wq1Var);
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        rq1 rq1VarM2450a = dy0.m2450a(backEvent);
        fu1 fu1Var = this.f4694a;
        if2 if2Var = fu1Var.f12501a;
        if (if2Var == null) {
            C0933v1.m7860g("This input is not added to any dispatcher.");
        } else {
            if (fu1Var.f12502b) {
                return;
            }
            if2Var.m4083v(fu1Var, rq1VarM2450a);
            fu1Var.f12502b = true;
        }
    }
}

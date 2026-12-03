package p000;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class w13 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ d23 f13685a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ y23 f13686b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ y23 f13687c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f13688d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ View f13689e;

    public w13(d23 d23Var, y23 y23Var, y23 y23Var2, int i, View view) {
        this.f13685a = d23Var;
        this.f13686b = y23Var;
        this.f13687c = y23Var2;
        this.f13688d = i;
        this.f13689e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        m23 g23Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        d23 d23Var = this.f13685a;
        c23 c23Var = d23Var.f2835a;
        c23Var.mo887e(animatedFraction);
        float fMo885c = c23Var.mo885c();
        PathInterpolator pathInterpolator = y13.f14682e;
        int i = Build.VERSION.SDK_INT;
        y23 y23Var = this.f13686b;
        if (i >= 36) {
            g23Var = new l23(y23Var);
        } else if (i >= 35) {
            g23Var = new k23(y23Var);
        } else if (i >= 34) {
            g23Var = new j23(y23Var);
        } else if (i >= 31) {
            g23Var = new i23(y23Var);
        } else if (i >= 30) {
            g23Var = new h23(y23Var);
        } else {
            g23Var = i >= 29 ? new g23(y23Var) : new e23(y23Var);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.f13688d & i2;
            v23 v23Var = y23Var.f14701a;
            if (i3 == 0) {
                g23Var.mo3605d(i2, v23Var.mo5527h(i2));
            } else {
                a61 a61VarMo5527h = v23Var.mo5527h(i2);
                a61 a61VarMo5527h2 = this.f13687c.f14701a.mo5527h(i2);
                float f = 1.0f - fMo885c;
                g23Var.mo3605d(i2, y23.m8715e(a61VarMo5527h, (int) (((double) ((a61VarMo5527h.f76a - a61VarMo5527h2.f76a) * f)) + 0.5d), (int) (((double) ((a61VarMo5527h.f77b - a61VarMo5527h2.f77b) * f)) + 0.5d), (int) (((double) ((a61VarMo5527h.f78c - a61VarMo5527h2.f78c) * f)) + 0.5d), (int) (((double) ((a61VarMo5527h.f79d - a61VarMo5527h2.f79d) * f)) + 0.5d)));
            }
        }
        y13.m8712h(this.f13689e, g23Var.mo2574b(), Collections.singletonList(d23Var));
    }
}

package p000;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class td0 extends zd0 {
    @Override // p000.zd0
    /* JADX INFO: renamed from: b */
    public void mo7235b(mo2 mo2Var, mo2 mo2Var2, Window window, View view, boolean z, boolean z2) {
        gf2 a33Var;
        mo2Var.getClass();
        mo2Var2.getClass();
        window.getClass();
        view.getClass();
        mb1.m5316x(window, false);
        window.setStatusBarColor(z ? mo2Var.f7955b : mo2Var.f7954a);
        window.setNavigationBarColor(z2 ? mo2Var2.f7955b : mo2Var2.f7954a);
        wz1 wz1Var = new wz1(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            a33Var = new c33(window, wz1Var);
        } else if (i >= 30) {
            a33Var = new b33(window, wz1Var);
        } else {
            a33Var = i >= 26 ? new a33(window, wz1Var) : new z23(window, wz1Var);
        }
        a33Var.mo888C(!z);
        a33Var.mo53B(!z2);
    }
}

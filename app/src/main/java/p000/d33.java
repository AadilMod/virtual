package p000;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class d33 {

    /* JADX INFO: renamed from: a */
    public final gf2 f2843a;

    public d33(Window window, View view) {
        wz1 wz1Var = new wz1(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.f2843a = new c33(window, wz1Var);
            return;
        }
        if (i >= 30) {
            this.f2843a = new b33(window, wz1Var);
        } else if (i >= 26) {
            this.f2843a = new a33(window, wz1Var);
        } else {
            this.f2843a = new z23(window, wz1Var);
        }
    }

    public d33(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f2843a = new c33(windowInsetsController, new wz1(windowInsetsController));
        } else {
            this.f2843a = new b33(windowInsetsController, new wz1(windowInsetsController));
        }
    }
}

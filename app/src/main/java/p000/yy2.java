package p000;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class yy2 {
    /* JADX INFO: renamed from: a */
    public static y23 m8986a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        y23 y23VarM8716g = y23.m8716g(rootWindowInsets, null);
        v23 v23Var = y23VarM8716g.f14701a;
        v23Var.mo5536v(y23VarM8716g);
        View rootView = view.getRootView();
        v23Var.mo5524d(rootView);
        v23Var.mo5530o(rootView);
        v23Var.mo5531p();
        return y23VarM8716g;
    }
}

package p000;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class wy2 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a */
    public y23 f14152a = null;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f14153b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ eu1 f14154c;

    public wy2(View view, eu1 eu1Var) {
        this.f14153b = view;
        this.f14154c = eu1Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        y23 y23VarM8716g = y23.m8716g(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        eu1 eu1Var = this.f14154c;
        if (i < 30) {
            xy2.m8699a(windowInsets, this.f14153b);
            if (y23VarM8716g.equals(this.f14152a)) {
                return eu1Var.mo2816r(view, y23VarM8716g).m8721f();
            }
        }
        this.f14152a = y23VarM8716g;
        y23 y23VarMo2816r = eu1Var.mo2816r(view, y23VarM8716g);
        if (i >= 30) {
            return y23VarMo2816r.m8721f();
        }
        WeakHashMap weakHashMap = fz2.f4305a;
        view.requestApplyInsets();
        return y23VarMo2816r.m8721f();
    }
}

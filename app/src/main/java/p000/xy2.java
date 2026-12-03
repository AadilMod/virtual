package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class xy2 {
    /* JADX INFO: renamed from: a */
    public static void m8699a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    /* JADX INFO: renamed from: b */
    public static y23 m8700b(View view, y23 y23Var, Rect rect) {
        WindowInsets windowInsetsM8721f = y23Var.m8721f();
        if (windowInsetsM8721f != null) {
            return y23.m8716g(view.computeSystemWindowInsets(windowInsetsM8721f, rect), view);
        }
        rect.setEmpty();
        return y23Var;
    }

    /* JADX INFO: renamed from: c */
    public static void m8701c(View view, eu1 eu1Var) {
        wy2 wy2Var = eu1Var != null ? new wy2(view, eu1Var) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, wy2Var);
        }
        if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (wy2Var != null) {
            view.setOnApplyWindowInsetsListener(wy2Var);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        }
    }
}

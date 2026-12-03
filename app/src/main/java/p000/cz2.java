package p000;

import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public abstract class cz2 {
    /* JADX INFO: renamed from: a */
    public static WindowInsets m2108a(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m2109b(View view) {
        return view.getStateDescription();
    }

    /* JADX INFO: renamed from: c */
    public static d33 m2110c(View view) {
        WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        if (windowInsetsController != null) {
            return new d33(windowInsetsController);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static void m2111d(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}

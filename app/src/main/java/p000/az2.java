package p000;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class az2 {
    /* JADX INFO: renamed from: a */
    public static CharSequence m800a(View view) {
        return view.getAccessibilityPaneTitle();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m801b(View view) {
        return view.isAccessibilityHeading();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m802c(View view) {
        return view.isScreenReaderFocusable();
    }

    /* JADX INFO: renamed from: d */
    public static void m803d(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    /* JADX INFO: renamed from: e */
    public static void m804e(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    /* JADX INFO: renamed from: f */
    public static void m805f(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}

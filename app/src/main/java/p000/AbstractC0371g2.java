package p000;

import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: g2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0371g2 {
    /* JADX INFO: renamed from: a */
    public static OnBackInvokedDispatcher m3251a(Toolbar toolbar) {
        return toolbar.findOnBackInvokedDispatcher();
    }

    /* JADX INFO: renamed from: b */
    public static PackageInfo m3252b(PackageManager packageManager, Context context) {
        return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }

    /* JADX INFO: renamed from: c */
    public static Object m3253c(Bundle bundle, String str, Class cls) {
        return bundle.getParcelable(str, cls);
    }

    /* JADX INFO: renamed from: d */
    public static String m3254d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3255e(yc0 yc0Var) {
        return yc0Var.isSelectedChildViewEnabled();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3256f(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    /* JADX INFO: renamed from: g */
    public static LocaleList m3257g(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    /* JADX INFO: renamed from: h */
    public static void m3258h(Object obj, LocaleList localeList) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }

    /* JADX INFO: renamed from: i */
    public static void m3259i(yc0 yc0Var, boolean z) {
        yc0Var.setSelectedChildViewEnabled(z);
    }

    /* JADX INFO: renamed from: j */
    public static void m3260j(Object obj, C0559l7 c0559l7) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, c0559l7);
    }

    /* JADX INFO: renamed from: k */
    public static void m3261k(Object obj, C0559l7 c0559l7) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback(c0559l7);
    }
}

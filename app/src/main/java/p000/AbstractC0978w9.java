package p000;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.WindowInsets;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: w9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0978w9 {
    /* JADX INFO: renamed from: a */
    public static void m8197a(View view, Rect rect, Rect rect2) {
        Insets systemWindowInsets = view.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(rect)).build(), rect2).getSystemWindowInsets();
        rect.set(systemWindowInsets.left, systemWindowInsets.top, systemWindowInsets.right, systemWindowInsets.bottom);
    }

    /* JADX INFO: renamed from: b */
    public static String m8198b(Context context) {
        return context.getOpPackageName();
    }

    /* JADX INFO: renamed from: c */
    public static Insets m8199c(Drawable drawable) {
        return drawable.getOpticalInsets();
    }

    /* JADX INFO: renamed from: d */
    public static Insets m8200d(int i, int i2, int i3, int i4) {
        return Insets.of(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: e */
    public static void m8201e(Resources.Theme theme) {
        theme.rebase();
    }

    /* JADX INFO: renamed from: f */
    public static final void m8202f(Activity activity, sz1.C0856a c0856a) {
        activity.registerActivityLifecycleCallbacks(c0856a);
    }

    /* JADX INFO: renamed from: g */
    public static void m8203g(Notification.Builder builder, boolean z) {
        builder.setAllowSystemGeneratedContextualActions(z);
    }

    /* JADX INFO: renamed from: h */
    public static void m8204h(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    /* JADX INFO: renamed from: i */
    public static void m8205i(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    /* JADX INFO: renamed from: j */
    public static void m8206j(C0061b8 c0061b8, Rect rect) {
        c0061b8.setEpicenterBounds(rect);
    }

    /* JADX INFO: renamed from: k */
    public static void m8207k(C0061b8 c0061b8) {
        c0061b8.setIsClippedToScreen(true);
    }

    /* JADX INFO: renamed from: l */
    public static void m8208l(PopupWindow popupWindow) {
        popupWindow.setTouchModal(false);
    }
}

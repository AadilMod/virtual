package p000;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/* JADX INFO: renamed from: m6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0595m6 {
    /* JADX INFO: renamed from: a */
    public static Notification.Builder m5233a(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    /* JADX INFO: renamed from: b */
    public static Icon m5234b(Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    /* JADX INFO: renamed from: c */
    public static float m5235c(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    /* JADX INFO: renamed from: d */
    public static float m5236d(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    /* JADX INFO: renamed from: e */
    public static TextClassifier m5237e(TextView textView) {
        TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5238f(File file, File file2) {
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m5239g(Window.Callback callback, boolean z) {
        callback.onPointerCaptureChanged(z);
    }

    /* JADX INFO: renamed from: h */
    public static Intent m5240h(Context context, rn2 rn2Var, IntentFilter intentFilter) {
        return context.registerReceiver(rn2Var, intentFilter, null, null, 0);
    }

    /* JADX INFO: renamed from: i */
    public static Intent m5241i(Context context, rn2 rn2Var, IntentFilter intentFilter) {
        return context.registerReceiver(rn2Var, intentFilter, null, null, 2);
    }

    /* JADX INFO: renamed from: j */
    public static void m5242j(MenuItem menuItem, char c, int i) {
        menuItem.setAlphabeticShortcut(c, i);
    }

    /* JADX INFO: renamed from: k */
    public static void m5243k(Notification.Builder builder) {
        builder.setBadgeIconType(0);
    }

    /* JADX INFO: renamed from: l */
    public static void m5244l(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: m */
    public static void m5245m(Notification.Builder builder) {
        builder.setGroupAlertBehavior(0);
    }

    /* JADX INFO: renamed from: n */
    public static void m5246n(MenuItem menuItem, ColorStateList colorStateList) {
        menuItem.setIconTintList(colorStateList);
    }

    /* JADX INFO: renamed from: o */
    public static void m5247o(MenuItem menuItem, PorterDuff.Mode mode) {
        menuItem.setIconTintMode(mode);
    }

    /* JADX INFO: renamed from: p */
    public static void m5248p(MenuItem menuItem, char c, int i) {
        menuItem.setNumericShortcut(c, i);
    }

    /* JADX INFO: renamed from: q */
    public static void m5249q(Notification.Builder builder) {
        builder.setSettingsText(null);
    }

    /* JADX INFO: renamed from: r */
    public static void m5250r(Notification.Builder builder) {
        builder.setShortcutId(null);
    }

    /* JADX INFO: renamed from: s */
    public static void m5251s(Notification.Builder builder) {
        builder.setTimeoutAfter(0L);
    }

    /* JADX INFO: renamed from: t */
    public static void m5252t(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setTooltipText(charSequence);
    }

    /* JADX INFO: renamed from: u */
    public static void m5253u(View view, CharSequence charSequence) {
        view.setTooltipText(charSequence);
    }
}

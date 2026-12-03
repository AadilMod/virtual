package p000;

import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Typeface;
import android.graphics.drawable.Icon;
import android.icu.text.DecimalFormatSymbols;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.PrecomputedText;
import android.view.DisplayCutout;
import android.view.ViewConfiguration;
import android.widget.TextView;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: v8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0940v8 {
    /* JADX INFO: renamed from: a */
    public static Typeface m7921a(Typeface typeface, int i, boolean z) {
        return Typeface.create(typeface, i, z);
    }

    /* JADX INFO: renamed from: b */
    public static Handler m7922b(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* JADX INFO: renamed from: c */
    public static String[] m7923c(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    /* JADX INFO: renamed from: d */
    public static long m7924d(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    /* JADX INFO: renamed from: e */
    public static Executor m7925e(Context context) {
        return context.getMainExecutor();
    }

    /* JADX INFO: renamed from: f */
    public static int m7926f(Object obj) {
        return ((Icon) obj).getResId();
    }

    /* JADX INFO: renamed from: g */
    public static String m7927g(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    /* JADX INFO: renamed from: h */
    public static int m7928h(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    /* JADX INFO: renamed from: i */
    public static int m7929i(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    /* JADX INFO: renamed from: j */
    public static int m7930j(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    /* JADX INFO: renamed from: k */
    public static int m7931k(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    /* JADX INFO: renamed from: l */
    public static int m7932l(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHoverSlop();
    }

    /* JADX INFO: renamed from: m */
    public static PrecomputedText.Params m7933m(C0098c9 c0098c9) {
        return c0098c9.getTextMetricsParams();
    }

    /* JADX INFO: renamed from: n */
    public static int m7934n(Object obj) {
        return ((Icon) obj).getType();
    }

    /* JADX INFO: renamed from: o */
    public static Uri m7935o(Object obj) {
        return ((Icon) obj).getUri();
    }

    /* JADX INFO: renamed from: p */
    public static void m7936p(TextView textView, int i) {
        textView.setFirstBaselineToTopHeight(i);
    }

    /* JADX INFO: renamed from: q */
    public static void m7937q(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m7938r(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }
}

package p000;

import android.app.ApplicationExitInfo;
import android.graphics.Insets;
import android.util.CloseGuard;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: b2 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0055b2 {
    /* JADX INFO: renamed from: d */
    public static /* bridge */ /* synthetic */ ApplicationExitInfo m853d(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ CloseGuard m855f() {
        return new CloseGuard();
    }

    /* JADX INFO: renamed from: g */
    public static /* bridge */ /* synthetic */ CloseGuard m856g(Object obj) {
        return (CloseGuard) obj;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ WindowInsetsAnimation.Bounds m857h(Insets insets, Insets insets2) {
        return new WindowInsetsAnimation.Bounds(insets, insets2);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ WindowInsetsAnimation m858i(int i, Interpolator interpolator, long j) {
        return new WindowInsetsAnimation(i, interpolator, j);
    }
}

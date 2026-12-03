package p000;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: e6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0301e6 {

    /* JADX INFO: renamed from: a */
    public static final LinearInterpolator f3342a = new LinearInterpolator();

    /* JADX INFO: renamed from: b */
    public static final jj0 f3343b = new jj0(1);

    /* JADX INFO: renamed from: c */
    public static final jj0 f3344c = new jj0(0);

    /* JADX INFO: renamed from: d */
    public static final jj0 f3345d = new jj0(jj0.f6224e);

    static {
        new DecelerateInterpolator();
    }

    /* JADX INFO: renamed from: a */
    public static float m2597a(float f, float f2, float f3) {
        return ((f2 - f) * f3) + f;
    }

    /* JADX INFO: renamed from: b */
    public static float m2598b(float f, float f2, float f3, float f4, float f5) {
        if (f5 <= f3) {
            return f;
        }
        return f5 >= f4 ? f2 : m2597a(f, f2, (f5 - f3) / (f4 - f3));
    }

    /* JADX INFO: renamed from: c */
    public static int m2599c(int i, float f, int i2) {
        return Math.round(f * (i2 - i)) + i;
    }
}

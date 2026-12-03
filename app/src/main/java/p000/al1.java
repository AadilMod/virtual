package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class al1 {

    /* JADX INFO: renamed from: e */
    public static final int f324e;

    /* JADX INFO: renamed from: a */
    public final Context f325a;

    /* JADX INFO: renamed from: b */
    public final ActivityManager f326b;

    /* JADX INFO: renamed from: c */
    public final my0 f327c;

    /* JADX INFO: renamed from: d */
    public final float f328d;

    static {
        f324e = Build.VERSION.SDK_INT < 26 ? 4 : 1;
    }

    public al1(Context context) {
        this.f328d = f324e;
        this.f325a = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f326b = activityManager;
        this.f327c = new my0(context.getResources().getDisplayMetrics(), 23);
        if (Build.VERSION.SDK_INT < 26 || !activityManager.isLowRamDevice()) {
            return;
        }
        this.f328d = 0.0f;
    }
}

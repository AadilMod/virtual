package p000;

import android.content.res.Resources;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: ys */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1071ys {

    /* JADX INFO: renamed from: a */
    public static final AtomicInteger f15108a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX INFO: renamed from: a */
    public static boolean m8940a(Resources resources, int i) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!AbstractC1081z1.m9019x(resources.getDrawable(i, null))) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i + ", treating it as an invalid icon");
            return false;
        }
    }
}

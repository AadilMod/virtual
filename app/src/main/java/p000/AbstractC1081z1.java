package p000;

import android.app.NotificationChannel;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import java.time.Instant;

/* JADX INFO: renamed from: z1 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1081z1 {
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ NotificationChannel m8999d(String str) {
        return new NotificationChannel("fcm_fallback_notification_channel", str, 3);
    }

    /* JADX INFO: renamed from: m */
    public static /* bridge */ /* synthetic */ Class m9008m() {
        return Instant.class;
    }

    /* JADX INFO: renamed from: o */
    public static /* bridge */ /* synthetic */ Instant m9010o(Object obj) {
        return (Instant) obj;
    }

    /* JADX INFO: renamed from: x */
    public static /* bridge */ /* synthetic */ boolean m9019x(Drawable drawable) {
        return drawable instanceof AdaptiveIconDrawable;
    }

    /* JADX INFO: renamed from: z */
    public static /* bridge */ /* synthetic */ boolean m9021z(Object obj) {
        return obj instanceof Instant;
    }
}

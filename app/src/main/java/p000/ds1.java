package p000;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
public final class ds1 extends oe3 {

    /* JADX INFO: renamed from: b */
    public CharSequence f3164b;

    @Override // p000.oe3
    /* JADX INFO: renamed from: a */
    public final void mo1880a(if2 if2Var) {
        new Notification.BigTextStyle((Notification.Builder) if2Var.f5507c).setBigContentTitle(null).bigText(this.f3164b);
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: i */
    public final String mo1881i() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}

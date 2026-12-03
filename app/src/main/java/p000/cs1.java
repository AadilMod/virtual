package p000;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public final class cs1 extends oe3 {

    /* JADX INFO: renamed from: b */
    public IconCompat f2554b;

    /* JADX INFO: renamed from: c */
    public IconCompat f2555c;

    /* JADX INFO: renamed from: d */
    public boolean f2556d;

    @Override // p000.oe3
    /* JADX INFO: renamed from: a */
    public final void mo1880a(if2 if2Var) {
        Bitmap bitmapM385a;
        Notification.Builder builder = (Notification.Builder) if2Var.f5507c;
        Context context = (Context) if2Var.f5506b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(null);
        IconCompat iconCompat = this.f2554b;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                bs1.m1191a(bigContentTitle, iconCompat.m390f(context));
            } else if (iconCompat.m388d() == 1) {
                IconCompat iconCompat2 = this.f2554b;
                int i = iconCompat2.f644a;
                if (i == -1) {
                    Object obj = iconCompat2.f645b;
                    bitmapM385a = obj instanceof Bitmap ? (Bitmap) obj : null;
                } else if (i == 1) {
                    bitmapM385a = (Bitmap) iconCompat2.f645b;
                } else {
                    if (i != 5) {
                        qm0.m6794d(iconCompat2, "called getBitmap() on ");
                        return;
                    }
                    bitmapM385a = IconCompat.m385a((Bitmap) iconCompat2.f645b, true);
                }
                bigContentTitle = bigContentTitle.bigPicture(bitmapM385a);
            }
        }
        if (this.f2556d) {
            IconCompat iconCompat3 = this.f2555c;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                bigContentTitle.bigLargeIcon(iconCompat3.m390f(context));
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            bs1.m1193c(bigContentTitle, false);
            bs1.m1192b(bigContentTitle, null);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: i */
    public final String mo1881i() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}

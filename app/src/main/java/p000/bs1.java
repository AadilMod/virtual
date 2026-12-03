package p000;

import android.app.Notification;
import android.graphics.drawable.Icon;

/* JADX INFO: loaded from: classes.dex */
public abstract class bs1 {
    /* JADX INFO: renamed from: a */
    public static void m1191a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
        bigPictureStyle.bigPicture(icon);
    }

    /* JADX INFO: renamed from: b */
    public static void m1192b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
        bigPictureStyle.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: c */
    public static void m1193c(Notification.BigPictureStyle bigPictureStyle, boolean z) {
        bigPictureStyle.showBigPictureWhenCollapsed(z);
    }
}

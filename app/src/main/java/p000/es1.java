package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.aadil.virtual.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class es1 {

    /* JADX INFO: renamed from: a */
    public final Context f3644a;

    /* JADX INFO: renamed from: e */
    public CharSequence f3648e;

    /* JADX INFO: renamed from: f */
    public CharSequence f3649f;

    /* JADX INFO: renamed from: g */
    public PendingIntent f3650g;

    /* JADX INFO: renamed from: h */
    public IconCompat f3651h;

    /* JADX INFO: renamed from: i */
    public int f3652i;

    /* JADX INFO: renamed from: j */
    public int f3653j;

    /* JADX INFO: renamed from: l */
    public oe3 f3655l;

    /* JADX INFO: renamed from: n */
    public Bundle f3657n;

    /* JADX INFO: renamed from: q */
    public String f3660q;

    /* JADX INFO: renamed from: r */
    public final boolean f3661r;

    /* JADX INFO: renamed from: s */
    public final Notification f3662s;

    /* JADX INFO: renamed from: t */
    public final ArrayList f3663t;

    /* JADX INFO: renamed from: b */
    public final ArrayList f3645b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f3646c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f3647d = new ArrayList();

    /* JADX INFO: renamed from: k */
    public boolean f3654k = true;

    /* JADX INFO: renamed from: m */
    public boolean f3656m = false;

    /* JADX INFO: renamed from: o */
    public int f3658o = 0;

    /* JADX INFO: renamed from: p */
    public int f3659p = 0;

    public es1(Context context, String str) {
        Notification notification = new Notification();
        this.f3662s = notification;
        this.f3644a = context;
        this.f3660q = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f3653j = 0;
        this.f3663t = new ArrayList();
        this.f3661r = true;
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m2799b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* JADX INFO: renamed from: a */
    public final Notification m2800a() {
        Bundle bundle;
        if2 if2Var = new if2(this);
        es1 es1Var = (es1) if2Var.f5508d;
        oe3 oe3Var = es1Var.f3655l;
        if (oe3Var != null) {
            oe3Var.mo1880a(if2Var);
        }
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) if2Var.f5507c;
        Notification notificationBuild = i >= 26 ? builder.build() : builder.build();
        if (oe3Var != null) {
            es1Var.f3655l.getClass();
        }
        if (oe3Var != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", oe3Var.mo1881i());
        }
        return notificationBuild;
    }

    /* JADX INFO: renamed from: c */
    public final void m2801c(boolean z) {
        Notification notification = this.f3662s;
        if (z) {
            notification.flags |= 16;
        } else {
            notification.flags &= -17;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2802d(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f3644a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f643k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f645b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f3651h = iconCompat;
    }

    /* JADX INFO: renamed from: e */
    public final void m2803e(oe3 oe3Var) {
        if (this.f3655l != oe3Var) {
            this.f3655l = oe3Var;
            if (((es1) oe3Var.f8967a) != this) {
                oe3Var.f8967a = this;
                m2803e(oe3Var);
            }
        }
    }
}

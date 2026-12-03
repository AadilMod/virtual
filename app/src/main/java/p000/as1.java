package p000;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class as1 {

    /* JADX INFO: renamed from: a */
    public final Bundle f951a;

    /* JADX INFO: renamed from: b */
    public IconCompat f952b;

    /* JADX INFO: renamed from: c */
    public final boolean f953c;

    /* JADX INFO: renamed from: d */
    public final boolean f954d;

    /* JADX INFO: renamed from: e */
    public final int f955e;

    /* JADX INFO: renamed from: f */
    public final CharSequence f956f;

    /* JADX INFO: renamed from: g */
    public final PendingIntent f957g;

    public as1(String str, PendingIntent pendingIntent) {
        IconCompat iconCompatM386b = IconCompat.m386b(R.drawable.common_full_open_on_phone);
        Bundle bundle = new Bundle();
        this.f954d = true;
        this.f952b = iconCompatM386b;
        if (iconCompatM386b != null && iconCompatM386b.m388d() == 2) {
            this.f955e = iconCompatM386b.m387c();
        }
        this.f956f = es1.m2799b(str);
        this.f957g = pendingIntent;
        this.f951a = bundle;
        this.f953c = true;
        this.f954d = true;
    }
}

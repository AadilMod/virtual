package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class q70 {

    /* JADX INFO: renamed from: a */
    public final String f10789a;

    /* JADX INFO: renamed from: b */
    public final String f10790b;

    public q70(my0 my0Var) {
        this.f10789a = my0Var.m5485E("gcm.n.title");
        my0Var.m5482B("gcm.n.title");
        Object[] objArrM5481A = my0Var.m5481A("gcm.n.title");
        if (objArrM5481A != null) {
            String[] strArr = new String[objArrM5481A.length];
            for (int i = 0; i < objArrM5481A.length; i++) {
                strArr[i] = String.valueOf(objArrM5481A[i]);
            }
        }
        this.f10790b = my0Var.m5485E("gcm.n.body");
        my0Var.m5482B("gcm.n.body");
        Object[] objArrM5481A2 = my0Var.m5481A("gcm.n.body");
        if (objArrM5481A2 != null) {
            String[] strArr2 = new String[objArrM5481A2.length];
            for (int i2 = 0; i2 < objArrM5481A2.length; i2++) {
                strArr2[i2] = String.valueOf(objArrM5481A2[i2]);
            }
        }
        my0Var.m5485E("gcm.n.icon");
        if (TextUtils.isEmpty(my0Var.m5485E("gcm.n.sound2"))) {
            my0Var.m5485E("gcm.n.sound");
        }
        my0Var.m5485E("gcm.n.tag");
        my0Var.m5485E("gcm.n.color");
        my0Var.m5485E("gcm.n.click_action");
        my0Var.m5485E("gcm.n.android_channel_id");
        String strM5485E = my0Var.m5485E("gcm.n.link_android");
        strM5485E = TextUtils.isEmpty(strM5485E) ? my0Var.m5485E("gcm.n.link") : strM5485E;
        if (!TextUtils.isEmpty(strM5485E)) {
            Uri.parse(strM5485E);
        }
        my0Var.m5485E("gcm.n.image");
        my0Var.m5485E("gcm.n.ticker");
        my0Var.m5504x("gcm.n.notification_priority");
        my0Var.m5504x("gcm.n.visibility");
        my0Var.m5504x("gcm.n.notification_count");
        my0Var.m5503w("gcm.n.sticky");
        my0Var.m5503w("gcm.n.local_only");
        my0Var.m5503w("gcm.n.default_sound");
        my0Var.m5503w("gcm.n.default_vibrate_timings");
        my0Var.m5503w("gcm.n.default_light_settings");
        my0Var.m5483C();
        my0Var.m5506z();
        my0Var.m5486F();
    }

    public q70(String str) {
        this.f10789a = "LibraryVersion";
        this.f10790b = (str == null || str.length() <= 0) ? null : str;
    }

    public q70(String str, String str2) {
        str.getClass();
        this.f10789a = str;
        this.f10790b = str2;
    }

    public q70(Context context, String str) {
        do0.m2306i(context);
        do0.m2304g(str);
        this.f10789a = str;
        try {
            byte[] bArrM2462m = dy0.m2462m(context, str);
            if (bArrM2462m == null) {
                Log.e("FBA-PackageInfo", "single cert required: ".concat(String.valueOf(str)));
                this.f10790b = null;
            } else {
                this.f10790b = by0.m1240e(bArrM2462m);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("FBA-PackageInfo", "no pkg: ".concat(String.valueOf(str)));
            this.f10790b = null;
        }
    }
}

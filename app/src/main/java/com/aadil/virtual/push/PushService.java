package com.aadil.virtual.push;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.aadil.virtual.R;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;
import p000.AbstractC0617ms;
import p000.C0661nz;
import p000.C0942va;
import p000.al2;
import p000.bo0;
import p000.ds1;
import p000.es1;
import p000.hl0;
import p000.il2;
import p000.js1;
import p000.ms1;
import p000.my0;
import p000.ns1;
import p000.q70;
import p000.t12;
import p000.u12;
import p000.vy0;
import p000.xk1;
import p000.z62;

/* JADX INFO: loaded from: classes.dex */
public final class PushService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    /* JADX INFO: renamed from: c */
    public final void mo1473c(z62 z62Var) {
        File file = C0661nz.f8742a;
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        C0661nz.m5728e(applicationContext);
        try {
            m1475e(z62Var);
        } catch (Throwable th) {
            File file2 = C0661nz.f8742a;
            File file3 = C0661nz.f8742a;
            if (file3 == null) {
                return;
            }
            C0661nz.m5721S(file3, "PUSH", "Could not show a push message", th);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    /* JADX INFO: renamed from: d */
    public final void mo1474d(String str) {
        str.getClass();
        File file = C0661nz.f8742a;
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        C0661nz.m5728e(applicationContext);
        File file2 = C0661nz.f8742a;
        if (file2 != null) {
            C0661nz.m5721S(file2, "PUSH", "FCM token refreshed, topics are being subscribed again", null);
        }
        try {
            Context applicationContext2 = getApplicationContext();
            applicationContext2.getClass();
            xk1.m8605w(applicationContext2);
        } catch (Throwable th) {
            File file3 = C0661nz.f8742a;
            File file4 = C0661nz.f8742a;
            if (file4 == null) {
                return;
            }
            C0661nz.m5721S(file4, "PUSH", "Could not resubscribe after a new token", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0090 A[PHI: r2
      0x0090: PHI (r2v4 java.lang.String) = (r2v3 java.lang.String), (r2v24 java.lang.String) binds: [B:22:0x006a, B:32:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca A[PHI: r2
      0x00ca: PHI (r2v8 java.lang.String) = (r2v7 java.lang.String), (r2v16 java.lang.String), (r2v19 java.lang.String) binds: [B:36:0x0099, B:38:0x00a3, B:48:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: e */
    public final void m1475e(z62 z62Var) {
        String str;
        String str2;
        if (z62Var.f15273b == null) {
            Bundle bundle = z62Var.f15272a;
            C0942va c0942va = new C0942va(0);
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj instanceof String) {
                    String str4 = (String) obj;
                    if (!str3.startsWith("google.") && !str3.startsWith("gcm.") && !str3.equals("from") && !str3.equals("message_type") && !str3.equals("collapse_key")) {
                        c0942va.put(str3, str4);
                    }
                }
            }
            z62Var.f15273b = c0942va;
        }
        HashMap map = new HashMap(z62Var.f15273b);
        String str5 = (String) map.get("title");
        if (str5 == null) {
            Bundle bundle2 = z62Var.f15272a;
            if (z62Var.f15274c == null && my0.m5479G(bundle2)) {
                z62Var.f15274c = new q70(new my0(bundle2));
            }
            q70 q70Var = z62Var.f15274c;
            str5 = q70Var != null ? q70Var.f10789a : null;
            if (str5 == null) {
                str = "";
            } else {
                str = str5;
            }
        } else {
            str = str5;
        }
        String str6 = (String) map.get("message");
        if (str6 == null && (str6 = (String) map.get("body")) == null) {
            Bundle bundle3 = z62Var.f15272a;
            if (z62Var.f15274c == null && my0.m5479G(bundle3)) {
                z62Var.f15274c = new q70(new my0(bundle3));
            }
            q70 q70Var2 = z62Var.f15274c;
            str6 = q70Var2 != null ? q70Var2.f10790b : null;
            if (str6 == null) {
                str2 = "";
            } else {
                str2 = str6;
            }
        } else {
            str2 = str6;
        }
        if (al2.m260O(str) && al2.m260O(str2)) {
            File file = C0661nz.f8742a;
            String strM3742g = hl0.m3742g("Push message ignored: no title and no text (data keys: ", AbstractC0617ms.m5431Q(map.keySet(), null, null, null, null, 63), ")");
            File file2 = C0661nz.f8742a;
            if (file2 == null) {
                return;
            }
            C0661nz.m5721S(file2, "PUSH", strM3742g, null);
            return;
        }
        String str7 = (String) map.get("url");
        String str8 = str7 == null ? "" : str7;
        String str9 = (String) map.get("button");
        String str10 = str9 == null ? "" : str9;
        u12 u12Var = new u12(0, str, str2, str8, str10);
        if (!il2.m4149C((String) map.get("mode"), "dialog")) {
            m1476f(str, str2);
            return;
        }
        Handler handler = t12.f12197a;
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        WeakReference weakReference = t12.f12198b;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            applicationContext.getApplicationContext().getSharedPreferences("push_dialog", 0).edit().putString("pending", new JSONObject().put("t", str).put("m", str2).put("u", str8).put("b", str10).toString()).apply();
            m1476f(str, str2);
        } else {
            t12.f12197a.post(new bo0(11, activity, u12Var));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1476f(String str, String str2) {
        Context applicationContext = getApplicationContext();
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && applicationContext.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            File file = C0661nz.f8742a;
            File file2 = C0661nz.f8742a;
            if (file2 == null) {
                return;
            }
            C0661nz.m5721S(file2, "PUSH", "Notification not shown: notification permission is off", null);
            return;
        }
        Object systemService = applicationContext.getSystemService("notification");
        systemService.getClass();
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (i >= 26 && notificationManager.getNotificationChannel("general") == null) {
            vy0.m8106r();
            notificationManager.createNotificationChannel(vy0.m8089a());
        }
        PendingIntent activity = PendingIntent.getActivity(applicationContext, 0, applicationContext.getPackageManager().getLaunchIntentForPackage(applicationContext.getPackageName()), 201326592);
        es1 es1Var = new es1(applicationContext, "general");
        es1Var.f3662s.icon = R.drawable.ic_stat_notification;
        if (al2.m260O(str)) {
            str = "Aadil Virtual";
        }
        es1Var.f3648e = es1.m2799b(str);
        es1Var.f3649f = es1.m2799b(str2);
        ds1 ds1Var = new ds1();
        ds1Var.f3164b = es1.m2799b(str2);
        es1Var.m2803e(ds1Var);
        es1Var.m2801c(true);
        es1Var.f3650g = activity;
        Notification notificationM2800a = es1Var.m2800a();
        notificationM2800a.getClass();
        ns1 ns1Var = new ns1(applicationContext);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() & 2147483647L);
        Bundle bundle = notificationM2800a.extras;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            ns1Var.f8673a.notify(null, iCurrentTimeMillis, notificationM2800a);
            return;
        }
        js1 js1Var = new js1(applicationContext.getPackageName(), iCurrentTimeMillis, notificationM2800a);
        synchronized (ns1.f8671e) {
            try {
                if (ns1.f8672f == null) {
                    ns1.f8672f = new ms1(applicationContext.getApplicationContext());
                }
                ns1.f8672f.f8004b.obtainMessage(0, js1Var).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
        ns1Var.f8673a.cancel(null, iCurrentTimeMillis);
    }
}

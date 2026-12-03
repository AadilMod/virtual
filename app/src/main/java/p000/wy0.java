package p000;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes.dex */
public final class wy0 extends xy0 {

    /* JADX INFO: renamed from: d */
    public static final Object f14148d = new Object();

    /* JADX INFO: renamed from: e */
    public static final wy0 f14149e = new wy0();

    /* JADX INFO: renamed from: c */
    public b73 f14150c;

    /* JADX INFO: renamed from: e */
    public static AlertDialog m8406e(Activity activity, int i, n63 n63Var, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(m63.m5260b(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i == 1) {
            string = resources.getString(com.aadil.virtual.R.string.common_google_play_services_install_button);
        } else if (i != 2) {
            string = i != 3 ? resources.getString(R.string.ok) : resources.getString(com.aadil.virtual.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.aadil.virtual.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, n63Var);
        }
        String strM5259a = m63.m5259a(activity, i);
        if (strM5259a != null) {
            builder.setTitle(strM5259a);
        }
        Log.w("GoogleApiAvailability", hl0.m3740e(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    /* JADX INFO: renamed from: h */
    public static void m8407h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ks0) {
                at0 at0VarM4864n = ((ks0) activity).m4864n();
                xm2 xm2Var = new xm2();
                do0.m2307j(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                xm2Var.f14510s0 = alertDialog;
                if (onCancelListener != null) {
                    xm2Var.f14511t0 = onCancelListener;
                }
                xm2Var.f1208p0 = false;
                xm2Var.f1209q0 = true;
                at0VarM4864n.getClass();
                C0641nf c0641nf = new C0641nf(at0VarM4864n);
                c0641nf.f8428p = true;
                c0641nf.m5617e(0, xm2Var, str);
                c0641nf.m5616d(false);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        pg0 pg0Var = new pg0();
        do0.m2307j(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        pg0Var.f10310a = alertDialog;
        if (onCancelListener != null) {
            pg0Var.f10311b = onCancelListener;
        }
        pg0Var.show(fragmentManager, str);
    }

    @Override // p000.xy0
    /* JADX INFO: renamed from: b */
    public final int mo8408b(Context context) {
        return m8698c(context, xy0.f14628a);
    }

    /* JADX INFO: renamed from: d */
    public final void m8409d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogM8406e = m8406e(googleApiActivity, i, new n63(super.m8697a(i, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogM8406e == null) {
            return;
        }
        m8407h(googleApiActivity, alertDialogM8406e, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    /* JADX INFO: renamed from: f */
    public final void m8410f(Activity activity, dc1 dc1Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogM8406e = m8406e(activity, i, new n63(super.m8697a(i, activity, "d"), dc1Var, 1), onCancelListener);
        if (alertDialogM8406e == null) {
            return;
        }
        m8407h(activity, alertDialogM8406e, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    /* JADX INFO: renamed from: g */
    public final void m8411g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", li2.m5066g("GMS core API Availability. ConnectionResult=", i, ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new g63(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strM5263e = i == 6 ? m63.m5263e(context, "common_google_play_services_resolution_required_title") : m63.m5259a(context, i);
        if (strM5263e == null) {
            strM5263e = context.getResources().getString(com.aadil.virtual.R.string.common_google_play_services_notification_ticker);
        }
        String strM5262d = (i == 6 || i == 19) ? m63.m5262d(context, "common_google_play_services_resolution_required_text", m63.m5261c(context)) : m63.m5260b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        do0.m2306i(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        es1 es1Var = new es1(context, null);
        es1Var.f3656m = true;
        es1Var.m2801c(true);
        es1Var.f3648e = es1.m2799b(strM5263e);
        ds1 ds1Var = new ds1();
        ds1Var.f3164b = es1.m2799b(strM5262d);
        es1Var.m2803e(ds1Var);
        PackageManager packageManager = context.getPackageManager();
        if (e20.f3299f == null) {
            e20.f3299f = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        boolean zBooleanValue = e20.f3299f.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (zBooleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            es1Var.f3662s.icon = i3;
            es1Var.f3653j = 2;
            if (e20.m2510C(context)) {
                es1Var.f3645b.add(new as1(resources.getString(com.aadil.virtual.R.string.common_open_on_phone), pendingIntent));
            } else {
                es1Var.f3650g = pendingIntent;
            }
        } else {
            es1Var.f3662s.icon = R.drawable.stat_sys_warning;
            es1Var.f3662s.tickerText = es1.m2799b(resources.getString(com.aadil.virtual.R.string.common_google_play_services_notification_ticker));
            es1Var.f3662s.when = System.currentTimeMillis();
            es1Var.f3650g = pendingIntent;
            es1Var.f3649f = es1.m2799b(strM5262d);
        }
        if (e20.m2509B()) {
            if (!e20.m2509B()) {
                throw new IllegalStateException();
            }
            synchronized (f14148d) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(com.aadil.virtual.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(vy0.m8091c(string));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            es1Var.f3660q = "com.google.android.gms.availability";
        }
        Notification notificationM2800a = es1Var.m2800a();
        if (i == 1 || i == 2 || i == 3) {
            tz0.f12575a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationM2800a);
    }
}

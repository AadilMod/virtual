package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class h12 {

    /* JADX INFO: renamed from: a */
    public static final xy0 f4776a = xy0.f14629b;

    /* JADX INFO: renamed from: b */
    public static final Object f4777b = new Object();

    /* JADX INFO: renamed from: c */
    public static Method f4778c = null;

    /* JADX INFO: renamed from: d */
    public static boolean f4779d = false;

    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4 A[Catch: all -> 0x0064, TryCatch #1 {, blocks: (B:12:0x0054, B:15:0x005b, B:22:0x007c, B:23:0x0081, B:20:0x0068, B:25:0x0083, B:27:0x0088, B:33:0x0094, B:35:0x0098, B:38:0x00d4, B:41:0x00e4, B:42:0x00e9, B:44:0x00eb, B:45:0x00f7), top: B:50:0x0054, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb A[Catch: all -> 0x0064, TryCatch #1 {, blocks: (B:12:0x0054, B:15:0x005b, B:22:0x007c, B:23:0x0081, B:20:0x0068, B:25:0x0083, B:27:0x0088, B:33:0x0094, B:35:0x0098, B:38:0x00d4, B:41:0x00e4, B:42:0x00e9, B:44:0x00eb, B:45:0x00f7), top: B:50:0x0054, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static void m3591a(Context context) {
        boolean z;
        Context contextCreatePackageContext;
        Context context2;
        do0.m2307j(context, "Context must not be null");
        f4776a.getClass();
        int i = tz0.f12579e;
        xy0 xy0Var = xy0.f14629b;
        int iM8698c = xy0Var.m8698c(context, 11925000);
        if (iM8698c != 0) {
            Intent intentM8697a = xy0Var.m8697a(iM8698c, context, "e");
            StringBuilder sb = new StringBuilder(String.valueOf(iM8698c).length() + 46);
            sb.append("GooglePlayServices not available due to error ");
            sb.append(iM8698c);
            Log.e("GooglePlayServicesUtil", sb.toString());
            if (intentM8697a != null) {
                throw new sz0("Google Play Services not available");
            }
            throw new rz0();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (f4777b) {
            Context context3 = null;
            if (f4779d) {
                z = f4779d;
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                if (contextCreatePackageContext != null) {
                    f4779d = true;
                    if (!z) {
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        ClassLoader classLoader = contextCreatePackageContext.getClassLoader();
                        sy2 sy2Var = new sy2(23, Context.class, context);
                        Class cls = Long.TYPE;
                        v41.m7877C(classLoader.loadClass("com.google.android.gms.common.security.ProviderInstallerImpl"), "reportRequestStats2", sy2Var, new sj3(23, cls, Long.valueOf(jUptimeMillis)), new sj3(23, cls, Long.valueOf(jUptimeMillis2)));
                    }
                    context3 = contextCreatePackageContext;
                }
                if (context3 != null) {
                    m3592b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
                    return;
                } else {
                    Log.e("ProviderInstaller", "Failed to get remote context");
                    throw new rz0();
                }
            }
            try {
                context2 = od0.m5847b(context, od0.f8941b).f8952a;
            } catch (ld0 e) {
                Log.w("ProviderInstaller", "Failed to load providerinstaller module: ".concat(String.valueOf(e.getMessage())));
                context2 = null;
            }
            if (context2 != null) {
                m3592b(context2, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
                return;
            }
            z = f4779d;
            try {
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                contextCreatePackageContext = null;
            }
            if (contextCreatePackageContext != null) {
                f4779d = true;
                if (!z) {
                    try {
                        long jUptimeMillis3 = SystemClock.uptimeMillis();
                        ClassLoader classLoader2 = contextCreatePackageContext.getClassLoader();
                        sy2 sy2Var2 = new sy2(23, Context.class, context);
                        Class cls2 = Long.TYPE;
                        v41.m7877C(classLoader2.loadClass("com.google.android.gms.common.security.ProviderInstallerImpl"), "reportRequestStats2", sy2Var2, new sj3(23, cls2, Long.valueOf(jUptimeMillis)), new sj3(23, cls2, Long.valueOf(jUptimeMillis3)));
                    } catch (Exception e2) {
                        Log.w("ProviderInstaller", "Failed to report request stats: ".concat(e2.toString()));
                    }
                }
                context3 = contextCreatePackageContext;
            }
            if (context3 != null) {
                m3592b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
                return;
            } else {
                Log.e("ProviderInstaller", "Failed to get remote context");
                throw new rz0();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3592b(Context context, String str) throws rz0 {
        try {
            if (f4778c == null) {
                f4778c = context.getClassLoader().loadClass(str).getMethod("insertProvider", Context.class);
            }
            f4778c.invoke(null, context);
        } catch (Exception e) {
            Throwable cause = e.getCause();
            if (Log.isLoggable("ProviderInstaller", 6)) {
                Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(cause == null ? e.toString() : cause.toString())));
            }
            throw new rz0();
        }
    }
}

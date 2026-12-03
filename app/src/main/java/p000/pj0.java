package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pj0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10354a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10355b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f10356c;

    public /* synthetic */ pj0(int i, Object obj, Object obj2) {
        this.f10354a = i;
        this.f10355b = obj;
        this.f10356c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ServiceInfo serviceInfo;
        String str;
        int i;
        String str2 = null;
        rr1 rr1VarM6823c = null;
        str2 = null;
        switch (this.f10354a) {
            case 0:
                Context context = (Context) this.f10355b;
                Intent intent = (Intent) this.f10356c;
                if2 if2VarM4022N = if2.m4022N();
                if2VarM4022N.getClass();
                Log.isLoggable("FirebaseMessaging", 3);
                ((ArrayDeque) if2VarM4022N.f5509e).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (if2VarM4022N) {
                    try {
                        String str3 = (String) if2VarM4022N.f5506b;
                        if (str3 != null) {
                            str2 = str3;
                        } else {
                            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent2, 0);
                            if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                                Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                            } else if (!context.getPackageName().equals(serviceInfo.packageName) || (str = serviceInfo.name) == null) {
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                            } else {
                                if (str.startsWith(".")) {
                                    if2VarM4022N.f5506b = context.getPackageName() + serviceInfo.name;
                                } else {
                                    if2VarM4022N.f5506b = serviceInfo.name;
                                }
                                str2 = (String) if2VarM4022N.f5506b;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (str2 != null) {
                    Log.isLoggable("FirebaseMessaging", 3);
                    intent2.setClassName(context.getPackageName(), str2);
                }
                try {
                    if ((if2VarM4022N.m4045U(context) ? gf2.m3337D(context, intent2) : context.startService(intent2)) == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i = 404;
                    } else {
                        i = -1;
                    }
                } catch (IllegalStateException e) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e);
                    i = 402;
                } catch (SecurityException e2) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e2);
                    i = 401;
                }
                return Integer.valueOf(i);
            case 1:
                C0463il c0463il = (C0463il) this.f10355b;
                n22 n22Var = (n22) this.f10356c;
                ev1 ev1VarM8535e = ((C1019xd) c0463il.f5647e).m8535e(n22Var, true);
                oy2 oy2Var = new oy2(n22Var, (d41) ev1VarM8535e.f3683c);
                return (g03) oy2Var.m6367a(oy2Var.m6368c((b41) ev1VarM8535e.f3682b, null), null, false).f12164b;
            case 2:
                r02 r02Var = (r02) this.f10355b;
                bw1 bw1Var = (bw1) this.f10356c;
                synchronized (r02Var) {
                    try {
                        try {
                            FileInputStream fileInputStreamOpenFileInput = r02Var.f11313a.openFileInput(r02Var.f11314b);
                            try {
                                iw0 iw0Var = (iw0) bw1Var;
                                iw0Var.getClass();
                                qi0 qi0Var = iw0.f5841b;
                                AbstractC0044as abstractC0044asM615m = AbstractC0044as.m615m(fileInputStreamOpenFileInput);
                                kw0 kw0VarM4882p = kw0.m4882p(iw0Var.f5842a, abstractC0044asM615m, qi0Var);
                                abstractC0044asM615m.mo629d(0);
                                iw0.m4218a(kw0VarM4882p);
                                if (fileInputStreamOpenFileInput != null) {
                                    fileInputStreamOpenFileInput.close();
                                }
                                return kw0VarM4882p;
                            } catch (Throwable th2) {
                                if (fileInputStreamOpenFileInput != null) {
                                    try {
                                        fileInputStreamOpenFileInput.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                    break;
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    } catch (f81 | FileNotFoundException e3) {
                        e3.getMessage();
                        zx0.m9301r();
                        return null;
                    }
                }
            case 3:
                r02 r02Var2 = (r02) this.f10355b;
                AbstractC0783r0 abstractC0783r0 = (AbstractC0783r0) this.f10356c;
                synchronized (r02Var2) {
                    FileOutputStream fileOutputStreamOpenFileOutput = r02Var2.f11313a.openFileOutput(r02Var2.f11314b, 0);
                    try {
                        fileOutputStreamOpenFileOutput.write(abstractC0783r0.m6880d());
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Throwable th5) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                            }
                            break;
                        }
                        throw th5;
                    }
                }
                return abstractC0783r0;
            default:
                do2 do2Var = (do2) this.f10355b;
                t22 t22Var = (t22) this.f10356c;
                do2Var.getClass();
                iw1 iw1Var = t22Var.f12212a;
                f41 f41VarM2977s = do2Var.f3092a;
                boolean z = false;
                iw1 iw1VarM4228y = iw1Var;
                while (!f41VarM2977s.isEmpty()) {
                    qn2 qn2Var = (qn2) f41VarM2977s.f3778a;
                    boolean z2 = z;
                    if (qn2Var != null) {
                        if (rr1VarM6823c == null) {
                            rr1VarM6823c = qn2Var.m6823c(iw1VarM4228y);
                        }
                        z2 = z || qn2Var.m6827g();
                    }
                    f41VarM2977s = f41VarM2977s.m2977s(iw1VarM4228y.isEmpty() ? C1067yo.m8899c("") : iw1VarM4228y.m4226v());
                    iw1VarM4228y = iw1VarM4228y.m4228y();
                    z = z2;
                }
                qn2 qn2Var2 = (qn2) do2Var.f3092a.m2976q(iw1Var);
                if (qn2Var2 == null) {
                    qn2Var2 = new qn2(do2Var.f3098g);
                    do2Var.f3092a = do2Var.f3092a.m2979u(iw1Var, qn2Var2);
                } else if (rr1VarM6823c == null) {
                    rr1VarM6823c = qn2Var2.m6823c(iw1.f5843d);
                }
                C0316el c0316el = new C0316el(new i51(rr1VarM6823c != null ? rr1VarM6823c : jf0.f6169e, t22Var.f12213b.f10097e), rr1VarM6823c != null, false);
                o51 o51Var = do2Var.f3093b;
                o51Var.getClass();
                return qn2Var2.m6826f(t22Var, new sy2(6, iw1Var, o51Var), c0316el).f10591c.m2844q();
        }
    }
}

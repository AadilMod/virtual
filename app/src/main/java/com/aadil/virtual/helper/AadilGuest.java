package com.aadil.virtual.helper;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC0617ms;
import p000.C0294e;
import p000.C0331f;
import p000.C0404gz;
import p000.C0661nz;
import p000.al2;
import p000.hf0;
import p000.il2;
import p000.io2;
import p000.k61;
import p000.q70;
import p000.tt0;
import p000.ui1;
import p000.wv1;
import p000.yl0;

/* JADX INFO: loaded from: classes.dex */
public final class AadilGuest {

    /* JADX INFO: renamed from: d */
    public static volatile File f1808d;

    /* JADX INFO: renamed from: a */
    public static final Set f1805a = k61.m4683u("com.aadil.virtual", "com.google.android.gms", "com.google.android.gsf", "com.android.vending", "com.google.android.play.games");

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f1806b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public static final AtomicBoolean f1807c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    public static final io2 f1809e = new io2(new C0294e(0));

    /* JADX INFO: renamed from: a */
    public static final void m1462a(Application application, Activity activity) {
        q70 q70Var;
        Object next;
        File file;
        File file2 = C0661nz.f8742a;
        if (!(Thread.getDefaultUncaughtExceptionHandler() instanceof C0404gz) && (file = f1808d) != null) {
            C0661nz.m5737n(file, application.getPackageName());
        }
        if (f1807c.get()) {
            return;
        }
        File file3 = f1808d;
        if (file3 != null) {
            String packageName = application.getPackageName();
            packageName.getClass();
            try {
                File file4 = new File(new File(file3, "dev"), packageName.concat(".cfg"));
                if (!file4.isFile()) {
                    file4 = null;
                }
                List listM8884Y = file4 != null ? yl0.m8884Y(file4) : null;
                if (listM8884Y == null) {
                    listM8884Y = hf0.f4949a;
                }
                if (listM8884Y.isEmpty()) {
                    q70Var = null;
                } else {
                    String string = al2.m275d0((String) listM8884Y.get(0)).toString();
                    Iterator it = AbstractC0617ms.m5425K(1, listM8884Y).iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!il2.m4153G((String) next, "activity:", false));
                    String str = (String) next;
                    String string2 = str != null ? al2.m275d0(al2.m267V(str, "activity:")).toString() : null;
                    if (string2 == null) {
                        string2 = "";
                    }
                    q70Var = new q70(string, string2);
                }
            } catch (Throwable unused) {
            }
        } else {
            q70Var = null;
        }
        String name = activity.getClass().getName();
        if (q70Var != null) {
            String string3 = al2.m275d0(q70Var.f10790b).toString();
            string3.getClass();
            String strReplace = string3.replace('/', '.');
            strReplace.getClass();
            if (strReplace.length() != 0 && !name.equals(strReplace)) {
                if (!il2.m4153G(strReplace, ".", false)) {
                    strReplace = ".".concat(strReplace);
                }
                if (!il2.m4148B(name, strReplace, false)) {
                    return;
                }
            }
        }
        if (f1807c.compareAndSet(false, true)) {
            File file5 = f1808d;
            if (file5 != null) {
                try {
                    ArrayList arrayListM8884Y = yl0.m8884Y(new File(new File(file5, "dev"), "access.grant"));
                    ArrayList arrayList = new ArrayList();
                    int size = arrayListM8884Y.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayListM8884Y.get(i);
                        i++;
                        String str2 = (String) obj;
                        int iM257L = al2.m257L(str2, '=', 0, 6);
                        wv1 wv1Var = iM257L <= 0 ? null : new wv1(al2.m275d0(str2.substring(0, iM257L)).toString(), Long.valueOf(Long.parseLong(al2.m275d0(str2.substring(iM257L + 1)).toString())));
                        if (wv1Var != null) {
                            arrayList.add(wv1Var);
                        }
                    }
                    Map mapM7724U = ui1.m7724U(arrayList);
                    Long l = (Long) mapM7724U.get("until");
                    long jLongValue = l != null ? l.longValue() : 0L;
                    Long l2 = (Long) mapM7724U.get("offset");
                    long jLongValue2 = l2 != null ? l2.longValue() : 0L;
                    Long l3 = (Long) mapM7724U.get("wall");
                    long jLongValue3 = l3 != null ? l3.longValue() : 0L;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis >= jLongValue3 - 600000 && jCurrentTimeMillis + jLongValue2 < jLongValue) {
                        if (q70Var == null) {
                            m1463b(application, activity, name, new C0294e(2));
                            return;
                        } else {
                            if (il2.m4153G(q70Var.f10789a, "custom:", false)) {
                                m1463b(application, activity, name, new C0331f(al2.m267V(q70Var.f10789a, "custom:"), 0));
                                return;
                            }
                            return;
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            if (file5 != null) {
                File file6 = C0661nz.f8742a;
                String str3 = "Mod not loaded for " + application.getPackageName() + ": game access is not active. Launch the game from the app.";
                C0661nz.m5707E(file5);
                C0661nz.m5721S(file5, "GAME PROCESS", str3, null);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1463b(Application application, Activity activity, String str, tt0 tt0Var) {
        File file = f1808d;
        try {
            tt0Var.invoke();
            try {
                nativeInit(application, activity, str);
            } catch (UnsatisfiedLinkError e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                if (al2.m253H(message, "nativeInit", false) || file == null) {
                    return;
                }
                File file2 = C0661nz.f8742a;
                String str2 = "Mod library link error for " + application.getPackageName();
                C0661nz.m5707E(file);
                C0661nz.m5721S(file, "GAME PROCESS", str2, e);
            } catch (Throwable th) {
                if (file != null) {
                    File file3 = C0661nz.f8742a;
                    String str3 = "Mod library nativeInit failed for " + application.getPackageName();
                    C0661nz.m5707E(file);
                    C0661nz.m5721S(file, "GAME PROCESS", str3, th);
                }
            }
        } catch (Throwable th2) {
            if (file != null) {
                File file4 = C0661nz.f8742a;
                String packageName = application.getPackageName();
                String[] strArr = Build.SUPPORTED_ABIS;
                strArr.getClass();
                String str4 = "Could not load the mod library for " + packageName + " (" + ((Object) (strArr.length == 0 ? null : strArr[0])) + ")";
                C0661nz.m5707E(file);
                C0661nz.m5721S(file, "GAME PROCESS", str4, th2);
            }
        }
    }

    private static final native void nativeInit(Context context, Activity activity, String str);
}

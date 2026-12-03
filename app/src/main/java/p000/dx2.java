package p000;

import android.accounts.Account;
import android.accounts.IAccountManagerResponse;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import com.aadil.gamespace.GameSpaceCore;
import com.aadil.gamespace.core.env.BEnvironment;
import com.aadil.gamespace.core.system.accounts.IBAccountManagerService;
import com.aadil.gamespace.core.system.user.BUserInfo;
import com.aadil.gamespace.fake.frameworks.BActivityManager;
import com.aadil.gamespace.fake.frameworks.BPackageManager;
import com.aadil.gamespace.fake.frameworks.BUserManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p000.C0661nz;
import p000.li2;

/* JADX INFO: loaded from: classes.dex */
public final class dx2 {

    /* JADX INFO: renamed from: b */
    public static volatile String f3224b = "no callback yet";

    /* JADX INFO: renamed from: c */
    public static volatile boolean f3225c;

    /* JADX INFO: renamed from: d */
    public static volatile boolean f3226d;

    /* JADX INFO: renamed from: e */
    public static volatile int f3227e;

    /* JADX INFO: renamed from: f */
    public static volatile String f3228f;

    /* JADX INFO: renamed from: h */
    public static volatile boolean f3230h;

    /* JADX INFO: renamed from: a */
    public static final dx2 f3223a = new dx2();

    /* JADX INFO: renamed from: g */
    public static final List f3229g = AbstractC0654ns.m5682E("com.google.android.gsf", "com.google.android.gms", "com.android.vending");

    /* JADX INFO: renamed from: a */
    public static int m2417a(Context context) {
        context.getClass();
        return context.getApplicationContext().getSharedPreferences("va_prefs", 0).getInt("active_dev_slot", -1);
    }

    /* JADX INFO: renamed from: b */
    public static int m2418b(Context context) {
        context.getClass();
        return context.getApplicationContext().getSharedPreferences("va_prefs", 0).getInt("active_slot", 0);
    }

    /* JADX INFO: renamed from: c */
    public static String m2419c(Context context, int i, vt0 vt0Var) {
        context.getClass();
        List<String> list = f3229g;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (m2425j((String) it.next()) == null) {
                    return m2428m(context, i, vt0Var);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            vt0Var.invoke("Installing " + str + "...");
            sb.append(str + " -> slot " + i + ": " + (m2427l(i, str) ? "ok" : "FAILED"));
            sb.append('\n');
        }
        if (m2430o(i, "com.google.android.gms")) {
            sb.append("checkin: ".concat(m2423g(i)));
            sb.append('\n');
        }
        String string = sb.toString();
        File file = C0661nz.f8742a;
        String str2 = "Add Google services to slot " + i + ":\n" + string;
        File file2 = C0661nz.f8742a;
        if (file2 == null) {
            return string;
        }
        C0661nz.m5721S(file2, "GOOGLE SERVICES", str2, null);
        return string;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2420d(int i, String str) {
        str.getClass();
        try {
            m2431p(i, str);
            Thread.sleep(300L);
            File dataDir = BEnvironment.getDataDir(str, i);
            dataDir.getClass();
            File[] fileArrListFiles = dataDir.listFiles();
            if (fileArrListFiles == null) {
                return true;
            }
            for (File file : fileArrListFiles) {
                file.getClass();
                yl0.m8883X(file);
            }
            return true;
        } catch (Throwable th) {
            File file2 = C0661nz.f8742a;
            String str2 = "Could not clear the data of " + str + " in slot " + i;
            File file3 = C0661nz.f8742a;
            if (file3 != null) {
                C0661nz.m5721S(file3, "SLOT", str2, th);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static cx2 m2421e(dx2 dx2Var, Context context, bx2 bx2Var) {
        int i;
        StringBuilder sb;
        Comparable comparable;
        bx2 bx2Var2 = bx2.f1481b;
        context.getClass();
        try {
            List listM2432q = m2432q();
            if (listM2432q.isEmpty()) {
                i = 0;
            } else {
                Iterator it = listM2432q.iterator();
                i = 0;
                while (it.hasNext()) {
                    int i2 = ((cx2) it.next()).f2749a;
                    if (i2 != 0 && m2437v(context, i2) == bx2Var && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            int i3 = i + 1;
            if (bx2Var == bx2Var2) {
                sb = new StringBuilder();
                sb.append("Developer ");
            } else {
                sb = new StringBuilder();
                sb.append("Account ");
            }
            sb.append(i3);
            String string = sb.toString();
            Iterator it2 = e20.m2531Y().iterator();
            if (it2.hasNext()) {
                comparable = (Comparable) it2.next();
                while (it2.hasNext()) {
                    Comparable comparable2 = (Comparable) it2.next();
                    if (comparable.compareTo(comparable2) < 0) {
                        comparable = comparable2;
                    }
                }
            } else {
                comparable = null;
            }
            Integer num = (Integer) comparable;
            int iIntValue = (num != null ? num.intValue() : 0) + 1;
            Integer numValueOf = e20.m2564t(iIntValue) ? Integer.valueOf(iIntValue) : null;
            if (numValueOf == null) {
                return null;
            }
            m2436u(context, numValueOf.intValue(), bx2Var);
            context.getApplicationContext().getSharedPreferences("va_prefs", 0).edit().putString("slot_name_" + numValueOf, string).apply();
            return new cx2(numValueOf.intValue(), string);
        } catch (Throwable th) {
            File file = C0661nz.f8742a;
            String strM3742g = hl0.m3742g("Could not create a ", bx2Var == bx2Var2 ? "developer" : "normal", " slot");
            File file2 = C0661nz.f8742a;
            if (file2 != null) {
                C0661nz.m5721S(file2, "SLOT", strM3742g, th);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m2422f(Context context) {
        String strConcat;
        PackageInfo packageInfo;
        StringBuilder sb = new StringBuilder("Google diagnostics:\n");
        List<cx2> listM2432q = m2432q();
        HashMap mapM2438w = m2438w(context, listM2432q);
        f3230h = false;
        for (cx2 cx2Var : listM2432q) {
            sb.append("  ");
            String str = (String) mapM2438w.get(Integer.valueOf(cx2Var.f2749a));
            if (str == null) {
                str = cx2Var.f2750b;
            }
            sb.append(str);
            sb.append(" (slot ");
            sb.append(cx2Var.f2749a);
            sb.append("):\n");
            for (String str2 : f3229g) {
                boolean zM2430o = m2430o(cx2Var.f2749a, str2);
                sb.append("    ");
                sb.append(str2);
                sb.append(": ");
                if (zM2430o) {
                    try {
                        packageInfo = BPackageManager.get().getPackageInfo(str2, 0, cx2Var.f2749a);
                    } catch (Throwable unused) {
                        packageInfo = null;
                    }
                    String str3 = "(version unknown)";
                    if (packageInfo != null) {
                        try {
                            str3 = "v" + packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                        } catch (Throwable unused2) {
                        }
                    }
                    strConcat = "installed ".concat(str3);
                } else {
                    strConcat = "NOT installed";
                }
                sb.append(strConcat);
                sb.append('\n');
            }
            boolean zM2429n = m2429n(cx2Var.f2749a);
            sb.append("    device check-in: ");
            sb.append(zM2429n ? "done" : "NOT done");
            sb.append("\n    Google accounts: ");
            sb.append(m2424i(cx2Var.f2749a).size());
            sb.append('\n');
        }
        sb.append("  Engine: ");
        sb.append(f3230h ? "NOT responding" : "ok");
        sb.append('\n');
        if (!f3224b.equals("no callback yet")) {
            sb.append("  Last add-account event: ");
            File file = C0661nz.f8742a;
            sb.append(C0661nz.m5712J(f3224b));
            sb.append('\n');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    public static String m2423g(int i) throws InterruptedException {
        String strM3743h;
        String strM3743h2;
        File dataDir = BEnvironment.getDataDir("com.google.android.gms", i);
        dataDir.getClass();
        File file = new File(new File(dataDir, "shared_prefs"), "checkin.xml");
        if (m2429n(i)) {
            return "already checked in";
        }
        try {
            m2431p(i, "com.google.android.gms");
            Thread.sleep(600L);
            File dataDir2 = BEnvironment.getDataDir("com.google.android.gms", i);
            dataDir2.getClass();
            File file2 = new File(dataDir2, "shared_prefs");
            file2.mkdirs();
            strM3743h = AbstractC0617ms.m5431Q(AbstractC0654ns.m5682E("com.google.android.gms_preferences.xml", "checkin.xml"), ", ", null, null, new C0782r(file2, 18), 30);
        } catch (Throwable th) {
            strM3743h = hl0.m3743h("enableCheckin failed: ", th.getClass().getSimpleName(), " ", th.getMessage());
        }
        String str = strM3743h;
        try {
            Intent intentPutExtra = new Intent().setComponent(new ComponentName("com.google.android.gms", "org.microg.gms.checkin.CheckinService")).putExtra("force", true);
            intentPutExtra.getClass();
            strM3743h2 = "startService -> " + BActivityManager.get().startService(intentPutExtra, (String) null, false, i);
        } catch (Throwable th2) {
            strM3743h2 = hl0.m3743h("Check-in failed: ", th2.getClass().getSimpleName(), " ", th2.getMessage());
        }
        for (int i2 = 0; i2 < 20000 && !m2429n(i); i2 += 500) {
            Thread.sleep(500L);
        }
        boolean zM2429n = m2429n(i);
        String str2 = str + "; " + strM3743h2 + "; checkin " + (zM2429n ? "done" : file.exists() ? "INCOMPLETE (no security token)" : "MISSING");
        if (!zM2429n) {
            File file3 = C0661nz.f8742a;
            String str3 = "Device check-in did not finish in slot " + i + " (Google sign-in will fail): " + str2;
            File file4 = C0661nz.f8742a;
            if (file4 != null) {
                C0661nz.m5721S(file4, "GOOGLE SERVICES", str3, null);
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: i */
    public static List m2424i(int i) {
        try {
            GameSpaceCore gameSpaceCore = GameSpaceCore.get();
            gameSpaceCore.getClass();
            IBAccountManagerService iBAccountManagerServiceAsInterface = IBAccountManagerService.Stub.asInterface(gameSpaceCore.getService("account_manager"));
            if (iBAccountManagerServiceAsInterface == null) {
                throw new IllegalStateException("account service is not running");
            }
            Account[] accountsAsUser = iBAccountManagerServiceAsInterface.getAccountsAsUser("com.google", i);
            if (accountsAsUser == null) {
                accountsAsUser = new Account[0];
            }
            ArrayList arrayList = new ArrayList(accountsAsUser.length);
            for (Account account : accountsAsUser) {
                arrayList.add(account.name);
            }
            return arrayList;
        } catch (Throwable th) {
            File file = C0661nz.f8742a;
            String strM3740e = hl0.m3740e(i, "Could not read the Google accounts of slot ");
            File file2 = C0661nz.f8742a;
            if (file2 != null) {
                C0661nz.m5721S(file2, "ADD ACCOUNT", strM3740e, th);
            }
            return hf0.f4949a;
        }
    }

    /* JADX INFO: renamed from: j */
    public static File m2425j(String str) {
        boolean zM5298b;
        if (!f3229g.contains(str)) {
            return null;
        }
        Context context = GameSpaceCore.getContext();
        context.getClass();
        File[] fileArrListFiles = new File(context.getFilesDir(), "gservices").listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            name.getClass();
            if (il2.m4148B(name, ".apk", false)) {
                try {
                    Context context2 = GameSpaceCore.getContext();
                    context2.getClass();
                    PackageInfo packageArchiveInfo = context2.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0);
                    zM5298b = mb1.m5298b(packageArchiveInfo != null ? packageArchiveInfo.packageName : null, str);
                } catch (Throwable unused) {
                    zM5298b = false;
                }
                if (zM5298b) {
                    return file;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m2426k(Context context) {
        context.getClass();
        try {
            List<String> list = f3229g;
            if (list == null || !list.isEmpty()) {
                loop0: for (String str : list) {
                    str.getClass();
                    List listM5436V = hf0.f4949a;
                    try {
                        List users = BUserManager.get().getUsers();
                        if (users == null) {
                            users = listM5436V;
                        }
                        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(users, 10));
                        Iterator it = users.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(((BUserInfo) it.next()).id));
                        }
                        listM5436V = AbstractC0617ms.m5436V(arrayList);
                    } catch (Throwable unused) {
                    }
                    if (!listM5436V.isEmpty()) {
                        Iterator it2 = listM5436V.iterator();
                        while (it2.hasNext()) {
                            int iIntValue = ((Number) it2.next()).intValue();
                            GameSpaceCore gameSpaceCore = GameSpaceCore.get();
                            gameSpaceCore.getClass();
                            if (gameSpaceCore.isInstalled(str, iIntValue)) {
                                List list2 = dz0.f3262a;
                                Context applicationContext = context.getApplicationContext();
                                applicationContext.getClass();
                                try {
                                    ArrayList arrayListM2480b = dz0.m2480b();
                                    if (!arrayListM2480b.isEmpty()) {
                                        int size = arrayListM2480b.size();
                                        int i = 0;
                                        while (i < size) {
                                            Object obj = arrayListM2480b.get(i);
                                            i++;
                                            cz0 cz0Var = (cz0) obj;
                                            if (!al2.m260O(cz0Var.f2796d)) {
                                                if (!mb1.m5298b(applicationContext.getApplicationContext().getSharedPreferences("gfiles", 0).getString("installed_".concat(cz0Var.f2793a), null), cz0Var.f2796d)) {
                                                    return true;
                                                }
                                            }
                                        }
                                        break loop0;
                                    }
                                    break loop0;
                                } catch (Throwable th) {
                                    File file = C0661nz.f8742a;
                                    C0661nz.m5742s(applicationContext, "SERVER", "Could not check for Google services updates", th);
                                    break loop0;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m2427l(int i, String str) {
        String strM5068i;
        str.getClass();
        if (m2430o(i, str)) {
            return true;
        }
        try {
            File fileM2425j = m2425j(str);
            strM5068i = fileM2425j != null ? wx0.m8368D(fileM2425j, str, i) : e20.m2508A(i, str);
        } catch (Throwable th) {
            strM5068i = li2.m5068i(th.getClass().getSimpleName(), ": ", th.getMessage());
        }
        if (strM5068i != null) {
            File file = C0661nz.f8742a;
            String str2 = "Could not add " + str + " to slot " + i + ": " + strM5068i;
            File file2 = C0661nz.f8742a;
            if (file2 != null) {
                C0661nz.m5721S(file2, "GOOGLE SERVICES", str2, null);
            }
        }
        return strM5068i == null;
    }

    /* JADX INFO: renamed from: m */
    public static String m2428m(Context context, int i, vt0 vt0Var) {
        List list = f3229g;
        context.getClass();
        StringBuilder sb = new StringBuilder();
        Context applicationContext = context.getApplicationContext();
        try {
            List list2 = dz0.f3262a;
            applicationContext.getClass();
            ArrayList arrayListM2479a = dz0.m2479a(applicationContext, vt0Var);
            vt0Var.invoke("Installing Google services...");
            ArrayList arrayListM5434T = AbstractC0617ms.m5434T(list, "com.google.android.play.games");
            int size = arrayListM5434T.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListM5434T.get(i2);
                i2++;
                m2431p(i, (String) obj);
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            ArrayList arrayListM5434T2 = AbstractC0617ms.m5434T(list, "com.google.android.play.games");
            int size2 = arrayListM5434T2.size();
            int i3 = 0;
            while (i3 < size2) {
                int i4 = i3 + 1;
                String str = (String) arrayListM5434T2.get(i3);
                try {
                    if (m2430o(i, str)) {
                        GameSpaceCore gameSpaceCore = GameSpaceCore.get();
                        gameSpaceCore.getClass();
                        gameSpaceCore.uninstallPackageAsUser(str, i);
                        sb.append("removed old " + str);
                        sb.append('\n');
                    }
                    File dataDir = BEnvironment.getDataDir(str, i);
                    dataDir.getClass();
                    yl0.m8883X(dataDir);
                } catch (Throwable th) {
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    StringBuilder sbM5074o = li2.m5074o("cleanup ", str, ": ", simpleName, " ");
                    sbM5074o.append(message);
                    sb.append(sbM5074o.toString());
                    sb.append('\n');
                }
                i3 = i4;
            }
            int size3 = arrayListM2479a.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj2 = arrayListM2479a.get(i5);
                i5++;
                wv1 wv1Var = (wv1) obj2;
                cz0 cz0Var = (cz0) wv1Var.f14111a;
                File file = (File) wv1Var.f14112b;
                String str2 = cz0Var.f2795c;
                String str3 = cz0Var.f2794b;
                ArrayList arrayList = arrayListM2479a;
                vt0Var.invoke("Installing " + str2 + "...");
                try {
                    String strM8368D = wx0.m8368D(file, str3, i);
                    if (strM8368D != null) {
                        sb.append(str3 + ": " + strM8368D);
                        sb.append('\n');
                    } else {
                        List list3 = dz0.f3262a;
                        dz0.m2482d(applicationContext, cz0Var.f2793a, cz0Var.f2796d);
                        sb.append(str3 + " -> slot " + i + ": ok");
                        sb.append('\n');
                    }
                } catch (Throwable th2) {
                    sb.append(str3 + ": " + th2.getClass().getSimpleName() + " " + th2.getMessage());
                    sb.append('\n');
                }
                arrayListM2479a = arrayList;
            }
            if (m2430o(i, "com.google.android.gms")) {
                vt0Var.invoke("Registering device...");
                sb.append("checkin: ".concat(m2423g(i)));
                sb.append('\n');
            }
            String string = sb.toString();
            File file2 = C0661nz.f8742a;
            String str4 = "Install Google services, slot " + i + ":\n" + string;
            File file3 = C0661nz.f8742a;
            if (file3 != null) {
                C0661nz.m5721S(file3, "GOOGLE SERVICES", str4, null);
            }
            return string;
        } catch (Throwable th3) {
            File file4 = C0661nz.f8742a;
            String strM5066g = li2.m5066g("Install Google services, slot ", i, ": files not available");
            File file5 = C0661nz.f8742a;
            if (file5 != null) {
                C0661nz.m5721S(file5, "GOOGLE SERVICES", strM5066g, th3);
            }
            return "Download failed: ".concat(C0661nz.m5712J(th3.getMessage()));
        }
    }

    /* JADX INFO: renamed from: n */
    public static boolean m2429n(int i) {
        try {
            File dataDir = BEnvironment.getDataDir("com.google.android.gms", i);
            dataDir.getClass();
            File file = new File(new File(dataDir, "shared_prefs"), "checkin.xml");
            return file.exists() && al2.m253H(yl0.m8885Z(file), "securityToken", false);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m2430o(int i, String str) {
        StringBuilder sb;
        str.getClass();
        try {
            GameSpaceCore gameSpaceCore = GameSpaceCore.get();
            gameSpaceCore.getClass();
            return gameSpaceCore.isInstalled(str, i);
        } catch (Throwable th) {
            boolean z = false;
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                if ((cause instanceof DeadObjectException) || (cause instanceof IllegalStateException)) {
                    z = true;
                }
            }
            if (z) {
                f3230h = true;
            }
            File file = C0661nz.f8742a;
            if (z) {
                sb = new StringBuilder("Engine process is not responding (checking ");
                sb.append(str);
                sb.append(" in slot ");
                sb.append(i);
                sb.append(")");
            } else {
                sb = new StringBuilder("Could not check ");
                sb.append(str);
                sb.append(" in slot ");
                sb.append(i);
            }
            String string = sb.toString();
            File file2 = C0661nz.f8742a;
            if (file2 != null) {
                C0661nz.m5721S(file2, "GOOGLE SERVICES", string, th);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m2431p(int i, String str) {
        str.getClass();
        try {
            GameSpaceCore gameSpaceCore = GameSpaceCore.get();
            gameSpaceCore.getClass();
            gameSpaceCore.stopPackage(str, i);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: q */
    public static List m2432q() {
        String str;
        try {
            e20.m2564t(0);
            List listM2531Y = e20.m2531Y();
            ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM2531Y, 10));
            Iterator it = listM2531Y.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (iIntValue == 0) {
                    str = "Default";
                } else {
                    str = "Slot " + iIntValue;
                }
                arrayList.add(new cx2(iIntValue, str));
            }
            return arrayList.isEmpty() ? AbstractC0694on.m6243i(new cx2(0, "Default")) : arrayList;
        } catch (Throwable th) {
            File file = C0661nz.f8742a;
            File file2 = C0661nz.f8742a;
            if (file2 != null) {
                C0661nz.m5721S(file2, "SLOT", "Could not read the slot list, using the default slot only", th);
            }
            return AbstractC0694on.m6243i(new cx2(0, "Default"));
        }
    }

    /* JADX INFO: renamed from: r */
    public static ArrayList m2433r(int i) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : f3229g) {
            if (!m2430o(i, (String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    public static String m2434s(final int i, String str) {
        str.getClass();
        try {
            Account account = new Account(str, "com.google");
            GameSpaceCore gameSpaceCore = GameSpaceCore.get();
            gameSpaceCore.getClass();
            IBAccountManagerService iBAccountManagerServiceAsInterface = IBAccountManagerService.Stub.asInterface(gameSpaceCore.getService("account_manager"));
            if (iBAccountManagerServiceAsInterface == null) {
                throw new IllegalStateException("account service is not running");
            }
            if (!iBAccountManagerServiceAsInterface.removeAccountExplicitly(account, i) && m2424i(i).contains(str)) {
                IAccountManagerResponse.Stub stub = new IAccountManagerResponse.Stub() { // from class: com.aadil.virtual.helper.VaGoogle$removeAccount$response$1
                    public void onError(int i2, String str2) {
                        File file = C0661nz.f8742a;
                        int i3 = i;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = "Remove account in slot " + i3 + " failed: code " + i2 + " " + str2;
                        File file2 = C0661nz.f8742a;
                        if (file2 == null) {
                            return;
                        }
                        C0661nz.m5721S(file2, "ADD ACCOUNT", str3, null);
                    }

                    public void onResult(Bundle bundle) {
                        File file = C0661nz.f8742a;
                        String strM5066g = li2.m5066g("Remove account in slot ", i, ": authenticator answered");
                        File file2 = C0661nz.f8742a;
                        if (file2 == null) {
                            return;
                        }
                        C0661nz.m5721S(file2, "ADD ACCOUNT", strM5066g, null);
                    }
                };
                GameSpaceCore gameSpaceCore2 = GameSpaceCore.get();
                gameSpaceCore2.getClass();
                IBAccountManagerService iBAccountManagerServiceAsInterface2 = IBAccountManagerService.Stub.asInterface(gameSpaceCore2.getService("account_manager"));
                if (iBAccountManagerServiceAsInterface2 == null) {
                    throw new IllegalStateException("account service is not running");
                }
                iBAccountManagerServiceAsInterface2.removeAccountAsUser(stub, account, false, i);
                return "Requested removal of ".concat(str);
            }
            File file = C0661nz.f8742a;
            String str2 = "Removed a Google account from slot " + i;
            File file2 = C0661nz.f8742a;
            if (file2 != null) {
                C0661nz.m5721S(file2, "ADD ACCOUNT", str2, null);
            }
            return "Removed ".concat(str);
        } catch (Throwable th) {
            File file3 = C0661nz.f8742a;
            String strM3740e = hl0.m3740e(i, "Remove account failed in slot ");
            File file4 = C0661nz.f8742a;
            if (file4 != null) {
                C0661nz.m5721S(file4, "ADD ACCOUNT", strM3740e, th);
            }
            return hl0.m3743h("Remove account failed: ", th.getClass().getSimpleName(), " ", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m2435t(Context context, int i) {
        context.getClass();
        m2436u(context, i, bx2.f1481b);
        context.getApplicationContext().getSharedPreferences("va_prefs", 0).edit().putInt("active_dev_slot", i).apply();
        e80.INSTANCE.getClass();
        context.getApplicationContext().getSharedPreferences("dev_apps", 0).edit().putInt("slot", i).apply();
    }

    /* JADX INFO: renamed from: u */
    public static void m2436u(Context context, int i, bx2 bx2Var) {
        context.getApplicationContext().getSharedPreferences("va_prefs", 0).edit().putString(hl0.m3740e(i, "slot_kind_"), bx2Var == bx2.f1481b ? "dev" : "normal").apply();
    }

    /* JADX INFO: renamed from: v */
    public static bx2 m2437v(Context context, int i) {
        context.getClass();
        bx2 bx2Var = bx2.f1480a;
        if (i == 0) {
            return bx2Var;
        }
        String string = context.getApplicationContext().getSharedPreferences("va_prefs", 0).getString("slot_kind_" + i, null);
        bx2 bx2Var2 = bx2.f1481b;
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -1039745817) {
                if (iHashCode == 99349 && string.equals("dev")) {
                    return bx2Var2;
                }
            } else if (string.equals("normal")) {
                return bx2Var;
            }
        }
        e80.INSTANCE.getClass();
        return i == context.getApplicationContext().getSharedPreferences("dev_apps", 0).getInt("slot", -1) ? bx2Var2 : bx2Var;
    }

    /* JADX INFO: renamed from: w */
    public static HashMap m2438w(Context context, List list) {
        String strM3740e;
        context.getClass();
        HashMap map = new HashMap();
        int i = 0;
        int i2 = 0;
        for (cx2 cx2Var : AbstractC0617ms.m5437W(list, new kj2(17))) {
            Integer numValueOf = Integer.valueOf(cx2Var.f2749a);
            int i3 = cx2Var.f2749a;
            if (i3 == 0) {
                strM3740e = cx2Var.f2750b;
            } else if (m2437v(context, i3) == bx2.f1481b) {
                i2++;
                strM3740e = hl0.m3740e(i2, "Developer ");
            } else {
                i++;
                strM3740e = hl0.m3740e(i, "Account ");
            }
            map.put(numValueOf, strM3740e);
        }
        return map;
    }

    /* JADX INFO: renamed from: x */
    public static ArrayList m2439x(Context context) {
        context.getClass();
        List listM2432q = m2432q();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM2432q) {
            if (m2437v(context, ((cx2) obj).f2749a) == bx2.f1481b) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m2440y(int i, String str) {
        str.getClass();
        try {
            m2431p(i, str);
            GameSpaceCore gameSpaceCore = GameSpaceCore.get();
            gameSpaceCore.getClass();
            gameSpaceCore.uninstallPackageAsUser(str, i);
            return !m2430o(i, str);
        } catch (Throwable th) {
            File file = C0661nz.f8742a;
            String str2 = "Could not uninstall " + str + " from slot " + i;
            File file2 = C0661nz.f8742a;
            if (file2 == null) {
                return false;
            }
            C0661nz.m5721S(file2, "SLOT", str2, th);
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m2441h(Context context) {
        context.getClass();
        ArrayList arrayListM2439x = m2439x(context);
        int iM2417a = m2417a(context);
        if (!arrayListM2439x.isEmpty()) {
            int size = arrayListM2439x.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListM2439x.get(i);
                i++;
                if (((cx2) obj).f2749a == iM2417a) {
                    return iM2417a;
                }
            }
        }
        cx2 cx2Var = (cx2) AbstractC0617ms.m5427M(arrayListM2439x);
        if (cx2Var != null) {
            int i2 = cx2Var.f2749a;
            m2435t(context, i2);
            return i2;
        }
        cx2 cx2VarM2421e = m2421e(this, context, bx2.f1481b);
        if (cx2VarM2421e == null) {
            C0933v1.m7860g("Could not create the developer slot");
            return 0;
        }
        int i3 = cx2VarM2421e.f2749a;
        m2435t(context, i3);
        return i3;
    }
}

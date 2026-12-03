package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.aadil.virtual.ui.fragments.mods.AppData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class h61 {
    private static final String PREFS = "installed_games_v2";
    private static volatile Context appCtx;
    private static final Set<String> busy;
    private static final Handler main;
    private static final CopyOnWriteArraySet<tt0> observers;
    public static final h61 INSTANCE = new h61();
    private static final ConcurrentHashMap<String, f61> records = new ConcurrentHashMap<>();

    static {
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        keySetViewNewKeySet.getClass();
        busy = keySetViewNewKeySet;
        observers = new CopyOnWriteArraySet<>();
        main = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public static void m3627a() {
        Iterator<T> it = observers.iterator();
        while (it.hasNext()) {
            try {
                ((tt0) it.next()).invoke();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3628b(tt0 tt0Var) {
        tt0Var.getClass();
        observers.add(tt0Var);
    }

    /* JADX INFO: renamed from: c */
    public static Long m3629c(String str) {
        str.getClass();
        f61 f61Var = records.get(str);
        if (f61Var != null) {
            return Long.valueOf(f61Var.m2990a());
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static void m3630d(MainActivity mainActivity) {
        Long lM3755A;
        if (appCtx != null) {
            return;
        }
        appCtx = mainActivity.getApplicationContext();
        Context context = appCtx;
        context.getClass();
        Map<String, ?> all = context.getSharedPreferences(PREFS, 0).getAll();
        all.getClass();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            String str = value instanceof String ? (String) value : null;
            if (str != null) {
                List listM270Y = al2.m270Y(str, new String[]{"|"});
                String str2 = (String) AbstractC0617ms.m5428N(0, listM270Y);
                if (str2 != null && (lM3755A = hl2.m3755A(str2)) != null) {
                    records.put(key, new f61(lM3755A.longValue(), mb1.m5298b(AbstractC0617ms.m5428N(1, listM270Y), "1")));
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3631e(String str) {
        str.getClass();
        return records.containsKey(str);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3632f(String str) {
        str.getClass();
        f61 f61Var = records.get(str);
        return f61Var != null && f61Var.m2991b();
    }

    /* JADX INFO: renamed from: g */
    public static int m3633g() {
        C1015x9.INSTANCE.getClass();
        List listM8496d = C1015x9.m8496d();
        int i = 0;
        if (listM8496d != null && listM8496d.isEmpty()) {
            return 0;
        }
        Iterator it = listM8496d.iterator();
        while (it.hasNext()) {
            if (records.containsKey(((AppData) it.next()).getPackageName()) && (i = i + 1) < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: h */
    public static void m3634h(AppData appData, boolean z) {
        PackageInfo packageInfo;
        appData.getClass();
        Context context = appCtx;
        if (context == null) {
            return;
        }
        String packageName = appData.getPackageName();
        packageName.getClass();
        Long lValueOf = null;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, Build.VERSION.SDK_INT >= 28 ? 134217728 : 64);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        if (packageInfo != null) {
            lValueOf = Long.valueOf(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
        records.put(appData.getPackageName(), new f61(jLongValue, z));
        Context context2 = appCtx;
        context2.getClass();
        context2.getSharedPreferences(PREFS, 0).edit().putString(appData.getPackageName(), jLongValue + "|" + (z ? 1 : 0)).apply();
        main.post(new RunnableC0556l4(4));
    }

    /* JADX INFO: renamed from: i */
    public static List m3635i() {
        Set<String> setKeySet = records.keySet();
        setKeySet.getClass();
        return AbstractC0617ms.m5442b0(setKeySet);
    }

    /* JADX INFO: renamed from: j */
    public static void m3636j(String str) {
        str.getClass();
        records.remove(str);
        Context context = appCtx;
        context.getClass();
        context.getSharedPreferences(PREFS, 0).edit().remove(str).apply();
        main.post(new RunnableC0556l4(4));
    }

    /* JADX INFO: renamed from: k */
    public static void m3637k(tt0 tt0Var) {
        tt0Var.getClass();
        observers.remove(tt0Var);
    }

    /* JADX INFO: renamed from: l */
    public static void m3638l(String str, boolean z) {
        str.getClass();
        if (z) {
            busy.add(str);
        } else {
            busy.remove(str);
        }
        main.post(new RunnableC0556l4(4));
    }

    /* JADX INFO: renamed from: m */
    public static g61 m3639m(AppData appData) {
        PackageInfo packageInfo;
        appData.getClass();
        String packageName = appData.getPackageName();
        if (busy.contains(packageName)) {
            return g61.BUSY;
        }
        f61 f61Var = records.get(packageName);
        if (f61Var == null) {
            return g61.NOT_INSTALLED;
        }
        Context context = appCtx;
        if (context == null) {
            return g61.INSTALLED;
        }
        packageName.getClass();
        Long lValueOf = null;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, Build.VERSION.SDK_INT >= 28 ? 134217728 : 64);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        if (packageInfo != null) {
            lValueOf = Long.valueOf(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
        }
        if (lValueOf != null) {
            return lValueOf.longValue() == f61Var.m2990a() ? g61.INSTALLED : g61.UPDATE;
        }
        return g61.INSTALLED;
    }
}

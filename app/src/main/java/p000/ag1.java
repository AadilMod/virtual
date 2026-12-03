package p000;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ag1 {

    /* JADX INFO: renamed from: a */
    public static final b62 f268a = new b62("^(\\d\\d)-(\\d\\d)\\s+(\\d\\d):(\\d\\d):(\\d\\d)\\.(\\d{3})");

    /* JADX INFO: renamed from: a */
    public static nz0 m201a(Context context, int i) {
        long j;
        String strValueOf;
        Process processExec;
        wv1 wv1Var;
        Long lM202b;
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences("login_problems", 0);
        int i2 = sharedPreferences.getInt("lastSlot", -1);
        long j2 = sharedPreferences.getLong("lastTime", 0L);
        String string = sharedPreferences.getString("lastAccounts", null);
        try {
            dx2 dx2Var = dx2.f3223a;
            List listM2424i = dx2.m2424i(i);
            j = 0;
            try {
                ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM2424i, 10));
                Iterator it = listM2424i.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toString());
                }
                strValueOf = String.valueOf(AbstractC0617ms.m5431Q(AbstractC0617ms.m5436V(arrayList), "|", null, null, null, 62).hashCode());
            } catch (Throwable unused) {
                strValueOf = "";
            }
        } catch (Throwable unused2) {
            j = 0;
        }
        sharedPreferences.edit().putInt("lastSlot", i).putLong("lastTime", System.currentTimeMillis()).putString("lastAccounts", strValueOf).apply();
        if (i2 == i && j2 != j && mb1.m5298b(string, strValueOf)) {
            try {
                processExec = Runtime.getRuntime().exec(new String[]{"logcat", "-d", "-v", "threadtime", "*:W"});
                try {
                    InputStream inputStream = processExec.getInputStream();
                    inputStream.getClass();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, AbstractC0077bo.f1357a), 8192);
                    try {
                        wv1Var = null;
                        for (String str : new C0401gw(new C0417hb(bufferedReader, 2))) {
                            nz0 nz0VarM6874a = qz0.m6874a(str);
                            if (nz0VarM6874a != null && (lM202b = m202b(str)) != null && lM202b.longValue() >= j2) {
                                if (wv1Var != null) {
                                    Object obj = wv1Var.f14111a;
                                    nz0 nz0Var = nz0.NO_INTERNET;
                                    if (obj != nz0Var || nz0VarM6874a == nz0Var) {
                                    }
                                }
                                String strM6875b = qz0.m6875b(str);
                                if (strM6875b == null) {
                                    strM6875b = nz0VarM6874a.f8773a;
                                }
                                wv1Var = new wv1(nz0VarM6874a, strM6875b);
                            }
                        }
                        bufferedReader.close();
                        try {
                            processExec.destroy();
                        } catch (Throwable unused3) {
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ho3.m3799c(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        File file = C0661nz.f8742a;
                        File file2 = C0661nz.f8742a;
                        if (file2 != null) {
                            C0661nz.m5721S(file2, "LAUNCH", "Could not read the system log for Google login problems", th);
                        }
                        if (processExec != null) {
                            try {
                                processExec.destroy();
                            } catch (Throwable unused4) {
                            }
                        }
                        wv1Var = null;
                    } catch (Throwable th4) {
                        if (processExec != null) {
                            try {
                                processExec.destroy();
                            } catch (Throwable unused5) {
                            }
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                processExec = null;
            }
            if (wv1Var != null) {
                Object obj2 = wv1Var.f14111a;
                File file3 = C0661nz.f8742a;
                nz0 nz0Var2 = (nz0) obj2;
                C0661nz.m5742s(context, "LAUNCH", "Google login problem found from the last game session in slot " + i + ": " + wv1Var.f14112b + " -> showing fix: " + nz0Var2.name(), null);
                return nz0Var2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Long m202b(String str) {
        if2 if2VarM974b = b62.m974b(f268a, str);
        if (if2VarM974b == null) {
            return null;
        }
        List listM4040M = if2VarM974b.m4040M();
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis();
        yi1 yi1Var = (yi1) listM4040M;
        calendar.set(calendar.get(1), Integer.parseInt((String) yi1Var.get(1)) - 1, Integer.parseInt((String) yi1Var.get(2)), Integer.parseInt((String) yi1Var.get(3)), Integer.parseInt((String) yi1Var.get(4)), Integer.parseInt((String) yi1Var.get(5)));
        calendar.set(14, Integer.parseInt((String) yi1Var.get(6)));
        if (calendar.getTimeInMillis() > timeInMillis + 86400000) {
            calendar.add(1, -1);
        }
        return Long.valueOf(calendar.getTimeInMillis());
    }
}

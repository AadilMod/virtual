package p000;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e80 {
    private static final String KEY_LIST = "list";
    private static final String KEY_SLOT = "slot";
    private static final String PREFS = "dev_apps";
    private static final Set<String> busy;
    private static final Handler main;
    public static final e80 INSTANCE = new e80();
    private static final CopyOnWriteArraySet<tt0> observers = new CopyOnWriteArraySet<>();

    static {
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        keySetViewNewKeySet.getClass();
        busy = keySetViewNewKeySet;
        main = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public static void m2606a() {
        Iterator<T> it = observers.iterator();
        while (it.hasNext()) {
            ((tt0) it.next()).invoke();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2607b(k80 k80Var) {
        k80Var.getClass();
        observers.add(k80Var);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2608c(String str) {
        str.getClass();
        return busy.contains(str);
    }

    /* JADX INFO: renamed from: f */
    public static void m2609f(k80 k80Var) {
        k80Var.getClass();
        observers.remove(k80Var);
    }

    /* JADX INFO: renamed from: g */
    public static void m2610g(Context context, ArrayList arrayList) {
        JSONArray jSONArray = new JSONArray();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d80 d80Var = (d80) obj;
            jSONArray.put(new JSONObject().put("p", d80Var.m2196b()).put("l", d80Var.m2195a()));
        }
        context.getApplicationContext().getSharedPreferences(PREFS, 0).edit().putString(KEY_LIST, jSONArray.toString()).apply();
        main.post(new RunnableC0556l4(3));
    }

    /* JADX INFO: renamed from: h */
    public static void m2611h(String str, boolean z) {
        str.getClass();
        if (z) {
            busy.add(str);
        } else {
            busy.remove(str);
        }
        main.post(new RunnableC0556l4(3));
    }

    /* JADX INFO: renamed from: d */
    public final synchronized List m2612d(Context context) {
        List arrayList;
        context.getClass();
        try {
            int i = 0;
            JSONArray jSONArray = new JSONArray(context.getApplicationContext().getSharedPreferences(PREFS, 0).getString(KEY_LIST, "[]"));
            t61 t61VarM3340G = gf2.m3340G(0, jSONArray.length());
            ArrayList arrayList2 = new ArrayList(AbstractC0699os.m6302H(t61VarM3340G, 10));
            Iterator it = t61VarM3340G.iterator();
            while (it.hasNext()) {
                arrayList2.add(jSONArray.getJSONObject(((s61) it).nextInt()));
            }
            arrayList = new ArrayList(AbstractC0699os.m6302H(arrayList2, 10));
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                JSONObject jSONObject = (JSONObject) obj;
                String string = jSONObject.getString("p");
                string.getClass();
                String strOptString = jSONObject.optString("l");
                strOptString.getClass();
                arrayList.add(new d80(string, strOptString));
            }
        } catch (Throwable unused) {
            arrayList = hf0.f4949a;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m2613e(Context context, String str) {
        try {
            context.getClass();
            str.getClass();
            List listM2612d = m2612d(context);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM2612d) {
                if (!mb1.m5298b(((d80) obj).m2196b(), str)) {
                    arrayList.add(obj);
                }
            }
            m2610g(context, arrayList);
            context.getApplicationContext().getSharedPreferences(PREFS, 0).edit().remove("mode_" + str).remove("path_" + str).remove("act_" + str).apply();
            File filesDir = context.getFilesDir();
            filesDir.getClass();
            new File(new File(filesDir, "dev"), str.concat(".cfg")).delete();
        } catch (Throwable th) {
            throw th;
        }
    }
}

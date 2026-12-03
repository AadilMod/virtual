package p000;

import com.aadil.virtual.ui.fragments.mods.AppData;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: x9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1015x9 {
    private static final String K_LAST = "lastServerWall";
    private static final String PREFS = "apps_list";
    private static final long SERVER_EVERY_MS = 21600000;
    private static volatile boolean loaded;
    public static final C1015x9 INSTANCE = new C1015x9();
    private static volatile List<AppData> apps = hf0.f4949a;
    private static final CopyOnWriteArraySet<tt0> loadObservers = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: a */
    public static void m8493a(yg1 yg1Var) {
        yg1Var.getClass();
        loadObservers.add(yg1Var);
    }

    /* JADX INFO: renamed from: b */
    public static AppData m8494b(String str) {
        Object next;
        Iterator<T> it = apps.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (mb1.m5298b(((AppData) next).getTag(), str)) {
                return (AppData) next;
            }
        }
        next = null;
        return (AppData) next;
    }

    /* JADX INFO: renamed from: c */
    public static void m8495c(vt0 vt0Var) {
        FirebaseFirestore.m1736b().m1738a("apps").m4341b().m4340a(2).addOnCompleteListener(new C0524k9(vt0Var, 2));
    }

    /* JADX INFO: renamed from: d */
    public static List m8496d() {
        return apps;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m8497e() {
        return loaded;
    }

    /* JADX INFO: renamed from: f */
    public static void m8498f(boolean z, vt0 vt0Var) {
        C0543ks c0543ksM1738a = FirebaseFirestore.m1736b().m1738a("apps");
        if (!z) {
            try {
                hm0 hm0VarM3758e = hm0.m3758e();
                hm0VarM3758e.m3763b();
                long j = hm0VarM3758e.f5066a.getSharedPreferences(PREFS, 0).getLong(K_LAST, 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (j > 0 && jCurrentTimeMillis >= j && jCurrentTimeMillis - j <= SERVER_EVERY_MS) {
                    c0543ksM1738a.m4341b().m4340a(3).addOnCompleteListener(new C0524k9(vt0Var, 1));
                    return;
                }
            } catch (Throwable unused) {
            }
        }
        m8495c(vt0Var);
    }

    /* JADX INFO: renamed from: g */
    public static void m8499g(s22 s22Var, vt0 vt0Var) {
        Object objM2500c;
        g03 g03Var = s22Var.f11784b;
        ArrayList arrayList = new ArrayList(g03Var.f4316b.f10828a.size());
        Iterator it = g03Var.f4316b.f10829b.iterator();
        while (true) {
            C0078bp c0078bp = (C0078bp) it;
            if (!((Iterator) c0078bp.f1368b).hasNext()) {
                break;
            }
            kp1 kp1Var = (kp1) c0078bp.next();
            FirebaseFirestore firebaseFirestore = s22Var.f11785c;
            g03 g03Var2 = s22Var.f11784b;
            arrayList.add(new k22(firebaseFirestore, kp1Var.f6890a, kp1Var, g03Var2.f4319e, g03Var2.f4320f.f2849a.mo907a(kp1Var.f6890a)));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            k22 k22Var = (k22) obj;
            k22Var.getClass();
            FirebaseFirestore firebaseFirestore2 = k22Var.f6492a;
            wz1 wz1Var = new wz1(firebaseFirestore2, 8);
            kp1 kp1Var2 = k22Var.f6494c;
            AppData appData = null;
            HashMap mapM8413p = kp1Var2 == null ? null : wz1Var.m8413p(kp1Var2.f6894e.m9254b().m3555P().m7004w());
            iw2.m4271v(mapM8413p != null, "Data in a QueryDocumentSnapshot should be non-null", new Object[0]);
            if (mapM8413p == null) {
                objM2500c = null;
            } else {
                nb0 nb0Var = new nb0(k22Var.f6493b, firebaseFirestore2);
                ConcurrentHashMap concurrentHashMap = e10.f3276a;
                objM2500c = e10.m2500c(mapM8413p, AppData.class, new C0097c8(25, d10.f2807e, nb0Var));
            }
            iw2.m4271v(objM2500c != null, "Object in a QueryDocumentSnapshot should be non-null", new Object[0]);
            iw2.m4271v(objM2500c != null, "Object in a QueryDocumentSnapshot should be non-null", new Object[0]);
            AppData appData2 = (AppData) objM2500c;
            if (appData2 != null) {
                if (al2.m260O(appData2.getTag())) {
                    String strM7281u = k22Var.f6493b.f6106a.m7281u();
                    strM7281u.getClass();
                    appData2.setTag(strM7281u);
                }
                appData = appData2;
            }
            if (appData != null) {
                arrayList2.add(appData);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (!((AppData) obj2).getDebugging()) {
                arrayList3.add(obj2);
            }
        }
        apps = AbstractC0617ms.m5437W(arrayList3, new kj2(2));
        loaded = true;
        try {
            vt0Var.invoke(Boolean.TRUE);
        } catch (Throwable unused) {
        }
        Iterator<T> it2 = loadObservers.iterator();
        while (it2.hasNext()) {
            try {
                ((tt0) it2.next()).invoke();
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m8500h(yg1 yg1Var) {
        yg1Var.getClass();
        loadObservers.remove(yg1Var);
    }
}

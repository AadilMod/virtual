package p000;

import android.content.Context;
import com.aadil.virtual.data.model.DeviceInfo;
import com.aadil.virtual.data.model.VipInfo;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class x03 {
    private static final String TAG = "AadilLog";
    private static volatile VipInfo info;
    private static jx2 listener;
    private static y30 ref;
    private static String uid;
    public static final x03 INSTANCE = new x03();
    private static final CopyOnWriteArraySet<tt0> observers = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: a */
    public static void m8433a(ev0 ev0Var, Context context, Task task) {
        task.getClass();
        if (task.isSuccessful()) {
            b40.INSTANCE.getClass();
            if (b40.m899g()) {
                VipInfo vipInfo = null;
                try {
                    if (!((t20) task.getResult()).f12207a.f5391a.isEmpty()) {
                        vipInfo = (VipInfo) ((t20) task.getResult()).m7409c(VipInfo.class);
                    }
                } catch (Throwable unused) {
                }
                info = vipInfo;
                Iterator<T> it = observers.iterator();
                while (it.hasNext()) {
                    try {
                        ((tt0) it.next()).invoke();
                    } catch (Throwable unused2) {
                    }
                }
                Boolean bool = Boolean.TRUE;
                INSTANCE.getClass();
                ev0Var.mo2179a(bool, m8443k(context, vipInfo), Long.valueOf(vipInfo != null ? vipInfo.getEnd() : 0L));
                return;
            }
        }
        File file = C0661nz.f8742a;
        Exception exception = task.getException();
        File file2 = C0661nz.f8742a;
        if (file2 != null) {
            C0661nz.m5721S(file2, "SERVER", "VIP status could not be read from the server", exception);
        }
        ev0Var.mo2179a(Boolean.FALSE, w03.NONE, 0L);
    }

    /* JADX INFO: renamed from: b */
    public static void m8434b(String str, Task task) {
        task.getClass();
        if (mb1.m5298b(str, uid)) {
            if (!task.isSuccessful()) {
                File file = C0661nz.f8742a;
                Exception exception = task.getException();
                File file2 = C0661nz.f8742a;
                if (file2 == null) {
                    return;
                }
                C0661nz.m5721S(file2, "SERVER", "VIP status could not be read", exception);
                return;
            }
            VipInfo vipInfo = null;
            try {
                if (!((t20) task.getResult()).f12207a.f5391a.isEmpty()) {
                    vipInfo = (VipInfo) ((t20) task.getResult()).m7409c(VipInfo.class);
                }
            } catch (Throwable unused) {
            }
            info = vipInfo;
            Iterator<T> it = observers.iterator();
            while (it.hasNext()) {
                try {
                    ((tt0) it.next()).invoke();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m8435c(tt0 tt0Var) {
        tt0Var.getClass();
        observers.add(tt0Var);
    }

    /* JADX INFO: renamed from: d */
    public static void m8436d(String str) {
        y30 y30Var;
        int i;
        if (mb1.m5298b(str, uid)) {
            return;
        }
        jx2 jx2Var = listener;
        if (jx2Var != null && (y30Var = ref) != null) {
            kx2 kx2Var = new kx2(y30Var.f14708a, jx2Var, y30Var.m8725d());
            n43 n43Var = n43.f8209b;
            synchronized (n43Var.f8210a) {
                try {
                    List list = (List) n43Var.f8210a.get(kx2Var);
                    i = 0;
                    if (list != null && !list.isEmpty()) {
                        if (kx2Var.f6994f.m7412b()) {
                            HashSet hashSet = new HashSet();
                            for (int size = list.size() - 1; size >= 0; size--) {
                                gh0 gh0Var = (gh0) list.get(size);
                                if (!hashSet.contains(gh0Var.mo1124d())) {
                                    hashSet.add(gh0Var.mo1124d());
                                    gh0Var.m3386g();
                                }
                            }
                        } else {
                            ((gh0) list.get(0)).m3386g();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            y30Var.f14708a.m4996l(new h22(y30Var, kx2Var, i));
        }
        listener = null;
        ref = null;
        uid = str;
        info = null;
        if (str == null) {
            Iterator<T> it = observers.iterator();
            while (it.hasNext()) {
                ((tt0) it.next()).invoke();
            }
        } else {
            c40.INSTANCE.getClass();
            y30 y30VarM1291b = c40.m1291b(4, str, "vip");
            if (y30VarM1291b == null) {
                return;
            }
            ref = y30VarM1291b;
            m8439g();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m8437e(Context context, ev0 ev0Var) {
        if (ref == null) {
            va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
            m8436d(va3VarM1721e != null ? va3VarM1721e.f13240b.f4863a : null);
        }
        y30 y30Var = ref;
        if (y30Var == null) {
            ev0Var.mo2179a(Boolean.TRUE, w03.NONE, 0L);
            return;
        }
        b40.INSTANCE.getClass();
        b40.m905m();
        y30Var.m8724c().addOnCompleteListener(new v03(ev0Var, context, 0));
    }

    /* JADX INFO: renamed from: f */
    public static VipInfo m8438f() {
        return info;
    }

    /* JADX INFO: renamed from: g */
    public static void m8439g() {
        y30 y30Var = ref;
        if (y30Var == null) {
            return;
        }
        String str = uid;
        b40.INSTANCE.getClass();
        b40.m905m();
        y30Var.m8724c().addOnCompleteListener(new sn0(str, 9));
    }

    /* JADX INFO: renamed from: h */
    public static void m8440h(tt0 tt0Var) {
        tt0Var.getClass();
        observers.remove(tt0Var);
    }

    /* JADX INFO: renamed from: i */
    public static void m8441i(Context context, C0613mo c0613mo) {
        String str;
        String str2;
        String uniqueDeviceId;
        y30 y30Var = ref;
        if (y30Var == null) {
            c0613mo.invoke(Boolean.FALSE);
            return;
        }
        va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
        if (va3VarM1721e == null) {
            c0613mo.invoke(Boolean.FALSE);
            return;
        }
        DeviceInfo deviceInfoCurrent = DeviceInfo.Companion.current(context);
        h83 h83Var = va3VarM1721e.f13240b;
        wv1 wv1Var = new wv1("uid", h83Var.f4863a);
        String str3 = h83Var.f4868f;
        if (str3 == null) {
            str3 = "";
            str = str3;
        } else {
            str = "";
        }
        wv1 wv1Var2 = new wv1("email", str3);
        String str4 = h83Var.f4865c;
        if (str4 == null) {
            str4 = str;
            str2 = str4;
        } else {
            str2 = str;
        }
        wv1 wv1Var3 = new wv1("name", str4);
        wv1 wv1Var4 = new wv1("newDeviceId", deviceInfoCurrent.getUniqueDeviceId());
        VipInfo vipInfo = info;
        if (vipInfo == null || (uniqueDeviceId = vipInfo.getUniqueDeviceId()) == null) {
            uniqueDeviceId = str2;
        }
        FirebaseFirestore.m1736b().m1738a("deviceReset").m4862c(va3VarM1721e.f13240b.f4863a).m5602a(ui1.m7720Q(wv1Var, wv1Var2, wv1Var3, wv1Var4, new wv1("oldDeviceId", uniqueDeviceId), new wv1("model", deviceInfoCurrent.getModel()), new wv1("apiLevel", Integer.valueOf(deviceInfoCurrent.getApiLevel())), new wv1("status", "pending"), new wv1("createdAt", xk0.f14464a)), kf2.f6768b).addOnCompleteListener(new v03(c0613mo, y30Var, 1));
    }

    /* JADX INFO: renamed from: j */
    public static w03 m8442j(Context context) {
        return m8443k(context, info);
    }

    /* JADX INFO: renamed from: k */
    public static w03 m8443k(Context context, VipInfo vipInfo) {
        if (vipInfo == null) {
            return w03.NONE;
        }
        long end = vipInfo.getEnd();
        b40.INSTANCE.getClass();
        if (end <= b40.m904l()) {
            return w03.EXPIRED;
        }
        return (al2.m260O(vipInfo.getUniqueDeviceId()) || mb1.m5298b(vipInfo.getUniqueDeviceId(), DeviceInfo.Companion.uniqueId(context))) ? w03.ACTIVE : w03.DEVICE_MISMATCH;
    }
}

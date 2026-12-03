package p000;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class hm0 {

    /* JADX INFO: renamed from: k */
    public static final Object f5064k = new Object();

    /* JADX INFO: renamed from: l */
    public static final C0942va f5065l = new C0942va(0);

    /* JADX INFO: renamed from: a */
    public final Context f5066a;

    /* JADX INFO: renamed from: b */
    public final String f5067b;

    /* JADX INFO: renamed from: c */
    public final vn0 f5068c;

    /* JADX INFO: renamed from: d */
    public final C0925uu f5069d;

    /* JADX INFO: renamed from: g */
    public final fb1 f5072g;

    /* JADX INFO: renamed from: h */
    public final d12 f5073h;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f5070e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f5071f = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    public final CopyOnWriteArrayList f5074i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j */
    public final CopyOnWriteArrayList f5075j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public hm0(Context context, String str, vn0 vn0Var) {
        ?? arrayList;
        int i = 0;
        this.f5066a = context;
        do0.m2304g(str);
        this.f5067b = str;
        this.f5068c = vn0Var;
        C0016af c0016af = FirebaseInitProvider.f2485a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C0776qu((String) it.next(), i));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        wt2 wt2Var = wt2.f14088a;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        int i2 = 1;
        arrayList3.add(new C0776qu(new FirebaseCommonRegistrar(), i2));
        arrayList3.add(new C0776qu(new ExecutorsRegistrar(), i2));
        arrayList4.add(C0083bu.m1200c(context, Context.class, new Class[0]));
        arrayList4.add(C0083bu.m1200c(this, hm0.class, new Class[0]));
        arrayList4.add(C0083bu.m1200c(vn0Var, vn0.class, new Class[0]));
        po2 po2Var = new po2(13);
        if (((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked() && FirebaseInitProvider.f2486b.get()) {
            arrayList4.add(C0083bu.m1200c(c0016af, C0016af.class, new Class[0]));
        }
        wt2 wt2Var2 = wt2.f14088a;
        C0925uu c0925uu = new C0925uu();
        c0925uu.f12994a = new HashMap();
        c0925uu.f12995b = new HashMap();
        c0925uu.f12996c = new HashMap();
        c0925uu.f12997d = new HashSet();
        c0925uu.f12999f = new AtomicReference();
        wg0 wg0Var = new wg0();
        c0925uu.f12998e = wg0Var;
        c0925uu.f13000m = po2Var;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(C0083bu.m1200c(wg0Var, wg0.class, km2.class, s12.class));
        arrayList5.add(C0083bu.m1200c(c0925uu, C0925uu.class, new Class[0]));
        int size = arrayList4.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList4.get(i3);
            i3++;
            C0083bu c0083bu = (C0083bu) obj;
            if (c0083bu != null) {
                arrayList5.add(c0083bu);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            arrayList6.add(obj2);
        }
        ArrayList arrayList7 = new ArrayList();
        synchronized (c0925uu) {
            Iterator it2 = arrayList6.iterator();
            while (it2.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((d12) it2.next()).get();
                    if (componentRegistrar != null) {
                        arrayList5.addAll(((po2) c0925uu.f13000m).m6541K(componentRegistrar));
                        it2.remove();
                    }
                } catch (h81 e) {
                    it2.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                for (Object obj3 : ((C0083bu) it3.next()).f1448b.toArray()) {
                    if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (((HashSet) c0925uu.f12997d).contains(obj3.toString())) {
                            it3.remove();
                            break;
                        }
                        ((HashSet) c0925uu.f12997d).add(obj3.toString());
                    }
                }
            }
            if (((HashMap) c0925uu.f12994a).isEmpty()) {
                gf2.m3358l(arrayList5);
            } else {
                ArrayList arrayList8 = new ArrayList(((HashMap) c0925uu.f12994a).keySet());
                arrayList8.addAll(arrayList5);
                gf2.m3358l(arrayList8);
            }
            int size3 = arrayList5.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList5.get(i5);
                i5++;
                C0083bu c0083bu2 = (C0083bu) obj4;
                ((HashMap) c0925uu.f12994a).put(c0083bu2, new fb1(new C0888tu(i, c0925uu, c0083bu2)));
            }
            arrayList7.addAll(c0925uu.m7808l(arrayList5));
            arrayList7.addAll(c0925uu.m7809m());
            c0925uu.m7807k();
        }
        int size4 = arrayList7.size();
        while (i < size4) {
            Object obj5 = arrayList7.get(i);
            i++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) c0925uu.f12999f).get();
        if (bool != null) {
            c0925uu.m7806j((HashMap) c0925uu.f12994a, bool.booleanValue());
        }
        this.f5069d = c0925uu;
        Trace.endSection();
        this.f5072g = new fb1(new C0888tu(2, this, context));
        this.f5073h = c0925uu.mo5690d(x40.class);
        m3762a(new em0() { // from class: dm0
            @Override // p000.em0
            /* JADX INFO: renamed from: a */
            public final void mo2282a(boolean z) {
                if (z) {
                    return;
                }
                ((x40) this.f3041a.f5073h.get()).m8473b();
            }
        });
        Trace.endSection();
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m3757d() {
        ArrayList arrayList = new ArrayList();
        synchronized (f5064k) {
            try {
                for (hm0 hm0Var : (C0905ua) f5065l.values()) {
                    hm0Var.m3763b();
                    arrayList.add(hm0Var.f5067b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static hm0 m3758e() {
        hm0 hm0Var;
        synchronized (f5064k) {
            try {
                hm0Var = (hm0) f5065l.get("[DEFAULT]");
                if (hm0Var == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + dy0.m2460k() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((x40) hm0Var.f5073h.get()).m8473b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return hm0Var;
    }

    /* JADX INFO: renamed from: f */
    public static hm0 m3759f(String str) {
        hm0 hm0Var;
        String str2;
        synchronized (f5064k) {
            try {
                hm0Var = (hm0) f5065l.get(str.trim());
                if (hm0Var == null) {
                    ArrayList arrayListM3757d = m3757d();
                    if (arrayListM3757d.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", arrayListM3757d);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
                ((x40) hm0Var.f5073h.get()).m8473b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return hm0Var;
    }

    /* JADX INFO: renamed from: i */
    public static hm0 m3760i(Context context, vn0 vn0Var) {
        hm0 hm0Var;
        AtomicReference atomicReference = fm0.f4035a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = fm0.f4035a;
            if (atomicReference2.get() == null) {
                fm0 fm0Var = new fm0();
                do {
                    if (atomicReference2.compareAndSet(null, fm0Var)) {
                        ComponentCallbacks2C0835sf.m7269b(application);
                        ComponentCallbacks2C0835sf.f11937e.m7270a(fm0Var);
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f5064k) {
            C0942va c0942va = f5065l;
            do0.m2309l("FirebaseApp name [DEFAULT] already exists!", !c0942va.containsKey("[DEFAULT]"));
            do0.m2307j(context, "Application context cannot be null.");
            hm0Var = new hm0(context, "[DEFAULT]", vn0Var);
            c0942va.put("[DEFAULT]", hm0Var);
        }
        hm0Var.m3766h();
        return hm0Var;
    }

    /* JADX INFO: renamed from: j */
    public static void m3761j(Context context) {
        synchronized (f5064k) {
            try {
                if (f5065l.containsKey("[DEFAULT]")) {
                    m3758e();
                    return;
                }
                vn0 vn0VarM8018a = vn0.m8018a(context);
                if (vn0VarM8018a == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                } else {
                    m3760i(context, vn0VarM8018a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3762a(em0 em0Var) {
        m3763b();
        if (this.f5070e.get() && ComponentCallbacks2C0835sf.f11937e.f11938a.get()) {
            em0Var.mo2282a(true);
        }
        this.f5074i.add(em0Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m3763b() {
        do0.m2309l("FirebaseApp was deleted", !this.f5071f.get());
    }

    /* JADX INFO: renamed from: c */
    public final Object m3764c(Class cls) {
        m3763b();
        return this.f5069d.mo5687a(cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hm0)) {
            return false;
        }
        hm0 hm0Var = (hm0) obj;
        hm0Var.m3763b();
        return this.f5067b.equals(hm0Var.f5067b);
    }

    /* JADX INFO: renamed from: g */
    public final String m3765g() {
        StringBuilder sb = new StringBuilder();
        m3763b();
        sb.append(do0.m2314q(this.f5067b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        m3763b();
        sb.append(do0.m2314q(this.f5068c.f13459b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    public final void m3766h() {
        HashMap map;
        if (!((UserManager) this.f5066a.getSystemService(UserManager.class)).isUserUnlocked()) {
            m3763b();
            Context context = this.f5066a;
            AtomicReference atomicReference = gm0.f4572b;
            if (atomicReference.get() == null) {
                gm0 gm0Var = new gm0(context);
                while (!atomicReference.compareAndSet(null, gm0Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(gm0Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        m3763b();
        C0925uu c0925uu = this.f5069d;
        m3763b();
        boolean zEquals = "[DEFAULT]".equals(this.f5067b);
        AtomicReference atomicReference2 = (AtomicReference) c0925uu.f12999f;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference2.compareAndSet(null, boolValueOf)) {
            if (atomicReference2.get() != null) {
                ((x40) this.f5073h.get()).m8473b();
            }
        }
        synchronized (c0925uu) {
            map = new HashMap((HashMap) c0925uu.f12994a);
        }
        c0925uu.m7806j(map, zEquals);
        ((x40) this.f5073h.get()).m8473b();
    }

    public final int hashCode() {
        return this.f5067b.hashCode();
    }

    public final String toString() {
        te0 te0Var = new te0(this);
        te0Var.m7515h(this.f5067b, "name");
        te0Var.m7515h(this.f5068c, "options");
        return te0Var.toString();
    }
}

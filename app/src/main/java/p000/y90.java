package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class y90 implements cd2, jt1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14794a;

    /* JADX INFO: renamed from: b */
    public boolean f14795b;

    /* JADX INFO: renamed from: c */
    public final Object f14796c;

    /* JADX INFO: renamed from: d */
    public Object f14797d;

    /* JADX INFO: renamed from: e */
    public Object f14798e;

    public y90(int i) {
        di1 di1Var;
        this.f14794a = i;
        switch (i) {
            case 9:
                this.f14796c = new ArrayList();
                if (!((AtomicBoolean) hl3.f5061b.f1076a).get()) {
                    try {
                        di1Var = do0.f3088n;
                    } catch (GeneralSecurityException e) {
                        throw new IllegalStateException(e);
                    }
                    break;
                } else {
                    di1Var = null;
                }
                this.f14797d = di1Var;
                this.f14798e = new HashMap();
                this.f14795b = false;
                return;
            default:
                this.f14796c = new ArrayList();
                this.f14795b = false;
                this.f14797d = new CopyOnWriteArrayList();
                return;
        }
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: a */
    public void mo722a() {
        if (!this.f14795b) {
            ((jt1) this.f14796c).mo722a();
        } else {
            this.f14795b = false;
            ((ht1) this.f14797d).m5182K(this);
        }
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: b */
    public void mo723b(ra0 ra0Var) {
        df0 df0Var = (df0) this.f14798e;
        while (true) {
            ra0 ra0Var2 = (ra0) df0Var.get();
            if (ra0Var2 == ua0.f12714a) {
                if (ra0Var != null) {
                    ra0Var.mo724c();
                    return;
                }
                return;
            } else {
                do {
                    if (df0Var.compareAndSet(ra0Var2, ra0Var)) {
                        if (ra0Var2 != null) {
                            ra0Var2.mo724c();
                            return;
                        }
                        return;
                    }
                } while (df0Var.get() == ra0Var2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m8759c() {
        aa0.m119f((aa0) this.f14798e, this, false);
    }

    /* JADX INFO: renamed from: d */
    public void m8760d(Object obj, String str) {
        s31 s31Var = new s31(13);
        ((s31) this.f14798e).f11803d = s31Var;
        this.f14798e = s31Var;
        s31Var.f11802c = obj;
        s31Var.f11801b = str;
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: e */
    public void mo725e(Object obj) {
        if (this.f14795b) {
            this.f14795b = false;
        }
        ((jt1) this.f14796c).mo725e(obj);
    }

    /* JADX INFO: renamed from: f */
    public void m8761f(String str, long j) {
        m8763h(str, String.valueOf(j));
    }

    /* JADX INFO: renamed from: g */
    public void m8762g(String str, boolean z) {
        m8763h(str, String.valueOf(z));
    }

    /* JADX INFO: renamed from: h */
    public void m8763h(String str, String str2) {
        xo1 xo1Var = new xo1(13);
        ((s31) this.f14798e).f11803d = xo1Var;
        this.f14798e = xo1Var;
        xo1Var.f11802c = str2;
        xo1Var.f11801b = str;
    }

    /* JADX INFO: renamed from: i */
    public File m8764i() {
        File fileM9087b;
        synchronized (((aa0) this.f14798e)) {
            try {
                z90 z90Var = (z90) this.f14796c;
                if (z90Var.f15318f != this) {
                    throw new IllegalStateException();
                }
                if (!z90Var.f15317e) {
                    ((boolean[]) this.f14797d)[0] = true;
                }
                fileM9087b = z90Var.m9087b(0);
                ((aa0) this.f14798e).f131a.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileM9087b;
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m8765j() {
        try {
            if (this.f14795b) {
                return;
            }
            Boolean boolM8767l = m8767l();
            this.f14797d = boolM8767l;
            if (boolM8767l == null) {
                ((wg0) ((km2) this.f14796c)).m8261a(new C0933v1(13));
            }
            this.f14795b = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    public synchronized boolean m8766k() {
        boolean z;
        boolean zBooleanValue;
        try {
            m8765j();
            Boolean bool = (Boolean) this.f14797d;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                hm0 hm0Var = ((FirebaseMessaging) this.f14798e).f2459a;
                hm0Var.m3763b();
                d20 d20Var = (d20) hm0Var.f5072g.get();
                synchronized (d20Var) {
                    z = d20Var.f2832a;
                }
                zBooleanValue = z;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: l */
    public Boolean m8767l() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        hm0 hm0Var = ((FirebaseMessaging) this.f14798e).f2459a;
        hm0Var.m3763b();
        Context context = hm0Var.f5066a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m8768m(boolean z) {
        uq1 uq1Var;
        this.f14795b = z;
        ArrayList arrayList = (ArrayList) this.f14796c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hu1 hu1Var = (hu1) obj;
            boolean z2 = hu1Var.f5231e && z;
            if (hu1Var.f5228b != z2) {
                hu1Var.f5228b = z2;
                if2 if2Var = hu1Var.f5229c;
                if (if2Var != null && (uq1Var = (uq1) if2Var.f5507c) != null) {
                    uq1Var.m7791b();
                }
            }
        }
    }

    @Override // p000.jt1
    public void onError(Throwable th) {
        ((jt1) this.f14796c).onError(th);
    }

    @Override // p000.cd2
    public void start() {
        ((C0980wb) this.f14796c).m8221b(EnumC0943vb.f13258m, this.f14795b ? 300000L : 60000L, new RunnableC0590m1(this, 23));
    }

    public String toString() {
        switch (this.f14794a) {
            case 5:
                boolean z = this.f14795b;
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f14796c);
                sb.append('{');
                String str = "";
                for (s31 s31Var = (s31) ((s31) this.f14797d).f11803d; s31Var != null; s31Var = (s31) s31Var.f11803d) {
                    Object obj = s31Var.f11802c;
                    if ((s31Var instanceof xo1) || obj != null || !z) {
                        sb.append(str);
                        String str2 = (String) s31Var.f11801b;
                        if (str2 != null) {
                            sb.append(str2);
                            sb.append('=');
                        }
                        if (obj == null || !obj.getClass().isArray()) {
                            sb.append(obj);
                        } else {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        }
                        str = ", ";
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public y90(jt1 jt1Var, ht1 ht1Var) {
        this.f14794a = 6;
        this.f14796c = jt1Var;
        this.f14797d = ht1Var;
        this.f14795b = true;
        this.f14798e = new df0(2);
    }

    public y90(String str, boolean z, String str2, String str3) {
        this.f14794a = 4;
        this.f14796c = str;
        this.f14797d = str2;
        this.f14795b = z;
        this.f14798e = str3;
    }

    public y90(qb0 qb0Var, xb0 xb0Var, d41 d41Var, boolean z) {
        this.f14794a = 8;
        this.f14796c = qb0Var;
        this.f14797d = xb0Var;
        this.f14798e = d41Var;
        this.f14795b = z;
    }

    public y90(w73 w73Var, C0980wb c0980wb, C1019xd c1019xd) {
        this.f14794a = 3;
        this.f14798e = w73Var;
        this.f14795b = false;
        this.f14796c = c0980wb;
        this.f14797d = c1019xd;
    }

    public y90(String str) {
        this.f14794a = 5;
        s31 s31Var = new s31(13);
        this.f14797d = s31Var;
        this.f14798e = s31Var;
        this.f14795b = false;
        this.f14796c = str;
    }

    public y90(i12 i12Var, oh2 oh2Var) {
        this.f14794a = 7;
        this.f14798e = new C0300e5(this, 2);
        this.f14797d = i12Var;
        this.f14796c = oh2Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y90(at0 at0Var) {
        this(2);
        this.f14794a = 2;
        this.f14798e = at0Var;
    }

    public y90(aa0 aa0Var, z90 z90Var) {
        this.f14794a = 0;
        this.f14798e = aa0Var;
        this.f14796c = z90Var;
        this.f14797d = z90Var.f15317e ? null : new boolean[aa0Var.f137m];
    }

    public y90(FirebaseMessaging firebaseMessaging, km2 km2Var) {
        this.f14794a = 1;
        this.f14798e = firebaseMessaging;
        this.f14796c = km2Var;
    }
}

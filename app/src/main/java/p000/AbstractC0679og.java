package p000;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.blockstore.restorecredential.internal.C0124c;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C0130a;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.IGmsServiceBroker;
import com.google.android.gms.common.internal.ServiceConnectionC0133d;
import com.google.android.gms.common.internal.zzd;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: og */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0679og {

    /* JADX INFO: renamed from: x */
    public static final rj0[] f8991x = new rj0[0];

    /* JADX INFO: renamed from: a */
    public volatile String f8992a;

    /* JADX INFO: renamed from: b */
    public C0351fj f8993b;

    /* JADX INFO: renamed from: c */
    public final Context f8994c;

    /* JADX INFO: renamed from: d */
    public final jn3 f8995d;

    /* JADX INFO: renamed from: e */
    public final xe3 f8996e;

    /* JADX INFO: renamed from: f */
    public final Object f8997f;

    /* JADX INFO: renamed from: g */
    public final Object f8998g;

    /* JADX INFO: renamed from: h */
    public IGmsServiceBroker f8999h;

    /* JADX INFO: renamed from: i */
    public InterfaceC0642ng f9000i;

    /* JADX INFO: renamed from: j */
    public IInterface f9001j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f9002k;

    /* JADX INFO: renamed from: l */
    public ServiceConnectionC0133d f9003l;

    /* JADX INFO: renamed from: m */
    public int f9004m;

    /* JADX INFO: renamed from: n */
    public final s82 f9005n;

    /* JADX INFO: renamed from: o */
    public final z42 f9006o;

    /* JADX INFO: renamed from: p */
    public final int f9007p;

    /* JADX INFO: renamed from: q */
    public final String f9008q;

    /* JADX INFO: renamed from: r */
    public volatile String f9009r;

    /* JADX INFO: renamed from: s */
    public volatile ja2 f9010s;

    /* JADX INFO: renamed from: t */
    public C0926uv f9011t;

    /* JADX INFO: renamed from: u */
    public boolean f9012u;

    /* JADX INFO: renamed from: v */
    public volatile vk3 f9013v;

    /* JADX INFO: renamed from: w */
    public final AtomicInteger f9014w;

    public AbstractC0679og(Context context, Looper looper, jn3 jn3Var, int i, s82 s82Var, z42 z42Var, String str) {
        Object obj = wy0.f14148d;
        this.f8992a = null;
        this.f8997f = new Object();
        this.f8998g = new Object();
        this.f9002k = new ArrayList();
        this.f9004m = 1;
        this.f9011t = null;
        this.f9012u = false;
        this.f9013v = null;
        this.f9014w = new AtomicInteger(0);
        do0.m2307j(context, "Context must not be null");
        this.f8994c = context;
        do0.m2307j(looper, "Looper must not be null");
        do0.m2307j(jn3Var, "Supervisor must not be null");
        this.f8995d = jn3Var;
        this.f8996e = new xe3(this, looper);
        this.f9007p = i;
        this.f9005n = s82Var;
        this.f9006o = z42Var;
        this.f9008q = str;
    }

    /* JADX INFO: renamed from: a */
    public void mo4492a(String str) {
        this.f8992a = str;
        m5867e();
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo1503b();

    /* JADX INFO: renamed from: c */
    public boolean mo4964c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public abstract IInterface mo1504d(IBinder iBinder);

    /* JADX INFO: renamed from: e */
    public final void m5867e() {
        this.f9014w.incrementAndGet();
        ArrayList arrayList = this.f9002k;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    e83 e83Var = (e83) arrayList.get(i);
                    synchronized (e83Var) {
                        e83Var.f3380a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f8998g) {
            this.f8999h = null;
        }
        m5873q(1, null);
    }

    /* JADX INFO: renamed from: f */
    public rj0[] mo1505f() {
        return f8991x;
    }

    /* JADX INFO: renamed from: g */
    public Bundle mo2194g() {
        return new Bundle();
    }

    /* JADX INFO: renamed from: h */
    public final void m5868h(IAccountAccessor iAccountAccessor, Set set) {
        AttributionSource attributionSource;
        Bundle bundleMo2194g = mo2194g();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.f9010s == null || (attributionSource = (AttributionSource) this.f9010s.f6097b) == null || attributionSource.getAttributionTag() == null) ? this.f9009r : attributionSource.getAttributionTag();
        String str = attributionTag;
        int i = this.f9007p;
        int i2 = xy0.f14628a;
        Scope[] scopeArr = C0130a.f1918u;
        Bundle bundle = new Bundle();
        rj0[] rj0VarArr = C0130a.f1919v;
        C0130a c0130a = new C0130a(6, i, i2, null, null, scopeArr, bundle, null, rj0VarArr, rj0VarArr, true, 0, false, str);
        c0130a.f1923d = this.f8994c.getPackageName();
        c0130a.f1926m = bundleMo2194g;
        if (set != null) {
            c0130a.f1925f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo4964c()) {
            c0130a.f1927n = new Account("<<default account>>", "com.google");
            if (iAccountAccessor != null) {
                c0130a.f1924e = iAccountAccessor.asBinder();
            }
        }
        c0130a.f1928o = f8991x;
        c0130a.f1929p = mo1505f();
        if (mo1518o()) {
            c0130a.f1932s = true;
        }
        try {
            synchronized (this.f8998g) {
                try {
                    IGmsServiceBroker iGmsServiceBroker = this.f8999h;
                    if (iGmsServiceBroker != null) {
                        iGmsServiceBroker.getService(new zzd(this, this.f9014w.get()), c0130a);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i3 = this.f9014w.get();
            xe3 xe3Var = this.f8996e;
            xe3Var.sendMessage(xe3Var.obtainMessage(6, i3, 3));
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i4 = this.f9014w.get();
            li3 li3Var = new li3(this, 8, null, null);
            xe3 xe3Var2 = this.f8996e;
            xe3Var2.sendMessage(xe3Var2.obtainMessage(1, i4, -1, li3Var));
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i5 = this.f9014w.get();
            li3 li3Var2 = new li3(this, 8, null, null);
            xe3 xe3Var3 = this.f8996e;
            xe3Var3.sendMessage(xe3Var3.obtainMessage(1, i5, -1, li3Var2));
        }
    }

    /* JADX INFO: renamed from: i */
    public final IInterface m5869i() {
        IInterface iInterface;
        synchronized (this.f8997f) {
            try {
                if (this.f9004m == 5) {
                    throw new DeadObjectException();
                }
                if (!m5870m()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f9001j;
                do0.m2307j(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    /* JADX INFO: renamed from: j */
    public abstract String mo1506j();

    /* JADX INFO: renamed from: k */
    public abstract String mo1507k();

    /* JADX INFO: renamed from: l */
    public boolean mo1508l() {
        return mo1503b() >= 211700000;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5870m() {
        boolean z;
        synchronized (this.f8997f) {
            z = this.f9004m == 4;
        }
        return z;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m5871n() {
        boolean z;
        synchronized (this.f8997f) {
            int i = this.f9004m;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo1518o() {
        return this instanceof C0124c;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean m5872p(int i, int i2, IInterface iInterface) {
        synchronized (this.f8997f) {
            try {
                if (this.f9004m != i) {
                    return false;
                }
                m5873q(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m5873q(int i, IInterface iInterface) {
        C0351fj c0351fj;
        do0.m2302e((i == 4) == (iInterface != null));
        synchronized (this.f8997f) {
            try {
                this.f9004m = i;
                this.f9001j = iInterface;
                Bundle bundle = null;
                if (i == 1) {
                    ServiceConnectionC0133d serviceConnectionC0133d = this.f9003l;
                    if (serviceConnectionC0133d != null) {
                        jn3 jn3Var = this.f8995d;
                        String str = (String) this.f8993b.f4001c;
                        do0.m2306i(str);
                        this.f8993b.getClass();
                        if (this.f9008q == null) {
                            this.f8994c.getClass();
                        }
                        jn3Var.m4553b(str, serviceConnectionC0133d, this.f8993b.f4000b);
                        this.f9003l = null;
                    }
                } else if (i == 2 || i == 3) {
                    ServiceConnectionC0133d serviceConnectionC0133d2 = this.f9003l;
                    if (serviceConnectionC0133d2 != null && (c0351fj = this.f8993b) != null) {
                        String str2 = (String) c0351fj.f4001c;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str2);
                        sb.append(" on com.google.android.gms");
                        Log.e("GmsClient", sb.toString());
                        jn3 jn3Var2 = this.f8995d;
                        String str3 = (String) this.f8993b.f4001c;
                        do0.m2306i(str3);
                        this.f8993b.getClass();
                        if (this.f9008q == null) {
                            this.f8994c.getClass();
                        }
                        jn3Var2.m4553b(str3, serviceConnectionC0133d2, this.f8993b.f4000b);
                        this.f9014w.incrementAndGet();
                    }
                    ServiceConnectionC0133d serviceConnectionC0133d3 = new ServiceConnectionC0133d(this, this.f9014w.get());
                    this.f9003l = serviceConnectionC0133d3;
                    String strMo1507k = mo1507k();
                    boolean zMo1508l = mo1508l();
                    this.f8993b = new C0351fj(4, strMo1507k, zMo1508l);
                    if (zMo1508l && mo1503b() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.f8993b.f4001c)));
                    }
                    jn3 jn3Var3 = this.f8995d;
                    String str4 = (String) this.f8993b.f4001c;
                    do0.m2306i(str4);
                    this.f8993b.getClass();
                    String name = this.f9008q;
                    if (name == null) {
                        name = this.f8994c.getClass().getName();
                    }
                    C0926uv c0926uvM4552a = jn3Var3.m4552a(new gm3(str4, this.f8993b.f4000b), serviceConnectionC0133d3, name);
                    if (!(c0926uvM4552a.f13008b == 0)) {
                        String str5 = (String) this.f8993b.f4001c;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 34 + "com.google.android.gms".length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str5);
                        sb2.append(" on com.google.android.gms");
                        Log.w("GmsClient", sb2.toString());
                        int i2 = c0926uvM4552a.f13008b;
                        if (i2 == -1) {
                            i2 = 16;
                        }
                        if (c0926uvM4552a.f13009c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", c0926uvM4552a.f13009c);
                        }
                        int i3 = this.f9014w.get();
                        ui3 ui3Var = new ui3(this, i2, bundle);
                        xe3 xe3Var = this.f8996e;
                        xe3Var.sendMessage(xe3Var.obtainMessage(7, i3, -1, ui3Var));
                    }
                } else if (i == 4) {
                    do0.m2306i(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

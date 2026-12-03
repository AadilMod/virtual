package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class d13 {

    /* JADX INFO: renamed from: n */
    public static volatile ScheduledExecutorService f2817n;

    /* JADX INFO: renamed from: o */
    public static final Object f2818o = new Object();

    /* JADX INFO: renamed from: a */
    public final Object f2819a;

    /* JADX INFO: renamed from: b */
    public final PowerManager.WakeLock f2820b;

    /* JADX INFO: renamed from: c */
    public int f2821c;

    /* JADX INFO: renamed from: d */
    public ScheduledFuture f2822d;

    /* JADX INFO: renamed from: e */
    public long f2823e;

    /* JADX INFO: renamed from: f */
    public final HashSet f2824f;

    /* JADX INFO: renamed from: g */
    public boolean f2825g;

    /* JADX INFO: renamed from: h */
    public ze3 f2826h;

    /* JADX INFO: renamed from: i */
    public final w11 f2827i;

    /* JADX INFO: renamed from: j */
    public final String f2828j;

    /* JADX INFO: renamed from: k */
    public final HashMap f2829k;

    /* JADX INFO: renamed from: l */
    public final AtomicInteger f2830l;

    /* JADX INFO: renamed from: m */
    public final ScheduledExecutorService f2831m;

    public d13(Context context) {
        boolean zBooleanValue;
        String packageName = context.getPackageName();
        this.f2819a = new Object();
        this.f2821c = 0;
        this.f2824f = new HashSet();
        this.f2825g = true;
        this.f2827i = w11.f13679c;
        this.f2829k = new HashMap();
        this.f2830l = new AtomicInteger(0);
        do0.m2305h("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f2826h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f2828j = "wake:com.google.firebase.iid.WakeLockHolder";
        } else {
            this.f2828j = "wake:com.google.firebase.iid.WakeLockHolder".length() != 0 ? "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder") : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new C0961vt(sb.toString(), 12);
        }
        this.f2820b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
        Method method = v33.f13131a;
        synchronized (v33.class) {
            Boolean bool = v33.f13133c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = by0.m1242g(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                v33.f13133c = Boolean.valueOf(zBooleanValue);
            }
        }
        if (zBooleanValue) {
            int i = zk2.f15593a;
            packageName = (packageName == null || packageName.trim().isEmpty()) ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfo = w33.m8130a(context).f8298b.getPackageManager().getApplicationInfo(packageName, 0);
                    if (applicationInfo == null) {
                        Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                    } else {
                        int i2 = applicationInfo.uid;
                        workSource = new WorkSource();
                        Method method2 = v33.f13132b;
                        if (method2 != null) {
                            try {
                                method2.invoke(workSource, Integer.valueOf(i2), packageName);
                            } catch (Exception e) {
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
                            }
                        } else {
                            Method method3 = v33.f13131a;
                            if (method3 != null) {
                                try {
                                    method3.invoke(workSource, Integer.valueOf(i2));
                                } catch (Exception e2) {
                                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
                                }
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("WorkSourceUtil", "Could not find package: ".concat(packageName));
                }
            }
            if (workSource != null) {
                try {
                    this.f2820b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e3) {
                    Log.wtf("WakeLock", e3.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f2817n;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f2818o) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f2817n;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f2817n = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f2831m = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    public final void m2154a() {
        this.f2830l.incrementAndGet();
        long jMin = Math.min(60000L, Math.max(Math.min(Long.MAX_VALUE, 31622400000L), 1L));
        synchronized (this.f2819a) {
            try {
                if (!m2155b()) {
                    this.f2826h = ze3.f15426a;
                    this.f2820b.acquire();
                    this.f2827i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f2821c++;
                if (this.f2825g) {
                    TextUtils.isEmpty(null);
                }
                ag3 ag3Var = (ag3) this.f2829k.get(null);
                if (ag3Var == null) {
                    ag3Var = new ag3();
                    this.f2829k.put(null, ag3Var);
                }
                ag3Var.f270a++;
                this.f2827i.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = Long.MAX_VALUE - jElapsedRealtime > jMin ? jElapsedRealtime + jMin : Long.MAX_VALUE;
                if (j > this.f2823e) {
                    this.f2823e = j;
                    ScheduledFuture scheduledFuture = this.f2822d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f2822d = this.f2831m.schedule(new pm2(this, 10), jMin, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2155b() {
        boolean z;
        synchronized (this.f2819a) {
            z = this.f2821c > 0;
        }
        return z;
    }

    /* JADX INFO: renamed from: c */
    public final void m2156c() {
        if (this.f2830l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f2828j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f2819a) {
            try {
                if (this.f2825g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f2829k.containsKey(null)) {
                    ag3 ag3Var = (ag3) this.f2829k.get(null);
                    if (ag3Var != null) {
                        int i = ag3Var.f270a - 1;
                        ag3Var.f270a = i;
                        if (i == 0) {
                            this.f2829k.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f2828j).concat(" counter does not exist"));
                }
                m2158e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2157d() {
        HashSet hashSet = this.f2824f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        qm0.m6792b();
    }

    /* JADX INFO: renamed from: e */
    public final void m2158e() {
        synchronized (this.f2819a) {
            try {
                if (m2155b()) {
                    if (this.f2825g) {
                        int i = this.f2821c - 1;
                        this.f2821c = i;
                        if (i > 0) {
                            return;
                        }
                    } else {
                        this.f2821c = 0;
                    }
                    m2157d();
                    Iterator it = this.f2829k.values().iterator();
                    while (it.hasNext()) {
                        ((ag3) it.next()).f270a = 0;
                    }
                    this.f2829k.clear();
                    ScheduledFuture scheduledFuture = this.f2822d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f2822d = null;
                        this.f2823e = 0L;
                    }
                    if (this.f2820b.isHeld()) {
                        try {
                            try {
                                this.f2820b.release();
                                if (this.f2826h != null) {
                                    this.f2826h = null;
                                }
                            } catch (RuntimeException e) {
                                if (!e.getClass().equals(RuntimeException.class)) {
                                    throw e;
                                }
                                Log.e("WakeLock", String.valueOf(this.f2828j).concat(" failed to release!"), e);
                                if (this.f2826h != null) {
                                    this.f2826h = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f2826h != null) {
                                this.f2826h = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f2828j).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

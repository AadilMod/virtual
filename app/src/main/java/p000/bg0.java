package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final class bg0 {

    /* JADX INFO: renamed from: h */
    public static final boolean f1277h = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a */
    public final r91 f1278a;

    /* JADX INFO: renamed from: b */
    public final ae0 f1279b;

    /* JADX INFO: renamed from: c */
    public final vg1 f1280c;

    /* JADX INFO: renamed from: d */
    public final C0925uu f1281d;

    /* JADX INFO: renamed from: e */
    public final C0351fj f1282e;

    /* JADX INFO: renamed from: f */
    public final d10 f1283f;

    /* JADX INFO: renamed from: g */
    public final if2 f1284g;

    public bg0(vg1 vg1Var, w73 w73Var, jy0 jy0Var, jy0 jy0Var2, jy0 jy0Var3, jy0 jy0Var4) {
        this.f1280c = vg1Var;
        i12 i12Var = new i12(w73Var);
        if2 if2Var = new if2(4);
        this.f1284g = if2Var;
        synchronized (this) {
            synchronized (if2Var) {
                if2Var.f5509e = this;
            }
        }
        this.f1279b = new ae0(19);
        this.f1278a = new r91(0);
        C0925uu c0925uu = new C0925uu();
        c0925uu.f13000m = f40.m2954w(150, new my0(c0925uu, 15));
        c0925uu.f12994a = jy0Var;
        c0925uu.f12995b = jy0Var2;
        c0925uu.f12996c = jy0Var3;
        c0925uu.f12997d = jy0Var4;
        c0925uu.f12998e = this;
        c0925uu.f12999f = this;
        this.f1281d = c0925uu;
        this.f1283f = new d10(i12Var);
        this.f1282e = new C0351fj();
        vg1Var.f13361d = this;
    }

    /* JADX INFO: renamed from: c */
    public static void m1035c(hg0 hg0Var) {
        Bitmap bitmap;
        if (Log.isLoggable("GlideMemoryTracking", 3)) {
            Object obj = hg0Var.f4959c.get();
            if (obj instanceof Bitmap) {
                bitmap = (Bitmap) obj;
            } else {
                bitmap = obj instanceof BitmapDrawable ? ((BitmapDrawable) obj).getBitmap() : null;
            }
            if (bitmap == null) {
                return;
            }
            System.identityHashCode(bitmap);
            String str = Build.DEVICE;
            bitmap.getWidth();
            bitmap.getHeight();
            iw2.m4264n(bitmap);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m1036f(j82 j82Var) {
        if (j82Var instanceof hg0) {
            ((hg0) j82Var).m3709d();
        } else {
            pt1.m6581o("Cannot release anything but an EngineResource");
        }
    }

    /* JADX INFO: renamed from: a */
    public final o51 m1037a(ey0 ey0Var, Object obj, na1 na1Var, int i, int i2, Class cls, Class cls2, oz1 oz1Var, t90 t90Var, C0353fl c0353fl, boolean z, boolean z2, xu1 xu1Var, boolean z3, boolean z4, lh2 lh2Var, ExecutorC0413h7 executorC0413h7) {
        long jElapsedRealtimeNanos;
        if (f1277h) {
            int i3 = sf1.f11944a;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.f1279b.getClass();
        gg0 gg0Var = new gg0(obj, na1Var, i, i2, c0353fl, cls, cls2, xu1Var);
        synchronized (this) {
            try {
                hg0 hg0VarM1038b = m1038b(gg0Var, z3, jElapsedRealtimeNanos);
                if (hg0VarM1038b == null) {
                    return m1041g(ey0Var, obj, na1Var, i, i2, cls, cls2, oz1Var, t90Var, c0353fl, z, z2, xu1Var, z3, z4, lh2Var, executorC0413h7, gg0Var, jElapsedRealtimeNanos);
                }
                lh2Var.m5049f(hg0VarM1038b, 5);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final hg0 m1038b(gg0 gg0Var, boolean z, long j) {
        hg0 hg0Var;
        Object obj;
        bg0 bg0Var;
        gg0 gg0Var2;
        hg0 hg0Var2;
        if (z) {
            if2 if2Var = this.f1284g;
            synchronized (if2Var) {
                C1009x3 c1009x3 = (C1009x3) ((HashMap) if2Var.f5507c).get(gg0Var);
                if (c1009x3 == null) {
                    hg0Var = null;
                } else {
                    hg0Var = (hg0) c1009x3.get();
                    if (hg0Var == null) {
                        if2Var.m4080s(c1009x3);
                    }
                }
            }
            if (hg0Var != null) {
                hg0Var.m3706a();
            }
            if (hg0Var != null) {
                if (f1277h) {
                    int i = sf1.f11944a;
                    SystemClock.elapsedRealtimeNanos();
                    Objects.toString(gg0Var);
                }
                if (Log.isLoggable("GlideMemoryTracking", 3)) {
                    m1035c(hg0Var);
                }
                return hg0Var;
            }
            vg1 vg1Var = this.f1280c;
            synchronized (vg1Var) {
                og1 og1Var = (og1) vg1Var.f10313a.remove(gg0Var);
                if (og1Var == null) {
                    obj = null;
                } else {
                    vg1Var.f10315c -= (long) og1Var.f9030b;
                    obj = og1Var.f9029a;
                }
            }
            j82 j82Var = (j82) obj;
            if (j82Var == null) {
                bg0Var = this;
                gg0Var2 = gg0Var;
                hg0Var2 = null;
            } else if (j82Var instanceof hg0) {
                hg0Var2 = (hg0) j82Var;
                bg0Var = this;
                gg0Var2 = gg0Var;
            } else {
                bg0Var = this;
                gg0Var2 = gg0Var;
                hg0Var2 = new hg0(j82Var, true, true, gg0Var2, bg0Var);
            }
            if (hg0Var2 != null) {
                hg0Var2.m3706a();
                bg0Var.f1284g.m4055d(gg0Var2, hg0Var2);
            }
            if (hg0Var2 != null) {
                if (f1277h) {
                    int i2 = sf1.f11944a;
                    SystemClock.elapsedRealtimeNanos();
                    Objects.toString(gg0Var2);
                }
                if (Log.isLoggable("GlideMemoryTracking", 3)) {
                    m1035c(hg0Var2);
                }
                return hg0Var2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m1039d(fg0 fg0Var, gg0 gg0Var, hg0 hg0Var) {
        if (hg0Var != null) {
            try {
                if (hg0Var.f4957a) {
                    this.f1284g.m4055d(gg0Var, hg0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        r91 r91Var = this.f1278a;
        r91Var.getClass();
        fg0Var.getClass();
        HashMap map = r91Var.f11413a;
        if (fg0Var == map.get(gg0Var)) {
            map.remove(gg0Var);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1040e(na1 na1Var, hg0 hg0Var) {
        if2 if2Var = this.f1284g;
        synchronized (if2Var) {
            C1009x3 c1009x3 = (C1009x3) ((HashMap) if2Var.f5507c).remove(na1Var);
            if (c1009x3 != null) {
                c1009x3.f14217c = null;
                c1009x3.clear();
            }
        }
        if (hg0Var.f4957a) {
        } else {
            this.f1282e.m3088d(hg0Var, false);
        }
    }

    /* JADX INFO: renamed from: g */
    public final o51 m1041g(ey0 ey0Var, Object obj, na1 na1Var, int i, int i2, Class cls, Class cls2, oz1 oz1Var, t90 t90Var, Map map, boolean z, boolean z2, xu1 xu1Var, boolean z3, boolean z4, lh2 lh2Var, Executor executor, gg0 gg0Var, long j) {
        jy0 jy0Var;
        fg0 fg0Var = (fg0) this.f1278a.f11413a.get(gg0Var);
        if (fg0Var != null) {
            fg0Var.m3056a(lh2Var, executor);
            if (f1277h) {
                int i3 = sf1.f11944a;
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(gg0Var);
            }
            return new o51(this, lh2Var, fg0Var);
        }
        fg0 fg0Var2 = (fg0) ((o51) this.f1281d.f13000m).mo5508f();
        synchronized (fg0Var2) {
            fg0Var2.f3930q = gg0Var;
            fg0Var2.f3931r = z3;
            fg0Var2.f3932s = z4;
        }
        d10 d10Var = this.f1283f;
        k40 k40Var = (k40) ((o51) d10Var.f2811d).mo5508f();
        int i4 = d10Var.f2809b;
        d10Var.f2809b = i4 + 1;
        i40 i40Var = k40Var.f6546a;
        i12 i12Var = k40Var.f6549d;
        i40Var.f5359c = ey0Var;
        i40Var.f5360d = obj;
        i40Var.f5370n = na1Var;
        i40Var.f5361e = i;
        i40Var.f5362f = i2;
        i40Var.f5372p = t90Var;
        i40Var.f5363g = cls;
        i40Var.f5364h = i12Var;
        i40Var.f5367k = cls2;
        i40Var.f5371o = oz1Var;
        i40Var.f5365i = xu1Var;
        i40Var.f5366j = map;
        i40Var.f5373q = z;
        i40Var.f5374r = z2;
        k40Var.f6553n = ey0Var;
        k40Var.f6554o = na1Var;
        k40Var.f6555p = oz1Var;
        k40Var.f6556q = gg0Var;
        k40Var.f6557r = i;
        k40Var.f6558s = i2;
        k40Var.f6559t = t90Var;
        k40Var.f6560u = xu1Var;
        k40Var.f6561v = fg0Var2;
        k40Var.f6562w = i4;
        k40Var.f6544K = 1;
        k40Var.f6563x = obj;
        k40Var.f6564y = ey0Var.f3711h;
        k40Var.f6565z = (Supplier) xu1Var.m8648c(k40.f6533M);
        r91 r91Var = this.f1278a;
        r91Var.getClass();
        r91Var.f11413a.put(gg0Var, fg0Var2);
        fg0Var2.m3056a(lh2Var, executor);
        synchronized (fg0Var2) {
            fg0Var2.f3939z = k40Var;
            int iM4638v = k40Var.m4638v(1);
            if (iM4638v == 2 || iM4638v == 3) {
                jy0Var = fg0Var2.f3926m;
            } else {
                jy0Var = fg0Var2.f3932s ? fg0Var2.f3928o : fg0Var2.f3927n;
            }
            jy0Var.execute(k40Var);
        }
        if (f1277h) {
            int i5 = sf1.f11944a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(gg0Var);
        }
        return new o51(this, lh2Var, fg0Var2);
    }
}

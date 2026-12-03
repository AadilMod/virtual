package p000;

import android.util.Log;
import android.view.View;
import android.view.animation.Interpolator;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ba0 implements s90 {

    /* JADX INFO: renamed from: a */
    public long f1211a;

    /* JADX INFO: renamed from: b */
    public boolean f1212b;

    /* JADX INFO: renamed from: c */
    public final Object f1213c;

    /* JADX INFO: renamed from: d */
    public Object f1214d;

    /* JADX INFO: renamed from: e */
    public Object f1215e;

    /* JADX INFO: renamed from: f */
    public Object f1216f;

    public ba0(File file) {
        this.f1215e = new C0097c8(28);
        this.f1214d = file;
        this.f1211a = 262144000L;
        this.f1212b = true;
        this.f1213c = new ev1(17);
    }

    /* JADX INFO: renamed from: a */
    public void m998a() {
        if (this.f1212b) {
            ArrayList arrayList = (ArrayList) this.f1213c;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((e03) obj).m2489b();
            }
            this.f1212b = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized aa0 m999b() {
        try {
            if (((aa0) this.f1216f) == null) {
                this.f1216f = aa0.m122y((File) this.f1214d, this.f1211a, this.f1212b);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (aa0) this.f1216f;
    }

    /* JADX INFO: renamed from: c */
    public void m1000c() {
        View view;
        if (this.f1212b) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.f1213c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e03 e03Var = (e03) obj;
            long j = this.f1211a;
            if (j >= 0) {
                e03Var.m2490c(j);
            }
            Interpolator interpolator = (Interpolator) this.f1214d;
            if (interpolator != null && (view = (View) e03Var.f3268a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (((f03) this.f1215e) != null) {
                e03Var.m2491d((qr2) this.f1216f);
            }
            View view2 = (View) e03Var.f3268a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f1212b = true;
    }

    @Override // p000.s90
    /* JADX INFO: renamed from: f */
    public void mo1001f(na1 na1Var, o51 o51Var) {
        u90 u90Var;
        String strM2849v = ((ev1) this.f1213c).m2849v(na1Var);
        C0097c8 c0097c8 = (C0097c8) this.f1215e;
        synchronized (c0097c8) {
            u90Var = (u90) ((HashMap) c0097c8.f1599b).get(strM2849v);
            if (u90Var == null) {
                v90 v90Var = (v90) c0097c8.f1600c;
                synchronized (v90Var.f13208a) {
                    u90Var = (u90) v90Var.f13208a.poll();
                }
                if (u90Var == null) {
                    u90Var = new u90();
                }
                ((HashMap) c0097c8.f1599b).put(strM2849v, u90Var);
            }
            u90Var.f12707b++;
        }
        u90Var.f12706a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(na1Var);
            }
            try {
                aa0 aa0VarM999b = m999b();
                if (aa0VarM999b.m124A(strM2849v) == null) {
                    y90 y90VarM131x = aa0VarM999b.m131x(strM2849v);
                    if (y90VarM131x == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strM2849v));
                    }
                    try {
                        if (((qf0) o51Var.f8859b).mo1331g(o51Var.f8860c, y90VarM131x.m8764i(), (xu1) o51Var.f8861d)) {
                            aa0.m119f((aa0) y90VarM131x.f14798e, y90VarM131x, true);
                            y90VarM131x.f14795b = true;
                        }
                        if (!y90VarM131x.f14795b) {
                            try {
                                y90VarM131x.m8759c();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (!y90VarM131x.f14795b) {
                            try {
                                y90VarM131x.m8759c();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            ((C0097c8) this.f1215e).m1347y(strM2849v);
        } catch (Throwable th2) {
            ((C0097c8) this.f1215e).m1347y(strM2849v);
            throw th2;
        }
    }

    @Override // p000.s90
    /* JADX INFO: renamed from: g */
    public File mo1002g(na1 na1Var) {
        String strM2849v = ((ev1) this.f1213c).m2849v(na1Var);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(na1Var);
        }
        try {
            o51 o51VarM124A = m999b().m124A(strM2849v);
            if (o51VarM124A == null) {
                return null;
            }
            File[] fileArr = (File[]) o51VarM124A.f8860c;
            return fileArr != null ? fileArr[0] : new File(((aa0) o51VarM124A.f8861d).f131a, ((String) o51VarM124A.f8859b).concat(".0"));
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    public ba0() {
        this.f1211a = -1L;
        this.f1216f = new qr2(this);
        this.f1213c = new ArrayList();
    }
}

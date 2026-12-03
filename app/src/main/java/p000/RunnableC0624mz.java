package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.aadil.virtual.R;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.inappmessaging.model.MessageType;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;

/* JADX INFO: renamed from: mz */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0624mz implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8106a;

    /* JADX INFO: renamed from: b */
    public Object f8107b;

    /* JADX INFO: renamed from: c */
    public Object f8108c;

    /* JADX INFO: renamed from: d */
    public Object f8109d;

    public /* synthetic */ RunnableC0624mz(Object obj, Object obj2, Object obj3, int i) {
        this.f8106a = i;
        this.f8107b = obj;
        this.f8108c = obj2;
        this.f8109d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n31 n31VarMo589a;
        Object zm0Var;
        zq0 zq0Var;
        long j;
        kv1 kv1Var;
        double d;
        double d2;
        int i;
        Task taskM6557b;
        int i2 = 3;
        Object objCall = null;
        int i3 = 0;
        switch (this.f8106a) {
            case 0:
                try {
                    File file = C0661nz.f8742a;
                    File filesDir = ((Context) this.f8107b).getFilesDir();
                    filesDir.getClass();
                    if (!C0661nz.m5745v(filesDir).equals(C0661nz.f8761t)) {
                        C0661nz.m5727d(filesDir);
                    }
                    File[] fileArrListFiles = ((File) this.f8108c).listFiles();
                    if (fileArrListFiles == null) {
                        fileArrListFiles = new File[0];
                    }
                    if (fileArrListFiles.length != 0) {
                        C0661nz.m5736m((Context) this.f8107b);
                        break;
                    }
                } catch (Throwable unused) {
                }
                ((Handler) this.f8109d).postDelayed(this, 4000L);
                return;
            case 1:
                y30 y30Var = (y30) this.f8109d;
                l72 l72Var = y30Var.f14708a;
                iw1 iw1Var = y30Var.f14709b;
                rr1 rr1Var = (rr1) this.f8107b;
                mw2 mw2Var = (mw2) ((xv1) this.f8108c).f14600b;
                s31 s31Var = l72Var.f7107k;
                s31 s31Var2 = l72Var.f7105i;
                if (s31Var2.m7184K()) {
                    s31Var2.m7205p("set: " + iw1Var, null, new Object[0]);
                }
                if (s31Var.m7184K()) {
                    s31Var.m7205p("set: " + iw1Var + " " + rr1Var, null, new Object[0]);
                }
                rr1 rr1VarM2469v = dy0.m2469v(rr1Var, new mx2(l72Var.f7110n.m2336g(iw1Var, new ArrayList())), dy0.m2457h(l72Var.f7098b));
                long j2 = l72Var.f7108l;
                l72Var.f7108l = 1 + j2;
                do2 do2Var = l72Var.f7110n;
                l72Var.m4993i((List) do2Var.f3098g.m8922a(new yn2(do2Var, true, iw1Var, rr1Var, j2, rr1VarM2469v, 0)));
                l72Var.f7099c.m3179e("p", iw1Var.m4220a(), rr1Var.mo1777n(true), null, new i72(l72Var, iw1Var, j2, mw2Var, 1));
                l72Var.m4995k(l72Var.m4988a(iw1Var));
                return;
            case 2:
                ak2 ak2Var = (ak2) this.f8107b;
                fn1 fn1Var = (fn1) this.f8108c;
                if (((n60) this.f8109d).f8243l != null) {
                    ak2Var = ((n60) this.f8109d).f8243l;
                    fn1Var = new fn1();
                }
                try {
                    ((n60) this.f8109d).f8241j.mo5548r(ak2Var, fn1Var);
                    return;
                } catch (RuntimeException e) {
                    mh1.f7791q.log(Level.WARNING, "Exception thrown by onClose() in ClientCall", (Throwable) e);
                    return;
                }
            case 3:
                dn0 dn0Var = (dn0) this.f8109d;
                Activity activity = (Activity) this.f8107b;
                AbstractC0071bi abstractC0071bi = (AbstractC0071bi) this.f8108c;
                if (dn0Var.f3059p == null) {
                    return;
                }
                ym0 ym0Var = new ym0(dn0Var, activity);
                HashMap map = new HashMap();
                l41 l41Var = dn0Var.f3059p;
                ArrayList arrayList = new ArrayList();
                int i4 = cn0.f1765a[l41Var.f7059a.ordinal()];
                if (i4 == 1) {
                    arrayList.add(((C0311eg) l41Var).f3487f);
                } else if (i4 == 2) {
                    arrayList.add(((ao1) l41Var).f897f);
                } else if (i4 == 3) {
                    arrayList.add(((r31) l41Var).f11354d);
                } else if (i4 != 4) {
                    arrayList.add(new C1045y2(null, null));
                } else {
                    C0648nm c0648nm = (C0648nm) l41Var;
                    arrayList.add(c0648nm.f8530f);
                    arrayList.add(c0648nm.f8531g);
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    C1045y2 c1045y2 = (C1045y2) obj;
                    if (c1045y2 == null || TextUtils.isEmpty(c1045y2.f14686a)) {
                        Log.isLoggable("FIAM.Display", 4);
                        zm0Var = ym0Var;
                    } else {
                        zm0Var = new zm0(dn0Var, c1045y2, activity);
                    }
                    map.put(c1045y2, zm0Var);
                }
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListenerMo1053e = abstractC0071bi.mo1053e(map, ym0Var);
                if (onGlobalLayoutListenerMo1053e != null) {
                    abstractC0071bi.mo1051c().getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListenerMo1053e);
                }
                l41 l41Var2 = dn0Var.f3059p;
                if (l41Var2.f7059a == MessageType.CARD) {
                    C0648nm c0648nm2 = (C0648nm) l41Var2;
                    n31VarMo589a = c0648nm2.f8532h;
                    n31 n31Var = c0648nm2.f8533i;
                    if (dn0Var.f3057n.getResources().getConfiguration().orientation != 1 ? !(n31Var == null || TextUtils.isEmpty(n31Var.f8173a)) : !(n31VarMo589a != null && !TextUtils.isEmpty(n31VarMo589a.f8173a))) {
                        n31VarMo589a = n31Var;
                    }
                } else {
                    n31VarMo589a = l41Var2.mo589a();
                }
                bn0 bn0Var = new bn0(dn0Var, abstractC0071bi, activity, onGlobalLayoutListenerMo1053e);
                if (n31VarMo589a == null || TextUtils.isEmpty(n31VarMo589a.f8173a)) {
                    bn0Var.m1115l();
                    return;
                }
                dk0 dk0Var = dn0Var.f3052c;
                String str = n31VarMo589a.f8173a;
                dk0Var.getClass();
                yx0.m8972m();
                gb1 gb1Var = new gb1();
                hb1 hb1Var = new hb1("image/*");
                HashMap map2 = new HashMap(gb1Var.f4421a.size());
                for (Map.Entry entry : gb1Var.f4421a.entrySet()) {
                    map2.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
                }
                gb1Var.f4421a = map2;
                List arrayList2 = (List) gb1Var.f4421a.get("Accept");
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    gb1Var.f4421a.put("Accept", arrayList2);
                }
                arrayList2.add(hb1Var);
                t72 t72VarM7448E = dk0Var.f3024a.m9080l(Drawable.class).m7448E(new ly0(str, new ib1(gb1Var.f4421a)));
                h40 h40Var = h40.f4824a;
                t72VarM7448E.getClass();
                t72 t72Var = (t72) t72VarM7448E.m9176n(ic0.f5462f, h40Var).m9176n(sx0.f12151a, h40Var);
                o51 o51Var = new o51(dk0Var, t72Var);
                t72Var.m7451w(new fy0(dn0Var.f3059p, dn0Var.f3060q));
                o51Var.f8860c = activity.getClass().getSimpleName();
                o51Var.m5796r();
                t72Var.m9172j(R.drawable.image_placeholder);
                yx0.m8972m();
                ImageView imageViewMo1051c = abstractC0071bi.mo1051c();
                yx0.m8972m();
                bn0Var.f1352d = imageViewMo1051c;
                t72Var.m7445B(bn0Var, t72Var);
                o51Var.f8859b = bn0Var;
                o51Var.m5796r();
                return;
            case 4:
                ii3 ii3Var = lg0.f7224e;
                if (((w71) ((ph2) this.f8109d).f10337d).f13758y.f3204a == EnumC0254cw.f2729e) {
                    return;
                }
                t71 t71Var = ((w71) ((ph2) this.f8109d).f10337d).f13757x;
                ph2 ph2Var = (ph2) this.f8109d;
                t71 t71Var2 = (t71) ph2Var.f10336c;
                w71 w71Var = (w71) ph2Var.f10337d;
                if (t71Var == t71Var2) {
                    w71Var.f13757x = null;
                    ((w71) ((ph2) this.f8109d).f10337d).f13747n.m5377b();
                    w71.m8149f((w71) ((ph2) this.f8109d).f10337d, EnumC0254cw.f2728d);
                    ph2 ph2Var2 = (ph2) this.f8109d;
                    w71 w71Var2 = (w71) ph2Var2.f10337d;
                    jm2 jm2Var = w71Var2.f13732A;
                    String str2 = w71Var2.f13733B;
                    String strM6480a = ph2.m6480a(ph2Var2, w71Var2.f13747n.m5376a());
                    String str3 = (String) ((w71) ((ph2) this.f8109d).f10337d).f13747n.m5376a().f6118a.get(ii3Var);
                    String str4 = str3 != null ? str3 : "";
                    String strMo1046a = ((r90) this.f8107b).mo1046a();
                    ph2 ph2Var3 = (ph2) this.f8109d;
                    String strM6481b = ph2.m6481b(ph2Var3, (ce2) ((w71) ph2Var3.f10337d).f13747n.m5376a().f6118a.get(ay0.f1041b));
                    jm2Var.f6272a.mo6868d(jm2.f6268b, y31.m8727A(str2), y31.m8730x(strM6480a, str4, strMo1046a));
                    jm2Var.f6272a.mo6869j(jm2.f6271e, -1L, y31.m8727A(str2), y31.m8730x(strM6481b, strM6480a, str4));
                    return;
                }
                if (w71Var.f13756w == t71Var2) {
                    jm2 jm2Var2 = w71Var.f13732A;
                    String str5 = w71Var.f13733B;
                    String strM6480a2 = ph2.m6480a(ph2Var, w71Var.f13747n.m5376a());
                    String str6 = (String) ((w71) ((ph2) this.f8109d).f10337d).f13747n.m5376a().f6118a.get(ii3Var);
                    jm2Var2.f6272a.mo6868d(jm2.f6270d, y31.m8727A(str5), y31.m8730x(strM6480a2, str6 != null ? str6 : ""));
                    wx0.m8392p(((w71) ((ph2) this.f8109d).f10337d).f13758y.f3204a, "Expected state is CONNECTING, actual state is %s", ((w71) ((ph2) this.f8109d).f10337d).f13758y.f3204a == EnumC0254cw.f2725a);
                    C0609mk c0609mk = ((w71) ((ph2) this.f8109d).f10337d).f13747n;
                    lg0 lg0Var = (lg0) ((List) c0609mk.f7887c).get(c0609mk.f7885a);
                    int i6 = c0609mk.f7886b + 1;
                    c0609mk.f7886b = i6;
                    if (i6 >= lg0Var.f7227a.size()) {
                        c0609mk.f7885a++;
                        c0609mk.f7886b = 0;
                    }
                    C0609mk c0609mk2 = ((w71) ((ph2) this.f8109d).f10337d).f13747n;
                    int i7 = c0609mk2.f7885a;
                    int size2 = ((List) c0609mk2.f7887c).size();
                    w71 w71Var3 = (w71) ((ph2) this.f8109d).f10337d;
                    if (i7 < size2) {
                        w71.m8150g(w71Var3);
                        return;
                    }
                    w71Var3.f13756w = null;
                    w71Var3.f13747n.m5377b();
                    w71 w71Var4 = (w71) ((ph2) this.f8109d).f10337d;
                    ak2 ak2Var2 = (ak2) this.f8108c;
                    w71Var4.f13746m.m3115d();
                    wx0.m8383g("The error status must not be OK", !ak2Var2.m240f());
                    w71Var4.m8152h(new C0290dw(EnumC0254cw.f2727c, ak2Var2));
                    if (w71Var4.f13744k) {
                        return;
                    }
                    if (w71Var4.f13749p == null) {
                        w71Var4.f13736c.getClass();
                        w71Var4.f13749p = vg3.m7984s();
                    }
                    long jM4484a = w71Var4.f13749p.m4484a();
                    hk2 hk2Var = w71Var4.f13750q;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long jM3732a = jM4484a - hk2Var.m3732a();
                    w71Var4.f13743j.mo6260k(2, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", w71.m8151i(ak2Var2), Long.valueOf(jM3732a));
                    wx0.m8393q("previous reconnectTask is not done", w71Var4.f13751r == null);
                    w71Var4.f13751r = w71Var4.f13746m.m3114c(new p71(w71Var4, 0), jM3732a, timeUnit, w71Var4.f13739f);
                    return;
                }
                return;
            case 5:
                qh1 qh1Var = (qh1) this.f8109d;
                i12 i12Var = qh1Var.f10978t;
                r01 r01Var = (r01) this.f8107b;
                Executor executor = qh1Var.f10968j;
                EnumC0254cw enumC0254cw = (EnumC0254cw) this.f8108c;
                i12Var.getClass();
                wx0.m8388l(executor, "executor");
                wx0.m8388l(enumC0254cw, "source");
                C0327ew c0327ew = new C0327ew(r01Var, executor);
                if (((EnumC0254cw) i12Var.f5333b) != enumC0254cw) {
                    executor.execute(r01Var);
                    return;
                } else {
                    ((ArrayList) i12Var.f5332a).add(c0327ew);
                    return;
                }
            case 6:
                pv1 pv1Var = (pv1) this.f8109d;
                pv1Var.f10527z.getClass();
                pv1Var.f10521C = Long.valueOf(System.nanoTime());
                Iterator it = ((pv1) this.f8109d).f10523v.f4705a.values().iterator();
                while (true) {
                    long j3 = 0;
                    if (!it.hasNext()) {
                        kv1 kv1Var2 = (kv1) this.f8107b;
                        AbstractC0694on abstractC0694on = (AbstractC0694on) this.f8108c;
                        C0477j c0477jM8729w = y31.m8729w();
                        if (kv1Var2.f6976e != null) {
                            c0477jM8729w.m4318d(new hv1(kv1Var2, abstractC0694on, 1));
                        }
                        if (kv1Var2.f6977f != null) {
                            c0477jM8729w.m4318d(new hv1(kv1Var2, abstractC0694on, 0));
                        }
                        c0477jM8729w.f5903b = true;
                        zq0 zq0VarListIterator = y31.m8728v(c0477jM8729w.f5902a, (Object[]) c0477jM8729w.f5904c).listIterator(0);
                        while (zq0VarListIterator.hasNext()) {
                            hv1 hv1Var = (hv1) zq0VarListIterator.next();
                            pv1 pv1Var2 = (pv1) this.f8109d;
                            gv1 gv1Var = pv1Var2.f10523v;
                            long jLongValue = pv1Var2.f10521C.longValue();
                            switch (hv1Var.f5241a) {
                                case 0:
                                    zq0Var = zq0VarListIterator;
                                    j = j3;
                                    kv1 kv1Var3 = hv1Var.f5242b;
                                    ArrayList arrayListM6594J = pv1.m6594J(gv1Var, kv1Var3.f6977f.f6420d);
                                    int size3 = arrayListM6594J.size();
                                    jv1 jv1Var = kv1Var3.f6977f;
                                    if (size3 >= jv1Var.f6419c && arrayListM6594J.size() != 0) {
                                        int size4 = arrayListM6594J.size();
                                        int i8 = 0;
                                        while (i8 < size4) {
                                            Object obj2 = arrayListM6594J.get(i8);
                                            i8++;
                                            fv1 fv1Var = (fv1) obj2;
                                            if (gv1Var.m3522b() >= kv1Var3.f6975d) {
                                            }
                                            if (fv1Var.m3168c() >= jv1Var.f6420d) {
                                                ArrayList arrayList3 = arrayListM6594J;
                                                int i9 = size4;
                                                if (((AtomicLong) fv1Var.f4229c.f3683c).get() / fv1Var.m3168c() > ((double) jv1Var.f6417a) / 100.0d) {
                                                    hv1Var.f5243c.mo6260k(1, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", fv1Var, Double.valueOf(((AtomicLong) fv1Var.f4229c.f3683c).get() / fv1Var.m3168c()));
                                                    if (new Random().nextInt(100) < jv1Var.f6418b) {
                                                        fv1Var.m3167b(jLongValue);
                                                    }
                                                }
                                                arrayListM6594J = arrayList3;
                                                size4 = i9;
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    kv1 kv1Var4 = hv1Var.f5242b;
                                    ArrayList arrayListM6594J2 = pv1.m6594J(gv1Var, kv1Var4.f6976e.f6420d);
                                    int size5 = arrayListM6594J2.size();
                                    jv1 jv1Var2 = kv1Var4.f6976e;
                                    if (size5 >= jv1Var2.f6419c && arrayListM6594J2.size() != 0) {
                                        ArrayList arrayList4 = new ArrayList();
                                        int size6 = arrayListM6594J2.size();
                                        j = j3;
                                        int i10 = i3;
                                        while (i10 < size6) {
                                            Object obj3 = arrayListM6594J2.get(i10);
                                            i10++;
                                            fv1 fv1Var2 = (fv1) obj3;
                                            arrayList4.add(Double.valueOf(((AtomicLong) fv1Var2.f4229c.f3682b).get() / fv1Var2.m3168c()));
                                            arrayListM6594J2 = arrayListM6594J2;
                                        }
                                        ArrayList arrayList5 = arrayListM6594J2;
                                        int size7 = arrayList4.size();
                                        double d3 = 0.0d;
                                        double dDoubleValue = 0.0d;
                                        int i11 = 0;
                                        while (i11 < size7) {
                                            Object obj4 = arrayList4.get(i11);
                                            i11++;
                                            dDoubleValue = ((Double) obj4).doubleValue() + dDoubleValue;
                                        }
                                        double size8 = dDoubleValue / ((double) arrayList4.size());
                                        int size9 = arrayList4.size();
                                        int i12 = 0;
                                        while (i12 < size9) {
                                            Object obj5 = arrayList4.get(i12);
                                            i12++;
                                            double dDoubleValue2 = ((Double) obj5).doubleValue() - size8;
                                            d3 = (dDoubleValue2 * dDoubleValue2) + d3;
                                        }
                                        double dSqrt = Math.sqrt(d3 / ((double) arrayList4.size()));
                                        double d4 = size8 - (((double) (jv1Var2.f6417a / 1000.0f)) * dSqrt);
                                        int size10 = arrayList5.size();
                                        int i13 = 0;
                                        while (true) {
                                            zq0Var = zq0VarListIterator;
                                            if (i13 >= size10) {
                                            }
                                            ArrayList arrayList6 = arrayList5;
                                            Object obj6 = arrayList6.get(i13);
                                            i13++;
                                            fv1 fv1Var3 = (fv1) obj6;
                                            double d5 = dSqrt;
                                            if (gv1Var.m3522b() >= kv1Var4.f6975d) {
                                            }
                                            if (((AtomicLong) fv1Var3.f4229c.f3682b).get() / fv1Var3.m3168c() < d4) {
                                                kv1Var = kv1Var4;
                                                d = d4;
                                                d2 = size8;
                                                hv1Var.f5243c.mo6260k(1, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", fv1Var3, Double.valueOf(((AtomicLong) fv1Var3.f4229c.f3682b).get() / fv1Var3.m3168c()), Double.valueOf(size8), Double.valueOf(d5), Double.valueOf(d));
                                                if (new Random().nextInt(100) < jv1Var2.f6418b) {
                                                    fv1Var3.m3167b(jLongValue);
                                                }
                                            } else {
                                                kv1Var = kv1Var4;
                                                d = d4;
                                                d2 = size8;
                                            }
                                            kv1Var4 = kv1Var;
                                            zq0VarListIterator = zq0Var;
                                            arrayList5 = arrayList6;
                                            d4 = d;
                                            dSqrt = d5;
                                            size8 = d2;
                                            break;
                                        }
                                    } else {
                                        zq0Var = zq0VarListIterator;
                                        j = j3;
                                    }
                                    break;
                            }
                            j3 = j;
                            zq0VarListIterator = zq0Var;
                            i3 = 0;
                        }
                        long j4 = j3;
                        pv1 pv1Var3 = (pv1) this.f8109d;
                        gv1 gv1Var2 = pv1Var3.f10523v;
                        long jLongValue2 = pv1Var3.f10521C.longValue();
                        for (fv1 fv1Var4 : gv1Var2.f4705a.values()) {
                            if (!fv1Var4.m3169d()) {
                                int i14 = fv1Var4.f4231e;
                                fv1Var4.f4231e = i14 == 0 ? 0 : i14 - 1;
                            }
                            if (fv1Var4.m3169d()) {
                                kv1 kv1Var5 = fv1Var4.f4227a;
                                if (jLongValue2 - (Math.min(fv1Var4.f4227a.f6973b * ((long) fv1Var4.f4231e), Math.max(kv1Var5.f6973b, kv1Var5.f6974c)) + fv1Var4.f4230d.longValue()) > j4) {
                                    fv1Var4.m3170e();
                                }
                            }
                        }
                        return;
                    }
                    fv1 fv1Var5 = (fv1) it.next();
                    ev1 ev1Var = fv1Var5.f4229c;
                    ((AtomicLong) ev1Var.f3682b).set(0L);
                    ((AtomicLong) ev1Var.f3683c).set(0L);
                    ev1 ev1Var2 = fv1Var5.f4228b;
                    fv1Var5.f4228b = fv1Var5.f4229c;
                    fv1Var5.f4229c = ev1Var2;
                }
                break;
            case 7:
                l72 l72Var2 = (l72) ((b02) this.f8109d).f1076a;
                s82 s82Var = l72Var2.f7100d;
                iw1 iw1Var2 = ((t22) this.f8107b).f12212a;
                rr1 rr1VarMo1771h = ((rr1) s82Var.f11874a).mo1771h(iw1Var2);
                if (rr1VarMo1771h.isEmpty()) {
                    return;
                }
                l72Var2.m4993i(l72Var2.f7109m.m2335f(iw1Var2, rr1VarMo1771h));
                ((s31) this.f8108c).m7185M(null);
                return;
            case 8:
                try {
                    objCall = ((hr0) this.f8107b).call();
                    break;
                } catch (Exception unused2) {
                }
                ((Handler) this.f8109d).post(new io1(i2, (ir0) this.f8108c, objCall));
                return;
            case 9:
                synchronized (((ph2) this.f8107b).f10336c) {
                    try {
                        ph2 ph2Var4 = (ph2) this.f8107b;
                        if (ph2Var4.f10335b) {
                            return;
                        }
                        ph2Var4.f10335b = true;
                        ((fh1) ((ev1) this.f8109d).f3683c).f3961b.execute(new RunnableC0479j1(this, 26));
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 10:
                ((fo2) this.f8109d).execute((eo2) this.f8107b);
                return;
            case 11:
                ((ec3) this.f8108c).mo2646c((TaskCompletionSource) this.f8109d, (vb3) ((sy2) this.f8107b).f12164b);
                return;
            case 12:
                zb1 zb1Var = (zb1) this.f8107b;
                d10 d10Var = (d10) this.f8109d;
                if (d10Var.f2809b > 0) {
                    Bundle bundle = (Bundle) d10Var.f2811d;
                    zb1Var.onCreate(bundle != null ? bundle.getBundle((String) this.f8108c) : null);
                }
                if (d10Var.f2809b >= 2) {
                    zb1Var.onStart();
                }
                if (d10Var.f2809b >= 3) {
                    zb1Var.onResume();
                }
                if (d10Var.f2809b >= 4) {
                    zb1Var.onStop();
                }
                if (d10Var.f2809b >= 5) {
                    zb1Var.onDestroy();
                    return;
                }
                return;
            default:
                C0922ur c0922ur = (C0922ur) this.f8108c;
                Intent intent = c0922ur.f12955a;
                String stringExtra = intent.getStringExtra("google.message_id");
                if (stringExtra == null) {
                    stringExtra = intent.getStringExtra("message_id");
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    taskM6557b = Tasks.forResult(null);
                } else {
                    Bundle bundle2 = new Bundle();
                    Intent intent2 = c0922ur.f12955a;
                    String stringExtra2 = intent2.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent2.getStringExtra("message_id");
                    }
                    bundle2.putString("google.message_id", stringExtra2);
                    Intent intent3 = c0922ur.f12955a;
                    Integer numValueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
                    if (numValueOf != null) {
                        bundle2.putInt("google.product_id", numValueOf.intValue());
                    }
                    Context context = (Context) this.f8107b;
                    bundle2.putBoolean("supports_message_handled", true);
                    pp3 pp3VarM6556a = pp3.m6556a(context);
                    synchronized (pp3VarM6556a) {
                        i = pp3VarM6556a.f10438b;
                        pp3VarM6556a.f10438b = i + 1;
                    }
                    taskM6557b = pp3VarM6556a.m6557b(new wn3(i, 2, bundle2, 0));
                }
                taskM6557b.addOnCompleteListener(ExecutorC0413h7.f4857c, new b02((CountDownLatch) this.f8109d));
                return;
        }
    }

    public String toString() {
        switch (this.f8106a) {
            case 10:
                return ((Runnable) this.f8108c).toString() + "(scheduled in SynchronizationContext)";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC0624mz() {
        this.f8106a = 8;
    }

    public /* synthetic */ RunnableC0624mz(Object obj, Object obj2, Object obj3, int i, boolean z) {
        this.f8106a = i;
        this.f8109d = obj;
        this.f8107b = obj2;
        this.f8108c = obj3;
    }
}

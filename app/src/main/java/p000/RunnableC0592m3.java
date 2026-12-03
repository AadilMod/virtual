package p000;

import android.app.Application;
import android.graphics.Typeface;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import com.aadil.virtual.helper.NativeBridge;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: m3 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0592m3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7600a;

    /* JADX INFO: renamed from: b */
    public Object f7601b;

    /* JADX INFO: renamed from: c */
    public final Object f7602c;

    public RunnableC0592m3(za0 za0Var, ay0 ay0Var) {
        this.f7600a = 20;
        this.f7602c = za0Var;
        wx0.m8388l(ay0Var, "savedListener");
        this.f7601b = ay0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        cl1 cl1Var;
        e90 e90Var;
        C0719pb c0719pb;
        int[] iArr;
        int i;
        t71 t71Var;
        int i2 = 16;
        vp1 vp1VarM9095O = null;
        int i3 = 1;
        int i4 = 0;
        switch (this.f7600a) {
            case 0:
                C0518k3 c0518k3 = (C0518k3) this.f7601b;
                C0711p3 c0711p3 = (C0711p3) this.f7602c;
                el1 el1Var = c0711p3.f10105c;
                if (el1Var != null && (cl1Var = el1Var.f3553e) != null) {
                    cl1Var.mo1445k(el1Var);
                }
                View view = (View) c0711p3.f10110n;
                if (view != null && view.getWindowToken() != null) {
                    if (c0518k3.m6215b()) {
                        c0711p3.f10122z = c0518k3;
                    } else if (c0518k3.f9840e != null) {
                        c0518k3.m6216d(0, 0, false, false);
                        c0711p3.f10122z = c0518k3;
                    }
                }
                c0711p3.f10099B = null;
                return;
            case 1:
                ((C1046y3) this.f7601b).f14702a = this.f7602c;
                return;
            case 2:
                ((Application) this.f7601b).unregisterActivityLifecycleCallbacks((C1046y3) this.f7602c);
                return;
            case 3:
                Object obj = this.f7602c;
                Object obj2 = this.f7601b;
                try {
                    Method method = AbstractC1083z3.f15228d;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        AbstractC1083z3.f15229e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e) {
                    if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 4:
                ((C0374g5) this.f7602c).f4362c.unregisterNetworkCallback((C0300e5) this.f7601b);
                return;
            case 5:
                ((C0374g5) this.f7602c).f4361b.unregisterReceiver((C0337f5) this.f7601b);
                return;
            case 6:
                throw new RuntimeException((String) this.f7601b, (Throwable) this.f7602c);
            case 7:
                RunnableC0637nb runnableC0637nb = (RunnableC0637nb) this.f7602c;
                C0719pb c0719pb2 = runnableC0637nb.f8348d;
                if (c0719pb2.f10251g == runnableC0637nb.f8347c) {
                    ArrayList arrayList = runnableC0637nb.f8346b;
                    e90 e90Var2 = (e90) this.f7601b;
                    c0719pb2.f10249e = arrayList;
                    c0719pb2.f10250f = Collections.unmodifiableList(arrayList);
                    C0777qv c0777qv = c0719pb2.f10245a;
                    int[] iArr2 = e90Var2.f3387b;
                    ArrayList arrayList2 = e90Var2.f3386a;
                    int i5 = e90Var2.f3390e;
                    w73 w73Var = e90Var2.f3389d;
                    C0763qh c0763qh = new C0763qh(c0777qv);
                    ArrayDeque arrayDeque = new ArrayDeque();
                    int i6 = e90Var2.f3391f;
                    int size = arrayList2.size() - 1;
                    int i7 = i6;
                    int i8 = i5;
                    while (size >= 0) {
                        d90 d90Var = (d90) arrayList2.get(size);
                        int i9 = d90Var.f2892a;
                        int i10 = d90Var.f2894c;
                        int i11 = i3;
                        int i12 = i9 + i10;
                        int i13 = d90Var.f2893b;
                        int i14 = i13 + i10;
                        while (i8 > i12) {
                            i8--;
                            int i15 = iArr2[i8];
                            if ((i15 & 12) != 0) {
                                c0719pb = c0719pb2;
                                int i16 = i15 >> 4;
                                iArr = iArr2;
                                i = i12;
                                f90 f90VarM2616a = e90.m2616a(arrayDeque, i16, false);
                                if (f90VarM2616a != null) {
                                    int i17 = (i5 - f90VarM2616a.f3845b) - 1;
                                    c0763qh.mo6761f(i8, i17);
                                    if ((i15 & 4) != 0) {
                                        w73Var.m8164s(i8, i16);
                                        c0763qh.mo6762t(i17, i11);
                                    }
                                } else {
                                    boolean z = i11;
                                    arrayDeque.add(new f90(i8, (i5 - i8) - (z ? 1 : 0), z));
                                }
                            } else {
                                c0719pb = c0719pb2;
                                iArr = iArr2;
                                i = i12;
                                c0763qh.mo6760c(i8, i11);
                                i5--;
                            }
                            iArr2 = iArr;
                            c0719pb2 = c0719pb;
                            i12 = i;
                            i11 = 1;
                        }
                        C0719pb c0719pb3 = c0719pb2;
                        int[] iArr3 = iArr2;
                        while (i7 > i14) {
                            i7--;
                            int i18 = e90Var2.f3388c[i7];
                            if ((i18 & 12) != 0) {
                                int i19 = i18 >> 4;
                                e90Var = e90Var2;
                                f90 f90VarM2616a2 = e90.m2616a(arrayDeque, i19, true);
                                if (f90VarM2616a2 == null) {
                                    arrayDeque.add(new f90(i7, i5 - i8, false));
                                } else {
                                    c0763qh.mo6761f((i5 - f90VarM2616a2.f3845b) - 1, i8);
                                    if ((i18 & 4) != 0) {
                                        w73Var.m8164s(i19, i7);
                                        c0763qh.mo6762t(i8, 1);
                                    }
                                }
                            } else {
                                e90Var = e90Var2;
                                c0763qh.mo6763u(i8, 1);
                                i5++;
                            }
                            e90Var2 = e90Var;
                        }
                        e90 e90Var3 = e90Var2;
                        int i20 = i13;
                        int i21 = i9;
                        for (int i22 = 0; i22 < i10; i22++) {
                            if ((iArr3[i21] & 15) == 2) {
                                w73Var.m8164s(i21, i20);
                                c0763qh.mo6762t(i21, 1);
                            }
                            i21++;
                            i20++;
                        }
                        i3 = 1;
                        size--;
                        iArr2 = iArr3;
                        i7 = i13;
                        i8 = i9;
                        e90Var2 = e90Var3;
                        c0719pb2 = c0719pb3;
                    }
                    c0763qh.m6759a();
                    c0719pb2.m6440a();
                    return;
                }
                return;
            case 8:
                s82 s82Var = (s82) this.f7601b;
                Typeface typeface = (Typeface) this.f7602c;
                ye3 ye3Var = (ye3) s82Var.f11874a;
                if (ye3Var != null) {
                    ye3Var.mo6919t(typeface);
                    return;
                }
                return;
            case 9:
                AbstractC0772qq abstractC0772qq = ((mh1) this.f7602c).f7800h;
                ak2 ak2Var = (ak2) this.f7601b;
                abstractC0772qq.mo3387a(ak2Var.f313b, ak2Var.f314c);
                return;
            case 10:
                ((mh1) this.f7602c).f7800h.mo4981d((kw0) this.f7601b);
                return;
            case 11:
                n60 n60Var = (n60) this.f7602c;
                fn1 fn1Var = (fn1) this.f7601b;
                if (n60Var.f8243l != null) {
                    return;
                }
                try {
                    n60Var.f8241j.mo5549u(fn1Var);
                    return;
                } catch (Throwable th2) {
                    n60Var.f8243l = ak2.f301f.m241g(th2).m242h("Failed to read headers");
                    n60Var.f8240i.mo3387a("Failed to read headers", th2);
                    return;
                }
            case 12:
                n60 n60Var2 = (n60) this.f7602c;
                Object obj3 = this.f7601b;
                if (n60Var2.f8243l != null) {
                    return;
                }
                try {
                    n60Var2.f8241j.mo5550v(obj3);
                    return;
                } catch (Throwable th3) {
                    n60Var2.f8243l = ak2.f301f.m241g(th3).m242h("Failed to read message.");
                    n60Var2.f8240i.mo3387a("Failed to read message.", th3);
                    return;
                }
            case 13:
                ((u60) this.f7602c).f12663d.mo3064a((InterfaceC0959vr) this.f7601b);
                return;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                ((u60) this.f7602c).f12663d.mo3067d((n40) this.f7601b);
                return;
            case 15:
                ((u60) this.f7602c).f12663d.mo3071j((d40) this.f7601b);
                return;
            case 16:
                ((u60) this.f7602c).f12663d.mo3072k((n02) this.f7601b);
                return;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                ((u60) this.f7602c).f12663d.mo3070g((ak2) this.f7601b);
                return;
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                ((t60) this.f7602c).f12261a.mo2838k((ja2) this.f7601b);
                return;
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                ((t60) this.f7602c).f12261a.mo2833e((fn1) this.f7601b);
                return;
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                za0 za0Var = (za0) this.f7602c;
                String str = za0Var.f15341m;
                fo2 fo2Var = za0Var.f15345q;
                Logger logger = za0.f15336z;
                Level level = Level.FINER;
                if (logger.isLoggable(level)) {
                    logger.finer("Attempting DNS resolution of " + str);
                }
                try {
                    try {
                        c31 c31VarM4618a = za0Var.f15337i.m4618a(InetSocketAddress.createUnresolved(str, za0Var.f15342n));
                        lg0 lg0Var = c31VarM4618a != null ? new lg0(c31VarM4618a) : null;
                        if (lg0Var != null) {
                            if (logger.isLoggable(level)) {
                                logger.finer("Using proxy address " + lg0Var);
                            }
                            s31 s31VarM8024a = vp1.m8024a();
                            dk2 dk2Var = new dk2(null, Collections.singletonList(lg0Var));
                            s31VarM8024a.f11801b = dk2Var;
                            vp1VarM9095O = new vp1(dk2Var, (C0490jc) s31VarM8024a.f11802c, (up1) s31VarM8024a.f11803d);
                        } else {
                            vp1VarM9095O = za0Var.m9095O();
                        }
                        fo2Var.execute(new RunnableC0553l1(26, this, vp1VarM9095O));
                        fo2Var.execute(new ya0(i4, this, vp1VarM9095O.f13490a.m2275a()));
                        return;
                    } catch (Throwable th4) {
                        fo2Var.execute(new ya0(i4, this, vp1VarM9095O != null && vp1VarM9095O.f13490a.m2275a()));
                        throw th4;
                    }
                } catch (IOException e2) {
                    fo2Var.execute(new RunnableC0553l1(27, this, e2));
                    fo2Var.execute(new ya0(i4, this, vp1VarM9095O != null && vp1VarM9095O.f13490a.m2275a()));
                    return;
                }
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                te0 te0Var = (te0) this.f7602c;
                ArrayList arrayList3 = (ArrayList) this.f7601b;
                int size2 = arrayList3.size();
                int i23 = 0;
                while (i23 < size2) {
                    Object obj4 = arrayList3.get(i23);
                    i23++;
                    vg0 vg0Var = (vg0) obj4;
                    if (((s31) te0Var.f12360c).m7184K()) {
                        ((s31) te0Var.f12360c).m7205p("Raising ".concat(vg0Var.toString()), null, new Object[0]);
                    }
                    vg0Var.mo1446a();
                }
                return;
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                l11 l11VarM4913a = l11.m4913a();
                l11VarM4913a.getClass();
                iw2.m4254c();
                l11VarM4913a.f7022d.set(true);
                ((fo0) this.f7602c).f4079b.f4613b = true;
                ((fo0) this.f7602c).f4078a.getViewTreeObserver().removeOnDrawListener((fo0) this.f7601b);
                ((fo0) this.f7602c).f4079b.f4612a.clear();
                return;
            case 23:
                iy0 iy0Var = (iy0) this.f7602c;
                if (iy0Var.f5870d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.f7601b).run();
                    return;
                } catch (Throwable th5) {
                    iy0Var.f5869c.getClass();
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        Log.e("GlideExecutor", "Request threw uncaught throwable", th5);
                        return;
                    }
                    return;
                }
            case 24:
                C0609mk c0609mk = ((w71) this.f7602c).f13747n;
                SocketAddress socketAddress = (SocketAddress) ((lg0) ((List) c0609mk.f7887c).get(c0609mk.f7885a)).f7227a.get(c0609mk.f7886b);
                C0609mk c0609mk2 = ((w71) this.f7602c).f13747n;
                c0609mk2.f7887c = (List) this.f7601b;
                c0609mk2.m5377b();
                ((w71) this.f7602c).f13748o = (List) this.f7601b;
                EnumC0254cw enumC0254cw = ((w71) this.f7602c).f13758y.f3204a;
                EnumC0254cw enumC0254cw2 = EnumC0254cw.f2726b;
                if (enumC0254cw == enumC0254cw2 || ((w71) this.f7602c).f13758y.f3204a == EnumC0254cw.f2725a) {
                    C0609mk c0609mk3 = ((w71) this.f7602c).f13747n;
                    while (true) {
                        if (i4 < ((List) c0609mk3.f7887c).size()) {
                            int iIndexOf = ((lg0) ((List) c0609mk3.f7887c).get(i4)).f7227a.indexOf(socketAddress);
                            if (iIndexOf == -1) {
                                i4++;
                            } else {
                                c0609mk3.f7885a = i4;
                                c0609mk3.f7886b = iIndexOf;
                            }
                        } else {
                            EnumC0254cw enumC0254cw3 = ((w71) this.f7602c).f13758y.f3204a;
                            w71 w71Var = (w71) this.f7602c;
                            if (enumC0254cw3 == enumC0254cw2) {
                                t71Var = w71Var.f13757x;
                                ((w71) this.f7602c).f13757x = null;
                                ((w71) this.f7602c).f13747n.m5377b();
                                w71.m8149f((w71) this.f7602c, EnumC0254cw.f2728d);
                            } else {
                                w71Var.f13756w.mo1059d(ak2.f309n.m242h("InternalSubchannel closed pending transport due to address change"));
                                w71 w71Var2 = (w71) this.f7602c;
                                w71Var2.f13756w = null;
                                w71Var2.f13747n.m5377b();
                                w71.m8150g((w71) this.f7602c);
                            }
                        }
                        t71Var = null;
                    }
                } else {
                    t71Var = null;
                }
                if (t71Var != null) {
                    w71 w71Var3 = (w71) this.f7602c;
                    if (w71Var3.f13752s != null) {
                        w71Var3.f13753t.mo1059d(ak2.f309n.m242h("InternalSubchannel closed transport early due to address change"));
                        ((w71) this.f7602c).f13752s.m2834g();
                        w71 w71Var4 = (w71) this.f7602c;
                        w71Var4.f13752s = null;
                        w71Var4.f13753t = null;
                    }
                    w71 w71Var5 = (w71) this.f7602c;
                    w71Var5.f13753t = t71Var;
                    w71Var5.f13752s = w71Var5.f13746m.m3114c(new RunnableC0479j1(this, i2), 5L, TimeUnit.SECONDS, w71Var5.f13739f);
                    return;
                }
                return;
            case 25:
                break;
            case 26:
                ((jh1) this.f7602c).m4482W((ak2) this.f7601b);
                return;
            case 27:
                mh1 mh1Var = (mh1) this.f7601b;
                nh1 nh1Var = (nh1) this.f7602c;
                qh1 qh1Var = nh1Var.f8480d;
                if (nh1Var.f8477a.get() != qh1.f10926j0) {
                    mh1Var.m5344i();
                    return;
                }
                if (qh1Var.f10931C == null) {
                    qh1Var.f10931C = new LinkedHashSet();
                    qh1Var.f10954Z.m5866r(qh1Var.f10932D, true);
                }
                qh1Var.f10931C.add(mh1Var);
                return;
            case 28:
                ((C0921uq) this.f7601b).run();
                mh1 mh1Var2 = (mh1) this.f7602c;
                mh1Var2.f7808p.f8480d.f10973o.execute(new k60(mh1Var2, i3));
                return;
            default:
                ((xj1) this.f7602c).m8564b((C0435ht) this.f7601b);
                return;
        }
        while (true) {
            try {
                ((Runnable) this.f7601b).run();
            } catch (Throwable th6) {
                dy0.m2463n(ef0.f3479a, th6);
            }
            try {
                Runnable runnableM6949z = ((rc1) this.f7602c).m6949z();
                if (runnableM6949z == null) {
                    return;
                }
                this.f7601b = runnableM6949z;
                i4++;
                if (i4 >= 16) {
                    rc1 rc1Var = (rc1) this.f7602c;
                    if (gf2.m3368z(rc1Var.f11462d, rc1Var)) {
                        rc1 rc1Var2 = (rc1) this.f7602c;
                        gf2.m3367y(rc1Var2.f11462d, rc1Var2, this);
                        return;
                    }
                }
            } catch (Throwable th7) {
                rc1 rc1Var3 = (rc1) this.f7602c;
                synchronized (rc1Var3.f11466n) {
                    rc1.f11460o.decrementAndGet(rc1Var3);
                    throw th7;
                }
            }
        }
    }

    public /* synthetic */ RunnableC0592m3(int i, Object obj, Object obj2, boolean z) {
        this.f7600a = i;
        this.f7601b = obj;
        this.f7602c = obj2;
    }

    public /* synthetic */ RunnableC0592m3(int i, Object obj, Object obj2) {
        this.f7600a = i;
        this.f7602c = obj;
        this.f7601b = obj2;
    }
}

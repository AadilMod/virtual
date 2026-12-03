package p000;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.File;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Field;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.logging.Level;

/* JADX INFO: renamed from: j1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0479j1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5930a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5931b;

    public RunnableC0479j1(q60 q60Var, ak2 ak2Var) {
        this.f5930a = 7;
        this.f5931b = q60Var;
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i = 0;
        switch (this.f5930a) {
            case 0:
                AbstractC0709p1 abstractC0709p1 = (AbstractC0709p1) this.f5931b;
                if (abstractC0709p1.m6377c()) {
                    abstractC0709p1.m6375a(lk2.f7319a, ak2.f300e);
                    return;
                }
                return;
            case 1:
                if2 if2Var = (if2) this.f5931b;
                while (true) {
                    try {
                        if2Var.m4080s((C1009x3) ((ReferenceQueue) if2Var.f5508d).remove());
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
            case 2:
                C0013ac c0013ac = (C0013ac) this.f5931b;
                wt1 wt1Var = c0013ac.f163d;
                try {
                    C0271dc c0271dc = c0013ac.f168o;
                    if (c0271dc != null) {
                        C0802rj c0802rj = c0013ac.f161b;
                        long j = c0802rj.f11564b;
                        if (j > 0) {
                            c0271dc.mo142m(j, c0802rj);
                        }
                    }
                } catch (IOException e) {
                    wt1Var.m8340o(e);
                }
                try {
                    C0271dc c0271dc2 = c0013ac.f168o;
                    if (c0271dc2 != null) {
                        c0271dc2.close();
                    }
                } catch (IOException e2) {
                    wt1Var.m8340o(e2);
                }
                try {
                    Socket socket = c0013ac.f169p;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (IOException e3) {
                    wt1Var.m8340o(e3);
                    return;
                }
            case 3:
                ae1 ae1Var = (ae1) this.f5931b;
                yc0 yc0Var = ae1Var.f211c;
                C0639nd c0639nd = ae1Var.f209a;
                if (ae1Var.f223u) {
                    if (ae1Var.f221s) {
                        ae1Var.f221s = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        c0639nd.f8383e = jCurrentAnimationTimeMillis;
                        c0639nd.f8385g = -1L;
                        c0639nd.f8384f = jCurrentAnimationTimeMillis;
                        c0639nd.f8386h = 0.5f;
                    }
                    if ((c0639nd.f8385g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0639nd.f8385g + ((long) c0639nd.f8387i)) || !ae1Var.m174e()) {
                        ae1Var.f223u = false;
                        return;
                    }
                    if (ae1Var.f222t) {
                        ae1Var.f222t = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        yc0Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (c0639nd.f8384f == 0) {
                        pt1.m6575i("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fM5605a = c0639nd.m5605a(jCurrentAnimationTimeMillis2);
                    long j2 = jCurrentAnimationTimeMillis2 - c0639nd.f8384f;
                    c0639nd.f8384f = jCurrentAnimationTimeMillis2;
                    ae1Var.f225w.scrollListBy((int) (j2 * ((fM5605a * 4.0f) + ((-4.0f) * fM5605a * fM5605a)) * c0639nd.f8382d));
                    WeakHashMap weakHashMap = fz2.f4305a;
                    yc0Var.postOnAnimation(this);
                    return;
                }
                return;
            case 4:
                C0497jj c0497jj = (C0497jj) this.f5931b;
                c0497jj.f6219c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) c0497jj.f6221e;
                iz2 iz2Var = bottomSheetBehavior.f2016Q;
                if (iz2Var != null && iz2Var.m4305f()) {
                    c0497jj.m4488c(c0497jj.f6218b);
                    return;
                } else {
                    if (bottomSheetBehavior.f2015P == 2) {
                        bottomSheetBehavior.m1552L(c0497jj.f6218b);
                        return;
                    }
                    return;
                }
            case 5:
                C0257cz c0257cz = (C0257cz) this.f5931b;
                if (c0257cz.f2784e0 == null) {
                    return;
                }
                c0257cz.m2106a0();
                c0257cz.f2787h0.postDelayed(this, 1000L);
                return;
            case 6:
                n60 n60Var = (n60) this.f5931b;
                if (n60Var.f8243l != null) {
                    return;
                }
                try {
                    n60Var.f8241j.mo5551w();
                    return;
                } catch (Throwable th) {
                    n60Var.f8243l = ak2.f301f.m241g(th).m242h("Failed to call onReady.");
                    n60Var.f8240i.mo3387a("Failed to call onReady.", th);
                    return;
                }
            case 7:
                wx0.m8393q("Channel must have been shut down", ((qh1) ((q60) this.f5931b).f10729h.f8105b).f10935G.get());
                return;
            case 8:
                ((t60) this.f5931b).f12261a.mo2832d();
                return;
            case 9:
                b90 b90Var = (b90) this.f5931b;
                b90Var.f1198f0.onDismiss(b90Var.f1206n0);
                return;
            case 10:
                yc0 yc0Var2 = (yc0) this.f5931b;
                yc0Var2.f14855r = null;
                yc0Var2.drawableStateChanged();
                return;
            case 11:
                oj0 oj0Var = (oj0) this.f5931b;
                ValueAnimator valueAnimator = oj0Var.f9078z;
                int i2 = oj0Var.f9051A;
                if (i2 == 1) {
                    valueAnimator.cancel();
                } else if (i2 != 2) {
                    return;
                }
                oj0Var.f9051A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500L);
                valueAnimator.start();
                return;
            case 12:
                bn0 bn0Var = (bn0) this.f5931b;
                dn0 dn0Var = bn0Var.f1356n;
                fk0 fk0Var = dn0Var.f3055f;
                AbstractC0071bi abstractC0071bi = bn0Var.f1353e;
                Activity activity = bn0Var.f1354f;
                AbstractC0071bi abstractC0071bi2 = fk0Var.f4013a;
                if (abstractC0071bi2 == null ? false : abstractC0071bi2.mo1052d().isShown()) {
                    yx0.m8973n("Fiam already active. Cannot show new Fiam.");
                } else if (activity.isFinishing() || activity.isDestroyed()) {
                    yx0.m8973n("Activity is finishing or does not have valid window token. Cannot show FIAM.");
                } else {
                    m41 m41VarMo1049a = abstractC0071bi.mo1049a();
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(m41VarMo1049a.f7624g.intValue(), m41VarMo1049a.f7625h.intValue(), 1003, m41VarMo1049a.f7622e.intValue(), -3);
                    Rect rectM3092a = fk0.m3092a(activity);
                    if ((m41VarMo1049a.f7623f.intValue() & 48) == 48) {
                        layoutParams.y = rectM3092a.top;
                    }
                    layoutParams.dimAmount = 0.3f;
                    layoutParams.gravity = m41VarMo1049a.f7623f.intValue();
                    layoutParams.windowAnimations = 0;
                    WindowManager windowManager = (WindowManager) activity.getSystemService("window");
                    windowManager.addView(abstractC0071bi.mo1052d(), layoutParams);
                    fk0.m3092a(activity);
                    yx0.m8972m();
                    yx0.m8972m();
                    if (abstractC0071bi instanceof C0105cg) {
                        C0777qv c0777qv = new C0777qv(abstractC0071bi, 18);
                        ((C0105cg) abstractC0071bi).f1685e.setOnTouchListener(m41VarMo1049a.f7624g.intValue() == -1 ? new gn2(((C0105cg) abstractC0071bi).f1685e, c0777qv) : new ek0(((C0105cg) abstractC0071bi).f1685e, c0777qv, layoutParams, windowManager, abstractC0071bi));
                    }
                    fk0Var.f4013a = abstractC0071bi;
                }
                if (abstractC0071bi.mo1049a().f7627j.booleanValue()) {
                    bk0 bk0Var = dn0Var.f3058o;
                    Application application = dn0Var.f3057n;
                    ViewGroup viewGroupMo1052d = abstractC0071bi.mo1052d();
                    bk0Var.getClass();
                    viewGroupMo1052d.setAlpha(0.0f);
                    viewGroupMo1052d.measure(-2, -2);
                    Point point = new Point(0, viewGroupMo1052d.getMeasuredHeight() * (-1));
                    viewGroupMo1052d.animate().translationX(point.x).translationY(point.y).setDuration(1L).setListener(new ak0(i, viewGroupMo1052d, application));
                    return;
                }
                return;
            case 13:
                qo0 qo0Var = (qo0) this.f5931b;
                Activity activity2 = qo0Var.f11069a;
                if (qo0Var.isAttachedToWindow()) {
                    File file = C0661nz.f8742a;
                    if (!C0661nz.m5735l(qo0Var.f11070b)) {
                        WeakHashMap weakHashMap2 = ro0.f11617a;
                        ro0.m7071b(activity2);
                        return;
                    }
                    qo0Var.invalidate();
                    if (!qo0Var.f11084v) {
                        try {
                            WeakHashMap weakHashMap3 = ro0.f11617a;
                            Field field = (Field) ro0.f11621e.m4182a();
                            io2 io2Var = ro0.f11620d;
                            Object obj2 = field.get(io2Var.m4182a());
                            obj2.getClass();
                            ArrayList arrayList = new ArrayList((List) obj2);
                            Object obj3 = ((Field) ro0.f11622f.m4182a()).get(io2Var.m4182a());
                            obj3.getClass();
                            ArrayList arrayList2 = new ArrayList((List) obj3);
                            int iMin = Math.min(arrayList.size(), arrayList2.size()) - 1;
                            while (true) {
                                if (iMin >= 0) {
                                    View view = (View) arrayList.get(iMin);
                                    int i3 = ((WindowManager.LayoutParams) arrayList2.get(iMin)).type;
                                    if (view != qo0Var) {
                                        if (!view.isAttachedToWindow() || view.getVisibility() != 0 || ((1 > i3 || i3 >= 100) && (1000 > i3 || i3 >= 2000))) {
                                            iMin--;
                                        }
                                    }
                                }
                            }
                            try {
                                ViewGroup.LayoutParams layoutParams2 = qo0Var.getLayoutParams();
                                WindowManager.LayoutParams layoutParams3 = layoutParams2 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams2 : null;
                                if (layoutParams3 == null) {
                                    return;
                                }
                                WindowManager windowManager2 = activity2.getWindowManager();
                                windowManager2.removeViewImmediate(qo0Var);
                                windowManager2.addView(qo0Var, layoutParams3);
                                return;
                            } catch (Throwable unused2) {
                                return;
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                    qo0Var.postDelayed(this, 600L);
                    return;
                }
                return;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                hs0 hs0Var = (hs0) this.f5931b;
                if (hs0Var.f5171Q != null) {
                    hs0Var.m3851l().getClass();
                    return;
                }
                return;
            case 15:
                ((at0) this.f5931b).m720y(true);
                return;
            case 16:
                w71 w71Var = (w71) ((RunnableC0592m3) this.f5931b).f7602c;
                bi1 bi1Var = w71Var.f13753t;
                w71Var.f13752s = null;
                w71Var.f13753t = null;
                bi1Var.mo1059d(ak2.f309n.m242h("InternalSubchannel closed transport due to address change"));
                return;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                synchronized (((lp1) this.f5931b).f7389a) {
                    obj = ((lp1) this.f5931b).f7394f;
                    ((lp1) this.f5931b).f7394f = lp1.f7388k;
                    break;
                }
                ((lp1) this.f5931b).m5122h(obj);
                return;
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                qh1 qh1Var = ((ih1) this.f5931b).f5562t;
                qh1Var.f10973o.m3115d();
                if (qh1Var.f10983y) {
                    qh1Var.f10982x.mo2621x();
                    return;
                }
                return;
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                w71 w71Var2 = ((ph1) this.f5931b).f10328t;
                w71Var2.f13746m.execute(new q71(w71Var2, qh1.f10924h0, i));
                return;
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                C0444i1 c0444i1 = (C0444i1) this.f5931b;
                long j3 = c0444i1.f5327b;
                long jMax = Math.max(2 * j3, j3);
                C0418hc c0418hc = (C0418hc) c0444i1.f5328c;
                if (c0418hc.f4915b.compareAndSet(j3, jMax)) {
                    C0418hc.f4913c.log(Level.WARNING, "Increased {0} to {1}", new Object[]{c0418hc.f4914a, Long.valueOf(jMax)});
                    return;
                }
                return;
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                synchronized (((wt1) this.f5931b).f14074m) {
                    wt1 wt1Var2 = (wt1) this.f5931b;
                    wt1Var2.f14048G = Integer.MAX_VALUE;
                    wx0.m8393q("Pending streams detected during transport start. RPCs should not be started before transport is ready.", wt1Var2.f14049H.isEmpty());
                    break;
                }
                wt1 wt1Var3 = (wt1) this.f5931b;
                wt1Var3.f14078q.execute(wt1Var3.f14083v);
                return;
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                fx1 fx1Var = (fx1) this.f5931b;
                fx1Var.f4256E = null;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!fx1Var.m3178d() || jCurrentTimeMillis <= fx1Var.f4257F + 60000) {
                    fx1Var.m3176b();
                    return;
                } else {
                    fx1Var.m3177c("connection_idle");
                    return;
                }
            case 23:
                z72 z72Var = (z72) this.f5931b;
                z72Var.f15289c.mo2643p(z72Var);
                return;
            case 24:
                fh1 fh1Var = ((l92) this.f5931b).f7154m;
                fh1Var.f3985z = true;
                InterfaceC0542kr interfaceC0542kr = fh1Var.f3980u;
                s31 s31Var = fh1Var.f3978s;
                interfaceC0542kr.mo2837j((ak2) s31Var.f11801b, (EnumC0505jr) s31Var.f11802c, (fn1) s31Var.f11803d);
                return;
            case 25:
                fh1 fh1Var2 = (fh1) this.f5931b;
                if (fh1Var2.f3985z) {
                    return;
                }
                fh1Var2.f3980u.mo2832d();
                return;
            case 26:
                RunnableC0624mz runnableC0624mz = (RunnableC0624mz) this.f5931b;
                fh1 fh1Var3 = (fh1) ((ev1) runnableC0624mz.f8109d).f3683c;
                x92 x92Var = (x92) runnableC0624mz.f8108c;
                an1 an1Var = fh1.f3951E;
                fh1Var3.m3078r(x92Var);
                return;
            case 27:
                ((ea2) this.f5931b).mo2621x();
                return;
            case 28:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f5931b;
                if (searchView$SearchAutoComplete.f544f) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f544f = false;
                    return;
                }
                return;
            default:
                ((StaggeredGridLayoutManager) this.f5931b).m546D0();
                return;
        }
    }

    public /* synthetic */ RunnableC0479j1(Object obj, int i) {
        this.f5930a = i;
        this.f5931b = obj;
    }
}

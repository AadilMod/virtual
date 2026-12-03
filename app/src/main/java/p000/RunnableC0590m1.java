package p000;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.text.Layout;
import android.view.Choreographer;
import android.widget.TextView;
import android.widget.Toast;
import com.aadil.virtual.helper.App;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: m1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0590m1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7577a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7578b;

    public /* synthetic */ RunnableC0590m1(Object obj, int i) {
        this.f7577a = i;
        this.f7578b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:204:0x038f  */
    /* JADX WARN: Code duplicated, block: B:213:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:214:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:216:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:218:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:221:0x03de  */
    /* JADX WARN: Code duplicated, block: B:223:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:224:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:227:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:229:0x0408  */
    /* JADX WARN: Code duplicated, block: B:230:0x043c  */
    /* JADX WARN: Code duplicated, block: B:239:0x049f  */
    /* JADX WARN: Code duplicated, block: B:241:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:245:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:247:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:249:0x04de  */
    /* JADX WARN: Code duplicated, block: B:261:0x051e  */
    /* JADX WARN: Code duplicated, block: B:263:0x0524  */
    /* JADX WARN: Code duplicated, block: B:361:0x052a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x0511 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x0511 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0527 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ?? r5;
        ?? r4;
        long j;
        long j2;
        float f;
        long j3;
        long j4;
        boolean z;
        float f2;
        xi2 xi2Var;
        float f3;
        float f4;
        float f5;
        xi2 xi2Var2;
        boolean z2;
        ArrayList arrayList;
        C0265d6 c0265d6M8272b;
        ArrayList arrayList2;
        int iIndexOf;
        int i;
        int size;
        AbstractC1022xg abstractC1022xg;
        int i2 = this.f7577a;
        int i3 = 23;
        int i4 = 2;
        boolean z3 = false;
        Object obj2 = this.f7578b;
        switch (i2) {
            case 0:
                AbstractC0709p1 abstractC0709p1 = (AbstractC0709p1) ((d10) obj2).f2811d;
                xx0.m8677e(1, abstractC0709p1.getClass().getSimpleName(), "(%x) Stream is open", Integer.valueOf(System.identityHashCode(abstractC0709p1)));
                abstractC0709p1.f10058h = lk2.f7321c;
                abstractC0709p1.f10062l.mo1316a();
                if (abstractC0709p1.f10051a == null) {
                    abstractC0709p1.f10051a = abstractC0709p1.f10056f.m8221b(EnumC0943vb.f13256e, 10000L, new RunnableC0407h1(abstractC0709p1, 0));
                    return;
                }
                return;
            case 1:
                Activity activity = (Activity) obj2;
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = AbstractC1083z3.f15231g;
                Method method = AbstractC1083z3.f15230f;
                Application application = Build.VERSION.SDK_INT;
                if (application >= 28) {
                    activity.recreate();
                    return;
                }
                C1046y3 c1046y3 = 27;
                if (((application != 26 && application != 27) || method != null) && (AbstractC1083z3.f15229e != null || AbstractC1083z3.f15228d != null)) {
                    try {
                        Object obj3 = AbstractC1083z3.f15227c.get(activity);
                        if (obj3 != null && (obj = AbstractC1083z3.f15226b.get(activity)) != null) {
                            application = activity.getApplication();
                            c1046y3 = new C1046y3(activity);
                            application.registerActivityLifecycleCallbacks(c1046y3);
                            handler.post(new RunnableC0592m3(1, c1046y3, obj3, false));
                            try {
                                if (application == 26 || application == 27) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj3, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        r4 = application;
                                        r5 = c1046y3;
                                        handler.post(new RunnableC0592m3(i4, r4, r5, false));
                                        throw th;
                                    }
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new RunnableC0592m3(i4, application, c1046y3, false));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                r4 = application;
                                r5 = c1046y3;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 2:
                C0265d6 c0265d6 = (C0265d6) ((C0265d6) obj2).f2861c.f6097b;
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList3 = c0265d6.f2860b;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    wi2 wi2Var = (wi2) arrayList3.get(i5);
                    if (wi2Var == null) {
                        jUptimeMillis2 = jUptimeMillis2;
                    } else {
                        ah2 ah2Var = c0265d6.f2859a;
                        Long l = (Long) ah2Var.get(wi2Var);
                        if (l == null) {
                            j = wi2Var.f13920g;
                            if (j == 0) {
                                wi2Var.f13920g = jUptimeMillis;
                                wi2Var.m8274c(wi2Var.f13915b);
                                jUptimeMillis2 = jUptimeMillis2;
                            } else {
                                j2 = jUptimeMillis - j;
                                wi2Var.f13920g = jUptimeMillis;
                                f = wi2.m8272b().f2865g;
                                if (f == 0.0f) {
                                    j3 = 2147483647L;
                                } else {
                                    j3 = (long) (j2 / f);
                                }
                                j4 = j3;
                                z = wi2Var.f13926m;
                                f2 = wi2Var.f13925l;
                                if (z) {
                                    if (f2 != Float.MAX_VALUE) {
                                        wi2Var.f13924k.f14440i = f2;
                                        wi2Var.f13925l = Float.MAX_VALUE;
                                    }
                                    wi2Var.f13915b = (float) wi2Var.f13924k.f14440i;
                                    wi2Var.f13914a = 0.0f;
                                    wi2Var.f13926m = z3;
                                } else {
                                    jUptimeMillis2 = jUptimeMillis2;
                                    xi2Var = wi2Var.f13924k;
                                    f3 = wi2Var.f13915b;
                                    f4 = wi2Var.f13914a;
                                    if (f2 != Float.MAX_VALUE) {
                                        long j5 = j4 / 2;
                                        jd0 jd0VarM8562c = xi2Var.m8562c(f3, f4, j5);
                                        xi2 xi2Var3 = wi2Var.f13924k;
                                        xi2Var3.f14440i = wi2Var.f13925l;
                                        wi2Var.f13925l = Float.MAX_VALUE;
                                        jd0 jd0VarM8562c2 = xi2Var3.m8562c(jd0VarM8562c.f6134a, jd0VarM8562c.f6135b, j5);
                                        wi2Var.f13915b = jd0VarM8562c2.f6134a;
                                        wi2Var.f13914a = jd0VarM8562c2.f6135b;
                                    } else {
                                        jd0 jd0VarM8562c3 = xi2Var.m8562c(f3, f4, j4);
                                        wi2Var.f13915b = jd0VarM8562c3.f6134a;
                                        wi2Var.f13914a = jd0VarM8562c3.f6135b;
                                    }
                                    float fMax = Math.max(wi2Var.f13915b, -3.4028235E38f);
                                    wi2Var.f13915b = fMax;
                                    float fMin = Math.min(fMax, Float.MAX_VALUE);
                                    wi2Var.f13915b = fMin;
                                    f5 = wi2Var.f13914a;
                                    xi2Var2 = wi2Var.f13924k;
                                    xi2Var2.getClass();
                                    if (Math.abs(f5) < xi2Var2.f14436e) {
                                    }
                                    z2 = false;
                                    float fMin2 = Math.min(wi2Var.f13915b, Float.MAX_VALUE);
                                    wi2Var.f13915b = fMin2;
                                    float fMax2 = Math.max(fMin2, -3.4028235E38f);
                                    wi2Var.f13915b = fMax2;
                                    wi2Var.m8274c(fMax2);
                                    if (z2) {
                                        arrayList = wi2Var.f13922i;
                                        wi2Var.f13919f = false;
                                        c0265d6M8272b = wi2.m8272b();
                                        c0265d6M8272b.f2859a.remove(wi2Var);
                                        arrayList2 = c0265d6M8272b.f2860b;
                                        iIndexOf = arrayList2.indexOf(wi2Var);
                                        if (iIndexOf >= 0) {
                                            arrayList2.set(iIndexOf, null);
                                            c0265d6M8272b.f2864f = true;
                                        }
                                        wi2Var.f13920g = 0L;
                                        wi2Var.f13916c = false;
                                        for (i = 0; i < arrayList.size(); i++) {
                                            if (arrayList.get(i) != null) {
                                                abstractC1022xg = ((C0911ug) arrayList.get(i)).f12780a;
                                                if (abstractC1022xg.getProgressDrawable() == null) {
                                                }
                                            }
                                        }
                                        for (size = arrayList.size() - 1; size >= 0; size--) {
                                            if (arrayList.get(size) == null) {
                                                arrayList.remove(size);
                                            }
                                        }
                                    }
                                }
                                z2 = true;
                                float fMin3 = Math.min(wi2Var.f13915b, Float.MAX_VALUE);
                                wi2Var.f13915b = fMin3;
                                float fMax3 = Math.max(fMin3, -3.4028235E38f);
                                wi2Var.f13915b = fMax3;
                                wi2Var.m8274c(fMax3);
                                if (z2) {
                                    arrayList = wi2Var.f13922i;
                                    wi2Var.f13919f = false;
                                    c0265d6M8272b = wi2.m8272b();
                                    c0265d6M8272b.f2859a.remove(wi2Var);
                                    arrayList2 = c0265d6M8272b.f2860b;
                                    iIndexOf = arrayList2.indexOf(wi2Var);
                                    if (iIndexOf >= 0) {
                                        arrayList2.set(iIndexOf, null);
                                        c0265d6M8272b.f2864f = true;
                                    }
                                    wi2Var.f13920g = 0L;
                                    wi2Var.f13916c = false;
                                    while (i < arrayList.size()) {
                                        if (arrayList.get(i) != null) {
                                            abstractC1022xg = ((C0911ug) arrayList.get(i)).f12780a;
                                            if (abstractC1022xg.getProgressDrawable() == null) {
                                            }
                                        }
                                    }
                                    while (size >= 0) {
                                        if (arrayList.get(size) == null) {
                                            arrayList.remove(size);
                                        }
                                    }
                                }
                            }
                        } else if (l.longValue() < jUptimeMillis2) {
                            ah2Var.remove(wi2Var);
                            j = wi2Var.f13920g;
                            if (j == 0) {
                                wi2Var.f13920g = jUptimeMillis;
                                wi2Var.m8274c(wi2Var.f13915b);
                                jUptimeMillis2 = jUptimeMillis2;
                            } else {
                                j2 = jUptimeMillis - j;
                                wi2Var.f13920g = jUptimeMillis;
                                f = wi2.m8272b().f2865g;
                                if (f == 0.0f) {
                                    j3 = 2147483647L;
                                } else {
                                    j3 = (long) (j2 / f);
                                }
                                j4 = j3;
                                z = wi2Var.f13926m;
                                f2 = wi2Var.f13925l;
                                if (z) {
                                    if (f2 != Float.MAX_VALUE) {
                                        wi2Var.f13924k.f14440i = f2;
                                        wi2Var.f13925l = Float.MAX_VALUE;
                                    }
                                    wi2Var.f13915b = (float) wi2Var.f13924k.f14440i;
                                    wi2Var.f13914a = 0.0f;
                                    wi2Var.f13926m = z3;
                                } else {
                                    jUptimeMillis2 = jUptimeMillis2;
                                    xi2Var = wi2Var.f13924k;
                                    f3 = wi2Var.f13915b;
                                    f4 = wi2Var.f13914a;
                                    if (f2 != Float.MAX_VALUE) {
                                        long j6 = j4 / 2;
                                        jd0 jd0VarM8562c4 = xi2Var.m8562c(f3, f4, j6);
                                        xi2 xi2Var4 = wi2Var.f13924k;
                                        xi2Var4.f14440i = wi2Var.f13925l;
                                        wi2Var.f13925l = Float.MAX_VALUE;
                                        jd0 jd0VarM8562c5 = xi2Var4.m8562c(jd0VarM8562c4.f6134a, jd0VarM8562c4.f6135b, j6);
                                        wi2Var.f13915b = jd0VarM8562c5.f6134a;
                                        wi2Var.f13914a = jd0VarM8562c5.f6135b;
                                    } else {
                                        jd0 jd0VarM8562c6 = xi2Var.m8562c(f3, f4, j4);
                                        wi2Var.f13915b = jd0VarM8562c6.f6134a;
                                        wi2Var.f13914a = jd0VarM8562c6.f6135b;
                                    }
                                    float fMax4 = Math.max(wi2Var.f13915b, -3.4028235E38f);
                                    wi2Var.f13915b = fMax4;
                                    float fMin4 = Math.min(fMax4, Float.MAX_VALUE);
                                    wi2Var.f13915b = fMin4;
                                    f5 = wi2Var.f13914a;
                                    xi2Var2 = wi2Var.f13924k;
                                    xi2Var2.getClass();
                                    if (Math.abs(f5) < xi2Var2.f14436e || Math.abs(fMin4 - ((float) xi2Var2.f14440i)) >= xi2Var2.f14435d) {
                                        z2 = false;
                                    } else {
                                        wi2Var.f13915b = (float) wi2Var.f13924k.f14440i;
                                        wi2Var.f13914a = 0.0f;
                                    }
                                    float fMin5 = Math.min(wi2Var.f13915b, Float.MAX_VALUE);
                                    wi2Var.f13915b = fMin5;
                                    float fMax5 = Math.max(fMin5, -3.4028235E38f);
                                    wi2Var.f13915b = fMax5;
                                    wi2Var.m8274c(fMax5);
                                    if (z2) {
                                        arrayList = wi2Var.f13922i;
                                        wi2Var.f13919f = false;
                                        c0265d6M8272b = wi2.m8272b();
                                        c0265d6M8272b.f2859a.remove(wi2Var);
                                        arrayList2 = c0265d6M8272b.f2860b;
                                        iIndexOf = arrayList2.indexOf(wi2Var);
                                        if (iIndexOf >= 0) {
                                            arrayList2.set(iIndexOf, null);
                                            c0265d6M8272b.f2864f = true;
                                        }
                                        wi2Var.f13920g = 0L;
                                        wi2Var.f13916c = false;
                                        while (i < arrayList.size()) {
                                            if (arrayList.get(i) != null) {
                                                abstractC1022xg = ((C0911ug) arrayList.get(i)).f12780a;
                                                if (abstractC1022xg.getProgressDrawable() == null && abstractC1022xg.getProgressDrawable().getLevel() == 10000) {
                                                    RunnableC0948vg runnableC0948vg = abstractC1022xg.f14390r;
                                                    if (abstractC1022xg.getVisibility() != 0) {
                                                        abstractC1022xg.removeCallbacks(abstractC1022xg.f14389q);
                                                    } else {
                                                        abstractC1022xg.removeCallbacks(runnableC0948vg);
                                                        long jUptimeMillis3 = SystemClock.uptimeMillis() - abstractC1022xg.f14383e;
                                                        long j7 = abstractC1022xg.f14382d;
                                                        if (jUptimeMillis3 >= j7) {
                                                            runnableC0948vg.run();
                                                        } else {
                                                            abstractC1022xg.postDelayed(runnableC0948vg, j7 - jUptimeMillis3);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        while (size >= 0) {
                                            if (arrayList.get(size) == null) {
                                                arrayList.remove(size);
                                            }
                                        }
                                    }
                                }
                                z2 = true;
                                float fMin6 = Math.min(wi2Var.f13915b, Float.MAX_VALUE);
                                wi2Var.f13915b = fMin6;
                                float fMax6 = Math.max(fMin6, -3.4028235E38f);
                                wi2Var.f13915b = fMax6;
                                wi2Var.m8274c(fMax6);
                                if (z2) {
                                    arrayList = wi2Var.f13922i;
                                    wi2Var.f13919f = false;
                                    c0265d6M8272b = wi2.m8272b();
                                    c0265d6M8272b.f2859a.remove(wi2Var);
                                    arrayList2 = c0265d6M8272b.f2860b;
                                    iIndexOf = arrayList2.indexOf(wi2Var);
                                    if (iIndexOf >= 0) {
                                        arrayList2.set(iIndexOf, null);
                                        c0265d6M8272b.f2864f = true;
                                    }
                                    wi2Var.f13920g = 0L;
                                    wi2Var.f13916c = false;
                                    while (i < arrayList.size()) {
                                        if (arrayList.get(i) != null) {
                                            abstractC1022xg = ((C0911ug) arrayList.get(i)).f12780a;
                                            if (abstractC1022xg.getProgressDrawable() == null) {
                                            }
                                        }
                                    }
                                    while (size >= 0) {
                                        if (arrayList.get(size) == null) {
                                            arrayList.remove(size);
                                        }
                                    }
                                }
                            }
                        } else {
                            jUptimeMillis2 = jUptimeMillis2;
                        }
                    }
                    i5++;
                    jUptimeMillis2 = jUptimeMillis2;
                    z3 = false;
                }
                if (c0265d6.f2864f) {
                    for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                        if (arrayList3.get(size2) == null) {
                            arrayList3.remove(size2);
                        }
                    }
                    if (arrayList3.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                        C0097c8 c0097c8 = c0265d6.f2866h;
                        ValueAnimator.unregisterDurationScaleChangeListener((C0059b6) c0097c8.f1599b);
                        c0097c8.f1599b = null;
                    }
                    c0265d6.f2864f = false;
                }
                if (arrayList3.size() > 0) {
                    ((Choreographer) c0265d6.f2863e.f1599b).postFrameCallback(new ChoreographerFrameCallbackC0095c6(c0265d6.f2862d));
                    return;
                }
                return;
            case 3:
                App.onCreate$lambda$0((App) obj2);
                return;
            case 4:
                Throwable th3 = (Throwable) obj2;
                if (!(th3 instanceof OutOfMemoryError)) {
                    throw new RuntimeException("Internal error in Cloud Firestore (27.1.0).", th3);
                }
                OutOfMemoryError outOfMemoryError = new OutOfMemoryError("Firestore (27.1.0) ran out of memory. Check your queries to make sure they are not loading an excessive amount of data.");
                outOfMemoryError.initCause(th3);
                throw outOfMemoryError;
            case 5:
                o51 o51Var = (o51) obj2;
                ((C0980wb) o51Var.f8861d).m8224e();
                if (((ScheduledFuture) o51Var.f8860c) != null) {
                    o51Var.m5779K();
                    ((Runnable) o51Var.f8859b).run();
                    return;
                }
                return;
            case 6:
                C1058yf c1058yf = (C1058yf) obj2;
                ev1 ev1Var = c1058yf.f14934d;
                if (ev1Var != null) {
                    eo2 eo2Var = (eo2) ev1Var.f3682b;
                    if (!eo2Var.f3597c && !eo2Var.f3596b) {
                        ev1Var.m2834g();
                    }
                }
                c1058yf.f14933c = null;
                return;
            case 7:
                DialogInterfaceC0787r4 dialogInterfaceC0787r4 = (DialogInterfaceC0787r4) ((o51) obj2).f8860c;
                try {
                    if (dialogInterfaceC0787r4.isShowing()) {
                        dialogInterfaceC0787r4.dismiss();
                        return;
                    }
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 8:
                ((CarouselLayoutManager) obj2).m955o0();
                return;
            case 9:
                ((C0578lq) obj2).m5124s(true);
                return;
            case 10:
                ViewTreeObserverOnDrawListenerC0508ju viewTreeObserverOnDrawListenerC0508ju = (ViewTreeObserverOnDrawListenerC0508ju) obj2;
                Runnable runnable = viewTreeObserverOnDrawListenerC0508ju.f6406b;
                if (runnable != null) {
                    runnable.run();
                    viewTreeObserverOnDrawListenerC0508ju.f6406b = null;
                    return;
                }
                return;
            case 11:
                DialogC0738pu.m6589a((DialogC0738pu) obj2);
                return;
            case 12:
                TextView textView = ((ns0) obj2).f8666n;
                Layout layout = textView.getLayout();
                if (layout != null) {
                    int height = layout.getHeight() - ((textView.getHeight() - textView.getTotalPaddingTop()) - textView.getTotalPaddingBottom());
                    if (height < 0) {
                        height = 0;
                    }
                    textView.scrollTo(0, height);
                    return;
                }
                return;
            case 13:
                ((i00) obj2).m3915d().mo815i(new uw0("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", 2));
                return;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                ((p00) obj2).m6371d().mo815i(new uw0("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", 2));
                return;
            case 15:
                ed0 ed0Var = (ed0) obj2;
                boolean zIsPopupShowing = ed0Var.f3431h.isPopupShowing();
                ed0Var.m2650s(zIsPopupShowing);
                ed0Var.f3436m = zIsPopupShowing;
                return;
            case 16:
                uj0 uj0Var = (uj0) obj2;
                if (uj0Var.f12841j0) {
                    return;
                }
                uj0Var.m7764X(false);
                File file = C0661nz.f8742a;
                File file2 = C0661nz.f8742a;
                if (file2 != null) {
                    C0661nz.m5721S(file2, "FEEDBACK", "Sending feedback timed out (offline or slow network)", null);
                }
                Context contextM3854o = uj0Var.m3854o();
                if (contextM3854o == null) {
                    return;
                }
                Toast.makeText(contextM3854o, "Taking too long. Check your connection and try again.", 1).show();
                return;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                fr0 fr0Var = (fr0) obj2;
                synchronized (fr0Var.f4177d) {
                    try {
                        if (fr0Var.f4181n == null) {
                            return;
                        }
                        try {
                            pr0 pr0VarM3135b = fr0Var.m3135b();
                            int i6 = pr0VarM3135b.f10457f;
                            if (i6 == 2) {
                                synchronized (fr0Var.f4177d) {
                                }
                            }
                            if (i6 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i6 + ")");
                            }
                            try {
                                int i7 = ds2.f3165a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                ae0 ae0Var = fr0Var.f4176c;
                                Context context = fr0Var.f4174a;
                                ae0Var.getClass();
                                pr0[] pr0VarArr = {pr0VarM3135b};
                                gf2 gf2Var = mt2.f8033a;
                                v41.m7884c("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface typefaceMo3371i = mt2.f8033a.mo3371i(context, pr0VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer mappedByteBufferM5150F = lt2.m5150F(fr0Var.f4174a, pr0VarM3135b.f10452a);
                                    if (mappedByteBufferM5150F == null || typefaceMo3371i == null) {
                                        throw new RuntimeException("Unable to open file.");
                                    }
                                    try {
                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                        if2 if2Var = new if2(typefaceMo3371i, xx0.m8685o(mappedByteBufferM5150F));
                                        Trace.endSection();
                                        Trace.endSection();
                                        synchronized (fr0Var.f4177d) {
                                            try {
                                                dy0 dy0Var = fr0Var.f4181n;
                                                if (dy0Var != null) {
                                                    dy0Var.mo2475r(if2Var);
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                            break;
                                        }
                                        fr0Var.m3134a();
                                        return;
                                    } catch (Throwable th5) {
                                        int i8 = ds2.f3165a;
                                        Trace.endSection();
                                        throw th5;
                                    }
                                } catch (Throwable th6) {
                                    Trace.endSection();
                                    throw th6;
                                }
                            } catch (Throwable th7) {
                                int i9 = ds2.f3165a;
                                Trace.endSection();
                                throw th7;
                            }
                            break;
                        } catch (Throwable th8) {
                            synchronized (fr0Var.f4177d) {
                                try {
                                    dy0 dy0Var2 = fr0Var.f4181n;
                                    if (dy0Var2 != null) {
                                        dy0Var2.mo2474q(th8);
                                    }
                                    fr0Var.m3134a();
                                    return;
                                } catch (Throwable th9) {
                                    throw th9;
                                }
                            }
                        }
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                qr0 qr0Var = (qr0) obj2;
                boolean z4 = qr0Var.f11109b;
                if ((!z4 || !qr0Var.f11110c) && z4) {
                    z3 = true;
                }
                qr0Var.f11109b = z3;
                return;
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                hs0 hs0Var = (hs0) obj2;
                hs0Var.f5178X.f8018e.m2822F(hs0Var.f5187d);
                hs0Var.f5187d = null;
                return;
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                gv0 gv0Var = (gv0) obj2;
                if (gv0Var.f4704f) {
                    return;
                }
                gv0Var.m3520a();
                return;
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                ((tt0) obj2).invoke();
                return;
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                te0 te0Var = (te0) obj2;
                C0851sv c0851sv = (C0851sv) te0Var.f12360c;
                Integer num = (Integer) ((ob2) c0851sv.f12121c).m5841h("Backfill Indexes", new C1084z4(c0851sv, i3));
                num.getClass();
                xx0.m8677e(1, "IndexBackfiller", "Documents written: %s", num);
                ((C0980wb) te0Var.f12359b).m8221b(EnumC0943vb.f13260o, 60000L, new RunnableC0590m1(te0Var, 22));
                return;
            case 23:
                y90 y90Var = (y90) obj2;
                C1019xd c1019xd = (C1019xd) y90Var.f14797d;
                y90Var.f14795b = true;
                ((C0980wb) y90Var.f14796c).m8221b(EnumC0943vb.f13258m, 300000L, new RunnableC0590m1(y90Var, i3));
                return;
            case 24:
                MaterialButton.m1571b((MaterialButton) obj2);
                return;
            case 25:
                ru1 ru1Var = (ru1) obj2;
                ru1Var.f11680c = null;
                iw2.m4271v(ru1Var.f11678a == 1, "Timer should be canceled if we transitioned to a different state.", new Object[0]);
                Locale locale = Locale.ENGLISH;
                ru1Var.m7089a("Backend didn't respond within 10 seconds\n");
                ru1Var.m7090b(3);
                return;
            case 26:
                ((px1) obj2).mo1015r();
                return;
            case 27:
                ((sx1) obj2).mo1015r();
                return;
            case 28:
                tz1 tz1Var = (tz1) obj2;
                jc1 jc1Var = tz1Var.f12586f;
                if (tz1Var.f12582b == 0) {
                    tz1Var.f12583c = true;
                    jc1Var.m4448d(vb1.ON_PAUSE);
                }
                if (tz1Var.f12581a == 0 && tz1Var.f12583c) {
                    jc1Var.m4448d(vb1.ON_STOP);
                    tz1Var.f12584d = true;
                    return;
                }
                return;
            default:
                Boolean[] boolArr = {Boolean.FALSE};
                ob2 ob2Var = (ob2) ((z42) obj2).f15249a;
                ob2Var.m5840g("SELECT migration_name FROM data_migrations").m7209t(new gb2(boolArr, true ? 1 : 0));
                if (boolArr[0].booleanValue()) {
                    HashSet hashSet = new HashSet();
                    Cursor cursorM7194V = ob2Var.m5840g("SELECT DISTINCT uid FROM mutation_queues").m7194V();
                    while (cursorM7194V.moveToNext()) {
                        try {
                            hashSet.add(cursorM7194V.getString(0));
                        } catch (Throwable th11) {
                            if (cursorM7194V == null) {
                                throw th11;
                            }
                            try {
                                cursorM7194V.close();
                                throw th11;
                            } catch (Throwable th12) {
                                th11.addSuppressed(th12);
                                throw th11;
                            }
                        }
                    }
                    cursorM7194V.close();
                    if2 if2Var2 = ob2Var.f8927d;
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        vv2 vv2Var = new vv2((String) it.next());
                        C0482j4 c0482j4M5838e = ob2Var.m5838e(vv2Var, ob2Var.m5837d(vv2Var));
                        HashSet hashSet2 = new HashSet();
                        ArrayList arrayList4 = (ArrayList) c0482j4M5838e.m4351i();
                        int size3 = arrayList4.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj4 = arrayList4.get(i10);
                            i10++;
                            hashSet2.addAll(((op1) obj4).m6285b());
                        }
                        new if2(if2Var2, c0482j4M5838e, ob2Var.m5836c(vv2Var), ob2Var.m5837d(vv2Var), 14).m4060f0(if2Var2.m4032E(hashSet2));
                    }
                    ob2Var.m5835b("DELETE FROM data_migrations WHERE migration_name = ?", "BUILD_OVERLAYS");
                    return;
                }
                return;
        }
    }
}

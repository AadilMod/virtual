package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class lh2 implements r72 {

    /* JADX INFO: renamed from: A */
    public static final boolean f7246A = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: a */
    public final wj2 f7247a;

    /* JADX INFO: renamed from: b */
    public final Object f7248b;

    /* JADX INFO: renamed from: c */
    public final u72 f7249c;

    /* JADX INFO: renamed from: d */
    public final Context f7250d;

    /* JADX INFO: renamed from: e */
    public final ey0 f7251e;

    /* JADX INFO: renamed from: f */
    public final Object f7252f;

    /* JADX INFO: renamed from: g */
    public final Class f7253g;

    /* JADX INFO: renamed from: h */
    public final AbstractC1096zg f7254h;

    /* JADX INFO: renamed from: i */
    public final int f7255i;

    /* JADX INFO: renamed from: j */
    public final int f7256j;

    /* JADX INFO: renamed from: k */
    public final oz1 f7257k;

    /* JADX INFO: renamed from: l */
    public final dp2 f7258l;

    /* JADX INFO: renamed from: m */
    public final List f7259m;

    /* JADX INFO: renamed from: n */
    public final di1 f7260n;

    /* JADX INFO: renamed from: o */
    public final ExecutorC0413h7 f7261o;

    /* JADX INFO: renamed from: p */
    public j82 f7262p;

    /* JADX INFO: renamed from: q */
    public o51 f7263q;

    /* JADX INFO: renamed from: r */
    public volatile bg0 f7264r;

    /* JADX INFO: renamed from: s */
    public Drawable f7265s;

    /* JADX INFO: renamed from: t */
    public Drawable f7266t;

    /* JADX INFO: renamed from: u */
    public Drawable f7267u;

    /* JADX INFO: renamed from: v */
    public int f7268v;

    /* JADX INFO: renamed from: w */
    public int f7269w;

    /* JADX INFO: renamed from: x */
    public boolean f7270x;

    /* JADX INFO: renamed from: y */
    public final RuntimeException f7271y;

    /* JADX INFO: renamed from: z */
    public int f7272z;

    public lh2(Context context, ey0 ey0Var, Object obj, Object obj2, Class cls, AbstractC1096zg abstractC1096zg, int i, int i2, oz1 oz1Var, dp2 dp2Var, ArrayList arrayList, u72 u72Var, bg0 bg0Var, di1 di1Var) {
        ExecutorC0413h7 executorC0413h7 = AbstractC0694on.f9867g;
        if (f7246A) {
            String.valueOf(System.identityHashCode(this));
        }
        this.f7247a = new wj2();
        this.f7248b = obj;
        this.f7250d = context;
        this.f7251e = ey0Var;
        this.f7252f = obj2;
        this.f7253g = cls;
        this.f7254h = abstractC1096zg;
        this.f7255i = i;
        this.f7256j = i2;
        this.f7257k = oz1Var;
        this.f7258l = dp2Var;
        this.f7259m = arrayList;
        this.f7249c = u72Var;
        this.f7264r = bg0Var;
        this.f7260n = di1Var;
        this.f7261o = executorC0413h7;
        this.f7272z = 1;
        if (this.f7271y == null && ((Map) ey0Var.f3711h.f11180b).containsKey(yx0.class)) {
            this.f7271y = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: a */
    public final boolean mo5044a() {
        boolean z;
        synchronized (this.f7248b) {
            z = this.f7272z == 4;
        }
        return z;
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: b */
    public final boolean mo5045b(r72 r72Var) {
        int i;
        int i2;
        Object obj;
        Class cls;
        AbstractC1096zg abstractC1096zg;
        oz1 oz1Var;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class cls2;
        AbstractC1096zg abstractC1096zg2;
        oz1 oz1Var2;
        int size2;
        boolean zEquals;
        boolean zM9169f;
        if (!(r72Var instanceof lh2)) {
            return false;
        }
        synchronized (this.f7248b) {
            try {
                i = this.f7255i;
                i2 = this.f7256j;
                obj = this.f7252f;
                cls = this.f7253g;
                abstractC1096zg = this.f7254h;
                oz1Var = this.f7257k;
                List list = this.f7259m;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        lh2 lh2Var = (lh2) r72Var;
        synchronized (lh2Var.f7248b) {
            try {
                i3 = lh2Var.f7255i;
                i4 = lh2Var.f7256j;
                obj2 = lh2Var.f7252f;
                cls2 = lh2Var.f7253g;
                abstractC1096zg2 = lh2Var.f7254h;
                oz1Var2 = lh2Var.f7257k;
                List list2 = lh2Var.f7259m;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i == i3 && i2 == i4) {
            if (obj == null) {
                zEquals = obj2 == null;
            } else {
                zEquals = obj.equals(obj2);
            }
            if (zEquals && cls.equals(cls2)) {
                if (abstractC1096zg == null) {
                    zM9169f = abstractC1096zg2 == null;
                } else {
                    zM9169f = abstractC1096zg.m9169f(abstractC1096zg2);
                }
                if (zM9169f && oz1Var == oz1Var2 && size == size2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m5046c() {
        if (this.f7270x) {
            C0933v1.m7860g("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            return;
        }
        this.f7247a.m8282a();
        this.f7258l.mo2342d(this);
        o51 o51Var = this.f7263q;
        if (o51Var != null) {
            synchronized (((bg0) o51Var.f8861d)) {
                ((fg0) o51Var.f8859b).m3061g((lh2) o51Var.f8860c);
            }
            this.f7263q = null;
        }
    }

    @Override // p000.r72
    public final void clear() {
        synchronized (this.f7248b) {
            try {
                if (this.f7270x) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f7247a.m8282a();
                if (this.f7272z == 6) {
                    return;
                }
                m5046c();
                j82 j82Var = this.f7262p;
                if (j82Var != null) {
                    this.f7262p = null;
                } else {
                    j82Var = null;
                }
                u72 u72Var = this.f7249c;
                if (u72Var == null || u72Var.mo6744c(this)) {
                    this.f7258l.mo1113h(m5047d());
                }
                this.f7272z = 6;
                if (j82Var != null) {
                    this.f7264r.getClass();
                    bg0.m1036f(j82Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final Drawable m5047d() {
        if (this.f7266t == null) {
            AbstractC1096zg abstractC1096zg = this.f7254h;
            abstractC1096zg.getClass();
            this.f7266t = null;
            int i = abstractC1096zg.f15471e;
            if (i > 0) {
                Resources.Theme theme = abstractC1096zg.f15481u;
                Context context = this.f7250d;
                if (theme == null) {
                    theme = context.getTheme();
                }
                this.f7266t = yx0.m8968i(context, context, i, theme);
            }
        }
        return this.f7266t;
    }

    /* JADX INFO: renamed from: e */
    public final void m5048e(hy0 hy0Var, int i) {
        Drawable drawableM5047d;
        this.f7247a.m8282a();
        synchronized (this.f7248b) {
            try {
                hy0Var.getClass();
                int i2 = this.f7251e.f3712i;
                if (i2 <= i) {
                    Log.w("Glide", "Load failed for [" + this.f7252f + "] with dimensions [" + this.f7268v + "x" + this.f7269w + "]", hy0Var);
                    if (i2 <= 4) {
                        ArrayList arrayList = new ArrayList();
                        hy0.m3908a(hy0Var, arrayList);
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            int i4 = i3 + 1;
                            i3 = i4;
                        }
                    }
                }
                this.f7263q = null;
                this.f7272z = 5;
                u72 u72Var = this.f7249c;
                if (u72Var != null) {
                    u72Var.mo6746e(this);
                }
                boolean z = true;
                this.f7270x = true;
                try {
                    List<x72> list = this.f7259m;
                    if (list != null) {
                        for (x72 x72Var : list) {
                            dp2 dp2Var = this.f7258l;
                            u72 u72Var2 = this.f7249c;
                            if (u72Var2 != null) {
                                u72Var2.getRoot().mo5044a();
                            }
                            x72Var.mo3198a(hy0Var, dp2Var);
                        }
                    }
                    u72 u72Var3 = this.f7249c;
                    if (u72Var3 != null && !u72Var3.mo6745d(this)) {
                        z = false;
                    }
                    if (z) {
                        if (this.f7252f == null) {
                            if (this.f7267u == null) {
                                this.f7254h.getClass();
                                this.f7267u = null;
                            }
                            drawableM5047d = this.f7267u;
                        } else {
                            drawableM5047d = null;
                        }
                        if (drawableM5047d == null) {
                            if (this.f7265s == null) {
                                AbstractC1096zg abstractC1096zg = this.f7254h;
                                abstractC1096zg.getClass();
                                this.f7265s = null;
                                int i5 = abstractC1096zg.f15470d;
                                if (i5 > 0) {
                                    Context context = this.f7250d;
                                    Resources.Theme theme = this.f7254h.f15481u;
                                    if (theme == null) {
                                        theme = context.getTheme();
                                    }
                                    this.f7265s = yx0.m8968i(context, context, i5, theme);
                                }
                            }
                            drawableM5047d = this.f7265s;
                        }
                        if (drawableM5047d == null) {
                            drawableM5047d = m5047d();
                        }
                        this.f7258l.mo1112b(drawableM5047d);
                    }
                    this.f7270x = false;
                } catch (Throwable th) {
                    this.f7270x = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5049f(j82 j82Var, int i) {
        this.f7247a.m8282a();
        j82 j82Var2 = null;
        try {
            synchronized (this.f7248b) {
                try {
                    this.f7263q = null;
                    if (j82Var == null) {
                        m5048e(new hy0("Expected to receive a Resource<R> with an object of " + this.f7253g + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = j82Var.get();
                    try {
                        if (obj == null || !this.f7253g.isAssignableFrom(obj.getClass())) {
                            this.f7262p = null;
                            StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                            sb.append(this.f7253g);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(j82Var);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            m5048e(new hy0(sb.toString()), 5);
                        } else {
                            u72 u72Var = this.f7249c;
                            if (u72Var == null || u72Var.mo6747f(this)) {
                                m5050g(j82Var, obj, i);
                                return;
                            } else {
                                this.f7262p = null;
                                this.f7272z = 4;
                            }
                        }
                        this.f7264r.getClass();
                        bg0.m1036f(j82Var);
                    } catch (Throwable th) {
                        j82Var2 = j82Var;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (j82Var2 != null) {
                this.f7264r.getClass();
                bg0.m1036f(j82Var2);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5050g(j82 j82Var, Object obj, int i) {
        u72 u72Var = this.f7249c;
        if (u72Var != null) {
            u72Var.getRoot().mo5044a();
        }
        this.f7272z = 4;
        this.f7262p = j82Var;
        int i2 = this.f7251e.f3712i;
        Object obj2 = this.f7252f;
        if (i2 <= 3) {
            Objects.toString(obj2);
            int i3 = sf1.f11944a;
            SystemClock.elapsedRealtimeNanos();
        }
        if (u72Var != null) {
            u72Var.mo6748g(this);
        }
        this.f7270x = true;
        try {
            List list = this.f7259m;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((x72) it.next()).mo3199b(i, obj, obj2);
                }
            }
            this.f7260n.getClass();
            this.f7258l.mo1114i(obj);
        } finally {
            this.f7270x = false;
        }
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: h */
    public final boolean mo5051h() {
        boolean z;
        synchronized (this.f7248b) {
            z = this.f7272z == 6;
        }
        return z;
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: i */
    public final void mo5052i() {
        synchronized (this.f7248b) {
            try {
                if (this.f7270x) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f7247a.m8282a();
                int i = sf1.f11944a;
                SystemClock.elapsedRealtimeNanos();
                if (this.f7252f == null) {
                    if (iw2.m4229A(this.f7255i, this.f7256j)) {
                        this.f7268v = this.f7255i;
                        this.f7269w = this.f7256j;
                    }
                    if (this.f7267u == null) {
                        this.f7254h.getClass();
                        this.f7267u = null;
                    }
                    m5048e(new hy0("Received null model"), this.f7267u == null ? 5 : 3);
                    return;
                }
                int i2 = this.f7272z;
                if (i2 == 2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (i2 == 4) {
                    m5049f(this.f7262p, 5);
                    return;
                }
                List<x72> list = this.f7259m;
                if (list != null) {
                    for (x72 x72Var : list) {
                    }
                }
                this.f7272z = 3;
                if (iw2.m4229A(this.f7255i, this.f7256j)) {
                    m5054k(this.f7255i, this.f7256j);
                } else {
                    this.f7258l.mo2343e(this);
                }
                int i3 = this.f7272z;
                if (i3 == 2 || i3 == 3) {
                    u72 u72Var = this.f7249c;
                    if (u72Var == null || u72Var.mo6745d(this)) {
                        this.f7258l.mo2345g(m5047d());
                    }
                }
                if (f7246A) {
                    SystemClock.elapsedRealtimeNanos();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.r72
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f7248b) {
            int i = this.f7272z;
            z = i == 2 || i == 3;
        }
        return z;
    }

    @Override // p000.r72
    /* JADX INFO: renamed from: j */
    public final boolean mo5053j() {
        boolean z;
        synchronized (this.f7248b) {
            z = this.f7272z == 4;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX INFO: renamed from: k */
    public final void m5054k(int i, int i2) throws Throwable {
        ?? r1;
        int i3 = i;
        this.f7247a.m8282a();
        Object obj = this.f7248b;
        synchronized (obj) {
            try {
                try {
                    boolean z = f7246A;
                    if (z) {
                        int i4 = sf1.f11944a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    if (this.f7272z != 3) {
                        return;
                    }
                    this.f7272z = 2;
                    this.f7254h.getClass();
                    this.f7268v = i3 == Integer.MIN_VALUE ? i3 : Math.round(i3 * 1.0f);
                    this.f7269w = i2 == Integer.MIN_VALUE ? i2 : Math.round(1.0f * i2);
                    if (z) {
                        int i5 = sf1.f11944a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    bg0 bg0Var = this.f7264r;
                    ey0 ey0Var = this.f7251e;
                    Object obj2 = this.f7252f;
                    AbstractC1096zg abstractC1096zg = this.f7254h;
                    this.f7263q = bg0Var.m1037a(ey0Var, obj2, abstractC1096zg.f15475o, this.f7268v, this.f7269w, abstractC1096zg.f15479s, this.f7253g, this.f7257k, abstractC1096zg.f15468b, abstractC1096zg.f15478r, abstractC1096zg.f15476p, abstractC1096zg.f15483w, abstractC1096zg.f15477q, abstractC1096zg.f15472f, abstractC1096zg.f15484x, this, this.f7261o);
                    if (this.f7272z != 2) {
                        this.f7263q = null;
                    }
                    if (z) {
                        int i6 = sf1.f11944a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                } catch (Throwable th) {
                    th = th;
                    r1 = obj;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = i3;
            }
        }
    }

    @Override // p000.r72
    public final void pause() {
        synchronized (this.f7248b) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.f7248b) {
            obj = this.f7252f;
            cls = this.f7253g;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}

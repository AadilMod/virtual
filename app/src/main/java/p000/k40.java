package p000;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final class k40 implements i20, Runnable, Comparable, aj0 {

    /* JADX INFO: renamed from: M */
    public static final uu1 f6533M = new uu1("glide_thread_priority_override", null, uu1.f13001e);

    /* JADX INFO: renamed from: A */
    public Thread f6534A;

    /* JADX INFO: renamed from: B */
    public na1 f6535B;

    /* JADX INFO: renamed from: C */
    public na1 f6536C;

    /* JADX INFO: renamed from: D */
    public Object f6537D;

    /* JADX INFO: renamed from: E */
    public h20 f6538E;

    /* JADX INFO: renamed from: F */
    public volatile j20 f6539F;

    /* JADX INFO: renamed from: G */
    public volatile boolean f6540G;

    /* JADX INFO: renamed from: H */
    public volatile boolean f6541H;

    /* JADX INFO: renamed from: I */
    public boolean f6542I;

    /* JADX INFO: renamed from: J */
    public int f6543J;

    /* JADX INFO: renamed from: K */
    public int f6544K;

    /* JADX INFO: renamed from: L */
    public int f6545L;

    /* JADX INFO: renamed from: d */
    public final i12 f6549d;

    /* JADX INFO: renamed from: e */
    public final my1 f6550e;

    /* JADX INFO: renamed from: n */
    public ey0 f6553n;

    /* JADX INFO: renamed from: o */
    public na1 f6554o;

    /* JADX INFO: renamed from: p */
    public oz1 f6555p;

    /* JADX INFO: renamed from: q */
    public gg0 f6556q;

    /* JADX INFO: renamed from: r */
    public int f6557r;

    /* JADX INFO: renamed from: s */
    public int f6558s;

    /* JADX INFO: renamed from: t */
    public t90 f6559t;

    /* JADX INFO: renamed from: u */
    public xu1 f6560u;

    /* JADX INFO: renamed from: v */
    public fg0 f6561v;

    /* JADX INFO: renamed from: w */
    public int f6562w;

    /* JADX INFO: renamed from: x */
    public Object f6563x;

    /* JADX INFO: renamed from: y */
    public C0777qv f6564y;

    /* JADX INFO: renamed from: z */
    public Supplier f6565z;

    /* JADX INFO: renamed from: a */
    public final i40 f6546a = new i40();

    /* JADX INFO: renamed from: b */
    public final ArrayList f6547b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final wj2 f6548c = new wj2();

    /* JADX INFO: renamed from: f */
    public final o51 f6551f = new o51(17);

    /* JADX INFO: renamed from: m */
    public final j40 f6552m = new j40();

    public k40(i12 i12Var, o51 o51Var) {
        this.f6549d = i12Var;
        this.f6550e = o51Var;
    }

    /* JADX INFO: renamed from: A */
    public final void m4632A() {
        String str;
        int iM5079t = li2.m5079t(this.f6544K);
        if (iM5079t == 0) {
            this.f6543J = m4638v(1);
            this.f6539F = m4637u();
            m4642z();
        } else {
            if (iM5079t == 1) {
                m4642z();
                return;
            }
            if (iM5079t == 2) {
                m4636t();
                return;
            }
            int i = this.f6544K;
            if (i == 1) {
                str = "INITIALIZE";
            } else if (i != 2) {
                str = i != 3 ? "null" : "DECODE_DATA";
            } else {
                str = "SWITCH_TO_SOURCE_SERVICE";
            }
            C0933v1.m7860g("Unrecognized run reason: ".concat(str));
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m4633B() {
        Throwable th;
        this.f6548c.m8282a();
        if (!this.f6540G) {
            this.f6540G = true;
            return;
        }
        if (this.f6547b.isEmpty()) {
            th = null;
        } else {
            ArrayList arrayList = this.f6547b;
            th = (Throwable) arrayList.get(arrayList.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    @Override // p000.i20
    /* JADX INFO: renamed from: a */
    public final void mo3954a(na1 na1Var, Exception exc, h20 h20Var, int i) {
        h20Var.mo250d();
        hy0 hy0Var = new hy0("Fetching data failed", Collections.singletonList(exc));
        Class clsMo249a = h20Var.mo249a();
        hy0Var.f5274b = na1Var;
        hy0Var.f5275c = i;
        hy0Var.f5276d = clsMo249a;
        this.f6547b.add(hy0Var);
        if (Thread.currentThread() == this.f6534A) {
            m4642z();
            return;
        }
        this.f6544K = 2;
        fg0 fg0Var = this.f6561v;
        (fg0Var.f3932s ? fg0Var.f3928o : fg0Var.f3927n).execute(this);
    }

    @Override // p000.i20
    /* JADX INFO: renamed from: c */
    public final void mo3955c(na1 na1Var, Object obj, h20 h20Var, int i, na1 na1Var2) {
        this.f6535B = na1Var;
        this.f6537D = obj;
        this.f6538E = h20Var;
        this.f6545L = i;
        this.f6536C = na1Var2;
        this.f6542I = na1Var != this.f6546a.m3963a().get(0);
        if (Thread.currentThread() == this.f6534A) {
            m4636t();
            return;
        }
        this.f6544K = 3;
        fg0 fg0Var = this.f6561v;
        (fg0Var.f3932s ? fg0Var.f3928o : fg0Var.f3927n).execute(this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        k40 k40Var = (k40) obj;
        int iCompareTo = this.f6555p.compareTo(k40Var.f6555p);
        return iCompareTo == 0 ? this.f6562w - k40Var.f6562w : iCompareTo;
    }

    @Override // p000.aj0
    /* JADX INFO: renamed from: d */
    public final wj2 mo231d() {
        return this.f6548c;
    }

    /* JADX INFO: renamed from: q */
    public final j82 m4634q(h20 h20Var, Object obj, int i) {
        if (obj == null) {
            h20Var.mo250d();
            return null;
        }
        try {
            int i2 = sf1.f11944a;
            SystemClock.elapsedRealtimeNanos();
            j82 j82VarM4635s = m4635s(i, obj);
            if (Log.isLoggable("DecodeJob", 2)) {
                j82VarM4635s.toString();
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(this.f6556q);
                Thread.currentThread().getName();
            }
            return j82VarM4635s;
        } finally {
            h20Var.mo250d();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        h20 h20Var = this.f6538E;
        try {
            try {
                try {
                    if (this.f6541H) {
                        m4639w();
                        if (h20Var != null) {
                            h20Var.mo250d();
                            return;
                        }
                        return;
                    }
                    m4632A();
                    if (h20Var != null) {
                        h20Var.mo250d();
                    }
                } catch (C0610ml e) {
                    throw e;
                }
            } catch (Throwable th) {
                Log.isLoggable("DecodeJob", 3);
                if (this.f6543J != 5) {
                    this.f6547b.add(th);
                    m4639w();
                }
                if (!this.f6541H) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (h20Var != null) {
                h20Var.mo250d();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: s */
    public final j82 m4635s(int i, Object obj) {
        Class<?> cls = obj.getClass();
        i40 i40Var = this.f6546a;
        we1 we1VarM3965c = i40Var.m3965c(cls);
        xu1 xu1Var = this.f6560u;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = i == 4 || i40Var.f5374r;
            uu1 uu1Var = ic0.f5465i;
            Boolean bool = (Boolean) xu1Var.m8648c(uu1Var);
            if (bool == null || (bool.booleanValue() && !z)) {
                xu1Var = new xu1();
                C0353fl c0353fl = this.f6560u.f14589b;
                C0353fl c0353fl2 = xu1Var.f14589b;
                c0353fl2.mo214h(c0353fl);
                c0353fl2.put(uu1Var, Boolean.valueOf(z));
            }
        }
        xu1 xu1Var2 = xu1Var;
        p20 p20VarM5558g = this.f6553n.m2866a().m5558g(obj);
        try {
            return we1VarM3965c.m8256a(this.f6557r, this.f6558s, p20VarM5558g, new ug1(i, this, 6), xu1Var2);
        } finally {
            p20VarM5558g.mo1494d();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m4636t() {
        j82 j82VarM4634q;
        boolean zM4369a;
        Supplier supplier;
        if (Log.isLoggable("DecodeJob", 2)) {
            String str = "data: " + this.f6537D + ", cache key: " + this.f6535B + ", fetcher: " + this.f6538E;
            int i = sf1.f11944a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(this.f6556q);
            ", ".concat(str);
            Thread.currentThread().getName();
        }
        lf1 lf1Var = null;
        if (((Map) this.f6564y.f11180b).containsKey(ay0.class) && (supplier = this.f6565z) != null && supplier.get() != null) {
            try {
                Process.setThreadPriority(Process.myTid(), ((Integer) this.f6565z.get()).intValue());
            } catch (IllegalArgumentException | SecurityException unused) {
                this.f6565z = null;
                Log.isLoggable("DecodeJob", 2);
            }
        }
        try {
            j82VarM4634q = m4634q(this.f6538E, this.f6537D, this.f6545L);
        } catch (hy0 e) {
            na1 na1Var = this.f6536C;
            int i2 = this.f6545L;
            e.f5274b = na1Var;
            e.f5275c = i2;
            e.f5276d = null;
            this.f6547b.add(e);
            j82VarM4634q = null;
        }
        if (j82VarM4634q == null) {
            m4642z();
            return;
        }
        int i3 = this.f6545L;
        if (j82VarM4634q instanceof r51) {
            ((r51) j82VarM4634q).mo4899a();
        }
        int i4 = 1;
        if (((lf1) this.f6551f.f8861d) != null) {
            lf1Var = (lf1) lf1.f7216e.mo5508f();
            lf1Var.f7220d = false;
            lf1Var.f7219c = true;
            lf1Var.f7218b = j82VarM4634q;
            j82VarM4634q = lf1Var;
        }
        if (((Map) this.f6564y.f11180b).containsKey(ay0.class)) {
            m4641y();
        }
        m4633B();
        fg0 fg0Var = this.f6561v;
        synchronized (fg0Var) {
            fg0Var.f3933t = j82VarM4634q;
            fg0Var.f3934u = i3;
        }
        synchronized (fg0Var) {
            try {
                fg0Var.f3921b.m8282a();
                if (fg0Var.f3919A) {
                    fg0Var.f3933t.mo3710e();
                    fg0Var.m3060f();
                } else {
                    if (fg0Var.f3920a.f3489a.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (fg0Var.f3935v) {
                        throw new IllegalStateException("Already have resource");
                    }
                    vg3 vg3Var = fg0Var.f3924e;
                    j82 j82Var = fg0Var.f3933t;
                    boolean z = fg0Var.f3931r;
                    gg0 gg0Var = fg0Var.f3930q;
                    bg0 bg0Var = fg0Var.f3922c;
                    vg3Var.getClass();
                    fg0Var.f3938y = new hg0(j82Var, z, true, gg0Var, bg0Var);
                    fg0Var.f3935v = true;
                    eg0 eg0Var = fg0Var.f3920a;
                    eg0Var.getClass();
                    ArrayList arrayList = new ArrayList(eg0Var.f3489a);
                    fg0Var.m3058c(arrayList.size() + 1);
                    fg0Var.f3925f.m1039d(fg0Var, fg0Var.f3930q, fg0Var.f3938y);
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList.get(i5);
                        i5++;
                        dg0 dg0Var = (dg0) obj;
                        dg0Var.f2992b.execute(new cg0(fg0Var, dg0Var.f2991a, i4));
                    }
                    fg0Var.m3057b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6543J = 5;
        try {
            o51 o51Var = this.f6551f;
            if (((lf1) o51Var.f8861d) != null) {
                try {
                    this.f6549d.m3943a().mo1001f((na1) o51Var.f8859b, new o51((p82) o51Var.f8860c, (lf1) o51Var.f8861d, this.f6560u, 16));
                    ((lf1) o51Var.f8861d).m5039a();
                } catch (Throwable th2) {
                    ((lf1) o51Var.f8861d).m5039a();
                    throw th2;
                }
            }
            if (lf1Var != null) {
                lf1Var.m5039a();
            }
            j40 j40Var = this.f6552m;
            synchronized (j40Var) {
                j40Var.f5994b = true;
                zM4369a = j40Var.m4369a();
            }
            if (zM4369a) {
                m4640x();
            }
        } catch (Throwable th3) {
            if (lf1Var == null) {
                throw th3;
            }
            lf1Var.m5039a();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: u */
    public final j20 m4637u() {
        int iM5079t = li2.m5079t(this.f6543J);
        i40 i40Var = this.f6546a;
        if (iM5079t == 1) {
            return new k82(i40Var, this);
        }
        if (iM5079t == 2) {
            return new b20(i40Var.m3963a(), i40Var, this);
        }
        if (iM5079t == 3) {
            return new pi2(i40Var, this);
        }
        if (iM5079t == 5) {
            return null;
        }
        C0933v1.m7860g("Unrecognized stage: ".concat(li2.m5080u(this.f6543J)));
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final int m4638v(int i) {
        int iM5079t = li2.m5079t(i);
        boolean z = false;
        if (iM5079t == 0) {
            switch (this.f6559t.f12310a) {
                case 0:
                case 1:
                    break;
                default:
                    z = true;
                    break;
            }
            if (z) {
                return 2;
            }
            return m4638v(2);
        }
        if (iM5079t != 1) {
            if (iM5079t == 2) {
                return 4;
            }
            if (iM5079t == 3 || iM5079t == 5) {
                return 6;
            }
            pt1.m6581o("Unrecognized stage: ".concat(li2.m5080u(i)));
            return 0;
        }
        switch (this.f6559t.f12310a) {
            case 0:
                break;
            case 1:
            default:
                z = true;
                break;
        }
        if (z) {
            return 3;
        }
        return m4638v(3);
    }

    /* JADX INFO: renamed from: w */
    public final void m4639w() {
        boolean zM4369a;
        if (((Map) this.f6564y.f11180b).containsKey(ay0.class)) {
            m4641y();
        }
        m4633B();
        hy0 hy0Var = new hy0("Failed to load resource", new ArrayList(this.f6547b));
        fg0 fg0Var = this.f6561v;
        synchronized (fg0Var) {
            fg0Var.f3936w = hy0Var;
        }
        synchronized (fg0Var) {
            try {
                fg0Var.f3921b.m8282a();
                if (fg0Var.f3919A) {
                    fg0Var.m3060f();
                } else {
                    if (fg0Var.f3920a.f3489a.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (fg0Var.f3937x) {
                        throw new IllegalStateException("Already failed once");
                    }
                    fg0Var.f3937x = true;
                    gg0 gg0Var = fg0Var.f3930q;
                    eg0 eg0Var = fg0Var.f3920a;
                    eg0Var.getClass();
                    ArrayList arrayList = new ArrayList(eg0Var.f3489a);
                    fg0Var.m3058c(arrayList.size() + 1);
                    fg0Var.f3925f.m1039d(fg0Var, gg0Var, null);
                    int size = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        dg0 dg0Var = (dg0) obj;
                        dg0Var.f2992b.execute(new cg0(fg0Var, dg0Var.f2991a, i));
                    }
                    fg0Var.m3057b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        j40 j40Var = this.f6552m;
        synchronized (j40Var) {
            j40Var.f5995c = true;
            zM4369a = j40Var.m4369a();
        }
        if (zM4369a) {
            m4640x();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m4640x() {
        j40 j40Var = this.f6552m;
        synchronized (j40Var) {
            j40Var.f5994b = false;
            j40Var.f5993a = false;
            j40Var.f5995c = false;
        }
        o51 o51Var = this.f6551f;
        o51Var.f8859b = null;
        o51Var.f8860c = null;
        o51Var.f8861d = null;
        i40 i40Var = this.f6546a;
        i40Var.f5359c = null;
        i40Var.f5360d = null;
        i40Var.f5370n = null;
        i40Var.f5363g = null;
        i40Var.f5367k = null;
        i40Var.f5365i = null;
        i40Var.f5371o = null;
        i40Var.f5366j = null;
        i40Var.f5372p = null;
        i40Var.f5357a.clear();
        i40Var.f5368l = false;
        i40Var.f5358b.clear();
        i40Var.f5369m = false;
        this.f6540G = false;
        this.f6553n = null;
        this.f6554o = null;
        this.f6560u = null;
        this.f6555p = null;
        this.f6556q = null;
        this.f6561v = null;
        this.f6543J = 0;
        this.f6539F = null;
        this.f6534A = null;
        this.f6535B = null;
        this.f6537D = null;
        this.f6545L = 0;
        this.f6538E = null;
        this.f6541H = false;
        this.f6563x = null;
        this.f6547b.clear();
        this.f6550e.mo5507c(this);
    }

    /* JADX INFO: renamed from: y */
    public final void m4641y() {
        if (!((Map) this.f6564y.f11180b).containsKey(ay0.class)) {
            C0933v1.m7860g("OverrideGlideThreadPriority experiment is not enabled.");
            return;
        }
        Supplier supplier = this.f6565z;
        if (supplier == null || supplier.get() == null) {
            return;
        }
        try {
            Process.setThreadPriority(Process.myTid(), 9);
        } catch (IllegalArgumentException | SecurityException unused) {
            this.f6565z = null;
            Log.isLoggable("DecodeJob", 2);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m4642z() {
        this.f6534A = Thread.currentThread();
        int i = sf1.f11944a;
        SystemClock.elapsedRealtimeNanos();
        boolean zMo876b = false;
        while (!this.f6541H && this.f6539F != null && !(zMo876b = this.f6539F.mo876b())) {
            this.f6543J = m4638v(this.f6543J);
            this.f6539F = m4637u();
            if (this.f6543J == 4) {
                this.f6544K = 2;
                fg0 fg0Var = this.f6561v;
                (fg0Var.f3932s ? fg0Var.f3928o : fg0Var.f3927n).execute(this);
                return;
            }
        }
        if ((this.f6543J == 6 || this.f6541H) && !zMo876b) {
            m4639w();
        }
    }
}

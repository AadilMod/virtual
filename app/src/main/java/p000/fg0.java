package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class fg0 implements aj0 {

    /* JADX INFO: renamed from: B */
    public static final vg3 f3918B = new vg3(18);

    /* JADX INFO: renamed from: A */
    public volatile boolean f3919A;

    /* JADX INFO: renamed from: c */
    public final bg0 f3922c;

    /* JADX INFO: renamed from: d */
    public final my1 f3923d;

    /* JADX INFO: renamed from: f */
    public final bg0 f3925f;

    /* JADX INFO: renamed from: m */
    public final jy0 f3926m;

    /* JADX INFO: renamed from: n */
    public final jy0 f3927n;

    /* JADX INFO: renamed from: o */
    public final jy0 f3928o;

    /* JADX INFO: renamed from: q */
    public gg0 f3930q;

    /* JADX INFO: renamed from: r */
    public boolean f3931r;

    /* JADX INFO: renamed from: s */
    public boolean f3932s;

    /* JADX INFO: renamed from: t */
    public j82 f3933t;

    /* JADX INFO: renamed from: u */
    public int f3934u;

    /* JADX INFO: renamed from: v */
    public boolean f3935v;

    /* JADX INFO: renamed from: w */
    public hy0 f3936w;

    /* JADX INFO: renamed from: x */
    public boolean f3937x;

    /* JADX INFO: renamed from: y */
    public hg0 f3938y;

    /* JADX INFO: renamed from: z */
    public k40 f3939z;

    /* JADX INFO: renamed from: a */
    public final eg0 f3920a = new eg0(new ArrayList(2));

    /* JADX INFO: renamed from: b */
    public final wj2 f3921b = new wj2();

    /* JADX INFO: renamed from: p */
    public final AtomicInteger f3929p = new AtomicInteger();

    /* JADX INFO: renamed from: e */
    public final vg3 f3924e = f3918B;

    public fg0(jy0 jy0Var, jy0 jy0Var2, jy0 jy0Var3, jy0 jy0Var4, bg0 bg0Var, bg0 bg0Var2, o51 o51Var) {
        this.f3926m = jy0Var;
        this.f3927n = jy0Var2;
        this.f3928o = jy0Var4;
        this.f3925f = bg0Var;
        this.f3922c = bg0Var2;
        this.f3923d = o51Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m3056a(lh2 lh2Var, Executor executor) {
        try {
            this.f3921b.m8282a();
            this.f3920a.f3489a.add(new dg0(lh2Var, executor));
            int i = 1;
            if (this.f3935v) {
                m3058c(1);
                executor.execute(new cg0(this, lh2Var, i));
            } else if (this.f3937x) {
                m3058c(1);
                executor.execute(new cg0(this, lh2Var, 0));
            } else {
                f40.m2925d("Cannot add callbacks to a cancelled EngineJob", !this.f3919A);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3057b() {
        hg0 hg0Var;
        synchronized (this) {
            try {
                this.f3921b.m8282a();
                f40.m2925d("Not yet complete!", m3059e());
                int iDecrementAndGet = this.f3929p.decrementAndGet();
                f40.m2925d("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    hg0Var = this.f3938y;
                    m3060f();
                } else {
                    hg0Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (hg0Var != null) {
            hg0Var.m3709d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m3058c(int i) {
        hg0 hg0Var;
        f40.m2925d("Not yet complete!", m3059e());
        if (this.f3929p.getAndAdd(i) == 0 && (hg0Var = this.f3938y) != null) {
            hg0Var.m3706a();
        }
    }

    @Override // p000.aj0
    /* JADX INFO: renamed from: d */
    public final wj2 mo231d() {
        return this.f3921b;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3059e() {
        return this.f3937x || this.f3935v || this.f3919A;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m3060f() {
        boolean zM4369a;
        if (this.f3930q == null) {
            throw new IllegalArgumentException();
        }
        this.f3920a.f3489a.clear();
        this.f3930q = null;
        this.f3938y = null;
        this.f3933t = null;
        this.f3937x = false;
        this.f3919A = false;
        this.f3935v = false;
        k40 k40Var = this.f3939z;
        j40 j40Var = k40Var.f6552m;
        synchronized (j40Var) {
            j40Var.f5993a = true;
            zM4369a = j40Var.m4369a();
        }
        if (zM4369a) {
            k40Var.m4640x();
        }
        this.f3939z = null;
        this.f3936w = null;
        this.f3934u = 0;
        this.f3923d.mo5507c(this);
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m3061g(lh2 lh2Var) {
        try {
            this.f3921b.m8282a();
            this.f3920a.f3489a.remove(new dg0(lh2Var, AbstractC0694on.f9868h));
            if (this.f3920a.f3489a.isEmpty()) {
                if (!m3059e()) {
                    this.f3919A = true;
                    k40 k40Var = this.f3939z;
                    k40Var.f6541H = true;
                    j20 j20Var = k40Var.f6539F;
                    if (j20Var != null) {
                        j20Var.cancel();
                    }
                    bg0 bg0Var = this.f3925f;
                    gg0 gg0Var = this.f3930q;
                    synchronized (bg0Var) {
                        r91 r91Var = bg0Var.f1278a;
                        r91Var.getClass();
                        HashMap map = r91Var.f11413a;
                        if (this == map.get(gg0Var)) {
                            map.remove(gg0Var);
                        }
                    }
                }
                if (this.f3935v || this.f3937x) {
                    if (this.f3929p.get() == 0) {
                        m3060f();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}

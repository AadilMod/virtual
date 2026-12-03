package p000;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class zj1 extends AtomicReference implements ra0, pk1, InterfaceC0700ot {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15567a;

    /* JADX INFO: renamed from: b */
    public final Object f15568b;

    public zj1(pk1 pk1Var) {
        this.f15567a = 0;
        this.f15568b = pk1Var;
    }

    @Override // p000.pk1
    /* JADX INFO: renamed from: a */
    public final void mo2746a() {
        ra0 ra0Var;
        int i = this.f15567a;
        Object obj = this.f15568b;
        switch (i) {
            case 0:
                Object obj2 = get();
                ua0 ua0Var = ua0.f12714a;
                if (obj2 == ua0Var || (ra0Var = (ra0) getAndSet(ua0Var)) == ua0Var) {
                    return;
                }
                try {
                    ((pk1) obj).mo2746a();
                    if (ra0Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (ra0Var != null) {
                        ra0Var.mo724c();
                    }
                }
            case 1:
                eq0 eq0Var = (eq0) obj;
                int i2 = eq0Var.f3613b;
                AtomicInteger atomicInteger = eq0Var.f3616e;
                eq0Var.f3615d.m8041b(this);
                if (eq0Var.get() == 0) {
                    if (eq0Var.compareAndSet(0, 1)) {
                        boolean z = atomicInteger.decrementAndGet() == 0;
                        zi2 zi2Var = (zi2) eq0Var.f3619n.get();
                        if (!z || (zi2Var != null && !zi2Var.isEmpty())) {
                            if (i2 != Integer.MAX_VALUE) {
                                eq0Var.f3620o.mo2348d(1L);
                            }
                            if (eq0Var.decrementAndGet() == 0) {
                                return;
                            }
                            eq0Var.m2790h();
                            return;
                        }
                        C0455ic c0455ic = eq0Var.f3617f;
                        c0455ic.getClass();
                        Throwable thM4781b = kh0.m4781b(c0455ic);
                        xq0 xq0Var = eq0Var.f3612a;
                        if (thM4781b != null) {
                            xq0Var.onError(thM4781b);
                            return;
                        } else {
                            xq0Var.mo1794a();
                            return;
                        }
                    }
                }
                atomicInteger.decrementAndGet();
                if (i2 != Integer.MAX_VALUE) {
                    eq0Var.f3620o.mo2348d(1L);
                }
                eq0Var.m2789c();
                return;
            default:
                et1 et1Var = (et1) obj;
                et1Var.f3669d.m8041b(this);
                et1Var.mo722a();
                return;
        }
    }

    @Override // p000.pk1, p000.gh2
    /* JADX INFO: renamed from: b */
    public void mo2747b(ra0 ra0Var) {
        switch (this.f15567a) {
            case 1:
                ua0.m7668s(this, ra0Var);
                break;
            default:
                ua0.m7668s(this, ra0Var);
                break;
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        switch (this.f15567a) {
            case 0:
                ua0.m7665a(this);
                break;
            case 1:
                ua0.m7665a(this);
                break;
            default:
                ua0.m7665a(this);
                break;
        }
    }

    @Override // p000.pk1, p000.gh2
    public final void onError(Throwable th) {
        ra0 ra0Var;
        int i = this.f15567a;
        Object obj = this.f15568b;
        switch (i) {
            case 0:
                Throwable nullPointerException = th == null ? new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.") : th;
                Object obj2 = get();
                ua0 ua0Var = ua0.f12714a;
                if (obj2 == ua0Var || (ra0Var = (ra0) getAndSet(ua0Var)) == ua0Var) {
                    AbstractC0694on.m6246n(th);
                    return;
                }
                try {
                    ((pk1) obj).onError(nullPointerException);
                    if (ra0Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (ra0Var != null) {
                        ra0Var.mo724c();
                    }
                }
            case 1:
                eq0 eq0Var = (eq0) obj;
                C0962vu c0962vu = eq0Var.f3615d;
                c0962vu.m8041b(this);
                C0455ic c0455ic = eq0Var.f3617f;
                c0455ic.getClass();
                if (!kh0.m4780a(c0455ic, th)) {
                    AbstractC0694on.m6246n(th);
                    return;
                }
                eq0Var.f3620o.cancel();
                c0962vu.mo724c();
                eq0Var.f3616e.decrementAndGet();
                eq0Var.m2789c();
                return;
            default:
                et1 et1Var = (et1) obj;
                et1Var.f3669d.m8041b(this);
                et1Var.onError(th);
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0093 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000.pk1, p000.gh2
    public void onSuccess(Object obj) {
        zi2 zi2VarM2791i;
        eq0 eq0Var = (eq0) this.f15568b;
        eq0Var.f3615d.m8041b(this);
        if (eq0Var.get() == 0) {
            if (eq0Var.compareAndSet(0, 1)) {
                boolean z = eq0Var.f3616e.decrementAndGet() == 0;
                if (eq0Var.f3614c.get() != 0) {
                    eq0Var.f3612a.mo603e(obj);
                    zi2 zi2Var = (zi2) eq0Var.f3619n.get();
                    if (z && (zi2Var == null || zi2Var.isEmpty())) {
                        C0455ic c0455ic = eq0Var.f3617f;
                        c0455ic.getClass();
                        Throwable thM4781b = kh0.m4781b(c0455ic);
                        xq0 xq0Var = eq0Var.f3612a;
                        if (thM4781b != null) {
                            xq0Var.onError(thM4781b);
                            return;
                        } else {
                            xq0Var.mo1794a();
                            return;
                        }
                    }
                    f40.m2949t(eq0Var.f3614c, 1L);
                    if (eq0Var.f3613b != Integer.MAX_VALUE) {
                        eq0Var.f3620o.mo2348d(1L);
                    }
                } else {
                    zi2 zi2VarM2791i2 = eq0Var.m2791i();
                    synchronized (zi2VarM2791i2) {
                        zi2VarM2791i2.offer(obj);
                    }
                }
                if (eq0Var.decrementAndGet() == 0) {
                    return;
                }
            } else {
                zi2VarM2791i = eq0Var.m2791i();
                synchronized (zi2VarM2791i) {
                    zi2VarM2791i.offer(obj);
                }
                eq0Var.f3616e.decrementAndGet();
                if (eq0Var.getAndIncrement() != 0) {
                    return;
                }
            }
        } else {
            zi2VarM2791i = eq0Var.m2791i();
            synchronized (zi2VarM2791i) {
                zi2VarM2791i.offer(obj);
                eq0Var.f3616e.decrementAndGet();
                if (eq0Var.getAndIncrement() != 0) {
                    return;
                }
            }
        }
        eq0Var.m2790h();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        switch (this.f15567a) {
            case 0:
                return zj1.class.getSimpleName() + "{" + super.toString() + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ zj1(AtomicInteger atomicInteger, int i) {
        this.f15567a = i;
        this.f15568b = atomicInteger;
    }
}

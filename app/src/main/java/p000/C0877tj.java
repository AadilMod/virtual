package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: tj */
/* JADX INFO: loaded from: classes.dex */
public final class C0877tj implements b13 {

    /* JADX INFO: renamed from: a */
    public Object f12408a = AbstractC0988wj.f13942p;

    /* JADX INFO: renamed from: b */
    public C0464im f12409b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0914uj f12410c;

    public C0877tj(C0914uj c0914uj) {
        this.f12410c = c0914uj;
    }

    @Override // p000.b13
    /* JADX INFO: renamed from: a */
    public final void mo845a(ee2 ee2Var, int i) {
        C0464im c0464im = this.f12409b;
        if (c0464im != null) {
            c0464im.mo845a(ee2Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m7545b(uo0 uo0Var) throws Throwable {
        C0843sn c0843sn;
        C0843sn c0843sn2;
        Object obj = this.f12408a;
        boolean z = true;
        if (obj == AbstractC0988wj.f13942p || obj == AbstractC0988wj.f13938l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0914uj.f12826m;
            C0914uj c0914uj = this.f12410c;
            C0843sn c0843sn3 = (C0843sn) atomicReferenceFieldUpdater.get(c0914uj);
            while (!c0914uj.m7759v(C0914uj.f12821b.get(c0914uj), true)) {
                long andIncrement = C0914uj.f12822c.getAndIncrement(c0914uj);
                long j = AbstractC0988wj.f13928b;
                long j2 = andIncrement / j;
                int i = (int) (andIncrement % j);
                if (c0843sn3.f3473e != j2) {
                    C0843sn c0843snM7751m = c0914uj.m7751m(j2, c0843sn3);
                    if (c0843snM7751m == null) {
                        continue;
                    } else {
                        c0843sn = c0843snM7751m;
                    }
                } else {
                    c0843sn = c0843sn3;
                }
                Object objM7740H = c0914uj.m7740H(c0843sn, i, andIncrement, null);
                ji3 ji3Var = AbstractC0988wj.f13939m;
                if (objM7740H == ji3Var) {
                    C0933v1.m7860g("unreachable");
                    return null;
                }
                ji3 ji3Var2 = AbstractC0988wj.f13941o;
                if (objM7740H == ji3Var2) {
                    if (andIncrement < c0914uj.m7756r()) {
                        c0843sn.m6343b();
                    }
                    c0843sn3 = c0843sn;
                } else {
                    if (objM7740H == AbstractC0988wj.f13940n) {
                        C0464im c0464imM2461l = dy0.m2461l(xx0.m8681j(uo0Var));
                        try {
                            this.f12409b = c0464imM2461l;
                            Object objM7740H2 = c0914uj.m7740H(c0843sn, i, andIncrement, this);
                            if (objM7740H2 == ji3Var) {
                                mo845a(c0843sn, i);
                            } else {
                                if (objM7740H2 == ji3Var2) {
                                    if (andIncrement < c0914uj.m7756r()) {
                                        c0843sn.m6343b();
                                    }
                                    C0843sn c0843sn4 = (C0843sn) C0914uj.f12826m.get(c0914uj);
                                    while (true) {
                                        if (c0914uj.m7759v(C0914uj.f12821b.get(c0914uj), true)) {
                                            C0464im c0464im = this.f12409b;
                                            c0464im.getClass();
                                            this.f12409b = null;
                                            this.f12408a = AbstractC0988wj.f13938l;
                                            Throwable thM7753o = c0914uj.m7753o();
                                            if (thM7753o == null) {
                                                c0464im.resumeWith(Boolean.FALSE);
                                            } else {
                                                c0464im.resumeWith(new e92(thM7753o));
                                            }
                                        } else {
                                            long andIncrement2 = C0914uj.f12822c.getAndIncrement(c0914uj);
                                            long j3 = AbstractC0988wj.f13928b;
                                            long j4 = andIncrement2 / j3;
                                            int i2 = (int) (andIncrement2 % j3);
                                            if (c0843sn4.f3473e != j4) {
                                                C0843sn c0843snM7751m2 = c0914uj.m7751m(j4, c0843sn4);
                                                if (c0843snM7751m2 != null) {
                                                    c0843sn2 = c0843snM7751m2;
                                                }
                                            } else {
                                                c0843sn2 = c0843sn4;
                                            }
                                            Object objM7740H3 = c0914uj.m7740H(c0843sn2, i2, andIncrement2, this);
                                            C0843sn c0843sn5 = c0843sn2;
                                            if (objM7740H3 == AbstractC0988wj.f13939m) {
                                                mo845a(c0843sn5, i2);
                                            } else {
                                                if (objM7740H3 != AbstractC0988wj.f13941o) {
                                                    if (objM7740H3 == AbstractC0988wj.f13940n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    c0843sn5.m6343b();
                                                    this.f12408a = objM7740H3;
                                                    this.f12409b = null;
                                                    break;
                                                }
                                                if (andIncrement2 < c0914uj.m7756r()) {
                                                    c0843sn5.m6343b();
                                                }
                                                c0843sn4 = c0843sn5;
                                            }
                                        }
                                    }
                                } else {
                                    c0843sn.m6343b();
                                    this.f12408a = objM7740H2;
                                    this.f12409b = null;
                                }
                                c0464imM2461l.m4158B(Boolean.TRUE, null);
                            }
                            return c0464imM2461l.m4169r();
                        } catch (Throwable th) {
                            c0464imM2461l.m4175z();
                            throw th;
                        }
                    }
                    c0843sn.m6343b();
                    this.f12408a = objM7740H;
                }
            }
            this.f12408a = AbstractC0988wj.f13938l;
            Throwable thM7753o2 = c0914uj.m7753o();
            if (thM7753o2 != null) {
                int i3 = bj2.f1314a;
                throw thM7753o2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}

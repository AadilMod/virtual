package p000;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class th1 extends ah1 {

    /* JADX INFO: renamed from: c */
    public static final ReferenceQueue f12385c = new ReferenceQueue();

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap f12386d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    public static final Logger f12387e = Logger.getLogger(th1.class.getName());

    /* JADX INFO: renamed from: a */
    public final qh1 f12388a;

    /* JADX INFO: renamed from: b */
    public final sh1 f12389b;

    public th1(qh1 qh1Var) {
        this.f12388a = qh1Var;
        this.f12389b = new sh1(this, qh1Var, f12385c, f12386d);
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: f */
    public final String mo2353f() {
        return this.f12388a.f10980v.mo2353f();
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: g */
    public final AbstractC0772qq mo2354g(pn1 pn1Var, C0499jl c0499jl) {
        return this.f12388a.f10980v.mo2354g(pn1Var, c0499jl);
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: h */
    public final void mo204h() {
        this.f12388a.mo204h();
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: i */
    public final EnumC0254cw mo205i() {
        return this.f12388a.mo205i();
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: j */
    public final void mo206j(EnumC0254cw enumC0254cw, r01 r01Var) {
        this.f12388a.mo206j(enumC0254cw, r01Var);
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: k */
    public final ah1 mo207k() {
        sh1 sh1Var = this.f12389b;
        if (!sh1Var.f11973e.getAndSet(true)) {
            sh1Var.clear();
        }
        qh1 qh1Var = this.f12388a;
        qh1Var.mo207k();
        return qh1Var;
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f12388a, "delegate");
        return y90VarM8980u.toString();
    }
}

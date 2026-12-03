package p000;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class in0 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final b12 f5671a;

    /* JADX INFO: renamed from: b */
    public final t10 f5672b;

    /* JADX INFO: renamed from: c */
    public final C0714p6 f5673c;

    /* JADX INFO: renamed from: d */
    public final C0751q6 f5674d;

    /* JADX INFO: renamed from: e */
    public final ka0 f5675e;

    /* JADX INFO: renamed from: f */
    public final t10 f5676f;

    /* JADX INFO: renamed from: g */
    public final t10 f5677g;

    public in0(b12 b12Var, t10 t10Var, C0714p6 c0714p6, C0751q6 c0751q6, ka0 ka0Var, t10 t10Var2, t10 t10Var3) {
        this.f5671a = b12Var;
        this.f5672b = t10Var;
        this.f5673c = c0714p6;
        this.f5674d = c0751q6;
        this.f5675e = ka0Var;
        this.f5676f = t10Var2;
        this.f5677g = t10Var3;
    }

    @Override // p000.e12
    public final Object get() {
        s41 s41Var = (s41) this.f5671a.get();
        this.f5672b.get();
        this.f5673c.get();
        return new xm0(s41Var, (mn0) this.f5674d.get(), (ur2) this.f5675e.get(), (t80) this.f5676f.get(), (Executor) this.f5677g.get());
    }
}

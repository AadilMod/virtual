package p000;

/* JADX INFO: loaded from: classes.dex */
public final class gn1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0653nr f4584a;

    /* JADX INFO: renamed from: b */
    public final pn1 f4585b;

    /* JADX INFO: renamed from: c */
    public final fn1 f4586c;

    /* JADX INFO: renamed from: d */
    public final C0499jl f4587d;

    /* JADX INFO: renamed from: f */
    public final C0777qv f4589f;

    /* JADX INFO: renamed from: g */
    public final ay0[] f4590g;

    /* JADX INFO: renamed from: i */
    public InterfaceC0469ir f4592i;

    /* JADX INFO: renamed from: j */
    public boolean f4593j;

    /* JADX INFO: renamed from: k */
    public u60 f4594k;

    /* JADX INFO: renamed from: h */
    public final Object f4591h = new Object();

    /* JADX INFO: renamed from: e */
    public final C0548kx f4588e = C0548kx.m4895b();

    public gn1(InterfaceC0653nr interfaceC0653nr, pn1 pn1Var, fn1 fn1Var, C0499jl c0499jl, C0777qv c0777qv, ay0[] ay0VarArr) {
        this.f4584a = interfaceC0653nr;
        this.f4585b = pn1Var;
        this.f4586c = fn1Var;
        this.f4587d = c0499jl;
        this.f4589f = c0777qv;
        this.f4590g = ay0VarArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m3431a(ak2 ak2Var) {
        wx0.m8383g("Cannot fail with OK status", !ak2Var.m240f());
        wx0.m8393q("apply() or fail() already called", !this.f4593j);
        m3432b(new ej0(x01.m8428g(ak2Var), EnumC0505jr.f6372a, this.f4590g));
    }

    /* JADX INFO: renamed from: b */
    public final void m3432b(InterfaceC0469ir interfaceC0469ir) {
        boolean z;
        wx0.m8393q("already finalized", !this.f4593j);
        this.f4593j = true;
        synchronized (this.f4591h) {
            try {
                if (this.f4592i == null) {
                    this.f4592i = interfaceC0469ir;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            C0390gl c0390gl = (C0390gl) this.f4589f.f11180b;
            if (c0390gl.f4563b.decrementAndGet() == 0) {
                C0390gl.m3415g(c0390gl);
                return;
            }
            return;
        }
        wx0.m8393q("delayedStream is null", this.f4594k != null);
        s60 s60VarM7645r = this.f4594k.m7645r(interfaceC0469ir);
        if (s60VarM7645r != null) {
            s60VarM7645r.run();
        }
        C0390gl c0390gl2 = (C0390gl) this.f4589f.f11180b;
        if (c0390gl2.f4563b.decrementAndGet() == 0) {
            C0390gl.m3415g(c0390gl2);
        }
    }
}

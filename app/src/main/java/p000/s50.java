package p000;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class s50 implements yi0 {

    /* JADX INFO: renamed from: a */
    public final f12 f11829a;

    /* JADX INFO: renamed from: b */
    public final f12 f11830b;

    /* JADX INFO: renamed from: c */
    public final md2 f11831c;

    /* JADX INFO: renamed from: d */
    public final f12 f11832d;

    /* JADX INFO: renamed from: e */
    public final f12 f11833e;

    public s50(f12 f12Var, f12 f12Var2, md2 md2Var, f12 f12Var3, f12 f12Var4) {
        this.f11829a = f12Var;
        this.f11830b = f12Var2;
        this.f11831c = md2Var;
        this.f11832d = f12Var3;
        this.f11833e = f12Var4;
    }

    @Override // p000.e12
    public final Object get() {
        return new r50((Executor) this.f11829a.get(), (hn1) this.f11830b.get(), (s31) this.f11831c.get(), (fb2) this.f11832d.get(), (fb2) this.f11833e.get());
    }
}

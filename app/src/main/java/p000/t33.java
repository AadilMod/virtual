package p000;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class t33 implements yi0 {

    /* JADX INFO: renamed from: a */
    public final f12 f12228a;

    /* JADX INFO: renamed from: b */
    public final f12 f12229b;

    /* JADX INFO: renamed from: c */
    public final md2 f12230c;

    /* JADX INFO: renamed from: d */
    public final f12 f12231d;

    public t33(f12 f12Var, f12 f12Var2, md2 md2Var, f12 f12Var3) {
        this.f12228a = f12Var;
        this.f12229b = f12Var2;
        this.f12230c = md2Var;
        this.f12231d = f12Var3;
    }

    @Override // p000.e12
    public final Object get() {
        return new if2((Executor) this.f12228a.get(), (fb2) this.f12229b.get(), (s31) this.f12230c.get(), (fb2) this.f12231d.get(), 29);
    }
}

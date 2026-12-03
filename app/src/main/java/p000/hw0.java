package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class hw0 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final lw0 f5260a;

    /* JADX INFO: renamed from: b */
    public lw0 f5261b;

    public hw0(lw0 lw0Var) {
        this.f5260a = lw0Var;
        if (lw0Var.m5195g()) {
            pt1.m6581o("Default instance must be immutable.");
            throw null;
        }
        this.f5261b = lw0Var.m5197i();
    }

    /* JADX INFO: renamed from: a */
    public final lw0 m3901a() {
        lw0 lw0VarM3902b = m3902b();
        lw0VarM3902b.getClass();
        if (lw0.m5191f(lw0VarM3902b, true)) {
            return lw0VarM3902b;
        }
        throw new eu2();
    }

    /* JADX INFO: renamed from: b */
    public final lw0 m3902b() {
        boolean zM5195g = this.f5261b.m5195g();
        lw0 lw0Var = this.f5261b;
        if (!zM5195g) {
            return lw0Var;
        }
        lw0Var.getClass();
        v02 v02Var = v02.f13073c;
        v02Var.getClass();
        v02Var.m7854a(lw0Var.getClass()).mo4820b(lw0Var);
        lw0Var.m5196h();
        return this.f5261b;
    }

    /* JADX INFO: renamed from: c */
    public final void m3903c() {
        if (this.f5261b.m5195g()) {
            return;
        }
        lw0 lw0VarM5197i = this.f5260a.m5197i();
        lw0 lw0Var = this.f5261b;
        v02 v02Var = v02.f13073c;
        v02Var.getClass();
        v02Var.m7854a(lw0VarM5197i.getClass()).mo4819a(lw0VarM5197i, lw0Var);
        this.f5261b = lw0VarM5197i;
    }

    public final Object clone() {
        hw0 hw0Var = (hw0) this.f5260a.mo2870c(5);
        hw0Var.f5261b = m3902b();
        return hw0Var;
    }
}

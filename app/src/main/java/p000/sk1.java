package p000;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class sk1 extends AtomicInteger implements ra0 {

    /* JADX INFO: renamed from: a */
    public final pk1 f12027a;

    /* JADX INFO: renamed from: b */
    public final vg3 f12028b;

    /* JADX INFO: renamed from: c */
    public final tk1[] f12029c;

    /* JADX INFO: renamed from: d */
    public final Object[] f12030d;

    public sk1(pk1 pk1Var, int i, vg3 vg3Var) {
        super(i);
        this.f12027a = pk1Var;
        this.f12028b = vg3Var;
        tk1[] tk1VarArr = new tk1[i];
        for (int i2 = 0; i2 < i; i2++) {
            tk1VarArr[i2] = new tk1(this, i2);
        }
        this.f12029c = tk1VarArr;
        this.f12030d = new Object[i];
    }

    /* JADX INFO: renamed from: a */
    public final void m7313a(int i) {
        tk1[] tk1VarArr = this.f12029c;
        int length = tk1VarArr.length;
        for (int i2 = 0; i2 < i; i2++) {
            tk1 tk1Var = tk1VarArr[i2];
            tk1Var.getClass();
            ua0.m7665a(tk1Var);
        }
        while (true) {
            i++;
            if (i >= length) {
                return;
            }
            tk1 tk1Var2 = tk1VarArr[i];
            tk1Var2.getClass();
            ua0.m7665a(tk1Var2);
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        if (getAndSet(0) > 0) {
            for (tk1 tk1Var : this.f12029c) {
                tk1Var.getClass();
                ua0.m7665a(tk1Var);
            }
        }
    }
}

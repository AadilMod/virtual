package p000;

import android.app.Application;

/* JADX INFO: renamed from: o6 */
/* JADX INFO: loaded from: classes.dex */
public final class C0669o6 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final o51 f8865a;

    /* JADX INFO: renamed from: b */
    public final b12 f8866b;

    /* JADX INFO: renamed from: c */
    public final t10 f8867c;

    /* JADX INFO: renamed from: d */
    public final t10 f8868d;

    public C0669o6(o51 o51Var, b12 b12Var, t10 t10Var, t10 t10Var2) {
        this.f8865a = o51Var;
        this.f8866b = b12Var;
        this.f8867c = t10Var;
        this.f8868d = t10Var2;
    }

    @Override // p000.e12
    public final Object get() {
        Application application = (Application) this.f8867c.get();
        g12 g12Var = (g12) this.f8868d.get();
        o51 o51Var = this.f8865a;
        return new C0632n6(this.f8866b, (hm0) o51Var.f8859b, application, (no2) o51Var.f8861d, g12Var);
    }
}

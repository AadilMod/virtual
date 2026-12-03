package p000;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class u01 implements xi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12593a = 1;

    /* JADX INFO: renamed from: b */
    public final b12 f12594b;

    /* JADX INFO: renamed from: c */
    public final b12 f12595c;

    public u01(b12 b12Var, s01 s01Var) {
        this.f12594b = b12Var;
        this.f12595c = s01Var;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f12593a;
        b12 b12Var = this.f12595c;
        b12 b12Var2 = this.f12594b;
        switch (i) {
            case 0:
                AbstractC0538kn c0285dr = (AbstractC0538kn) ((t10) b12Var2).get();
                Iterator it = Arrays.asList(new nn1((fn1) ((C0789r6) b12Var).get())).iterator();
                while (it.hasNext()) {
                    c0285dr = new C0285dr(c0285dr, (nn1) it.next());
                }
                C0499jl c0499jlM4496d = C0499jl.f6240i.m4496d(AbstractC0043ar.f943c, EnumC1032xq.f14560a);
                u41 u41Var = new u41();
                wx0.m8388l(c0285dr, "channel");
                u41Var.f10621a = c0285dr;
                wx0.m8388l(c0499jlM4496d, "callOptions");
                u41Var.f10622b = c0499jlM4496d;
                return u41Var;
            default:
                return new d42((r02) b12Var2.get(), (no2) b12Var.get());
        }
    }

    public u01(my0 my0Var, t10 t10Var, C0789r6 c0789r6) {
        this.f12594b = t10Var;
        this.f12595c = c0789r6;
    }
}

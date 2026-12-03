package p000;

import java.util.Stack;

/* JADX INFO: renamed from: cv */
/* JADX INFO: loaded from: classes.dex */
public final class C0253cv extends AbstractC0041ap {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0289dv f2713i;

    public C0253cv(C0289dv c0289dv) {
        this.f2713i = c0289dv;
    }

    @Override // p000.AbstractC0041ap
    /* JADX INFO: renamed from: S */
    public final void mo591S(C1067yo c1067yo, rr1 rr1Var) {
        C0289dv c0289dv = this.f2713i;
        Stack stack = c0289dv.f3187b;
        c0289dv.m2398c();
        if (c0289dv.f3190e) {
            c0289dv.f3186a.append(",");
        }
        c0289dv.f3186a.append(mb1.m5318z(c1067yo.f15063a));
        c0289dv.f3186a.append(":(");
        if (c0289dv.f3189d == stack.size()) {
            stack.add(c1067yo);
        } else {
            stack.set(c0289dv.f3189d, c1067yo);
        }
        c0289dv.f3189d++;
        c0289dv.f3190e = false;
        C0097c8.m1322v(rr1Var, c0289dv);
        c0289dv.f3189d--;
        StringBuilder sb = c0289dv.f3186a;
        if (sb != null) {
            sb.append(")");
        }
        c0289dv.f3190e = true;
    }
}

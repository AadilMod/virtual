package p000;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class nh1 extends AbstractC0538kn {

    /* JADX INFO: renamed from: b */
    public final String f8478b;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ qh1 f8480d;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f8477a = new AtomicReference(qh1.f10926j0);

    /* JADX INFO: renamed from: c */
    public final kh1 f8479c = new kh1(this);

    public nh1(qh1 qh1Var, String str) {
        this.f8480d = qh1Var;
        wx0.m8388l(str, "authority");
        this.f8478b = str;
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: f */
    public final String mo2353f() {
        return this.f8478b;
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: g */
    public final AbstractC0772qq mo2354g(pn1 pn1Var, C0499jl c0499jl) {
        qh1 qh1Var = this.f8480d;
        fo2 fo2Var = qh1Var.f10973o;
        AtomicReference atomicReference = this.f8477a;
        Object obj = atomicReference.get();
        bh1 bh1Var = qh1.f10926j0;
        if (obj != bh1Var) {
            return m5626h(pn1Var, c0499jl);
        }
        int i = 2;
        fo2Var.execute(new lh1(this, i));
        if (atomicReference.get() != bh1Var) {
            return m5626h(pn1Var, c0499jl);
        }
        if (qh1Var.f10935G.get()) {
            return new l60(i);
        }
        mh1 mh1Var = new mh1(this, C0548kx.m4895b(), pn1Var, c0499jl);
        fo2Var.execute(new RunnableC0592m3(27, this, mh1Var));
        return mh1Var;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC0772qq m5626h(pn1 pn1Var, C0499jl c0499jl) {
        f71 f71Var = (f71) this.f8477a.get();
        kh1 kh1Var = this.f8479c;
        if (f71Var == null) {
            return kh1Var.mo2354g(pn1Var, c0499jl);
        }
        if (!(f71Var instanceof yh1)) {
            return new gh1(f71Var, kh1Var, this.f8480d.f10968j, pn1Var, c0499jl);
        }
        zh1 zh1Var = ((yh1) f71Var).f14978b;
        xh1 xh1Var = (xh1) zh1Var.f15540b.get((String) pn1Var.f10395d);
        if (xh1Var == null) {
            xh1Var = (xh1) zh1Var.f15541c.get((String) pn1Var.f10396e);
        }
        if (xh1Var == null) {
            xh1Var = zh1Var.f15539a;
        }
        if (xh1Var != null) {
            c0499jl = c0499jl.m4496d(xh1.f14415g, xh1Var);
        }
        return kh1Var.mo2354g(pn1Var, c0499jl);
    }

    /* JADX INFO: renamed from: i */
    public final void m5627i(f71 f71Var) {
        LinkedHashSet linkedHashSet;
        AtomicReference atomicReference = this.f8477a;
        f71 f71Var2 = (f71) atomicReference.get();
        atomicReference.set(f71Var);
        if (f71Var2 != qh1.f10926j0 || (linkedHashSet = this.f8480d.f10931C) == null) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((mh1) it.next()).m5344i();
        }
    }
}

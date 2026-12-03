package p000;

/* JADX INFO: loaded from: classes.dex */
public final class p30 extends ya1 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ s30 f10123a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p30(s30 s30Var) {
        super(1);
        this.f10123a = s30Var;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        s30 s30Var = this.f10123a;
        if (th != null) {
            s30Var.f11794n.m8169y(new am0(th));
        }
        if (s30Var.f11796p.f5688b != ae0.f204e) {
            ((nl0) s30Var.f11796p.m4182a()).close();
        }
        return fu2.f4218a;
    }
}

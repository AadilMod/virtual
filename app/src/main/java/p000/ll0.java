package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ll0 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public nl0 f7328a;

    /* JADX INFO: renamed from: b */
    public gl0 f7329b;

    /* JADX INFO: renamed from: c */
    public boolean f7330c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f7331d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ nl0 f7332e;

    /* JADX INFO: renamed from: f */
    public int f7333f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll0(nl0 nl0Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f7332e = nl0Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f7331d = obj;
        this.f7333f |= Integer.MIN_VALUE;
        return this.f7332e.m5644a(null, this);
    }
}

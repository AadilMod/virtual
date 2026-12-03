package p000;

/* JADX INFO: loaded from: classes.dex */
public final class wo0 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13990a;

    /* JADX INFO: renamed from: b */
    public int f13991b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ xo0 f13992c;

    /* JADX INFO: renamed from: d */
    public Object f13993d;

    /* JADX INFO: renamed from: e */
    public to0 f13994e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo0(xo0 xo0Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f13992c = xo0Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f13990a = obj;
        this.f13991b |= Integer.MIN_VALUE;
        return this.f13992c.mo822t(null, this);
    }
}

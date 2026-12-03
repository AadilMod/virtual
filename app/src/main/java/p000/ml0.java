package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ml0 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public nl0 f7895a;

    /* JADX INFO: renamed from: b */
    public Object f7896b;

    /* JADX INFO: renamed from: c */
    public Object f7897c;

    /* JADX INFO: renamed from: d */
    public xl0 f7898d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f7899e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ nl0 f7900f;

    /* JADX INFO: renamed from: m */
    public int f7901m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml0(nl0 nl0Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f7900f = nl0Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f7899e = obj;
        this.f7901m |= Integer.MIN_VALUE;
        return this.f7900f.m5645b(null, this);
    }
}

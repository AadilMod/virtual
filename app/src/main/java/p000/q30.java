package p000;

/* JADX INFO: loaded from: classes.dex */
public final class q30 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public u52 f10647a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f10648b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ s30 f10649c;

    /* JADX INFO: renamed from: d */
    public int f10650d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q30(s30 s30Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f10649c = s30Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f10648b = obj;
        this.f10650d |= Integer.MIN_VALUE;
        return this.f10649c.m7169i(null, false, this);
    }
}

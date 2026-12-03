package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ih2 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public sp1 f5563a;

    /* JADX INFO: renamed from: b */
    public boolean f5564b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f5565c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ kh2 f5566d;

    /* JADX INFO: renamed from: e */
    public int f5567e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih2(kh2 kh2Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f5566d = kh2Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f5565c = obj;
        this.f5567e |= Integer.MIN_VALUE;
        return this.f5566d.m4785c(null, this);
    }
}

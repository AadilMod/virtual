package p000;

/* JADX INFO: loaded from: classes.dex */
public final class hh2 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public Object f4984a;

    /* JADX INFO: renamed from: b */
    public sp1 f4985b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f4986c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ kh2 f4987d;

    /* JADX INFO: renamed from: e */
    public int f4988e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh2(kh2 kh2Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f4987d = kh2Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f4986c = obj;
        this.f4988e |= Integer.MIN_VALUE;
        return this.f4987d.m4784b(null, this);
    }
}

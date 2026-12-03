package p000;

/* JADX INFO: loaded from: classes.dex */
public final class g30 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public s30 f4342a;

    /* JADX INFO: renamed from: b */
    public sp1 f4343b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f4344c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ s30 f4345d;

    /* JADX INFO: renamed from: e */
    public int f4346e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g30(s30 s30Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f4345d = s30Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f4344c = obj;
        this.f4346e |= Integer.MIN_VALUE;
        return s30.m7161a(this.f4345d, this);
    }
}

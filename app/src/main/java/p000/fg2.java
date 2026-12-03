package p000;

/* JADX INFO: loaded from: classes.dex */
public final class fg2 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public gg2 f3943a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3944b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ gg2 f3945c;

    /* JADX INFO: renamed from: d */
    public int f3946d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg2(gg2 gg2Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f3945c = gg2Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f3944b = obj;
        this.f3946d |= Integer.MIN_VALUE;
        return this.f3945c.m3384a(null, this);
    }
}

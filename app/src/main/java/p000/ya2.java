package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ya2 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public if2 f14810a;

    /* JADX INFO: renamed from: b */
    public qp1 f14811b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f14812c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ if2 f14813d;

    /* JADX INFO: renamed from: e */
    public int f14814e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya2(if2 if2Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f14813d = if2Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f14812c = obj;
        this.f14814e |= Integer.MIN_VALUE;
        return this.f14813d.m4067j0(this);
    }
}

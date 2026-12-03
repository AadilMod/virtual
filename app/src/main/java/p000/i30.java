package p000;

/* JADX INFO: loaded from: classes.dex */
public final class i30 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public s30 f5347a;

    /* JADX INFO: renamed from: b */
    public sp1 f5348b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f5349c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ s30 f5350d;

    /* JADX INFO: renamed from: e */
    public int f5351e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i30(s30 s30Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f5350d = s30Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f5349c = obj;
        this.f5351e |= Integer.MIN_VALUE;
        return s30.m7163c(this.f5350d, this);
    }
}

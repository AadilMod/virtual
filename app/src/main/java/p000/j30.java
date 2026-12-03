package p000;

/* JADX INFO: loaded from: classes.dex */
public final class j30 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public s30 f5952a;

    /* JADX INFO: renamed from: b */
    public int f5953b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f5954c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ s30 f5955d;

    /* JADX INFO: renamed from: e */
    public int f5956e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j30(s30 s30Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f5955d = s30Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f5954c = obj;
        this.f5956e |= Integer.MIN_VALUE;
        return this.f5955d.m7167g(this);
    }
}

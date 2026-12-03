package p000;

/* JADX INFO: loaded from: classes.dex */
public final class h30 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public Object f4809a;

    /* JADX INFO: renamed from: b */
    public s30 f4810b;

    /* JADX INFO: renamed from: c */
    public C0581lt f4811c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f4812d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ s30 f4813e;

    /* JADX INFO: renamed from: f */
    public int f4814f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h30(s30 s30Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f4813e = s30Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f4812d = obj;
        this.f4814f |= Integer.MIN_VALUE;
        return s30.m7162b(this.f4813e, null, this);
    }
}

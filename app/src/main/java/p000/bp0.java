package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bp0 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f1369a;

    /* JADX INFO: renamed from: b */
    public int f1370b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ te0 f1371c;

    /* JADX INFO: renamed from: d */
    public dp0 f1372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp0(te0 te0Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f1371c = te0Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f1369a = obj;
        this.f1370b |= Integer.MIN_VALUE;
        return this.f1371c.mo822t(null, this);
    }
}

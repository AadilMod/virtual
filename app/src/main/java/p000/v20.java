package p000;

/* JADX INFO: loaded from: classes.dex */
public final class v20 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public if2 f13114a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f13115b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ if2 f13116c;

    /* JADX INFO: renamed from: d */
    public int f13117d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(if2 if2Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f13116c = if2Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f13115b = obj;
        this.f13117d |= Integer.MIN_VALUE;
        return this.f13116c.m4084w(this);
    }
}

package p000;

/* JADX INFO: renamed from: v */
/* JADX INFO: loaded from: classes.dex */
public final class C0931v extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public vb2 f13064a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f13065b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ b02 f13066c;

    /* JADX INFO: renamed from: d */
    public int f13067d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0931v(b02 b02Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f13066c = b02Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f13065b = obj;
        this.f13067d |= Integer.MIN_VALUE;
        return this.f13066c.mo822t(null, this);
    }
}

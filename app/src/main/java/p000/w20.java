package p000;

/* JADX INFO: loaded from: classes.dex */
public final class w20 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public Object f13692a;

    /* JADX INFO: renamed from: b */
    public Object f13693b;

    /* JADX INFO: renamed from: c */
    public Object f13694c;

    /* JADX INFO: renamed from: d */
    public w52 f13695d;

    /* JADX INFO: renamed from: e */
    public s30 f13696e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f13697f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ x20 f13698m;

    /* JADX INFO: renamed from: n */
    public int f13699n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w20(x20 x20Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f13698m = x20Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f13697f = obj;
        this.f13699n |= Integer.MIN_VALUE;
        return this.f13698m.m8445a(null, this);
    }
}

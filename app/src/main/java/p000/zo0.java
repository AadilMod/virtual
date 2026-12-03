package p000;

/* JADX INFO: loaded from: classes.dex */
public final class zo0 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public ap0 f15673a;

    /* JADX INFO: renamed from: b */
    public Object f15674b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f15675c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ap0 f15676d;

    /* JADX INFO: renamed from: e */
    public int f15677e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo0(ap0 ap0Var, InterfaceC0659nx interfaceC0659nx) {
        super(interfaceC0659nx);
        this.f15676d = ap0Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f15675c = obj;
        this.f15677e |= Integer.MIN_VALUE;
        return this.f15676d.mo592b(null, this);
    }
}

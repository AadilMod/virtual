package p000;

/* JADX INFO: loaded from: classes.dex */
public final class k30 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public s30 f6498a;

    /* JADX INFO: renamed from: b */
    public oj2 f6499b;

    /* JADX INFO: renamed from: c */
    public boolean f6500c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f6501d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ s30 f6502e;

    /* JADX INFO: renamed from: f */
    public int f6503f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k30(s30 s30Var, InterfaceC0659nx interfaceC0659nx) {
        super(interfaceC0659nx);
        this.f6502e = s30Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f6501d = obj;
        this.f6503f |= Integer.MIN_VALUE;
        return s30.m7164d(this.f6502e, false, this);
    }
}

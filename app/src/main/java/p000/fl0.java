package p000;

import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class fl0 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public Object f4021a;

    /* JADX INFO: renamed from: b */
    public FileInputStream f4022b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f4023c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ gl0 f4024d;

    /* JADX INFO: renamed from: e */
    public int f4025e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl0(gl0 gl0Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f4024d = gl0Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f4023c = obj;
        this.f4025e |= Integer.MIN_VALUE;
        return gl0.m3417a(this.f4024d, this);
    }
}

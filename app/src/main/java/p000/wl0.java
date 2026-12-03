package p000;

import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class wl0 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public FileOutputStream f13955a;

    /* JADX INFO: renamed from: b */
    public FileOutputStream f13956b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f13957c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ xl0 f13958d;

    /* JADX INFO: renamed from: e */
    public int f13959e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl0(xl0 xl0Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f13958d = xl0Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f13957c = obj;
        this.f13959e |= Integer.MIN_VALUE;
        return this.f13958d.m8610b(null, this);
    }
}

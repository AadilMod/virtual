package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class n30 extends AbstractC0704ox {

    /* JADX INFO: renamed from: a */
    public Object f8164a;

    /* JADX INFO: renamed from: b */
    public Object f8165b;

    /* JADX INFO: renamed from: c */
    public Serializable f8166c;

    /* JADX INFO: renamed from: d */
    public w52 f8167d;

    /* JADX INFO: renamed from: e */
    public boolean f8168e;

    /* JADX INFO: renamed from: f */
    public int f8169f;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f8170m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ s30 f8171n;

    /* JADX INFO: renamed from: o */
    public int f8172o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n30(s30 s30Var, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox);
        this.f8171n = s30Var;
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        this.f8170m = obj;
        this.f8172o |= Integer.MIN_VALUE;
        return s30.m7165e(this.f8171n, false, this);
    }
}

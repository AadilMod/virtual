package p000;

import java.io.IOException;

/* JADX INFO: renamed from: o */
/* JADX INFO: loaded from: classes.dex */
public final class C0662o implements ot0 {

    /* JADX INFO: renamed from: a */
    public fn1 f8783a;

    /* JADX INFO: renamed from: b */
    public boolean f8784b;

    /* JADX INFO: renamed from: c */
    public final yj2 f8785c;

    /* JADX INFO: renamed from: d */
    public byte[] f8786d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC0744q f8787e;

    public C0662o(AbstractC0744q abstractC0744q, fn1 fn1Var, yj2 yj2Var) {
        this.f8787e = abstractC0744q;
        wx0.m8388l(fn1Var, "headers");
        this.f8783a = fn1Var;
        this.f8785c = yj2Var;
    }

    @Override // p000.ot0
    /* JADX INFO: renamed from: b */
    public final void mo3098b(n02 n02Var) {
        wx0.m8393q("writePayload should not be called multiple times", this.f8786d == null);
        try {
            this.f8786d = AbstractC0766qk.m6776b(n02Var);
            yj2 yj2Var = this.f8785c;
            ay0[] ay0VarArr = yj2Var.f15005a;
            ay0[] ay0VarArr2 = yj2Var.f15005a;
            for (ay0 ay0Var : ay0VarArr) {
                ay0Var.mo765H(0);
            }
            byte[] bArr = this.f8786d;
            long length = bArr.length;
            long length2 = bArr.length;
            for (ay0 ay0Var2 : yj2Var.f15005a) {
                ay0Var2.mo766I(0, length, length2);
            }
            long length3 = this.f8786d.length;
            for (ay0 ay0Var3 : ay0VarArr2) {
                ay0Var3.mo767J(length3);
            }
            long length4 = this.f8786d.length;
            for (ay0 ay0Var4 : ay0VarArr2) {
                ay0Var4.mo768K(length4);
            }
        } catch (IOException e) {
            qm0.m6797h(e);
        }
    }

    @Override // p000.ot0
    public final void close() {
        this.f8784b = true;
        wx0.m8393q("Lack of request message. GET request is only supported for unary requests", this.f8786d != null);
        ((rt1) this.f8787e).f11675n.m6865H(this.f8783a, this.f8786d);
        this.f8786d = null;
        this.f8783a = null;
    }

    @Override // p000.ot0
    public final boolean isClosed() {
        return this.f8784b;
    }

    @Override // p000.ot0
    public final void flush() {
    }

    @Override // p000.ot0
    /* JADX INFO: renamed from: a */
    public final ot0 mo3097a(InterfaceC0959vr interfaceC0959vr) {
        return this;
    }

    @Override // p000.ot0
    /* JADX INFO: renamed from: c */
    public final void mo3099c(int i) {
    }
}

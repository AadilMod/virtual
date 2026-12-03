package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ga2 extends AbstractC0552l0 {

    /* JADX INFO: renamed from: c */
    public int f4413c;

    /* JADX INFO: renamed from: d */
    public int f4414d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ha2 f4415e;

    public ga2(ha2 ha2Var) {
        this.f4415e = ha2Var;
        this.f4413c = ha2Var.f4891d;
        this.f4414d = ha2Var.f4890c;
    }

    @Override // p000.AbstractC0552l0
    /* JADX INFO: renamed from: b */
    public final void mo3303b() {
        int i = this.f4413c;
        if (i == 0) {
            this.f7006a = 2;
            return;
        }
        ha2 ha2Var = this.f4415e;
        Object[] objArr = ha2Var.f4888a;
        int i2 = this.f4414d;
        this.f7007b = objArr[i2];
        this.f7006a = 1;
        this.f4414d = (i2 + 1) % ha2Var.f4889b;
        this.f4413c = i - 1;
    }
}

package p000;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class in1 implements yi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5678a;

    /* JADX INFO: renamed from: b */
    public final f12 f5679b;

    /* JADX INFO: renamed from: c */
    public final f12 f5680c;

    public /* synthetic */ in1(f12 f12Var, f12 f12Var2, int i) {
        this.f5678a = i;
        this.f5679b = f12Var;
        this.f5680c = f12Var2;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f5678a;
        f12 f12Var = this.f5679b;
        switch (i) {
            case 0:
                return new hn1((Context) ((C1078yz) f12Var).f15176b, (o51) ((C1078yz) this.f5680c).get());
            default:
                return new fb2(new vh1(16), new vh1(13), C1093zd.f15395f, (qd2) f12Var.get(), this.f5680c);
        }
    }
}

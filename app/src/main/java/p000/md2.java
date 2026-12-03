package p000;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class md2 implements yi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7730a;

    /* JADX INFO: renamed from: b */
    public final f12 f7731b;

    /* JADX INFO: renamed from: c */
    public final f12 f7732c;

    /* JADX INFO: renamed from: d */
    public final yi0 f7733d;

    public /* synthetic */ md2(f12 f12Var, f12 f12Var2, yi0 yi0Var, int i) {
        this.f7730a = i;
        this.f7731b = f12Var;
        this.f7732c = f12Var2;
        this.f7733d = yi0Var;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f7730a;
        yi0 yi0Var = this.f7733d;
        f12 f12Var = this.f7732c;
        f12 f12Var2 = this.f7731b;
        switch (i) {
            case 0:
                return new s31((Context) f12Var2.get(), (fb2) f12Var.get(), (C1057ye) ((oh0) yi0Var).get(), 3);
            default:
                return new dt2(new vh1(16), new vh1(13), (r50) ((s50) f12Var2).get(), (C0640ne) ((nv2) f12Var).get(), (if2) ((t33) yi0Var).get());
        }
    }
}

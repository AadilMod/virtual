package p000;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class yj2 {

    /* JADX INFO: renamed from: a */
    public final ay0[] f15005a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f15006b = new AtomicBoolean(false);

    static {
        new yj2(new ay0[0]);
    }

    public yj2(ay0[] ay0VarArr) {
        this.f15005a = ay0VarArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m8870a(long j) {
        for (ay0 ay0Var : this.f15005a) {
            ay0Var.mo786w(j);
        }
    }
}

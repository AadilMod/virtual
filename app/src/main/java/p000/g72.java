package p000;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: classes.dex */
public final class g72 extends CountDownTimer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ h72 f4385a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g72(long j, h72 h72Var) {
        super(j, 1000L);
        this.f4385a = h72Var;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        this.f4385a.mo3640c();
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
    }
}

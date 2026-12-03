package p000;

import android.os.Handler;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class js0 extends ay0 implements tz2, hc1, rc2, et0 {

    /* JADX INFO: renamed from: m */
    public final ks0 f6389m;

    /* JADX INFO: renamed from: n */
    public final ks0 f6390n;

    /* JADX INFO: renamed from: o */
    public final Handler f6391o;

    /* JADX INFO: renamed from: p */
    public final at0 f6392p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ks0 f6393q;

    public js0(ks0 ks0Var) {
        this.f6393q = ks0Var;
        Handler handler = new Handler();
        this.f6392p = new at0();
        this.f6389m = ks0Var;
        this.f6390n = ks0Var;
        this.f6391o = handler;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: A */
    public final boolean mo114A() {
        Window window = this.f6393q.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // p000.rc2
    /* JADX INFO: renamed from: b */
    public final ev1 mo3846b() {
        return (ev1) this.f6393q.f8038d.f3683c;
    }

    @Override // p000.tz2
    /* JADX INFO: renamed from: g */
    public final sz2 mo3848g() {
        return this.f6393q.mo3848g();
    }

    @Override // p000.hc1
    /* JADX INFO: renamed from: i */
    public final jc1 mo3682i() {
        return this.f6393q.f6916B;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: z */
    public final View mo115z(int i) {
        return this.f6393q.findViewById(i);
    }

    @Override // p000.et0
    /* JADX INFO: renamed from: a */
    public final void mo2815a() {
    }
}

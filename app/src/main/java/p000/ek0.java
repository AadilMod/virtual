package p000;

import android.view.View;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public final class ek0 extends gn2 {

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ WindowManager.LayoutParams f3534t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ WindowManager f3535u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ AbstractC0071bi f3536v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek0(View view, C0777qv c0777qv, WindowManager.LayoutParams layoutParams, WindowManager windowManager, AbstractC0071bi abstractC0071bi) {
        super(view, c0777qv);
        this.f3534t = layoutParams;
        this.f3535u = windowManager;
        this.f3536v = abstractC0071bi;
    }

    @Override // p000.gn2
    /* JADX INFO: renamed from: b */
    public final float mo2744b() {
        return this.f3534t.x;
    }

    @Override // p000.gn2
    /* JADX INFO: renamed from: c */
    public final void mo2745c(float f) {
        WindowManager.LayoutParams layoutParams = this.f3534t;
        layoutParams.x = (int) f;
        this.f3535u.updateViewLayout(this.f3536v.mo1052d(), layoutParams);
    }
}

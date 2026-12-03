package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class ur0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12956a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vr0 f12957b;

    public /* synthetic */ ur0(vr0 vr0Var, int i) {
        this.f12956a = i;
        this.f12957b = vr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12956a;
        vr0 vr0Var = this.f12957b;
        switch (i) {
            case 0:
                ViewParent parent = vr0Var.f13524d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                vr0Var.m8034a();
                View view = vr0Var.f13524d;
                if (view.isEnabled() && !view.isLongClickable() && vr0Var.mo3642c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    vr0Var.f13527m = true;
                    break;
                }
                break;
        }
    }
}

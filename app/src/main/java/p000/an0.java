package p000;

import android.app.Activity;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class an0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f353a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f354b;

    public /* synthetic */ an0(Object obj, int i) {
        this.f353a = i;
        this.f354b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.f353a;
        Object obj = this.f354b;
        switch (i) {
            case 0:
                bn0 bn0Var = (bn0) obj;
                dn0 dn0Var = bn0Var.f1356n;
                if (motionEvent.getAction() != 4) {
                    return false;
                }
                gn0 gn0Var = dn0Var.f3060q;
                if (gn0Var != null) {
                    ((na0) gn0Var).m5592i(en0.f3576a);
                }
                Activity activity = bn0Var.f1354f;
                yx0.m8972m();
                dn0Var.m2286c(activity);
                dn0Var.f3059p = null;
                dn0Var.f3060q = null;
                return true;
            default:
                yd1 yd1Var = (yd1) obj;
                vd1 vd1Var = yd1Var.f14910x;
                Handler handler = yd1Var.f14888B;
                C0061b8 c0061b8 = yd1Var.f14892F;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && c0061b8 != null && c0061b8.isShowing() && x >= 0 && x < c0061b8.getWidth() && y >= 0 && y < c0061b8.getHeight()) {
                    handler.postDelayed(vd1Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(vd1Var);
                }
                return false;
        }
    }
}

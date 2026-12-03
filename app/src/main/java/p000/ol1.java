package p000;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public class ol1 {

    /* JADX INFO: renamed from: a */
    public final Context f9836a;

    /* JADX INFO: renamed from: b */
    public final el1 f9837b;

    /* JADX INFO: renamed from: c */
    public final boolean f9838c;

    /* JADX INFO: renamed from: d */
    public final int f9839d;

    /* JADX INFO: renamed from: e */
    public View f9840e;

    /* JADX INFO: renamed from: g */
    public boolean f9842g;

    /* JADX INFO: renamed from: h */
    public rl1 f9843h;

    /* JADX INFO: renamed from: i */
    public ml1 f9844i;

    /* JADX INFO: renamed from: j */
    public PopupWindow.OnDismissListener f9845j;

    /* JADX INFO: renamed from: f */
    public int f9841f = 8388611;

    /* JADX INFO: renamed from: k */
    public final nl1 f9846k = new nl1(this);

    public ol1(Context context, el1 el1Var, View view, boolean z, int i, int i2) {
        this.f9836a = context;
        this.f9837b = el1Var;
        this.f9840e = view;
        this.f9838c = z;
        this.f9839d = i;
    }

    /* JADX INFO: renamed from: a */
    public final ml1 m6214a() {
        ml1 mj2Var;
        if (this.f9844i == null) {
            Context context = this.f9836a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.f9836a;
            if (iMin >= dimensionPixelSize) {
                mj2Var = new ViewOnKeyListenerC0954vm(context2, this.f9840e, this.f9839d, this.f9838c);
            } else {
                mj2Var = new mj2(context2, this.f9837b, this.f9840e, this.f9839d, this.f9838c);
            }
            mj2Var.mo5363n(this.f9837b);
            mj2Var.mo5368t(this.f9846k);
            mj2Var.mo5364p(this.f9840e);
            mj2Var.mo5361e(this.f9843h);
            mj2Var.mo5365q(this.f9842g);
            mj2Var.mo5366r(this.f9841f);
            this.f9844i = mj2Var;
        }
        return this.f9844i;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6215b() {
        ml1 ml1Var = this.f9844i;
        return ml1Var != null && ml1Var.mo5359a();
    }

    /* JADX INFO: renamed from: c */
    public void mo4630c() {
        this.f9844i = null;
        PopupWindow.OnDismissListener onDismissListener = this.f9845j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6216d(int i, int i2, boolean z, boolean z2) {
        ml1 ml1VarM6214a = m6214a();
        ml1VarM6214a.mo5369u(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f9841f, this.f9840e.getLayoutDirection()) & 7) == 5) {
                i -= this.f9840e.getWidth();
            }
            ml1VarM6214a.mo5367s(i);
            ml1VarM6214a.mo5370v(i2);
            int i3 = (int) ((this.f9836a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            ml1VarM6214a.f7902a = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        ml1VarM6214a.mo5360c();
    }
}

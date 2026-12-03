package p000;

import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public abstract class rd0 {

    /* JADX INFO: renamed from: a */
    public static final int f11477a = Color.argb(230, 255, 255, 255);

    /* JADX INFO: renamed from: b */
    public static final int f11478b = Color.argb(128, 27, 27, 27);

    /* JADX INFO: renamed from: c */
    public static zd0 f11479c;

    /* JADX INFO: renamed from: a */
    public static final void m6950a(AbstractActivityC1012x6 abstractActivityC1012x6, mo2 mo2Var, mo2 mo2Var2) {
        View decorView = abstractActivityC1012x6.getWindow().getDecorView();
        decorView.getClass();
        zd0 td0Var = f11479c;
        if (td0Var == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                td0Var = new yd0();
            } else if (i >= 30) {
                td0Var = new xd0();
            } else if (i >= 29) {
                td0Var = new vd0();
            } else if (i >= 28) {
                td0Var = new ud0();
            } else {
                td0Var = i >= 26 ? new td0() : new sd0();
            }
            f11479c = td0Var;
        }
        zd0 zd0Var = td0Var;
        RunnableC0073bk runnableC0073bk = new RunnableC0073bk(zd0Var, mo2Var, mo2Var2, abstractActivityC1012x6, decorView, 2);
        ViewGroup viewGroup = (ViewGroup) decorView;
        int i2 = 0;
        while (true) {
            if (!(i2 < viewGroup.getChildCount())) {
                qd0 qd0Var = new qd0(runnableC0073bk, viewGroup.getContext());
                qd0Var.setTag(zd0Var);
                qd0Var.setVisibility(8);
                qd0Var.setWillNotDraw(true);
                viewGroup.addView(qd0Var);
                break;
            }
            int i3 = i2 + 1;
            View childAt = viewGroup.getChildAt(i2);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getTag() instanceof zd0) {
                break;
            } else {
                i2 = i3;
            }
        }
        runnableC0073bk.run();
        Window window = abstractActivityC1012x6.getWindow();
        window.getClass();
        zd0Var.mo7683a(window);
    }

    /* JADX INFO: renamed from: b */
    public static void m6951b(AbstractActivityC1012x6 abstractActivityC1012x6) {
        m6950a(abstractActivityC1012x6, new mo2(0, 0, 0, new lw1(8)), new mo2(f11477a, f11478b, 0, new lw1(8)));
    }
}

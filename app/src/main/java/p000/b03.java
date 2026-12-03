package p000;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class b03 extends d52 {

    /* JADX INFO: renamed from: a */
    public c03 f1077a;

    /* JADX INFO: renamed from: b */
    public final ei2 f1078b = new ei2(this);

    /* JADX INFO: renamed from: c */
    public bv1 f1079c;

    /* JADX INFO: renamed from: d */
    public bv1 f1080d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ViewPager2 f1081e;

    public b03(ViewPager2 viewPager2) {
        this.f1081e = viewPager2;
    }

    /* JADX INFO: renamed from: b */
    public static int m824b(View view, ge0 ge0Var) {
        return ((ge0Var.mo1210c(view) / 2) + ge0Var.mo1212e(view)) - ((ge0Var.mo1219l() / 2) + ge0Var.mo1218k());
    }

    /* JADX INFO: renamed from: c */
    public static View m825c(b52 b52Var, ge0 ge0Var) {
        int iM960v = b52Var.m960v();
        View view = null;
        if (iM960v == 0) {
            return null;
        }
        int iMo1219l = (ge0Var.mo1219l() / 2) + ge0Var.mo1218k();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iM960v; i2++) {
            View viewM959u = b52Var.m959u(i2);
            int iAbs = Math.abs(((ge0Var.mo1210c(viewM959u) / 2) + ge0Var.mo1212e(viewM959u)) - iMo1219l);
            if (iAbs < i) {
                view = viewM959u;
                i = iAbs;
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: a */
    public final int[] m826a(b52 b52Var, View view) {
        int[] iArr = new int[2];
        if (b52Var.mo476d()) {
            iArr[0] = m824b(view, m828e(b52Var));
        } else {
            iArr[0] = 0;
        }
        if (b52Var.mo478e()) {
            iArr[1] = m824b(view, m829f(b52Var));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    /* JADX INFO: renamed from: d */
    public final View m827d(b52 b52Var) {
        Object obj = this.f1081e.f874t.f6097b;
        if (b52Var.mo478e()) {
            return m825c(b52Var, m829f(b52Var));
        }
        if (b52Var.mo476d()) {
            return m825c(b52Var, m828e(b52Var));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final ge0 m828e(b52 b52Var) {
        bv1 bv1Var = this.f1080d;
        if (bv1Var == null || ((b52) bv1Var.f4455b) != b52Var) {
            this.f1080d = new bv1(b52Var, 0);
        }
        return this.f1080d;
    }

    /* JADX INFO: renamed from: f */
    public final ge0 m829f(b52 b52Var) {
        bv1 bv1Var = this.f1079c;
        if (bv1Var == null || ((b52) bv1Var.f4455b) != b52Var) {
            this.f1079c = new bv1(b52Var, 1);
        }
        return this.f1079c;
    }

    /* JADX INFO: renamed from: g */
    public final void m830g() {
        b52 layoutManager;
        View viewM827d;
        c03 c03Var = this.f1077a;
        if (c03Var == null || (layoutManager = c03Var.getLayoutManager()) == null || (viewM827d = m827d(layoutManager)) == null) {
            return;
        }
        int[] iArrM826a = m826a(layoutManager, viewM827d);
        int i = iArrM826a[0];
        if (i == 0 && iArrM826a[1] == 0) {
            return;
        }
        this.f1077a.m520Z(i, iArrM826a[1], false);
    }
}

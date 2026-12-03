package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class v23 {

    /* JADX INFO: renamed from: b */
    public static final y23 f13123b;

    /* JADX INFO: renamed from: a */
    public final y23 f13124a;

    static {
        m23 g23Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            g23Var = new l23();
        } else if (i >= 35) {
            g23Var = new k23();
        } else if (i >= 34) {
            g23Var = new j23();
        } else if (i >= 31) {
            g23Var = new i23();
        } else if (i >= 30) {
            g23Var = new h23();
        } else {
            g23Var = i >= 29 ? new g23() : new e23();
        }
        f13123b = g23Var.mo2574b().f14701a.mo6396a().f14701a.mo5761b().f14701a.mo5762c();
    }

    public v23(y23 y23Var) {
        this.f13124a = y23Var;
    }

    /* JADX INFO: renamed from: a */
    public y23 mo6396a() {
        return this.f13124a;
    }

    /* JADX INFO: renamed from: b */
    public y23 mo5761b() {
        return this.f13124a;
    }

    /* JADX INFO: renamed from: c */
    public y23 mo5762c() {
        return this.f13124a;
    }

    /* JADX INFO: renamed from: e */
    public List<Rect> mo5525e(int i) {
        return Collections.EMPTY_LIST;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v23)) {
            return false;
        }
        v23 v23Var = (v23) obj;
        return mo5533s() == v23Var.mo5533s() && mo5764r() == v23Var.mo5764r() && Objects.equals(mo5529m(), v23Var.mo5529m()) && Objects.equals(mo5763k(), v23Var.mo5763k()) && Objects.equals(mo6397g(), v23Var.mo6397g());
    }

    /* JADX INFO: renamed from: f */
    public List<Rect> mo5526f(int i) {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: g */
    public oa0 mo6397g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public a61 mo5527h(int i) {
        return a61.f75e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(mo5533s()), Boolean.valueOf(mo5764r()), mo5529m(), mo5763k(), mo6397g());
    }

    /* JADX INFO: renamed from: i */
    public a61 mo5528i(int i) {
        if ((i & 8) == 0) {
            return a61.f75e;
        }
        pt1.m6581o("Unable to query the maximum insets for IME");
        return null;
    }

    /* JADX INFO: renamed from: j */
    public a61 mo6633j() {
        return mo5529m();
    }

    /* JADX INFO: renamed from: k */
    public a61 mo5763k() {
        return a61.f75e;
    }

    /* JADX INFO: renamed from: l */
    public a61 mo6634l() {
        return mo5529m();
    }

    /* JADX INFO: renamed from: m */
    public a61 mo5529m() {
        return a61.f75e;
    }

    /* JADX INFO: renamed from: n */
    public a61 mo6635n() {
        return mo5529m();
    }

    /* JADX INFO: renamed from: q */
    public y23 mo5532q(int i, int i2, int i3, int i4) {
        return f13123b;
    }

    /* JADX INFO: renamed from: r */
    public boolean mo5764r() {
        return false;
    }

    /* JADX INFO: renamed from: s */
    public boolean mo5533s() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public void mo5531p() {
    }

    /* JADX INFO: renamed from: d */
    public void mo5524d(View view) {
    }

    /* JADX INFO: renamed from: o */
    public void mo5530o(View view) {
    }

    /* JADX INFO: renamed from: t */
    public void mo5534t(qa0 qa0Var) {
    }

    /* JADX INFO: renamed from: u */
    public void mo5535u(a61[] a61VarArr) {
    }

    /* JADX INFO: renamed from: v */
    public void mo5536v(y23 y23Var) {
    }

    /* JADX INFO: renamed from: w */
    public void mo5765w(a61 a61Var) {
    }

    /* JADX INFO: renamed from: x */
    public void mo5537x(int i) {
    }

    /* JADX INFO: renamed from: y */
    public void mo5538y(Rect[][] rectArr) {
    }

    /* JADX INFO: renamed from: z */
    public void mo5539z(Rect[][] rectArr) {
    }
}

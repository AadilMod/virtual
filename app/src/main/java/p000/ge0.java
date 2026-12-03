package p000;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class ge0 {

    /* JADX INFO: renamed from: a */
    public int f4454a;

    /* JADX INFO: renamed from: b */
    public final Object f4455b;

    /* JADX INFO: renamed from: c */
    public final Object f4456c;

    public ge0(b52 b52Var) {
        this.f4454a = Integer.MIN_VALUE;
        this.f4456c = new Rect();
        this.f4455b = b52Var;
    }

    /* JADX INFO: renamed from: a */
    public static ge0 m3333a(b52 b52Var, int i) {
        if (i == 0) {
            return new bv1(b52Var, 0);
        }
        int i2 = 1;
        if (i == 1) {
            return new bv1(b52Var, i2);
        }
        pt1.m6581o("invalid orientation");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo1209b(View view);

    /* JADX INFO: renamed from: c */
    public abstract int mo1210c(View view);

    /* JADX INFO: renamed from: d */
    public abstract int mo1211d(View view);

    /* JADX INFO: renamed from: e */
    public abstract int mo1212e(View view);

    /* JADX INFO: renamed from: f */
    public abstract int mo1213f();

    /* JADX INFO: renamed from: g */
    public abstract int mo1214g();

    /* JADX INFO: renamed from: h */
    public abstract int mo1215h();

    /* JADX INFO: renamed from: i */
    public abstract int mo1216i();

    /* JADX INFO: renamed from: j */
    public abstract int mo1217j();

    /* JADX INFO: renamed from: k */
    public abstract int mo1218k();

    /* JADX INFO: renamed from: l */
    public abstract int mo1219l();

    /* JADX INFO: renamed from: m */
    public abstract int mo1220m(View view);

    /* JADX INFO: renamed from: n */
    public abstract int mo1221n(View view);

    /* JADX INFO: renamed from: o */
    public abstract void mo1222o(int i);

    /* JADX INFO: renamed from: p */
    public abstract ge0 mo1026p(C1067yo c1067yo);

    public ge0(int i, su1 su1Var, iw1 iw1Var) {
        this.f4454a = i;
        this.f4455b = su1Var;
        this.f4456c = iw1Var;
    }

    public ge0(ie0 ie0Var) {
        this.f4454a = 0;
        this.f4456c = new u40();
        this.f4455b = ie0Var;
    }
}

package p000;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class m23 {

    /* JADX INFO: renamed from: a */
    public final y23 f7596a;

    /* JADX INFO: renamed from: b */
    public a61[] f7597b;

    /* JADX INFO: renamed from: c */
    public final Rect[][] f7598c;

    /* JADX INFO: renamed from: d */
    public final Rect[][] f7599d;

    public m23(y23 y23Var) {
        this.f7598c = new Rect[10][];
        this.f7599d = new Rect[10][];
        this.f7596a = y23Var;
        mo4629c(y23Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m5212a() {
        a61[] a61VarArr = this.f7597b;
        if (a61VarArr != null) {
            a61 a61VarMo5527h = a61VarArr[0];
            a61 a61VarMo5527h2 = a61VarArr[1];
            y23 y23Var = this.f7596a;
            if (a61VarMo5527h2 == null) {
                a61VarMo5527h2 = y23Var.f14701a.mo5527h(2);
            }
            if (a61VarMo5527h == null) {
                a61VarMo5527h = y23Var.f14701a.mo5527h(1);
            }
            mo2576h(a61.m94a(a61VarMo5527h, a61VarMo5527h2));
            a61 a61Var = this.f7597b[xk1.m8594l(16)];
            if (a61Var != null) {
                mo3264g(a61Var);
            }
            a61 a61Var2 = this.f7597b[xk1.m8594l(32)];
            if (a61Var2 != null) {
                mo3263e(a61Var2);
            }
            a61 a61Var3 = this.f7597b[xk1.m8594l(64)];
            if (a61Var3 != null) {
                mo3265i(a61Var3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract y23 mo2574b();

    /* JADX INFO: renamed from: c */
    public void mo4629c(y23 y23Var) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> listMo5525e = y23Var.f14701a.mo5525e(i);
            int iM8594l = xk1.m8594l(i);
            this.f7598c[iM8594l] = (Rect[]) listMo5525e.toArray(new Rect[listMo5525e.size()]);
            if (i != 8) {
                List<Rect> listMo5526f = y23Var.f14701a.mo5526f(i);
                this.f7599d[iM8594l] = (Rect[]) listMo5526f.toArray(new Rect[listMo5526f.size()]);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo3605d(int i, a61 a61Var) {
        if (this.f7597b == null) {
            this.f7597b = new a61[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.f7597b[xk1.m8594l(i2)] = a61Var;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo2575f(a61 a61Var);

    /* JADX INFO: renamed from: h */
    public abstract void mo2576h(a61 a61Var);

    public m23() {
        this(new y23());
    }

    /* JADX INFO: renamed from: e */
    public void mo3263e(a61 a61Var) {
    }

    /* JADX INFO: renamed from: g */
    public void mo3264g(a61 a61Var) {
    }

    /* JADX INFO: renamed from: i */
    public void mo3265i(a61 a61Var) {
    }
}

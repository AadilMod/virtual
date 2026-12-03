package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class cg2 {

    /* JADX INFO: renamed from: a */
    public float f1693a;

    /* JADX INFO: renamed from: b */
    public float f1694b;

    /* JADX INFO: renamed from: c */
    public float f1695c;

    /* JADX INFO: renamed from: d */
    public float f1696d;

    /* JADX INFO: renamed from: e */
    public float f1697e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f1698f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final ArrayList f1699g = new ArrayList();

    public cg2() {
        m1390d(0.0f, 270.0f, 0.0f);
    }

    /* JADX INFO: renamed from: a */
    public final void m1387a(float f) {
        float f2 = this.f1696d;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.f1694b;
        float f5 = this.f1695c;
        yf2 yf2Var = new yf2(f4, f5, f4, f5);
        yf2Var.f14944f = this.f1696d;
        yf2Var.f14945g = f3;
        this.f1699g.add(new wf2(yf2Var));
        this.f1696d = f;
    }

    /* JADX INFO: renamed from: b */
    public final void m1388b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f1698f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ag2) arrayList.get(i)).mo203a(matrix, path);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1389c(float f, float f2) {
        zf2 zf2Var = new zf2();
        zf2Var.f15464b = f;
        zf2Var.f15465c = f2;
        this.f1698f.add(zf2Var);
        xf2 xf2Var = new xf2(zf2Var, this.f1694b, this.f1695c);
        float fM8547b = xf2Var.m8547b() + 270.0f;
        float fM8547b2 = xf2Var.m8547b() + 270.0f;
        m1387a(fM8547b);
        this.f1699g.add(xf2Var);
        this.f1696d = fM8547b2;
        this.f1694b = f;
        this.f1695c = f2;
    }

    /* JADX INFO: renamed from: d */
    public final void m1390d(float f, float f2, float f3) {
        this.f1693a = f;
        this.f1694b = 0.0f;
        this.f1695c = f;
        this.f1696d = f2;
        this.f1697e = (f2 + f3) % 360.0f;
        this.f1698f.clear();
        this.f1699g.clear();
    }
}

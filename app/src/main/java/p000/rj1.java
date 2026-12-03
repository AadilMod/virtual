package p000;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes.dex */
public final class rj1 extends e20 {

    /* JADX INFO: renamed from: j */
    public final int f11569j;

    public rj1(int i) {
        this.f11569j = i;
    }

    @Override // p000.e20
    /* JADX INFO: renamed from: T */
    public final void mo2570T(Drawable drawable, float f) {
        float fMo4631a;
        sj1 sj1Var = (sj1) drawable;
        float[] fArr = sj1Var.f11994H;
        if (fArr != null) {
            int i = this.f11569j;
            if (fArr[i] != f) {
                fArr[i] = f;
                ij1 ij1Var = sj1Var.f11996J;
                if (ij1Var != null) {
                    uf2 uf2Var = sj1Var.f12015y;
                    if (fArr != null) {
                        fMo4631a = (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
                    } else {
                        RectF rectFM7298e = sj1Var.m7298e();
                        sf2 sf2VarM7299f = sj1Var.m7299f();
                        uf2Var.getClass();
                        fMo4631a = (((sj1Var.m7299f().f11952h.mo4631a(rectFM7298e) + sf2VarM7299f.f11949e.mo4631a(rectFM7298e)) - sj1Var.m7299f().f11951g.mo4631a(rectFM7298e)) - sj1Var.m7299f().f11950f.mo4631a(rectFM7298e)) / 2.0f;
                    }
                    MaterialButton materialButton = (MaterialButton) ij1Var.f5621b;
                    int i2 = (int) (fMo4631a * 0.11f);
                    if (materialButton.f2076J != i2) {
                        materialButton.f2076J = i2;
                        materialButton.m1590u();
                        materialButton.invalidate();
                    }
                }
                sj1Var.invalidateSelf();
            }
        }
    }

    @Override // p000.e20
    /* JADX INFO: renamed from: z */
    public final float mo2571z(Drawable drawable) {
        float[] fArr = ((sj1) drawable).f11994H;
        if (fArr != null) {
            return fArr[this.f11569j];
        }
        return 0.0f;
    }
}

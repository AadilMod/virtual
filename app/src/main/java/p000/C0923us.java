package p000;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;

/* JADX INFO: renamed from: us */
/* JADX INFO: loaded from: classes.dex */
public final class C0923us {

    /* JADX INFO: renamed from: a */
    public final int f12972a;

    /* JADX INFO: renamed from: b */
    public final i02 f12973b;

    /* JADX INFO: renamed from: c */
    public a61 f12974c;

    /* JADX INFO: renamed from: d */
    public a61 f12975d;

    /* JADX INFO: renamed from: e */
    public j02 f12976e;

    /* JADX INFO: renamed from: f */
    public final ColorDrawable f12977f;

    /* JADX INFO: renamed from: g */
    public boolean f12978g;

    /* JADX INFO: renamed from: h */
    public int f12979h;

    static {
        new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
        new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    }

    public C0923us(int i, int i2) {
        i02 i02Var = new i02();
        i02Var.f5313a = -1;
        i02Var.f5314b = -1;
        a61 a61Var = a61.f75e;
        i02Var.f5315c = a61Var;
        i02Var.f5316d = false;
        i02Var.f5317e = null;
        i02Var.f5318f = 0.0f;
        i02Var.f5319g = 0.0f;
        i02Var.f5320h = 1.0f;
        this.f12973b = i02Var;
        this.f12974c = a61Var;
        this.f12975d = a61Var;
        this.f12976e = null;
        if (i != 1 && i != 2 && i != 4 && i != 8) {
            pt1.m6581o(hl0.m3740e(i, "Unexpected side: "));
            throw null;
        }
        this.f12972a = i;
        ColorDrawable colorDrawable = new ColorDrawable();
        this.f12977f = colorDrawable;
        this.f12979h = 0;
        this.f12978g = true;
        if (i2 != 0) {
            this.f12979h = i2;
            colorDrawable.setColor(i2);
            i02Var.f5317e = colorDrawable;
            ev1 ev1Var = i02Var.f5321i;
            if (ev1Var != null) {
                ((View) ev1Var.f3683c).setBackground(colorDrawable);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7801a(float f) {
        float f2 = f * 1.0f;
        i02 i02Var = this.f12973b;
        if (i02Var.f5320h != f2) {
            i02Var.f5320h = f2;
            ev1 ev1Var = i02Var.f5321i;
            if (ev1Var != null) {
                ((View) ev1Var.f3683c).setAlpha(f2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7802b(float f) {
        float f2 = f * 1.0f;
        i02 i02Var = this.f12973b;
        int i = this.f12972a;
        if (i == 1) {
            float f3 = (-(1.0f - f2)) * i02Var.f5313a;
            if (i02Var.f5318f != f3) {
                i02Var.f5318f = f3;
                ev1 ev1Var = i02Var.f5321i;
                if (ev1Var != null) {
                    ((View) ev1Var.f3683c).setTranslationX(f3);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            float f4 = (-(1.0f - f2)) * i02Var.f5314b;
            if (i02Var.f5319g != f4) {
                i02Var.f5319g = f4;
                ev1 ev1Var2 = i02Var.f5321i;
                if (ev1Var2 != null) {
                    ((View) ev1Var2.f3683c).setTranslationY(f4);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            float f5 = (1.0f - f2) * i02Var.f5313a;
            if (i02Var.f5318f != f5) {
                i02Var.f5318f = f5;
                ev1 ev1Var3 = i02Var.f5321i;
                if (ev1Var3 != null) {
                    ((View) ev1Var3.f3683c).setTranslationX(f5);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 8) {
            return;
        }
        float f6 = (1.0f - f2) * i02Var.f5314b;
        if (i02Var.f5319g != f6) {
            i02Var.f5319g = f6;
            ev1 ev1Var4 = i02Var.f5321i;
            if (ev1Var4 != null) {
                ((View) ev1Var4.f3683c).setTranslationY(f6);
            }
        }
    }
}

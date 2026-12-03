package p000;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class qj1 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public rf2 f11003a;

    /* JADX INFO: renamed from: b */
    public ce0 f11004b;

    /* JADX INFO: renamed from: c */
    public ColorStateList f11005c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f11006d;

    /* JADX INFO: renamed from: e */
    public ColorStateList f11007e;

    /* JADX INFO: renamed from: f */
    public PorterDuff.Mode f11008f;

    /* JADX INFO: renamed from: g */
    public Rect f11009g;

    /* JADX INFO: renamed from: h */
    public final float f11010h;

    /* JADX INFO: renamed from: i */
    public float f11011i;

    /* JADX INFO: renamed from: j */
    public float f11012j;

    /* JADX INFO: renamed from: k */
    public int f11013k;

    /* JADX INFO: renamed from: l */
    public float f11014l;

    /* JADX INFO: renamed from: m */
    public float f11015m;

    /* JADX INFO: renamed from: n */
    public int f11016n;

    /* JADX INFO: renamed from: o */
    public int f11017o;

    /* JADX INFO: renamed from: p */
    public final Paint.Style f11018p;

    public qj1(qj1 qj1Var) {
        this.f11005c = null;
        this.f11006d = null;
        this.f11007e = null;
        this.f11008f = PorterDuff.Mode.SRC_IN;
        this.f11009g = null;
        this.f11010h = 1.0f;
        this.f11011i = 1.0f;
        this.f11013k = 255;
        this.f11014l = 0.0f;
        this.f11015m = 0.0f;
        this.f11016n = 0;
        this.f11017o = 0;
        this.f11018p = Paint.Style.FILL_AND_STROKE;
        this.f11003a = qj1Var.f11003a;
        this.f11004b = qj1Var.f11004b;
        this.f11012j = qj1Var.f11012j;
        this.f11005c = qj1Var.f11005c;
        this.f11006d = qj1Var.f11006d;
        this.f11008f = qj1Var.f11008f;
        this.f11007e = qj1Var.f11007e;
        this.f11013k = qj1Var.f11013k;
        this.f11010h = qj1Var.f11010h;
        this.f11017o = qj1Var.f11017o;
        this.f11011i = qj1Var.f11011i;
        this.f11014l = qj1Var.f11014l;
        this.f11015m = qj1Var.f11015m;
        this.f11016n = qj1Var.f11016n;
        this.f11018p = qj1Var.f11018p;
        if (qj1Var.f11009g != null) {
            this.f11009g = new Rect(qj1Var.f11009g);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        sj1 sj1Var = new sj1(this);
        sj1Var.f12002f = true;
        sj1Var.f12003m = true;
        return sj1Var;
    }

    public qj1(rf2 rf2Var) {
        this.f11005c = null;
        this.f11006d = null;
        this.f11007e = null;
        this.f11008f = PorterDuff.Mode.SRC_IN;
        this.f11009g = null;
        this.f11010h = 1.0f;
        this.f11011i = 1.0f;
        this.f11013k = 255;
        this.f11014l = 0.0f;
        this.f11015m = 0.0f;
        this.f11016n = 0;
        this.f11017o = 0;
        this.f11018p = Paint.Style.FILL_AND_STROKE;
        this.f11003a = rf2Var;
        this.f11004b = null;
    }
}

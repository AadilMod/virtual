package p000;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class p10 extends qj1 {

    /* JADX INFO: renamed from: q */
    public final RectF f10063q;

    public p10(p10 p10Var) {
        super(p10Var);
        this.f10063q = p10Var.f10063q;
    }

    @Override // p000.qj1, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        q10 q10Var = new q10(this);
        q10Var.f10624M = this;
        q10Var.invalidateSelf();
        return q10Var;
    }

    public p10(sf2 sf2Var, RectF rectF) {
        super(sf2Var);
        this.f10063q = rectF;
    }
}

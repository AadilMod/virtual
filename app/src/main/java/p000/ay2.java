package p000;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class ay2 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public final Drawable.ConstantState f1046a;

    public ay2(Drawable.ConstantState constantState) {
        this.f1046a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f1046a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f1046a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        by2 by2Var = new by2();
        by2Var.f12157a = (VectorDrawable) this.f1046a.newDrawable();
        return by2Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        by2 by2Var = new by2();
        by2Var.f12157a = (VectorDrawable) this.f1046a.newDrawable(resources);
        return by2Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        by2 by2Var = new by2();
        by2Var.f12157a = (VectorDrawable) this.f1046a.newDrawable(resources, theme);
        return by2Var;
    }
}

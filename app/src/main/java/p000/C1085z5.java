package p000;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: z5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1085z5 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15250a;

    /* JADX INFO: renamed from: b */
    public final Object f15251b;

    public /* synthetic */ C1085z5(Object obj, int i) {
        this.f15250a = i;
        this.f15251b = obj;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f15250a) {
            case 0:
                return ((Drawable.ConstantState) this.f15251b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f15250a) {
            case 0:
                return ((Drawable.ConstantState) this.f15251b).getChangingConfigurations();
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f15250a) {
            case 0:
                C0007a6 c0007a6 = new C0007a6(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f15251b).newDrawable();
                c0007a6.f12157a = drawableNewDrawable;
                drawableNewDrawable.setCallback(c0007a6.f71f);
                return c0007a6;
            default:
                return new jx0(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        switch (this.f15250a) {
            case 0:
                C0007a6 c0007a6 = new C0007a6(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f15251b).newDrawable(resources);
                c0007a6.f12157a = drawableNewDrawable;
                drawableNewDrawable.setCallback(c0007a6.f71f);
                return c0007a6;
            default:
                return new jx0(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f15250a) {
            case 0:
                C0007a6 c0007a6 = new C0007a6(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f15251b).newDrawable(resources, theme);
                c0007a6.f12157a = drawableNewDrawable;
                drawableNewDrawable.setCallback(c0007a6.f71f);
                return c0007a6;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}

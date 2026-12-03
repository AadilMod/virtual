package p000;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* JADX INFO: renamed from: z2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1082z2 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final ActionBarContainer f15216a;

    public C1082z2(ActionBarContainer actionBarContainer) {
        this.f15216a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f15216a;
        if (actionBarContainer.f457m) {
            Drawable drawable = actionBarContainer.f456f;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f454d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f455e;
        if (drawable3 == null || !actionBarContainer.f458n) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f15216a;
        if (actionBarContainer.f457m) {
            if (actionBarContainer.f456f != null) {
                actionBarContainer.f454d.getOutline(outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f454d;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

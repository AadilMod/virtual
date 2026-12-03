package p000;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class na2 extends Drawable {

    /* JADX INFO: renamed from: a */
    public float f8330a;

    /* JADX INFO: renamed from: b */
    public final Paint f8331b;

    /* JADX INFO: renamed from: c */
    public final RectF f8332c;

    /* JADX INFO: renamed from: d */
    public final Rect f8333d;

    /* JADX INFO: renamed from: e */
    public float f8334e;

    /* JADX INFO: renamed from: h */
    public ColorStateList f8337h;

    /* JADX INFO: renamed from: i */
    public PorterDuffColorFilter f8338i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f8339j;

    /* JADX INFO: renamed from: f */
    public boolean f8335f = false;

    /* JADX INFO: renamed from: g */
    public boolean f8336g = true;

    /* JADX INFO: renamed from: k */
    public PorterDuff.Mode f8340k = PorterDuff.Mode.SRC_IN;

    public na2(ColorStateList colorStateList, float f) {
        this.f8330a = f;
        Paint paint = new Paint(5);
        this.f8331b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f8337h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f8337h.getDefaultColor()));
        this.f8332c = new RectF();
        this.f8333d = new Rect();
    }

    /* JADX INFO: renamed from: a */
    public final PorterDuffColorFilter m5600a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: b */
    public final void m5601b(Rect rect) {
        float f;
        if (rect == null) {
            rect = getBounds();
        }
        float f2 = rect.left;
        float f3 = rect.top;
        float f4 = rect.right;
        float f5 = rect.bottom;
        RectF rectF = this.f8332c;
        rectF.set(f2, f3, f4, f5);
        Rect rect2 = this.f8333d;
        rect2.set(rect);
        if (this.f8335f) {
            float f6 = this.f8334e;
            float f7 = this.f8330a;
            boolean z = this.f8336g;
            if (z) {
                f = (float) (((1.0d - oa2.f8915a) * ((double) f7)) + ((double) (1.5f * f6)));
            } else {
                int i = oa2.f8916b;
                f = 1.5f * f6;
            }
            if (z) {
                f6 = (float) (((1.0d - oa2.f8915a) * ((double) f7)) + ((double) f6));
            }
            rect2.inset((int) Math.ceil(f6), (int) Math.ceil(f));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        PorterDuffColorFilter porterDuffColorFilter = this.f8338i;
        Paint paint = this.f8331b;
        if (porterDuffColorFilter == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f8338i);
            z = true;
        }
        RectF rectF = this.f8332c;
        float f = this.f8330a;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f8333d, this.f8330a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f8339j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f8337h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m5601b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f8337h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f8331b;
        boolean z = colorForState != paint.getColor();
        if (z) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f8339j;
        if (colorStateList2 == null || (mode = this.f8340k) == null) {
            return z;
        }
        this.f8338i = m5600a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f8331b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f8331b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f8339j = colorStateList;
        this.f8338i = m5600a(colorStateList, this.f8340k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f8340k = mode;
        this.f8338i = m5600a(this.f8339j, mode);
        invalidateSelf();
    }
}

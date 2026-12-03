package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: om */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0693om extends FrameLayout {

    /* JADX INFO: renamed from: f */
    public static final int[] f9848f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: a */
    public boolean f9849a;

    /* JADX INFO: renamed from: b */
    public boolean f9850b;

    /* JADX INFO: renamed from: c */
    public final Rect f9851c;

    /* JADX INFO: renamed from: d */
    public final Rect f9852d;

    /* JADX INFO: renamed from: e */
    public final C0097c8 f9853e;

    public AbstractC0693om(Context context, AttributeSet attributeSet, int i) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i);
        Rect rect = new Rect();
        this.f9851c = rect;
        this.f9852d = new Rect();
        C0097c8 c0097c8 = new C0097c8(18, (Object) this, false);
        this.f9853e = c0097c8;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b32.f1135a, i, com.aadil.virtual.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f9848f);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.aadil.virtual.R.color.cardview_light_background) : getResources().getColor(com.aadil.virtual.R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f9849a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f9850b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        na2 na2Var = new na2(colorStateListValueOf, dimension);
        c0097c8.f1599b = na2Var;
        setBackgroundDrawable(na2Var);
        setClipToOutline(true);
        setElevation(dimension2);
        v41.m7897t(c0097c8, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((na2) this.f9853e.f1599b).f8337h;
    }

    public float getCardElevation() {
        return ((AbstractC0693om) this.f9853e.f1600c).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f9851c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f9851c.left;
    }

    public int getContentPaddingRight() {
        return this.f9851c.right;
    }

    public int getContentPaddingTop() {
        return this.f9851c.top;
    }

    public float getMaxCardElevation() {
        return ((na2) this.f9853e.f1599b).f8334e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f9850b;
    }

    public float getRadius() {
        return ((na2) this.f9853e.f1599b).f8330a;
    }

    public boolean getUseCompatPadding() {
        return this.f9849a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        na2 na2Var = (na2) this.f9853e.f1599b;
        if (colorStateListValueOf == null) {
            na2Var.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        na2Var.f8337h = colorStateListValueOf;
        na2Var.f8331b.setColor(colorStateListValueOf.getColorForState(na2Var.getState(), na2Var.f8337h.getDefaultColor()));
        na2Var.invalidateSelf();
    }

    public void setCardElevation(float f) {
        ((AbstractC0693om) this.f9853e.f1600c).setElevation(f);
    }

    public void setMaxCardElevation(float f) {
        v41.m7897t(this.f9853e, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f9850b) {
            this.f9850b = z;
            C0097c8 c0097c8 = this.f9853e;
            v41.m7897t(c0097c8, ((na2) c0097c8.f1599b).f8334e);
        }
    }

    public void setRadius(float f) {
        na2 na2Var = (na2) this.f9853e.f1599b;
        if (f == na2Var.f8330a) {
            return;
        }
        na2Var.f8330a = f;
        na2Var.m5601b(null);
        na2Var.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f9849a != z) {
            this.f9849a = z;
            C0097c8 c0097c8 = this.f9853e;
            v41.m7897t(c0097c8, ((na2) c0097c8.f1599b).f8334e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        na2 na2Var = (na2) this.f9853e.f1599b;
        if (colorStateList == null) {
            na2Var.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        na2Var.f8337h = colorStateList;
        na2Var.f8331b.setColor(colorStateList.getColorForState(na2Var.getState(), na2Var.f8337h.getDefaultColor()));
        na2Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
    }
}

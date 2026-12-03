package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: g8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0377g8 extends C0097c8 {

    /* JADX INFO: renamed from: m */
    public final C0340f8 f4386m;

    /* JADX INFO: renamed from: n */
    public Drawable f4387n;

    /* JADX INFO: renamed from: o */
    public ColorStateList f4388o;

    /* JADX INFO: renamed from: p */
    public PorterDuff.Mode f4389p;

    /* JADX INFO: renamed from: q */
    public boolean f4390q;

    /* JADX INFO: renamed from: r */
    public boolean f4391r;

    public C0377g8(C0340f8 c0340f8) {
        super(c0340f8, 0);
        this.f4388o = null;
        this.f4389p = null;
        this.f4390q = false;
        this.f4391r = false;
        this.f4386m = c0340f8;
    }

    /* JADX INFO: renamed from: E */
    public final void m3280E() {
        Drawable drawable = this.f4387n;
        if (drawable != null) {
            if (this.f4390q || this.f4391r) {
                Drawable drawableMutate = drawable.mutate();
                this.f4387n = drawableMutate;
                if (this.f4390q) {
                    drawableMutate.setTintList(this.f4388o);
                }
                if (this.f4391r) {
                    this.f4387n.setTintMode(this.f4389p);
                }
                if (this.f4387n.isStateful()) {
                    this.f4387n.setState(this.f4386m.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m3281F(Canvas canvas) {
        if (this.f4387n != null) {
            C0340f8 c0340f8 = this.f4386m;
            int max = c0340f8.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f4387n.getIntrinsicWidth();
                int intrinsicHeight = this.f4387n.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f4387n.setBounds(-i, -i2, i, i2);
                float width = ((c0340f8.getWidth() - c0340f8.getPaddingLeft()) - c0340f8.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(c0340f8.getPaddingLeft(), c0340f8.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f4387n.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // p000.C0097c8
    /* JADX INFO: renamed from: n */
    public final void mo1337n(AttributeSet attributeSet, int i) {
        super.mo1337n(attributeSet, R.attr.seekBarStyle);
        C0340f8 c0340f8 = this.f4386m;
        Context context = c0340f8.getContext();
        int[] iArr = k32.f6511g;
        s31 s31VarM7171L = s31.m7171L(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) s31VarM7171L.f11802c;
        fz2.m3212l(c0340f8, c0340f8.getContext(), iArr, attributeSet, (TypedArray) s31VarM7171L.f11802c, R.attr.seekBarStyle);
        Drawable drawableM7213x = s31VarM7171L.m7213x(0);
        if (drawableM7213x != null) {
            c0340f8.setThumb(drawableM7213x);
        }
        Drawable drawableM7212w = s31VarM7171L.m7212w(1);
        Drawable drawable = this.f4387n;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f4387n = drawableM7212w;
        if (drawableM7212w != null) {
            drawableM7212w.setCallback(c0340f8);
            drawableM7212w.setLayoutDirection(c0340f8.getLayoutDirection());
            if (drawableM7212w.isStateful()) {
                drawableM7212w.setState(c0340f8.getDrawableState());
            }
            m3280E();
        }
        c0340f8.invalidate();
        if (typedArray.hasValue(3)) {
            this.f4389p = pc0.m6445c(typedArray.getInt(3, -1), this.f4389p);
            this.f4391r = true;
        }
        if (typedArray.hasValue(2)) {
            this.f4388o = s31VarM7171L.m7211v(2);
            this.f4390q = true;
        }
        s31VarM7171L.m7189Q();
        m3280E();
    }
}

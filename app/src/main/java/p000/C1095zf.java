package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.aadil.virtual.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* JADX INFO: renamed from: zf */
/* JADX INFO: loaded from: classes.dex */
public final class C1095zf extends Drawable {

    /* JADX INFO: renamed from: a */
    public final WeakReference f15427a;

    /* JADX INFO: renamed from: b */
    public final sj1 f15428b;

    /* JADX INFO: renamed from: c */
    public final aq2 f15429c;

    /* JADX INFO: renamed from: d */
    public final Rect f15430d;

    /* JADX INFO: renamed from: e */
    public final C0069bg f15431e;

    /* JADX INFO: renamed from: f */
    public float f15432f;

    /* JADX INFO: renamed from: g */
    public float f15433g;

    /* JADX INFO: renamed from: h */
    public final int f15434h;

    /* JADX INFO: renamed from: i */
    public float f15435i;

    /* JADX INFO: renamed from: j */
    public float f15436j;

    /* JADX INFO: renamed from: k */
    public float f15437k;

    /* JADX INFO: renamed from: l */
    public WeakReference f15438l;

    /* JADX INFO: renamed from: m */
    public WeakReference f15439m;

    public C1095zf(Context context, C0017ag c0017ag) {
        xp2 xp2Var;
        xp2 xp2Var2;
        WeakReference weakReference = new WeakReference(context);
        this.f15427a = weakReference;
        dy0.m2453d(context, dy0.f3241j, "Theme.MaterialComponents");
        this.f15430d = new Rect();
        aq2 aq2Var = new aq2(this);
        this.f15429c = aq2Var;
        Paint.Align align = Paint.Align.CENTER;
        TextPaint textPaint = aq2Var.f929a;
        textPaint.setTextAlign(align);
        C0069bg c0069bg = new C0069bg(context, c0017ag);
        this.f15431e = c0069bg;
        boolean zM9143e = m9143e();
        C0017ag c0017ag2 = c0069bg.f1266b;
        int iIntValue = zM9143e ? c0017ag2.f250m.intValue() : c0017ag2.f248e.intValue();
        int iIntValue2 = m9143e() ? c0017ag2.f251n.intValue() : c0017ag2.f249f.intValue();
        C0625n c0625n = new C0625n(0.0f);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, iIntValue);
        if (iIntValue2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(iIntValue2, true);
        }
        sj1 sj1Var = new sj1(sf2.m7273f(contextThemeWrapper.obtainStyledAttributes(j32.f5984x), c0625n).m8534d());
        this.f15428b = sj1Var;
        m9145g();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && (xp2Var2 = aq2Var.f935g) != (xp2Var = new xp2(context2, c0017ag2.f247d.intValue()))) {
            if (xp2Var2 != xp2Var) {
                aq2Var.f935g = xp2Var;
                zp2 zp2Var = aq2Var.f930b;
                xp2Var.m8629d(context2, textPaint, zp2Var);
                WeakReference weakReference2 = aq2Var.f934f;
                C1095zf c1095zf = (C1095zf) weakReference2.get();
                if (c1095zf != null) {
                    textPaint.drawableState = c1095zf.getState();
                }
                xp2Var.m8629d(context2, textPaint, zp2Var);
                ColorStateList colorStateList = xp2Var.f14551k;
                textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
                ColorStateList colorStateList2 = xp2Var.f14541a;
                textPaint.setShadowLayer(xp2Var.f14548h, xp2Var.f14546f, xp2Var.f14547g, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
                aq2Var.f933e = true;
                C1095zf c1095zf2 = (C1095zf) weakReference2.get();
                if (c1095zf2 != null) {
                    c1095zf2.invalidateSelf();
                    super.onStateChange(c1095zf2.getState());
                }
            }
            textPaint.setColor(c0017ag2.f246c.intValue());
            invalidateSelf();
            m9147i();
            invalidateSelf();
        }
        int i = c0017ag2.f255r;
        if (i != -2) {
            this.f15434h = ((int) Math.pow(10.0d, ((double) i) - 1.0d)) - 1;
        } else {
            this.f15434h = c0017ag2.f256s;
        }
        aq2Var.f933e = true;
        m9147i();
        invalidateSelf();
        aq2Var.f933e = true;
        m9145g();
        m9147i();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(c0017ag2.f245b.intValue());
        if (sj1Var.f11998b.f11005c != colorStateListValueOf) {
            sj1Var.m7307n(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(c0017ag2.f246c.intValue());
        invalidateSelf();
        WeakReference weakReference3 = this.f15438l;
        if (weakReference3 != null && weakReference3.get() != null) {
            View view = (View) this.f15438l.get();
            WeakReference weakReference4 = this.f15439m;
            m9146h(view, weakReference4 != null ? (FrameLayout) weakReference4.get() : null);
        }
        m9147i();
        setVisible(c0017ag2.f263z.booleanValue(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m9139a(View view, View view2) {
        float y;
        float x;
        ViewParent parent;
        boolean z;
        FrameLayout frameLayoutM9141c = m9141c();
        if (frameLayoutM9141c == null) {
            float y2 = view.getY();
            x = view.getX();
            parent = view.getParent();
            y = y2;
        } else {
            y = 0.0f;
            x = 0.0f;
            parent = frameLayoutM9141c;
        }
        while (true) {
            z = parent instanceof View;
            if (!z || parent == view2) {
                break;
            }
            ViewParent parent2 = parent.getParent();
            if (!(parent2 instanceof ViewGroup) || ((ViewGroup) parent2).getClipChildren()) {
                break;
            }
            View view3 = (View) parent;
            y += view3.getY();
            x += view3.getX();
            parent = parent.getParent();
        }
        if (z) {
            float f = (this.f15433g - this.f15437k) + y;
            float f2 = (this.f15432f - this.f15436j) + x;
            View view4 = (View) parent;
            float height = ((this.f15433g + this.f15437k) - view4.getHeight()) + y;
            float width = ((this.f15432f + this.f15436j) - view4.getWidth()) + x;
            if (f < 0.0f) {
                this.f15433g = Math.abs(f) + this.f15433g;
            }
            if (f2 < 0.0f) {
                this.f15432f = Math.abs(f2) + this.f15432f;
            }
            if (height > 0.0f) {
                this.f15433g -= Math.abs(height);
            }
            if (width > 0.0f) {
                this.f15432f -= Math.abs(width);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m9140b() {
        C0069bg c0069bg = this.f15431e;
        C0017ag c0017ag = c0069bg.f1266b;
        C0017ag c0017ag2 = c0069bg.f1266b;
        String str = c0017ag.f253p;
        WeakReference weakReference = this.f15427a;
        if (str == null) {
            if (!m9144f()) {
                return null;
            }
            int i = this.f15434h;
            if (i == -2 || m9142d() <= i) {
                return NumberFormat.getInstance(c0017ag2.f257t).format(m9142d());
            }
            Context context = (Context) weakReference.get();
            return context == null ? "" : String.format(c0017ag2.f257t, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(i), "+");
        }
        int i2 = c0017ag.f255r;
        if (i2 == -2 || str == null || str.length() <= i2) {
            return str;
        }
        Context context2 = (Context) weakReference.get();
        if (context2 == null) {
            return "";
        }
        return String.format(context2.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i2 - 1), "…");
    }

    /* JADX INFO: renamed from: c */
    public final FrameLayout m9141c() {
        WeakReference weakReference = this.f15439m;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final int m9142d() {
        int i = this.f15431e.f1266b.f254q;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strM9140b;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f15428b.draw(canvas);
        if (!m9143e() || (strM9140b = m9140b()) == null) {
            return;
        }
        Rect rect = new Rect();
        aq2 aq2Var = this.f15429c;
        aq2Var.f929a.getTextBounds(strM9140b, 0, strM9140b.length(), rect);
        float fExactCenterY = this.f15433g - rect.exactCenterY();
        canvas.drawText(strM9140b, this.f15432f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), aq2Var.f929a);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9143e() {
        return this.f15431e.f1266b.f253p != null || m9144f();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m9144f() {
        C0017ag c0017ag = this.f15431e.f1266b;
        return c0017ag.f253p == null && c0017ag.f254q != -1;
    }

    /* JADX INFO: renamed from: g */
    public final void m9145g() {
        Context context = (Context) this.f15427a.get();
        if (context == null) {
            return;
        }
        boolean zM9143e = m9143e();
        C0069bg c0069bg = this.f15431e;
        int iIntValue = zM9143e ? c0069bg.f1266b.f250m.intValue() : c0069bg.f1266b.f248e.intValue();
        int iIntValue2 = m9143e() ? c0069bg.f1266b.f251n.intValue() : c0069bg.f1266b.f249f.intValue();
        C0625n c0625n = new C0625n(0.0f);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, iIntValue);
        if (iIntValue2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(iIntValue2, true);
        }
        this.f15428b.setShapeAppearanceModel(sf2.m7273f(contextThemeWrapper.obtainStyledAttributes(j32.f5984x), c0625n).m8534d());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f15431e.f1266b.f252o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f15430d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f15430d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h */
    public final void m9146h(View view, FrameLayout frameLayout) {
        this.f15438l = new WeakReference(view);
        this.f15439m = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        m9147i();
        invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0118 A[PHI: r13
      0x0118: PHI (r13v2 int) = (r13v1 int), (r13v8 int) binds: [B:45:0x00e4, B:47:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: i */
    public final void m9147i() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        WeakReference weakReference = this.f15427a;
        Context context = (Context) weakReference.get();
        WeakReference weakReference2 = this.f15438l;
        View view = weakReference2 != null ? (View) weakReference2.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.f15430d;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference3 = this.f15439m;
        ViewGroup viewGroup = weakReference3 != null ? (ViewGroup) weakReference3.get() : null;
        if (viewGroup != null) {
            viewGroup.offsetDescendantRectToMyCoords(view, rect3);
        }
        boolean zM9143e = m9143e();
        C0069bg c0069bg = this.f15431e;
        float f8 = zM9143e ? c0069bg.f1268d : c0069bg.f1267c;
        this.f15435i = f8;
        if (f8 != -1.0f) {
            this.f15436j = f8;
            this.f15437k = f8;
        } else {
            this.f15436j = Math.round((m9143e() ? c0069bg.f1271g : c0069bg.f1269e) / 2.0f);
            this.f15437k = Math.round((m9143e() ? c0069bg.f1272h : c0069bg.f1270f) / 2.0f);
        }
        if (m9143e()) {
            String strM9140b = m9140b();
            float f9 = this.f15436j;
            aq2 aq2Var = this.f15429c;
            if (aq2Var.f933e) {
                aq2Var.m605a(strM9140b);
                f7 = aq2Var.f931c;
            } else {
                f7 = aq2Var.f931c;
            }
            this.f15436j = Math.max(f9, (f7 / 2.0f) + c0069bg.f1266b.f233A.intValue());
            float f10 = this.f15437k;
            if (aq2Var.f933e) {
                aq2Var.m605a(strM9140b);
            }
            float fMax = Math.max(f10, (aq2Var.f932d / 2.0f) + c0069bg.f1266b.f234B.intValue());
            this.f15437k = fMax;
            this.f15436j = Math.max(this.f15436j, fMax);
        }
        C0017ag c0017ag = c0069bg.f1266b;
        C0017ag c0017ag2 = c0069bg.f1266b;
        int i = c0069bg.f1275k;
        int iIntValue = c0017ag.f236D.intValue();
        if (m9143e()) {
            iIntValue = c0017ag.f238F.intValue();
            Context context2 = (Context) weakReference.get();
            if (context2 != null) {
                iIntValue = AbstractC0301e6.m2599c(iIntValue, AbstractC0301e6.m2598b(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), iIntValue - c0017ag.f241I.intValue());
            }
        }
        if (i == 0) {
            iIntValue -= Math.round(this.f15437k);
        }
        int iIntValue2 = c0017ag.f240H.intValue() + iIntValue;
        int iIntValue3 = c0017ag2.f262y.intValue();
        if (iIntValue3 == 8388691 || iIntValue3 == 8388693) {
            this.f15433g = rect3.bottom - iIntValue2;
        } else {
            this.f15433g = rect3.top + iIntValue2;
        }
        int iIntValue4 = m9143e() ? c0017ag.f237E.intValue() : c0017ag2.f235C.intValue();
        if (i == 1) {
            iIntValue4 += m9143e() ? c0069bg.f1274j : c0069bg.f1273i;
        }
        int iIntValue5 = c0017ag.f239G.intValue() + iIntValue4;
        int iIntValue6 = c0017ag2.f262y.intValue();
        if (iIntValue6 == 8388659 || iIntValue6 == 8388691) {
            if (c0069bg.f1276l == 0) {
                if (view.getLayoutDirection() == 0) {
                    f = rect3.left + this.f15436j;
                    f2 = (this.f15437k * 2.0f) - iIntValue5;
                    f3 = f - f2;
                } else {
                    f3 = (rect3.right - this.f15436j) + ((this.f15437k * 2.0f) - iIntValue5);
                }
            } else if (view.getLayoutDirection() == 0) {
                f3 = (rect3.left - this.f15436j) + iIntValue5;
            } else {
                f = rect3.right + this.f15436j;
                f2 = iIntValue5;
                f3 = f - f2;
            }
            this.f15432f = f3;
        } else {
            if (c0069bg.f1276l == 0) {
                if (view.getLayoutDirection() == 0) {
                    f4 = rect3.right + this.f15436j;
                    f5 = iIntValue5;
                    f6 = f4 - f5;
                } else {
                    f6 = (rect3.left - this.f15436j) + iIntValue5;
                }
            } else if (view.getLayoutDirection() == 0) {
                f6 = (rect3.right - this.f15436j) + ((this.f15437k * 2.0f) - iIntValue5);
            } else {
                f4 = rect3.left + this.f15436j;
                f5 = (this.f15437k * 2.0f) - iIntValue5;
                f6 = f4 - f5;
            }
            this.f15432f = f6;
        }
        if (c0017ag.f242J.booleanValue()) {
            ViewParent viewParentM9141c = m9141c();
            if (viewParentM9141c == null) {
                viewParentM9141c = view.getParent();
            }
            if ((viewParentM9141c instanceof View) && (viewParentM9141c.getParent() instanceof View)) {
                m9139a(view, (View) viewParentM9141c.getParent());
            }
        } else {
            m9139a(view, null);
        }
        float f11 = this.f15432f;
        float f12 = this.f15433g;
        float f13 = this.f15436j;
        float f14 = this.f15437k;
        rect2.set((int) (f11 - f13), (int) (f12 - f14), (int) (f11 + f13), (int) (f12 + f14));
        float f15 = this.f15435i;
        sj1 sj1Var = this.f15428b;
        if (f15 != -1082130432) {
            sj1Var.setShapeAppearanceModel(sj1Var.f11998b.f11003a.mo6986a(f15));
        }
        if (rect.equals(rect2)) {
            return;
        }
        sj1Var.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        C0069bg c0069bg = this.f15431e;
        c0069bg.f1265a.f252o = i;
        c0069bg.f1266b.f252o = i;
        this.f15429c.f929a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

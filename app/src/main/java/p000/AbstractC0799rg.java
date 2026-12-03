package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: rg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0799rg extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final float f11497a;

    /* JADX INFO: renamed from: b */
    public final float f11498b;

    /* JADX INFO: renamed from: c */
    public final DisplayMetrics f11499c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f11500d;

    public AbstractC0799rg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11500d = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, z22.f15222a, 0, 0);
        try {
            this.f11497a = typedArrayObtainStyledAttributes.getFloat(1, -1.0f);
            this.f11498b = typedArrayObtainStyledAttributes.getFloat(0, -1.0f);
            typedArrayObtainStyledAttributes.recycle();
            this.f11499c = context.getResources().getDisplayMetrics();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m6990d(View view) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: e */
    public static int m6991e(View view) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return view.getMeasuredWidth();
    }

    /* JADX INFO: renamed from: f */
    public static void m6992f(View view, int i, int i2, int i3, int i4) {
        yx0.m8972m();
        yx0.m8972m();
        view.layout(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public final int m6993a(int i) {
        if (getMaxHeightPct() <= 0.0f) {
            yx0.m8972m();
            return View.MeasureSpec.getSize(i);
        }
        yx0.m8972m();
        return Math.round(((int) (getMaxHeightPct() * getDisplayMetrics().heightPixels)) / 4.0f) * 4;
    }

    /* JADX INFO: renamed from: b */
    public final int m6994b(int i) {
        if (getMaxWidthPct() <= 0.0f) {
            yx0.m8972m();
            return View.MeasureSpec.getSize(i);
        }
        yx0.m8972m();
        return Math.round(((int) (getMaxWidthPct() * getDisplayMetrics().widthPixels)) / 4.0f) * 4;
    }

    /* JADX INFO: renamed from: c */
    public final View m6995c(int i) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        C0933v1.m7860g(hl0.m3740e(i, "No such child: "));
        return null;
    }

    public DisplayMetrics getDisplayMetrics() {
        return this.f11499c;
    }

    public float getMaxHeightPct() {
        return this.f11498b;
    }

    public float getMaxWidthPct() {
        return this.f11497a;
    }

    public List<View> getVisibleChildren() {
        return this.f11500d;
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        view.getMeasuredWidth();
        view.getMeasuredHeight();
        yx0.m8972m();
        super.measureChildWithMargins(view, i, i2, i3, i4);
        view.getMeasuredWidth();
        view.getMeasuredHeight();
        yx0.m8972m();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yx0.m8972m();
        yx0.m8972m();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        yx0.m8972m();
        int i3 = getDisplayMetrics().widthPixels;
        int i4 = getDisplayMetrics().heightPixels;
        yx0.m8972m();
        ArrayList arrayList = this.f11500d;
        arrayList.clear();
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                arrayList.add(childAt);
            } else {
                yx0.m8972m();
            }
        }
    }
}

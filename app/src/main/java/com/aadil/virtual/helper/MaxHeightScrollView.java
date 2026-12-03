package com.aadil.virtual.helper;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import p000.q40;

/* JADX INFO: loaded from: classes.dex */
public final class MaxHeightScrollView extends ScrollView {

    /* JADX INFO: renamed from: a */
    public float f1815a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxHeightScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f1815a = 0.6f;
    }

    public final float getMaxHeightFraction() {
        return this.f1815a;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (getResources().getDisplayMetrics().heightPixels * this.f1815a), Integer.MIN_VALUE));
    }

    public final void setMaxHeightFraction(float f) {
        this.f1815a = f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MaxHeightScrollView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ MaxHeightScrollView(Context context, AttributeSet attributeSet, int i, q40 q40Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}

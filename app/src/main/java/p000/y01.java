package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class y01 extends View {

    /* JADX INFO: renamed from: a */
    public boolean f14640a;

    public y01(Context context) {
        super(context);
        this.f14640a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.f14640a = z;
    }

    public void setGuidelineBegin(int i) {
        C0584lw c0584lw = (C0584lw) getLayoutParams();
        if (this.f14640a && c0584lw.f7504a == i) {
            return;
        }
        c0584lw.f7504a = i;
        setLayoutParams(c0584lw);
    }

    public void setGuidelineEnd(int i) {
        C0584lw c0584lw = (C0584lw) getLayoutParams();
        if (this.f14640a && c0584lw.f7506b == i) {
            return;
        }
        c0584lw.f7506b = i;
        setLayoutParams(c0584lw);
    }

    public void setGuidelinePercent(float f) {
        C0584lw c0584lw = (C0584lw) getLayoutParams();
        if (this.f14640a && c0584lw.f7508c == f) {
            return;
        }
        c0584lw.f7508c = f;
        setLayoutParams(c0584lw);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}

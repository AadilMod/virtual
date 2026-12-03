package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: e8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0303e8 extends RatingBar {

    /* JADX INFO: renamed from: a */
    public final C0097c8 f3377a;

    public C0303e8(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.ratingBarStyle);
        iq2.m4192a(this, getContext());
        C0097c8 c0097c8 = new C0097c8(this, 0);
        this.f3377a = c0097c8;
        c0097c8.mo1337n(attributeSet, R.attr.ratingBarStyle);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmap = (Bitmap) this.f3377a.f1600c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}

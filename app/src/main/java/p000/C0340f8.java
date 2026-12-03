package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: f8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0340f8 extends SeekBar {

    /* JADX INFO: renamed from: a */
    public final C0377g8 f3820a;

    public C0340f8(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        iq2.m4192a(this, getContext());
        C0377g8 c0377g8 = new C0377g8(this);
        this.f3820a = c0377g8;
        c0377g8.mo1337n(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0377g8 c0377g8 = this.f3820a;
        C0340f8 c0340f8 = c0377g8.f4386m;
        Drawable drawable = c0377g8.f4387n;
        if (drawable != null && drawable.isStateful() && drawable.setState(c0340f8.getDrawableState())) {
            c0340f8.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3820a.f4387n;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f3820a.m3281F(canvas);
    }
}

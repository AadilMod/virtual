package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: n3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0629n3 extends C1087z7 implements InterfaceC0748q3 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0711p3 f8163d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0629n3(C0711p3 c0711p3, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f8163d = c0711p3;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        dy0.m2471x(this, getContentDescription());
        setOnTouchListener(new C0446i3(this, this));
    }

    @Override // p000.InterfaceC0748q3
    /* JADX INFO: renamed from: b */
    public final boolean mo305b() {
        return false;
    }

    @Override // p000.InterfaceC0748q3
    /* JADX INFO: renamed from: c */
    public final boolean mo306c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f8163d.m6401n();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}

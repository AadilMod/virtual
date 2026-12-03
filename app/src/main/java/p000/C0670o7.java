package p000;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;

/* JADX INFO: renamed from: o7 */
/* JADX INFO: loaded from: classes.dex */
public final class C0670o7 extends ContentFrameLayout {

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ LayoutInflaterFactory2C0752q7 f8880o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0670o7(LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7, C0622mx c0622mx) {
        super(c0622mx);
        this.f8880o = layoutInflaterFactory2C0752q7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f8880o.m6674s(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = this.f8880o;
                layoutInflaterFactory2C0752q7.m6673q(layoutInflaterFactory2C0752q7.m6679x(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        setBackgroundDrawable(xk1.m8590h(getContext(), i));
    }
}

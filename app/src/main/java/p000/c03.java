package p000;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class c03 extends RecyclerView {

    /* JADX INFO: renamed from: I0 */
    public final /* synthetic */ ViewPager2 f1521I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c03(ViewPager2 viewPager2, Context context) {
        super(context);
        this.f1521I0 = viewPager2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        this.f1521I0.f880z.getClass();
        return super.getAccessibilityClassName();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        ViewPager2 viewPager2 = this.f1521I0;
        accessibilityEvent.setFromIndex(viewPager2.f864d);
        accessibilityEvent.setToIndex(viewPager2.f864d);
        accessibilityEvent.setSource((ViewPager2) viewPager2.f880z.f5509e);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1521I0.f878x && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f1521I0.f878x && super.onTouchEvent(motionEvent);
    }
}

package p000;

import android.R;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class z51 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final DialogInterfaceC0787r4 f15257a;

    /* JADX INFO: renamed from: b */
    public final int f15258b;

    /* JADX INFO: renamed from: c */
    public final int f15259c;

    /* JADX INFO: renamed from: d */
    public final int f15260d;

    public z51(DialogInterfaceC0787r4 dialogInterfaceC0787r4, Rect rect) {
        this.f15257a = dialogInterfaceC0787r4;
        this.f15258b = rect.left;
        this.f15259c = rect.top;
        this.f15260d = ViewConfiguration.get(dialogInterfaceC0787r4.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f15258b;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f15259c;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            float f = (-this.f15260d) - 1;
            motionEventObtain.setLocation(f, f);
        }
        view.performClick();
        return this.f15257a.onTouchEvent(motionEventObtain);
    }
}

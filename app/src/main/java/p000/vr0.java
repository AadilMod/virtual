package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public abstract class vr0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final float f13521a;

    /* JADX INFO: renamed from: b */
    public final int f13522b;

    /* JADX INFO: renamed from: c */
    public final int f13523c;

    /* JADX INFO: renamed from: d */
    public final View f13524d;

    /* JADX INFO: renamed from: e */
    public ur0 f13525e;

    /* JADX INFO: renamed from: f */
    public ur0 f13526f;

    /* JADX INFO: renamed from: m */
    public boolean f13527m;

    /* JADX INFO: renamed from: n */
    public int f13528n;

    /* JADX INFO: renamed from: o */
    public final int[] f13529o = new int[2];

    public vr0(View view) {
        this.f13524d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f13521a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f13522b = tapTimeout;
        this.f13523c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m8034a() {
        ur0 ur0Var = this.f13526f;
        View view = this.f13524d;
        if (ur0Var != null) {
            view.removeCallbacks(ur0Var);
        }
        ur0 ur0Var2 = this.f13525e;
        if (ur0Var2 != null) {
            view.removeCallbacks(ur0Var2);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract qg2 mo3641b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo3642c();

    /* JADX INFO: renamed from: d */
    public boolean mo3962d() {
        qg2 qg2VarMo3641b = mo3641b();
        if (qg2VarMo3641b == null || !qg2VarMo3641b.mo5359a()) {
            return true;
        }
        qg2VarMo3641b.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        yc0 yc0VarMo5362h;
        boolean z2 = this.f13527m;
        View view2 = this.f13524d;
        if (z2) {
            qg2 qg2VarMo3641b = mo3641b();
            if (qg2VarMo3641b != null && qg2VarMo3641b.mo5359a() && (yc0VarMo5362h = qg2VarMo3641b.mo5362h()) != null && yc0VarMo5362h.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f13529o;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                yc0VarMo5362h.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zM8803b = yc0VarMo5362h.m8803b(motionEventObtainNoHistory, this.f13528n);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zM8803b && z3) {
                    z = true;
                } else if (mo3962d()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (mo3962d()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f13528n = motionEvent.getPointerId(0);
                    if (this.f13525e == null) {
                        this.f13525e = new ur0(this, 0);
                    }
                    view2.postDelayed(this.f13525e, this.f13522b);
                    if (this.f13526f == null) {
                        this.f13526f = new ur0(this, 1);
                    }
                    view2.postDelayed(this.f13526f, this.f13523c);
                } else if (actionMasked2 == 1) {
                    m8034a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f13528n);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.f13521a;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            m8034a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (mo3642c()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    m8034a();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f13527m = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f13527m = false;
        this.f13528n = -1;
        ur0 ur0Var = this.f13525e;
        if (ur0Var != null) {
            this.f13524d.removeCallbacks(ur0Var);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}

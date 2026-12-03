package p000;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class wi2 {

    /* JADX INFO: renamed from: n */
    public static final id0 f13908n = new id0(1);

    /* JADX INFO: renamed from: o */
    public static final id0 f13909o = new id0(2);

    /* JADX INFO: renamed from: p */
    public static final id0 f13910p = new id0(3);

    /* JADX INFO: renamed from: q */
    public static final id0 f13911q = new id0(4);

    /* JADX INFO: renamed from: r */
    public static final id0 f13912r = new id0(5);

    /* JADX INFO: renamed from: s */
    public static final id0 f13913s = new id0(0);

    /* JADX INFO: renamed from: d */
    public final Drawable f13917d;

    /* JADX INFO: renamed from: e */
    public final e20 f13918e;

    /* JADX INFO: renamed from: h */
    public float f13921h;

    /* JADX INFO: renamed from: k */
    public xi2 f13924k;

    /* JADX INFO: renamed from: l */
    public float f13925l;

    /* JADX INFO: renamed from: m */
    public boolean f13926m;

    /* JADX INFO: renamed from: a */
    public float f13914a = 0.0f;

    /* JADX INFO: renamed from: b */
    public float f13915b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    public boolean f13916c = false;

    /* JADX INFO: renamed from: f */
    public boolean f13919f = false;

    /* JADX INFO: renamed from: g */
    public long f13920g = 0;

    /* JADX INFO: renamed from: i */
    public final ArrayList f13922i = new ArrayList();

    /* JADX INFO: renamed from: j */
    public final ArrayList f13923j = new ArrayList();

    public wi2(Drawable drawable, e20 e20Var) {
        this.f13917d = drawable;
        this.f13918e = e20Var;
        if (e20Var == f13910p || e20Var == f13911q || e20Var == f13912r) {
            this.f13921h = 0.1f;
        } else if (e20Var == f13913s) {
            this.f13921h = 0.00390625f;
        } else if (e20Var == f13908n || e20Var == f13909o) {
            this.f13921h = 0.002f;
        } else {
            this.f13921h = 1.0f;
        }
        this.f13924k = null;
        this.f13925l = Float.MAX_VALUE;
        this.f13926m = false;
    }

    /* JADX INFO: renamed from: b */
    public static C0265d6 m8272b() {
        ThreadLocal threadLocal = C0265d6.f2858i;
        if (threadLocal.get() == null) {
            threadLocal.set(new C0265d6(new C0097c8(8)));
        }
        return (C0265d6) threadLocal.get();
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [b6, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public final void m8273a(float f) {
        if (this.f13919f) {
            this.f13925l = f;
            return;
        }
        if (this.f13924k == null) {
            this.f13924k = new xi2(f);
        }
        xi2 xi2Var = this.f13924k;
        double d = f;
        xi2Var.f14440i = d;
        double d2 = (float) d;
        if (d2 > 3.4028234663852886E38d) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d2 < -3.4028234663852886E38d) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.f13921h * 0.75f);
        xi2Var.f14435d = dAbs;
        xi2Var.f14436e = dAbs * 62.5d;
        C0097c8 c0097c8 = m8272b().f2863e;
        c0097c8.getClass();
        if (Thread.currentThread() != ((Looper) c0097c8.f1600c).getThread()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        boolean z = this.f13919f;
        if (z || z) {
            return;
        }
        this.f13919f = true;
        if (!this.f13916c) {
            this.f13915b = this.f13918e.mo2571z(this.f13917d);
        }
        float f2 = this.f13915b;
        if (f2 > Float.MAX_VALUE || f2 < -3.4028235E38f) {
            pt1.m6581o("Starting value need to be in between min value and max value");
            return;
        }
        C0265d6 c0265d6M8272b = m8272b();
        ArrayList arrayList = c0265d6M8272b.f2860b;
        if (arrayList.size() == 0) {
            ((Choreographer) c0265d6M8272b.f2863e.f1599b).postFrameCallback(new ChoreographerFrameCallbackC0095c6(c0265d6M8272b.f2862d));
            if (Build.VERSION.SDK_INT >= 33) {
                c0265d6M8272b.f2865g = ValueAnimator.getDurationScale();
                if (c0265d6M8272b.f2866h == null) {
                    c0265d6M8272b.f2866h = new C0097c8(7, (Object) c0265d6M8272b, false);
                }
                final C0097c8 c0097c9 = c0265d6M8272b.f2866h;
                if (((C0059b6) c0097c9.f1599b) == null) {
                    ?? r1 = new ValueAnimator.DurationScaleChangeListener() { // from class: b6
                        @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                        public final void onChanged(float f3) {
                            ((C0265d6) c0097c9.f1600c).f2865g = f3;
                        }
                    };
                    c0097c9.f1599b = r1;
                    ValueAnimator.registerDurationScaleChangeListener(r1);
                }
            }
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m8274c(float f) {
        this.f13918e.mo2570T(this.f13917d, f);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f13923j;
            if (i >= arrayList.size()) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
                return;
            }
            if (arrayList.get(i) != null) {
                arrayList.get(i).getClass();
                qm0.m6792b();
                return;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m8275d() {
        if (this.f13924k.f14433b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        C0097c8 c0097c8 = m8272b().f2863e;
        c0097c8.getClass();
        if (Thread.currentThread() != ((Looper) c0097c8.f1600c).getThread()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f13919f) {
            this.f13926m = true;
        }
    }
}

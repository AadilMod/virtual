package p000;

import android.animation.ObjectAnimator;
import java.util.ArrayList;

/* JADX INFO: renamed from: ip */
/* JADX INFO: loaded from: classes.dex */
public final class C0467ip extends AbstractC0746q1 {

    /* JADX INFO: renamed from: q */
    public static final int[] f5697q = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: r */
    public static final int[] f5698r = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: s */
    public static final int[] f5699s = {1000, 2350, 3700, 5050};

    /* JADX INFO: renamed from: t */
    public static final C0282dn f5700t = new C0282dn(5, Float.class, "animationFraction");

    /* JADX INFO: renamed from: u */
    public static final C0282dn f5701u = new C0282dn(6, Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: c */
    public ObjectAnimator f5702c;

    /* JADX INFO: renamed from: d */
    public ObjectAnimator f5703d;

    /* JADX INFO: renamed from: e */
    public final jj0 f5704e;

    /* JADX INFO: renamed from: f */
    public final C0733pp f5705f;

    /* JADX INFO: renamed from: m */
    public int f5706m;

    /* JADX INFO: renamed from: n */
    public float f5707n;

    /* JADX INFO: renamed from: o */
    public float f5708o;

    /* JADX INFO: renamed from: p */
    public C0985wg f5709p;

    public C0467ip(C0733pp c0733pp) {
        super(1);
        this.f5706m = 0;
        this.f5709p = null;
        this.f5705f = c0733pp;
        this.f5704e = new jj0(1);
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: c */
    public final void mo4183c() {
        ObjectAnimator objectAnimator = this.f5702c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: j */
    public final void mo4184j() {
        m4189x();
        ObjectAnimator objectAnimator = this.f5702c;
        C0733pp c0733pp = this.f5705f;
        objectAnimator.setDuration((long) (c0733pp.f14960n * 5400.0f));
        this.f5703d.setDuration((long) (c0733pp.f14960n * 333.0f));
        this.f5706m = 0;
        ((sc0) ((ArrayList) this.f10622b).get(0)).f11900c = c0733pp.f14951e[0];
        this.f5708o = 0.0f;
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: m */
    public final void mo4185m(C0985wg c0985wg) {
        this.f5709p = c0985wg;
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: n */
    public final void mo4186n() {
        ObjectAnimator objectAnimator = this.f5703d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (((a51) this.f10621a).isVisible()) {
            this.f5703d.start();
        } else {
            mo4183c();
        }
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: p */
    public final void mo4187p() {
        m4189x();
        this.f5706m = 0;
        ((sc0) ((ArrayList) this.f10622b).get(0)).f11900c = this.f5705f.f14951e[0];
        this.f5708o = 0.0f;
        this.f5702c.start();
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: q */
    public final void mo4188q() {
        this.f5709p = null;
    }

    /* JADX INFO: renamed from: x */
    public final void m4189x() {
        ObjectAnimator objectAnimator = this.f5702c;
        C0733pp c0733pp = this.f5705f;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f5700t, 0.0f, 1.0f);
            this.f5702c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (c0733pp.f14960n * 5400.0f));
            this.f5702c.setInterpolator(null);
            this.f5702c.setRepeatCount(-1);
            this.f5702c.addListener(new C0431hp(this, 0));
        }
        if (this.f5703d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f5701u, 0.0f, 1.0f);
            this.f5703d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (c0733pp.f14960n * 333.0f));
            this.f5703d.setInterpolator(this.f5704e);
            this.f5703d.addListener(new C0431hp(this, 1));
        }
    }
}

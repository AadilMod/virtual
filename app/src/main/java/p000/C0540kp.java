package p000;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import com.aadil.virtual.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: kp */
/* JADX INFO: loaded from: classes.dex */
public final class C0540kp extends AbstractC0746q1 {

    /* JADX INFO: renamed from: q */
    public static final jj0 f6875q = AbstractC0301e6.f3343b;

    /* JADX INFO: renamed from: r */
    public static final int[] f6876r = {0, 1500, 3000, 4500};

    /* JADX INFO: renamed from: s */
    public static final float[] f6877s = {0.1f, 0.87f};

    /* JADX INFO: renamed from: t */
    public static final C0282dn f6878t = new C0282dn(7, Float.class, "animationFraction");

    /* JADX INFO: renamed from: u */
    public static final C0282dn f6879u = new C0282dn(8, Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: c */
    public ObjectAnimator f6880c;

    /* JADX INFO: renamed from: d */
    public ObjectAnimator f6881d;

    /* JADX INFO: renamed from: e */
    public final TimeInterpolator f6882e;

    /* JADX INFO: renamed from: f */
    public final C0733pp f6883f;

    /* JADX INFO: renamed from: m */
    public int f6884m;

    /* JADX INFO: renamed from: n */
    public float f6885n;

    /* JADX INFO: renamed from: o */
    public float f6886o;

    /* JADX INFO: renamed from: p */
    public C0985wg f6887p;

    public C0540kp(Context context, C0733pp c0733pp) {
        super(1);
        this.f6884m = 0;
        this.f6887p = null;
        this.f6883f = c0733pp;
        this.f6882e = zx0.m9304w(context, R.attr.motionEasingStandardInterpolator, f6875q);
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: c */
    public final void mo4183c() {
        ObjectAnimator objectAnimator = this.f6880c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: j */
    public final void mo4184j() {
        m4845x();
        ObjectAnimator objectAnimator = this.f6880c;
        C0733pp c0733pp = this.f6883f;
        objectAnimator.setDuration((long) (c0733pp.f14960n * 6000.0f));
        this.f6881d.setDuration((long) (c0733pp.f14960n * 500.0f));
        this.f6884m = 0;
        ((sc0) ((ArrayList) this.f10622b).get(0)).f11900c = c0733pp.f14951e[0];
        this.f6886o = 0.0f;
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: m */
    public final void mo4185m(C0985wg c0985wg) {
        this.f6887p = c0985wg;
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: n */
    public final void mo4186n() {
        ObjectAnimator objectAnimator = this.f6881d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (((a51) this.f10621a).isVisible()) {
            this.f6881d.start();
        } else {
            mo4183c();
        }
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: p */
    public final void mo4187p() {
        m4845x();
        this.f6884m = 0;
        ((sc0) ((ArrayList) this.f10622b).get(0)).f11900c = this.f6883f.f14951e[0];
        this.f6886o = 0.0f;
        this.f6880c.start();
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: q */
    public final void mo4188q() {
        this.f6887p = null;
    }

    /* JADX INFO: renamed from: x */
    public final void m4845x() {
        ObjectAnimator objectAnimator = this.f6880c;
        C0733pp c0733pp = this.f6883f;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f6878t, 0.0f, 1.0f);
            this.f6880c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (c0733pp.f14960n * 6000.0f));
            this.f6880c.setInterpolator(null);
            this.f6880c.setRepeatCount(-1);
            this.f6880c.addListener(new C0503jp(this, 0));
        }
        if (this.f6881d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f6879u, 0.0f, 1.0f);
            this.f6881d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (c0733pp.f14960n * 500.0f));
            this.f6881d.addListener(new C0503jp(this, 1));
        }
    }
}

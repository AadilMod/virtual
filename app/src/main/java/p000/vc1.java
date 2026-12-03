package p000;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.aadil.virtual.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class vc1 extends AbstractC0746q1 {

    /* JADX INFO: renamed from: q */
    public static final int[] f13281q = {533, 567, 850, 750};

    /* JADX INFO: renamed from: r */
    public static final int[] f13282r = {1267, 1000, 333, 0};

    /* JADX INFO: renamed from: s */
    public static final C0282dn f13283s = new C0282dn(11, Float.class, "animationFraction");

    /* JADX INFO: renamed from: c */
    public ObjectAnimator f13284c;

    /* JADX INFO: renamed from: d */
    public ObjectAnimator f13285d;

    /* JADX INFO: renamed from: e */
    public final Interpolator[] f13286e;

    /* JADX INFO: renamed from: f */
    public final cd1 f13287f;

    /* JADX INFO: renamed from: m */
    public int f13288m;

    /* JADX INFO: renamed from: n */
    public boolean f13289n;

    /* JADX INFO: renamed from: o */
    public float f13290o;

    /* JADX INFO: renamed from: p */
    public C0985wg f13291p;

    public vc1(Context context, cd1 cd1Var) {
        super(2);
        this.f13288m = 0;
        this.f13291p = null;
        this.f13287f = cd1Var;
        this.f13286e = new Interpolator[]{AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: c */
    public final void mo4183c() {
        ObjectAnimator objectAnimator = this.f13284c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: j */
    public final void mo4184j() {
        m7973x();
        ObjectAnimator objectAnimator = this.f13284c;
        cd1 cd1Var = this.f13287f;
        objectAnimator.setDuration((long) (cd1Var.f14960n * 1800.0f));
        this.f13285d.setDuration((long) (cd1Var.f14960n * 1800.0f));
        m7974y();
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: m */
    public final void mo4185m(C0985wg c0985wg) {
        this.f13291p = c0985wg;
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: n */
    public final void mo4186n() {
        ObjectAnimator objectAnimator = this.f13285d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        mo4183c();
        if (((a51) this.f10621a).isVisible()) {
            this.f13285d.setFloatValues(this.f13290o, 1.0f);
            this.f13285d.setDuration((long) ((1.0f - this.f13290o) * 1800.0f));
            this.f13285d.start();
        }
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: p */
    public final void mo4187p() {
        m7973x();
        m7974y();
        this.f13284c.start();
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: q */
    public final void mo4188q() {
        this.f13291p = null;
    }

    /* JADX INFO: renamed from: x */
    public final void m7973x() {
        ObjectAnimator objectAnimator = this.f13284c;
        cd1 cd1Var = this.f13287f;
        C0282dn c0282dn = f13283s;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, c0282dn, 0.0f, 1.0f);
            this.f13284c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (cd1Var.f14960n * 1800.0f));
            this.f13284c.setInterpolator(null);
            this.f13284c.setRepeatCount(-1);
            this.f13284c.addListener(new uc1(this, 0));
        }
        if (this.f13285d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, c0282dn, 1.0f);
            this.f13285d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (cd1Var.f14960n * 1800.0f));
            this.f13285d.setInterpolator(null);
            this.f13285d.addListener(new uc1(this, 1));
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m7974y() {
        this.f13288m = 0;
        ArrayList arrayList = (ArrayList) this.f10622b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sc0) obj).f11900c = this.f13287f.f14951e[0];
        }
    }
}

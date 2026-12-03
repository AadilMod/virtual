package p000;

import android.animation.ObjectAnimator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class tc1 extends AbstractC0746q1 {

    /* JADX INFO: renamed from: o */
    public static final C0282dn f12334o = new C0282dn(10, Float.class, "animationFraction");

    /* JADX INFO: renamed from: c */
    public ObjectAnimator f12335c;

    /* JADX INFO: renamed from: d */
    public final jj0 f12336d;

    /* JADX INFO: renamed from: e */
    public final cd1 f12337e;

    /* JADX INFO: renamed from: f */
    public int f12338f;

    /* JADX INFO: renamed from: m */
    public boolean f12339m;

    /* JADX INFO: renamed from: n */
    public float f12340n;

    public tc1(cd1 cd1Var) {
        super(3);
        this.f12338f = 1;
        this.f12337e = cd1Var;
        this.f12336d = new jj0(1);
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: c */
    public final void mo4183c() {
        ObjectAnimator objectAnimator = this.f12335c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: j */
    public final void mo4184j() {
        m7493x();
        this.f12335c.setDuration((long) (this.f12337e.f14960n * 333.0f));
        m7494y();
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: p */
    public final void mo4187p() {
        m7493x();
        m7494y();
        this.f12335c.start();
    }

    /* JADX INFO: renamed from: x */
    public final void m7493x() {
        if (this.f12335c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f12334o, 0.0f, 1.0f);
            this.f12335c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f12337e.f14960n * 333.0f));
            this.f12335c.setInterpolator(null);
            this.f12335c.setRepeatCount(-1);
            this.f12335c.addListener(new C0056b3(this, 5));
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m7494y() {
        this.f12339m = true;
        this.f12338f = 1;
        ArrayList arrayList = (ArrayList) this.f10622b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sc0 sc0Var = (sc0) obj;
            cd1 cd1Var = this.f12337e;
            sc0Var.f11900c = cd1Var.f14951e[0];
            sc0Var.f11901d = cd1Var.f14955i / 2;
        }
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: n */
    public final void mo4186n() {
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: q */
    public final void mo4188q() {
    }

    @Override // p000.AbstractC0746q1
    /* JADX INFO: renamed from: m */
    public final void mo4185m(C0985wg c0985wg) {
    }
}

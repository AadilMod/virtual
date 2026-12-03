package p000;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class hz2 implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ iz2 f5298a;

    public hz2(iz2 iz2Var) {
        this.f5298a = iz2Var;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return this.f5298a.f5900u.getInterpolation(f);
    }
}

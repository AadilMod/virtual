package p000;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class c23 {

    /* JADX INFO: renamed from: a */
    public final int f1538a;

    /* JADX INFO: renamed from: b */
    public float f1539b;

    /* JADX INFO: renamed from: c */
    public final Interpolator f1540c;

    /* JADX INFO: renamed from: d */
    public final long f1541d;

    public c23(int i, Interpolator interpolator, long j) {
        this.f1538a = i;
        this.f1540c = interpolator;
        this.f1541d = j;
    }

    /* JADX INFO: renamed from: a */
    public float mo883a() {
        return 1.0f;
    }

    /* JADX INFO: renamed from: b */
    public long mo884b() {
        return this.f1541d;
    }

    /* JADX INFO: renamed from: c */
    public float mo885c() {
        float f = this.f1539b;
        Interpolator interpolator = this.f1540c;
        return interpolator != null ? interpolator.getInterpolation(f) : f;
    }

    /* JADX INFO: renamed from: d */
    public int mo886d() {
        return this.f1538a;
    }

    /* JADX INFO: renamed from: e */
    public void mo887e(float f) {
        this.f1539b = f;
    }
}

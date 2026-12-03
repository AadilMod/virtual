package p000;

import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class b23 extends c23 {

    /* JADX INFO: renamed from: e */
    public final WindowInsetsAnimation f1124e;

    public b23(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f1124e = windowInsetsAnimation;
    }

    @Override // p000.c23
    /* JADX INFO: renamed from: a */
    public final float mo883a() {
        return this.f1124e.getAlpha();
    }

    @Override // p000.c23
    /* JADX INFO: renamed from: b */
    public final long mo884b() {
        return this.f1124e.getDurationMillis();
    }

    @Override // p000.c23
    /* JADX INFO: renamed from: c */
    public final float mo885c() {
        return this.f1124e.getInterpolatedFraction();
    }

    @Override // p000.c23
    /* JADX INFO: renamed from: d */
    public final int mo886d() {
        return this.f1124e.getTypeMask();
    }

    @Override // p000.c23
    /* JADX INFO: renamed from: e */
    public final void mo887e(float f) {
        this.f1124e.setFraction(f);
    }
}

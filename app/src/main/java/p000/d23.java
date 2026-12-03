package p000;

import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class d23 {

    /* JADX INFO: renamed from: a */
    public c23 f2835a;

    public d23(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f2835a = new b23(AbstractC0055b2.m858i(i, interpolator, j));
        } else {
            this.f2835a = new y13(i, interpolator, j);
        }
    }
}

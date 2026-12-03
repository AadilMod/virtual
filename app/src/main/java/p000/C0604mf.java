package p000;

import android.os.Build;
import android.window.BackEvent;

/* JADX INFO: renamed from: mf */
/* JADX INFO: loaded from: classes.dex */
public final class C0604mf {

    /* JADX INFO: renamed from: a */
    public final float f7748a;

    /* JADX INFO: renamed from: b */
    public final float f7749b;

    /* JADX INFO: renamed from: c */
    public final float f7750c;

    /* JADX INFO: renamed from: d */
    public final int f7751d;

    /* JADX INFO: renamed from: e */
    public final long f7752e;

    public C0604mf(BackEvent backEvent) {
        backEvent.getClass();
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        float progress = backEvent.getProgress();
        int swipeEdge = backEvent.getSwipeEdge();
        long frameTimeMillis = Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L;
        this.f7748a = touchX;
        this.f7749b = touchY;
        this.f7750c = progress;
        this.f7751d = swipeEdge;
        this.f7752e = frameTimeMillis;
    }

    public final String toString() {
        return "BackEventCompat(touchX=" + this.f7748a + ", touchY=" + this.f7749b + ", progress=" + this.f7750c + ", swipeEdge=" + this.f7751d + ", frameTimeMillis=" + this.f7752e + ')';
    }
}

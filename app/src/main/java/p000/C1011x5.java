package p000;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: x5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1011x5 implements Drawable.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0007a6 f14242a;

    public C1011x5(C0007a6 c0007a6) {
        this.f14242a = c0007a6;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.f14242a.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        this.f14242a.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.f14242a.unscheduleSelf(runnable);
    }
}

package p000;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: t5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0863t5 extends Animatable2.AnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0985wg f12251a;

    public C0863t5(C0985wg c0985wg) {
        this.f12251a = c0985wg;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        this.f12251a.m8258a(drawable);
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        this.f12251a.m8259b(drawable);
    }
}

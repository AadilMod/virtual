package p000;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public final class mu1 {

    /* JADX INFO: renamed from: a */
    public final Runnable f8055a;

    /* JADX INFO: renamed from: b */
    public final io2 f8056b = new io2(new C0331f(this, 9));

    public mu1(Runnable runnable) {
        this.f8055a = runnable;
    }

    /* JADX INFO: renamed from: a */
    public final ku1 m5468a() {
        return (ku1) this.f8056b.m4182a();
    }

    /* JADX INFO: renamed from: b */
    public final void m5469b(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        m5468a().f6955c.m4063h(new fu1(onBackInvokedDispatcher, 0), 1);
        m5468a().f6955c.m4063h(new fu1(onBackInvokedDispatcher, 1000000), 0);
    }
}

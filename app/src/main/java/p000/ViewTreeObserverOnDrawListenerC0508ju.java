package p000;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ju */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC0508ju implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* JADX INFO: renamed from: a */
    public final long f6405a = SystemClock.uptimeMillis() + 10000;

    /* JADX INFO: renamed from: b */
    public Runnable f6406b;

    /* JADX INFO: renamed from: c */
    public boolean f6407c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ks0 f6408d;

    public ViewTreeObserverOnDrawListenerC0508ju(ks0 ks0Var) {
        this.f6408d = ks0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4586a(View view) {
        if (this.f6407c) {
            return;
        }
        this.f6407c = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.f6406b = runnable;
        View decorView = this.f6408d.getWindow().getDecorView();
        decorView.getClass();
        if (!this.f6407c) {
            decorView.postOnAnimation(new RunnableC0590m1(this, 10));
        } else if (mb1.m5298b(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.f6406b;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f6405a) {
                this.f6407c = false;
                this.f6408d.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f6406b = null;
        qt0 qt0Var = (qt0) this.f6408d.f8041m.m4182a();
        synchronized (qt0Var.f11126b) {
            z = qt0Var.f11127c;
        }
        if (z) {
            this.f6407c = false;
            this.f6408d.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6408d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}

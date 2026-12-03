package p000;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.view.ViewTreeObserver;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class bn0 extends m10 {

    /* JADX INFO: renamed from: d */
    public ImageView f1352d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC0071bi f1353e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Activity f1354f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f1355m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ dn0 f1356n;

    public bn0(dn0 dn0Var, AbstractC0071bi abstractC0071bi, Activity activity, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.f1356n = dn0Var;
        this.f1353e = abstractC0071bi;
        this.f1354f = activity;
        this.f1355m = onGlobalLayoutListener;
    }

    @Override // p000.m10, p000.dp2
    /* JADX INFO: renamed from: b */
    public final void mo1112b(Drawable drawable) {
        yx0.m8972m();
        ImageView imageView = this.f1352d;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
        new Exception("Image loading failed!");
        yx0.m8973n("Image download failure ");
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.f1355m;
        if (onGlobalLayoutListener != null) {
            this.f1353e.mo1051c().getViewTreeObserver().removeGlobalOnLayoutListener(onGlobalLayoutListener);
        }
        dn0 dn0Var = this.f1356n;
        wz1 wz1Var = dn0Var.f3053d;
        CountDownTimer countDownTimer = (CountDownTimer) wz1Var.f14159b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            wz1Var.f14159b = null;
        }
        wz1 wz1Var2 = dn0Var.f3054e;
        CountDownTimer countDownTimer2 = (CountDownTimer) wz1Var2.f14159b;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
            wz1Var2.f14159b = null;
        }
        dn0Var.f3059p = null;
        dn0Var.f3060q = null;
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: h */
    public final void mo1113h(Drawable drawable) {
        yx0.m8972m();
        ImageView imageView = this.f1352d;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
        m1115l();
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: i */
    public final void mo1114i(Object obj) {
        Drawable drawable = (Drawable) obj;
        yx0.m8972m();
        ImageView imageView = this.f1352d;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
        m1115l();
    }

    /* JADX INFO: renamed from: l */
    public final void m1115l() {
        AbstractC0071bi abstractC0071bi = this.f1353e;
        if (!abstractC0071bi.mo1049a().f7626i.booleanValue()) {
            abstractC0071bi.mo1052d().setOnTouchListener(new an0(this, 0));
        }
        dn0 dn0Var = this.f1356n;
        wz1 wz1Var = dn0Var.f3053d;
        my0 my0Var = new my0(this, 16);
        wz1Var.getClass();
        wz1Var.f14159b = new g72(5000L, my0Var).start();
        if (abstractC0071bi.mo1049a().f7628k.booleanValue()) {
            wz1 wz1Var2 = dn0Var.f3054e;
            w73 w73Var = new w73(this);
            wz1Var2.getClass();
            wz1Var2.f14159b = new g72(20000L, w73Var).start();
        }
        this.f1354f.runOnUiThread(new RunnableC0479j1(this, 12));
    }
}

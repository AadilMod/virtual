package p000;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: bh */
/* JADX INFO: loaded from: classes.dex */
public final class C0070bh implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1288a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0459ih f1289b;

    public /* synthetic */ C0070bh(AbstractC0459ih abstractC0459ih, int i) {
        this.f1288a = i;
        this.f1289b = abstractC0459ih;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f1288a;
        AbstractC0459ih abstractC0459ih = this.f1289b;
        switch (i) {
            case 0:
                abstractC0459ih.f5544i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                AbstractC0423hh abstractC0423hh = abstractC0459ih.f5544i;
                abstractC0423hh.setScaleX(fFloatValue);
                abstractC0423hh.setScaleY(fFloatValue);
                break;
            case 2:
                abstractC0459ih.f5544i.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            default:
                abstractC0459ih.f5544i.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}

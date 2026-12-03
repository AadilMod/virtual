package p000;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import java.util.List;

/* JADX INFO: renamed from: ch */
/* JADX INFO: loaded from: classes.dex */
public final class C0106ch implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1700a;

    public /* synthetic */ C0106ch(int i) {
        this.f1700a = i;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        switch (this.f1700a) {
            case 0:
                int i = message.what;
                if (i == 0) {
                    AbstractC0459ih abstractC0459ih = (AbstractC0459ih) message.obj;
                    AbstractC0423hh abstractC0423hh = abstractC0459ih.f5544i;
                    if (abstractC0423hh.getParent() == null) {
                        ViewGroup.LayoutParams layoutParams = abstractC0423hh.getLayoutParams();
                        if (layoutParams instanceof C0853sx) {
                            C0853sx c0853sx = (C0853sx) layoutParams;
                            BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                            ja2 ja2Var = baseTransientBottomBar$Behavior.f2155i;
                            ja2Var.getClass();
                            ja2Var.f6097b = abstractC0459ih.f5555t;
                            baseTransientBottomBar$Behavior.f1993b = new w73(abstractC0459ih);
                            AbstractC0741px abstractC0741px = c0853sx.f12136a;
                            if (abstractC0741px != baseTransientBottomBar$Behavior) {
                                if (abstractC0741px != null) {
                                    abstractC0741px.mo1564i();
                                }
                                c0853sx.f12136a = baseTransientBottomBar$Behavior;
                                c0853sx.f12137b = true;
                            }
                            c0853sx.f12142g = 80;
                        }
                        ViewGroup viewGroup = abstractC0459ih.f5542g;
                        abstractC0423hh.f4978q = true;
                        viewGroup.addView(abstractC0423hh);
                        abstractC0423hh.f4978q = false;
                        abstractC0459ih.m4103e();
                        abstractC0423hh.setVisibility(4);
                    }
                    if (abstractC0423hh.isLaidOut()) {
                        abstractC0459ih.m4102d();
                        return true;
                    }
                    abstractC0459ih.f5553r = true;
                    return true;
                }
                if (i != 1) {
                    return false;
                }
                AbstractC0459ih abstractC0459ih2 = (AbstractC0459ih) message.obj;
                int i2 = message.arg1;
                AbstractC0423hh abstractC0423hh2 = abstractC0459ih2.f5544i;
                AccessibilityManager accessibilityManager = abstractC0459ih2.f5554s;
                if ((accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) || abstractC0423hh2.getVisibility() != 0) {
                    abstractC0459ih2.m4100b();
                    return true;
                }
                if (abstractC0423hh2.getAnimationMode() == 1) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setInterpolator(abstractC0459ih2.f5539d);
                    valueAnimatorOfFloat.addUpdateListener(new C0070bh(abstractC0459ih2, 0));
                    valueAnimatorOfFloat.setDuration(abstractC0459ih2.f5537b);
                    valueAnimatorOfFloat.addListener(new C0018ah(abstractC0459ih2, i2, 0));
                    valueAnimatorOfFloat.start();
                    return true;
                }
                ValueAnimator valueAnimator = new ValueAnimator();
                AbstractC0423hh abstractC0423hh3 = abstractC0459ih2.f5544i;
                int height = abstractC0423hh3.getHeight();
                ViewGroup.LayoutParams layoutParams2 = abstractC0423hh3.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    height += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                }
                valueAnimator.setIntValues(0, height);
                valueAnimator.setInterpolator(abstractC0459ih2.f5540e);
                valueAnimator.setDuration(abstractC0459ih2.f5538c);
                valueAnimator.addListener(new C0018ah(abstractC0459ih2, i2, 2));
                valueAnimator.addUpdateListener(new C0070bh(abstractC0459ih2, 3));
                valueAnimator.start();
                return true;
            default:
                if (message.what != 1) {
                    return false;
                }
                ((j82) message.obj).mo3710e();
                return true;
        }
    }
}

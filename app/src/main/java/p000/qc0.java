package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class qc0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10844a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ rc0 f10845b;

    public /* synthetic */ qc0(rc0 rc0Var, int i) {
        this.f10844a = i;
        this.f10845b = rc0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f10844a) {
            case 1:
                super.onAnimationEnd(animator);
                rc0 rc0Var = this.f10845b;
                super/*android.graphics.drawable.Drawable*/.setVisible(false, false);
                ArrayList arrayList = rc0Var.f11454m;
                if (arrayList != null && !rc0Var.f11455n) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((C0985wg) obj).m8258a(rc0Var);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f10844a) {
            case 0:
                super.onAnimationStart(animator);
                rc0 rc0Var = this.f10845b;
                ArrayList arrayList = rc0Var.f11454m;
                if (arrayList != null && !rc0Var.f11455n) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((C0985wg) obj).m8259b(rc0Var);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}

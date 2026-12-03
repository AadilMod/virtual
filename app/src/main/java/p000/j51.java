package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class j51 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6018a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TextView f6019b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f6020c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ TextView f6021d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ k51 f6022e;

    public j51(k51 k51Var, int i, TextView textView, int i2, TextView textView2) {
        this.f6022e = k51Var;
        this.f6018a = i;
        this.f6019b = textView;
        this.f6020c = i2;
        this.f6021d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C0098c9 c0098c9;
        int i = this.f6018a;
        k51 k51Var = this.f6022e;
        k51Var.f6587n = i;
        k51Var.f6585l = null;
        TextView textView = this.f6019b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f6020c == 1 && (c0098c9 = k51Var.f6591r) != null) {
                c0098c9.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f6021d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f6021d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}

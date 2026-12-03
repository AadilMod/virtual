package p000;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class qs0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11117a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11118b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f11119c;

    public qs0(rs0 rs0Var, ht0 ht0Var) {
        this.f11119c = rs0Var;
        this.f11118b = ht0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.f11117a;
        Object obj = this.f11119c;
        Object obj2 = this.f11118b;
        switch (i) {
            case 0:
                ht0 ht0Var = (ht0) obj2;
                hs0 hs0Var = ht0Var.f5218c;
                ht0Var.m3875k();
                z50.m9069f((ViewGroup) hs0Var.f5168N.getParent(), ((rs0) obj).f11662a).m9074e();
                break;
            default:
                ((ViewGroup) obj2).addView((jo2) obj, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f11117a) {
            case 0:
                break;
            default:
                ((ViewGroup) this.f11118b).addView((jo2) this.f11119c, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    public qs0(ViewGroup viewGroup, jo2 jo2Var) {
        this.f11118b = viewGroup;
        this.f11119c = jo2Var;
    }

    /* JADX INFO: renamed from: a */
    private final void m6839a(View view) {
    }
}

package p000;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class ym0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15027a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f15028b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15029c;

    public ym0(rr2 rr2Var) {
        this.f15029c = rr2Var;
        Context context = rr2Var.f11647a.getContext();
        CharSequence charSequence = rr2Var.f11654h;
        C0409h3 c0409h3 = new C0409h3();
        c0409h3.f4797e = 4096;
        c0409h3.f4799m = 4096;
        c0409h3.f4804r = null;
        c0409h3.f4805s = null;
        c0409h3.f4806t = false;
        c0409h3.f4807u = false;
        c0409h3.f4808v = 16;
        c0409h3.f4801o = context;
        c0409h3.f4793a = charSequence;
        this.f15028b = c0409h3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f15027a;
        Object obj = this.f15028b;
        Object obj2 = this.f15029c;
        switch (i) {
            case 0:
                dn0 dn0Var = (dn0) obj2;
                gn0 gn0Var = dn0Var.f3060q;
                if (gn0Var != null) {
                    ((na0) gn0Var).m5592i(en0.f3578c);
                }
                yx0.m8972m();
                dn0Var.m2286c((Activity) obj);
                dn0Var.f3059p = null;
                dn0Var.f3060q = null;
                break;
            default:
                rr2 rr2Var = (rr2) obj2;
                Window.Callback callback = rr2Var.f11657k;
                if (callback != null && rr2Var.f11658l) {
                    callback.onMenuItemSelected(0, (C0409h3) obj);
                    break;
                }
                break;
        }
    }

    public ym0(dn0 dn0Var, Activity activity) {
        this.f15029c = dn0Var;
        this.f15028b = activity;
    }
}

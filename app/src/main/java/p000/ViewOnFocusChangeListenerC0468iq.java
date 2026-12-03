package p000;

import android.view.View;

/* JADX INFO: renamed from: iq */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC0468iq implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5725a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ag0 f5726b;

    public /* synthetic */ ViewOnFocusChangeListenerC0468iq(ag0 ag0Var, int i) {
        this.f5725a = i;
        this.f5726b = ag0Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.f5725a;
        ag0 ag0Var = this.f5726b;
        switch (i) {
            case 0:
                C0578lq c0578lq = (C0578lq) ag0Var;
                c0578lq.m5124s(c0578lq.m5125t());
                break;
            default:
                ed0 ed0Var = (ed0) ag0Var;
                ed0Var.f3435l = z;
                ed0Var.m198p();
                if (!z) {
                    ed0Var.m2650s(false);
                    ed0Var.f3436m = false;
                }
                break;
        }
    }
}

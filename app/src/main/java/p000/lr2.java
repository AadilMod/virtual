package p000;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lr2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7422a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Toolbar f7423b;

    public /* synthetic */ lr2(Toolbar toolbar, int i) {
        this.f7422a = i;
        this.f7423b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f7422a;
        Toolbar toolbar = this.f7423b;
        switch (i) {
            case 0:
                mr2 mr2Var = toolbar.f563R;
                hl1 hl1Var = mr2Var == null ? null : mr2Var.f7997b;
                if (hl1Var != null) {
                    hl1Var.collapseActionView();
                }
                break;
            default:
                toolbar.m353m();
                break;
        }
    }
}

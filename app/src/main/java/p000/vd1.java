package p000;

/* JADX INFO: loaded from: classes.dex */
public final class vd1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13312a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yd1 f13313b;

    public /* synthetic */ vd1(yd1 yd1Var, int i) {
        this.f13312a = i;
        this.f13313b = yd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13312a;
        yd1 yd1Var = this.f13313b;
        switch (i) {
            case 0:
                yc0 yc0Var = yd1Var.f14895c;
                if (yc0Var != null) {
                    yc0Var.setListSelectionHidden(true);
                    yc0Var.requestLayout();
                }
                break;
            default:
                yc0 yc0Var2 = yd1Var.f14895c;
                if (yc0Var2 != null && yc0Var2.isAttachedToWindow() && yd1Var.f14895c.getCount() > yd1Var.f14895c.getChildCount() && yd1Var.f14895c.getChildCount() <= yd1Var.f14905s) {
                    yd1Var.f14892F.setInputMethodMode(2);
                    yd1Var.mo5360c();
                    break;
                }
                break;
        }
    }
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public final class u53 implements InterfaceC0798rf {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12654a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12655b;

    public /* synthetic */ u53(Object obj, int i) {
        this.f12654a = i;
        this.f12655b = obj;
    }

    @Override // p000.InterfaceC0798rf
    /* JADX INFO: renamed from: a */
    public final void mo3095a(boolean z) {
        switch (this.f12654a) {
            case 0:
                Boolean boolValueOf = Boolean.valueOf(z);
                az0 az0Var = (az0) this.f12655b;
                az0Var.f1063m.sendMessage(az0Var.f1063m.obtainMessage(1, boolValueOf));
                break;
            default:
                og3 og3Var = (og3) this.f12655b;
                if (!z) {
                    og3Var.f9037c = false;
                    if (og3Var.f9035a > 0 && !og3Var.f9037c) {
                        og3Var.f9036b.m7531a();
                        break;
                    }
                } else {
                    og3Var.f9037c = true;
                    te3 te3Var = og3Var.f9036b;
                    te3Var.f12365d.removeCallbacks(te3Var.f12366e);
                    break;
                }
                break;
        }
    }
}

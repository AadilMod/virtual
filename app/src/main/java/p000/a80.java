package p000;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a80 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f99a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ks0 f100b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ y90 f101c;

    public /* synthetic */ a80(ks0 ks0Var, y90 y90Var, int i) {
        this.f99a = i;
        this.f100b = ks0Var;
        this.f101c = y90Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f99a;
        y90 y90Var = this.f101c;
        switch (i) {
            case 0:
                String str = (String) y90Var.f14798e;
                if (str == null) {
                    str = "The offset tester is not published yet.";
                }
                ae0.m158j(this.f100b, "error_outline", "Couldn't prepare the offset tester", str, null, null, null, "Close", null, null, null, 16240);
                break;
            default:
                ae0.m158j(this.f100b, "error_outline", "Couldn't prepare the mod", (String) y90Var.f14798e, null, null, null, "Close", null, null, null, 16240);
                break;
        }
    }
}

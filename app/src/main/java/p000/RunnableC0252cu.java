package p000;

/* JADX INFO: renamed from: cu */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0252cu implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2566a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ks0 f2567b;

    public /* synthetic */ RunnableC0252cu(ks0 ks0Var, int i) {
        this.f2566a = i;
        this.f2567b = ks0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2566a;
        ks0 ks0Var = this.f2567b;
        switch (i) {
            case 0:
                AbstractActivityC0619mu.m5464j(ks0Var);
                break;
            case 1:
                ks0Var.invalidateOptionsMenu();
                break;
            default:
                ae0.m158j(this.f2567b, "error_outline", "Couldn't read your library", "The file was moved, deleted or is no longer shared with the app. Choose it again and launch.", null, null, null, "Close", null, null, null, 16240);
                break;
        }
    }
}

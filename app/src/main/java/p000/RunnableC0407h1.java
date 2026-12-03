package p000;

/* JADX INFO: renamed from: h1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0407h1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4773a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0709p1 f4774b;

    public /* synthetic */ RunnableC0407h1(AbstractC0709p1 abstractC0709p1, int i) {
        this.f4773a = i;
        this.f4774b = abstractC0709p1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4773a;
        AbstractC0709p1 abstractC0709p1 = this.f4774b;
        switch (i) {
            case 0:
                if (abstractC0709p1.m6377c()) {
                    abstractC0709p1.f10058h = lk2.f7322d;
                }
                break;
            default:
                lk2 lk2Var = abstractC0709p1.f10058h;
                iw2.m4271v(lk2Var == lk2.f7324f, "State should still be backoff but was %s", lk2Var);
                abstractC0709p1.f10058h = lk2.f7319a;
                abstractC0709p1.mo3968g();
                iw2.m4271v(abstractC0709p1.m6378d(), "Stream should have started", new Object[0]);
                break;
        }
    }
}

package p000;

/* JADX INFO: renamed from: hx */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0439hx implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5265a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC1074yv f5266b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f5267c;

    public /* synthetic */ RunnableC0439hx(InterfaceC1074yv interfaceC1074yv, String str, int i) {
        this.f5265a = i;
        this.f5266b = interfaceC1074yv;
        this.f5267c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5265a;
        String str = this.f5267c;
        InterfaceC1074yv interfaceC1074yv = this.f5266b;
        switch (i) {
            case 0:
                interfaceC1074yv.mo4427o(str);
                break;
            default:
                interfaceC1074yv.mo4432x(str);
                break;
        }
    }
}

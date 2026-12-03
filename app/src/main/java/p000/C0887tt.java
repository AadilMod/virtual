package p000;

/* JADX INFO: renamed from: tt */
/* JADX INFO: loaded from: classes.dex */
public final class C0887tt implements InterfaceC0659nx {

    /* JADX INFO: renamed from: b */
    public static final C0887tt f12520b = new C0887tt(0);

    /* JADX INFO: renamed from: c */
    public static final C0887tt f12521c = new C0887tt(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12522a;

    public /* synthetic */ C0887tt(int i) {
        this.f12522a = i;
    }

    @Override // p000.InterfaceC0659nx
    public final InterfaceC1113zx getContext() {
        switch (this.f12522a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return ef0.f3479a;
        }
    }

    @Override // p000.InterfaceC0659nx
    public final void resumeWith(Object obj) {
        switch (this.f12522a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public String toString() {
        switch (this.f12522a) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m7592a(Object obj) {
    }
}

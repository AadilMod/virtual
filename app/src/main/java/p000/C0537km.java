package p000;

/* JADX INFO: renamed from: km */
/* JADX INFO: loaded from: classes.dex */
public final class C0537km {

    /* JADX INFO: renamed from: a */
    public boolean f6841a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0500jm f6842b;

    /* JADX INFO: renamed from: c */
    public boolean f6843c;

    /* JADX INFO: renamed from: a */
    public final void m4800a(InterfaceC0500jm interfaceC0500jm) {
        synchronized (this) {
            while (this.f6843c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f6842b == interfaceC0500jm) {
                return;
            }
            this.f6842b = interfaceC0500jm;
            if (this.f6841a) {
                interfaceC0500jm.onCancel();
            }
        }
    }
}

package p000;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: renamed from: wu */
/* JADX INFO: loaded from: classes.dex */
public final class C0999wu extends wx0 {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f14091g;

    /* JADX INFO: renamed from: h */
    public final Object f14092h;

    public /* synthetic */ C0999wu(Object obj, int i) {
        this.f14091g = i;
        this.f14092h = obj;
    }

    @Override // p000.wx0
    /* JADX INFO: renamed from: H */
    public final void mo8347H(String str) {
        int i = this.f14091g;
        Object obj = this.f14092h;
        switch (i) {
            case 0:
                ((PrintStream) obj).println((Object) str);
                break;
            default:
                ((PrintWriter) obj).println((Object) str);
                break;
        }
    }
}

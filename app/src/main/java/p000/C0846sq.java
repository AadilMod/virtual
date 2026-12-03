package p000;

import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: renamed from: sq */
/* JADX INFO: loaded from: classes.dex */
public final class C0846sq extends AbstractRunnableC1091zb {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f12090c = 0;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ o51 f12091d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f12092e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0846sq(o51 o51Var, fn1 fn1Var) {
        super(((C0958vq) o51Var.f8861d).f13505e, 1);
        this.f12091d = o51Var;
        this.f12092e = fn1Var;
    }

    @Override // p000.AbstractRunnableC1091zb
    /* JADX INFO: renamed from: b */
    public final void mo5254b() {
        switch (this.f12090c) {
            case 0:
                o51 o51Var = this.f12091d;
                pw1.m6598c();
                try {
                    pw1.m6596a();
                    pw1.f10539a.getClass();
                    if (((ak2) o51Var.f8860c) == null) {
                        try {
                            ((ye3) o51Var.f8859b).mo5549u((fn1) this.f12092e);
                        } catch (Throwable th) {
                            ak2 ak2VarM242h = ak2.f301f.m241g(th).m242h("Failed to read headers");
                            o51Var.f8860c = ak2VarM242h;
                            ((C0958vq) o51Var.f8861d).f13509i.mo3070g(ak2VarM242h);
                        }
                        break;
                    }
                    pw1.f10539a.getClass();
                    return;
                } catch (Throwable th2) {
                    try {
                        pw1.f10539a.getClass();
                        break;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            default:
                pw1.m6598c();
                try {
                    pw1.m6596a();
                    g41 g41Var = pw1.f10539a;
                    g41Var.getClass();
                    m7344c();
                    g41Var.getClass();
                    return;
                } catch (Throwable th4) {
                    try {
                        pw1.f10539a.getClass();
                        break;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0033 */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m7344c() {
        ja2 ja2Var = (ja2) this.f12092e;
        o51 o51Var = this.f12091d;
        C0958vq c0958vq = (C0958vq) o51Var.f8861d;
        if (((ak2) o51Var.f8860c) != null) {
            Logger logger = x01.f14169a;
            while (true) {
                InputStream inputStreamM4420A = ja2Var.m4420A();
                if (inputStreamM4420A == null) {
                    return;
                } else {
                    x01.m8423b(inputStreamM4420A);
                }
            }
        } else {
            while (true) {
                InputStream inputStreamM4420A2 = ja2Var.m4420A();
                if (inputStreamM4420A2 == null) {
                    return;
                }
                try {
                    ((ye3) o51Var.f8859b).mo5550v(c0958vq.f13501a.m6513b(inputStreamM4420A2));
                    inputStreamM4420A2.close();
                } catch (Throwable th) {
                    x01.m8423b(inputStreamM4420A2);
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0846sq(o51 o51Var, ja2 ja2Var) {
        super(((C0958vq) o51Var.f8861d).f13505e, 1);
        this.f12091d = o51Var;
        this.f12092e = ja2Var;
    }
}

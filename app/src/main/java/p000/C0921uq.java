package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: uq */
/* JADX INFO: loaded from: classes.dex */
public final class C0921uq extends AbstractRunnableC1091zb {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f12922c = 1;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f12923d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0921uq(o51 o51Var) {
        super(((C0958vq) o51Var.f8861d).f13505e, 1);
        this.f12923d = o51Var;
    }

    @Override // p000.AbstractRunnableC1091zb
    /* JADX INFO: renamed from: b */
    public final void mo5254b() {
        List list;
        switch (this.f12922c) {
            case 0:
                o51 o51Var = (o51) this.f12923d;
                pw1.m6598c();
                try {
                    pw1.m6596a();
                    pw1.f10539a.getClass();
                    if (((ak2) o51Var.f8860c) == null) {
                        try {
                            ((ye3) o51Var.f8859b).mo5551w();
                        } catch (Throwable th) {
                            ak2 ak2VarM242h = ak2.f301f.m241g(th).m242h("Failed to call onReady.");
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
            case 1:
                ((mh1) this.f12923d).m5343h();
                return;
            default:
                n60 n60Var = (n60) this.f12923d;
                n60Var.getClass();
                List arrayList = new ArrayList();
                while (true) {
                    synchronized (n60Var) {
                        try {
                            if (n60Var.f8244m.isEmpty()) {
                                n60Var.f8244m = null;
                                n60Var.f8242k = true;
                                return;
                            } else {
                                list = n60Var.f8244m;
                                n60Var.f8244m = arrayList;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    list.clear();
                    arrayList = list;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0921uq(mh1 mh1Var, n60 n60Var) {
        super(mh1Var.f7796d, 1);
        this.f12923d = n60Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0921uq(mh1 mh1Var, C0548kx c0548kx) {
        super(c0548kx, 1);
        this.f12923d = mh1Var;
    }
}

package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class oz2 {

    /* JADX INFO: renamed from: a */
    public final pz2 f10037a = new pz2();

    /* JADX INFO: renamed from: a */
    public final void m6369a() {
        pz2 pz2Var = this.f10037a;
        if (pz2Var != null && !pz2Var.f10606d) {
            pz2Var.f10606d = true;
            synchronized (pz2Var.f10603a) {
                try {
                    Iterator it = pz2Var.f10604b.values().iterator();
                    while (it.hasNext()) {
                        pz2.m6615a((AutoCloseable) it.next());
                    }
                    Iterator it2 = pz2Var.f10605c.iterator();
                    while (it2.hasNext()) {
                        pz2.m6615a((AutoCloseable) it2.next());
                    }
                    pz2Var.f10605c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        mo2387b();
    }

    /* JADX INFO: renamed from: b */
    public void mo2387b() {
    }
}

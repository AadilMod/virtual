package p000;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: gw */
/* JADX INFO: loaded from: classes.dex */
public final class C0401gw implements qe2 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f4708a;

    public C0401gw(qe2 qe2Var) {
        this.f4708a = new AtomicReference(qe2Var);
    }

    @Override // p000.qe2
    public final Iterator iterator() {
        qe2 qe2Var = (qe2) this.f4708a.getAndSet(null);
        if (qe2Var != null) {
            return qe2Var.iterator();
        }
        C0933v1.m7860g("This sequence can be consumed only once.");
        return null;
    }
}

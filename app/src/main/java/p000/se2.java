package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class se2 extends te2 {
    /* JADX INFO: renamed from: W */
    public static qe2 m7264W(vt0 vt0Var, Object obj) {
        return obj == null ? kf0.f6759a : new f70(new C0331f(obj, 14), vt0Var, 2);
    }

    /* JADX INFO: renamed from: X */
    public static Object m7265X(qe2 qe2Var) {
        Iterator it = qe2Var.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: Y */
    public static List m7266Y(qe2 qe2Var) {
        qe2Var.getClass();
        Iterator it = qe2Var.iterator();
        if (!it.hasNext()) {
            return hf0.f4949a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC0694on.m6243i(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}

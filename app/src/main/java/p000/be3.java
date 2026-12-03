package p000;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class be3 {

    /* JADX INFO: renamed from: b */
    public static final be3 f1256b = new be3();

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f1257a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final fe3 m1030a(Class cls) {
        fe3 fe3VarM9115u;
        ConcurrentHashMap concurrentHashMap = this.f1257a;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (fe3) obj;
        }
        di1 di1Var = e20.f3298e;
        int i = dd3.f2952a;
        if (!qd3.class.isAssignableFrom(cls)) {
            pt1.m6581o("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            ee3 ee3Var = (ee3) qd3.m6734r(cls.asSubclass(qd3.class)).mo136p(3);
            if ((ee3Var.f3477d & 2) == 2) {
                fe3VarM9115u = new ae3(ee3Var.f3474a);
            } else {
                if (ee3Var.m2694a() - 1 == 1) {
                    di1Var = null;
                }
                fe3VarM9115u = zd3.m9115u(ee3Var, di1Var);
            }
            fe3 fe3Var = (fe3) concurrentHashMap.putIfAbsent(cls, fe3VarM9115u);
            return fe3Var != null ? fe3Var : fe3VarM9115u;
        } catch (Exception e) {
            C0933v1.m7863j("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }
}

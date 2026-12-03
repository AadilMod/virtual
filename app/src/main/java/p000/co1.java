package p000;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class co1 {

    /* JADX INFO: renamed from: b */
    public static final ArrayDeque f1778b = new ArrayDeque(0);

    /* JADX INFO: renamed from: a */
    public Object f1779a;

    /* JADX INFO: renamed from: a */
    public static co1 m1456a(Object obj) {
        co1 co1Var;
        ArrayDeque arrayDeque = f1778b;
        synchronized (arrayDeque) {
            co1Var = (co1) arrayDeque.poll();
        }
        if (co1Var == null) {
            co1Var = new co1();
        }
        co1Var.f1779a = obj;
        return co1Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof co1) && this.f1779a.equals(((co1) obj).f1779a);
    }

    public final int hashCode() {
        return this.f1779a.hashCode();
    }
}

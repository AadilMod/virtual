package p000;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class b41 implements Iterable {
    /* JADX INFO: renamed from: a */
    public abstract boolean mo907a(Object obj);

    /* JADX INFO: renamed from: d */
    public abstract Object mo908d(Comparable comparable);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b41)) {
            return false;
        }
        b41 b41Var = (b41) obj;
        if (!mo910q().equals(b41Var.mo910q()) || size() != b41Var.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = b41Var.iterator();
        while (it.hasNext()) {
            if (!((Map.Entry) it.next()).equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = mo910q().hashCode();
        Iterator it = iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    public abstract boolean isEmpty();

    /* JADX INFO: renamed from: p */
    public abstract Iterator mo909p();

    /* JADX INFO: renamed from: q */
    public abstract Comparator mo910q();

    /* JADX INFO: renamed from: s */
    public abstract Object mo911s();

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public abstract Object mo912t();

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        Iterator it = iterator();
        boolean z = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append("(");
            sb.append(entry.getKey());
            sb.append("=>");
            sb.append(entry.getValue());
            sb.append(")");
        }
        sb.append("};");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public abstract Object mo913u(Object obj);

    /* JADX INFO: renamed from: v */
    public abstract void mo914v(xk1 xk1Var);

    /* JADX INFO: renamed from: w */
    public abstract b41 mo915w(Object obj, Object obj2);

    /* JADX INFO: renamed from: x */
    public abstract Iterator mo916x(Object obj);

    /* JADX INFO: renamed from: y */
    public abstract b41 mo917y(Object obj);
}

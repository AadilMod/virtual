package p000;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class qb0 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final b41 f10828a;

    /* JADX INFO: renamed from: b */
    public final d41 f10829b;

    public qb0(b41 b41Var, d41 d41Var) {
        this.f10828a = b41Var;
        this.f10829b = d41Var;
    }

    /* JADX INFO: renamed from: a */
    public static qb0 m6720a(Comparator comparator) {
        return new qb0(fb0.f3858a, new d41(Collections.EMPTY_LIST, new pb0(comparator, 0)));
    }

    /* JADX INFO: renamed from: d */
    public final qb0 m6721d(jb0 jb0Var) {
        b41 b41Var = this.f10828a;
        kp1 kp1Var = (kp1) b41Var.mo908d(jb0Var);
        return kp1Var == null ? this : new qb0(b41Var.mo917y(jb0Var), this.f10829b.m2185q(kp1Var));
    }

    public final boolean equals(Object obj) {
        C0078bp c0078bp;
        if (this == obj) {
            return true;
        }
        if (obj == null || qb0.class != obj.getClass()) {
            return false;
        }
        qb0 qb0Var = (qb0) obj;
        if (this.f10828a.size() != qb0Var.f10828a.size()) {
            return false;
        }
        Iterator it = this.f10829b.iterator();
        Iterator it2 = qb0Var.f10829b.iterator();
        do {
            c0078bp = (C0078bp) it;
            if (!((Iterator) c0078bp.f1368b).hasNext()) {
                return true;
            }
        } while (((kp1) c0078bp.next()).equals((kp1) ((C0078bp) it2).next()));
        return false;
    }

    public final int hashCode() {
        Iterator it = this.f10829b.iterator();
        int iHashCode = 0;
        while (true) {
            C0078bp c0078bp = (C0078bp) it;
            if (!((Iterator) c0078bp.f1368b).hasNext()) {
                return iHashCode;
            }
            kp1 kp1Var = (kp1) c0078bp.next();
            iHashCode = kp1Var.f6894e.hashCode() + ((kp1Var.f6890a.f6106a.hashCode() + (iHashCode * 31)) * 31);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f10829b.iterator();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = this.f10829b.iterator();
        boolean z = true;
        while (true) {
            C0078bp c0078bp = (C0078bp) it;
            if (!((Iterator) c0078bp.f1368b).hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            kp1 kp1Var = (kp1) c0078bp.next();
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(kp1Var);
        }
    }
}

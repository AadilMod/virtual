package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f41 implements Iterable {

    /* JADX INFO: renamed from: c */
    public static final C1090za f3776c;

    /* JADX INFO: renamed from: d */
    public static final f41 f3777d;

    /* JADX INFO: renamed from: a */
    public final Object f3778a;

    /* JADX INFO: renamed from: b */
    public final b41 f3779b;

    static {
        C1090za c1090za = new C1090za(kj2.f6806b);
        f3776c = c1090za;
        f3777d = new f41(null, c1090za);
    }

    public f41(Object obj, b41 b41Var) {
        this.f3778a = obj;
        this.f3779b = b41Var;
    }

    /* JADX INFO: renamed from: a */
    public final iw1 m2974a(iw1 iw1Var, wy1 wy1Var) {
        iw1 iw1VarM2974a;
        Object obj = this.f3778a;
        if (obj != null && wy1Var.mo2725l(obj)) {
            return iw1.f5843d;
        }
        if (iw1Var.isEmpty()) {
            return null;
        }
        C1067yo c1067yoM4226v = iw1Var.m4226v();
        f41 f41Var = (f41) this.f3779b.mo908d(c1067yoM4226v);
        if (f41Var == null || (iw1VarM2974a = f41Var.m2974a(iw1Var.m4228y(), wy1Var)) == null) {
            return null;
        }
        return new iw1(c1067yoM4226v).m4222q(iw1VarM2974a);
    }

    /* JADX INFO: renamed from: d */
    public final Object m2975d(iw1 iw1Var, e41 e41Var, Object obj) {
        for (Map.Entry entry : this.f3779b) {
            obj = ((f41) entry.getValue()).m2975d(iw1Var.m4221d((C1067yo) entry.getKey()), e41Var, obj);
        }
        Object obj2 = this.f3778a;
        return obj2 != null ? e41Var.mo823w(iw1Var, obj2, obj) : obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f41.class != obj.getClass()) {
            return false;
        }
        f41 f41Var = (f41) obj;
        b41 b41Var = f41Var.f3779b;
        b41 b41Var2 = this.f3779b;
        if (b41Var2 == null ? b41Var != null : !b41Var2.equals(b41Var)) {
            return false;
        }
        Object obj2 = f41Var.f3778a;
        Object obj3 = this.f3778a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f3778a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        b41 b41Var = this.f3779b;
        return iHashCode + (b41Var != null ? b41Var.hashCode() : 0);
    }

    public final boolean isEmpty() {
        return this.f3778a == null && this.f3779b.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        m2975d(iw1.f5843d, new tf0(arrayList), null);
        return arrayList.iterator();
    }

    /* JADX INFO: renamed from: q */
    public final Object m2976q(iw1 iw1Var) {
        if (iw1Var.isEmpty()) {
            return this.f3778a;
        }
        f41 f41Var = (f41) this.f3779b.mo908d(iw1Var.m4226v());
        if (f41Var != null) {
            return f41Var.m2976q(iw1Var.m4228y());
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final f41 m2977s(C1067yo c1067yo) {
        f41 f41Var = (f41) this.f3779b.mo908d(c1067yo);
        return f41Var != null ? f41Var : f3777d;
    }

    /* JADX INFO: renamed from: t */
    public final f41 m2978t(iw1 iw1Var) {
        boolean zIsEmpty = iw1Var.isEmpty();
        b41 b41Var = this.f3779b;
        if (!zIsEmpty) {
            C1067yo c1067yoM4226v = iw1Var.m4226v();
            f41 f41Var = (f41) b41Var.mo908d(c1067yoM4226v);
            if (f41Var == null) {
                return this;
            }
            f41 f41VarM2978t = f41Var.m2978t(iw1Var.m4228y());
            b41 b41VarMo917y = f41VarM2978t.isEmpty() ? b41Var.mo917y(c1067yoM4226v) : b41Var.mo915w(c1067yoM4226v, f41VarM2978t);
            Object obj = this.f3778a;
            if (obj != null || !b41VarMo917y.isEmpty()) {
                return new f41(obj, b41VarMo917y);
            }
        } else if (!b41Var.isEmpty()) {
            return new f41(null, b41Var);
        }
        return f3777d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableTree { value=");
        sb.append(this.f3778a);
        sb.append(", children={");
        for (Map.Entry entry : this.f3779b) {
            sb.append(((C1067yo) entry.getKey()).f15063a);
            sb.append("=");
            sb.append(entry.getValue());
        }
        sb.append("} }");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final f41 m2979u(iw1 iw1Var, Object obj) {
        boolean zIsEmpty = iw1Var.isEmpty();
        b41 b41Var = this.f3779b;
        if (zIsEmpty) {
            return new f41(obj, b41Var);
        }
        C1067yo c1067yoM4226v = iw1Var.m4226v();
        f41 f41Var = (f41) b41Var.mo908d(c1067yoM4226v);
        if (f41Var == null) {
            f41Var = f3777d;
        }
        return new f41(this.f3778a, b41Var.mo915w(c1067yoM4226v, f41Var.m2979u(iw1Var.m4228y(), obj)));
    }

    /* JADX INFO: renamed from: v */
    public final f41 m2980v(iw1 iw1Var, f41 f41Var) {
        if (iw1Var.isEmpty()) {
            return f41Var;
        }
        C1067yo c1067yoM4226v = iw1Var.m4226v();
        b41 b41Var = this.f3779b;
        f41 f41Var2 = (f41) b41Var.mo908d(c1067yoM4226v);
        if (f41Var2 == null) {
            f41Var2 = f3777d;
        }
        f41 f41VarM2980v = f41Var2.m2980v(iw1Var.m4228y(), f41Var);
        return new f41(this.f3778a, f41VarM2980v.isEmpty() ? b41Var.mo917y(c1067yoM4226v) : b41Var.mo915w(c1067yoM4226v, f41VarM2980v));
    }

    /* JADX INFO: renamed from: w */
    public final f41 m2981w(iw1 iw1Var) {
        if (iw1Var.isEmpty()) {
            return this;
        }
        f41 f41Var = (f41) this.f3779b.mo908d(iw1Var.m4226v());
        return f41Var != null ? f41Var.m2981w(iw1Var.m4228y()) : f3777d;
    }

    public f41(Comparable comparable) {
        this(comparable, f3776c);
    }
}

package p000;

import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class jb0 implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final ib0 f6104b;

    /* JADX INFO: renamed from: c */
    public static final d41 f6105c;

    /* JADX INFO: renamed from: a */
    public final v82 f6106a;

    static {
        ib0 ib0Var = new ib0(0);
        f6104b = ib0Var;
        f6105c = new d41(Collections.EMPTY_LIST, ib0Var);
    }

    public jb0(v82 v82Var) {
        iw2.m4271v(m4437t(v82Var), "Not a document key path: %s", v82Var);
        this.f6106a = v82Var;
    }

    /* JADX INFO: renamed from: c */
    public static jb0 m4435c() {
        return new jb0(v82.m7941y(Collections.EMPTY_LIST));
    }

    /* JADX INFO: renamed from: d */
    public static jb0 m4436d(String str) {
        v82 v82VarM7942z = v82.m7942z(str);
        boolean z = false;
        if (v82VarM7942z.f11958a.size() > 4 && v82VarM7942z.m7282v(0).equals("projects") && v82VarM7942z.m7282v(2).equals("databases") && v82VarM7942z.m7282v(4).equals("documents")) {
            z = true;
        }
        iw2.m4271v(z, "Tried to parse an invalid key: %s", v82VarM7942z);
        return new jb0((v82) v82VarM7942z.m7283w());
    }

    /* JADX INFO: renamed from: t */
    public static boolean m4437t(v82 v82Var) {
        return v82Var.f11958a.size() % 2 == 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(jb0 jb0Var) {
        return this.f6106a.compareTo(jb0Var.f6106a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jb0.class != obj.getClass()) {
            return false;
        }
        return this.f6106a.equals(((jb0) obj).f6106a);
    }

    public final int hashCode() {
        return this.f6106a.hashCode();
    }

    /* JADX INFO: renamed from: q */
    public final String m4439q() {
        v82 v82Var = this.f6106a;
        return v82Var.m7282v(v82Var.f11958a.size() - 2);
    }

    /* JADX INFO: renamed from: s */
    public final v82 m4440s() {
        return (v82) this.f6106a.m7284x();
    }

    public final String toString() {
        return this.f6106a.mo5642q();
    }
}

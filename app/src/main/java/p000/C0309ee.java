package p000;

/* JADX INFO: renamed from: ee */
/* JADX INFO: loaded from: classes.dex */
public final class C0309ee implements Comparable {

    /* JADX INFO: renamed from: d */
    public static final C0309ee f3466d = new C0309ee(gi2.f4541b, jb0.m4435c(), -1);

    /* JADX INFO: renamed from: e */
    public static final ib0 f3467e = new ib0(3);

    /* JADX INFO: renamed from: a */
    public final gi2 f3468a;

    /* JADX INFO: renamed from: b */
    public final jb0 f3469b;

    /* JADX INFO: renamed from: c */
    public final int f3470c;

    public C0309ee(gi2 gi2Var, jb0 jb0Var, int i) {
        if (gi2Var == null) {
            C0933v1.m7865l("Null readTime");
            throw null;
        }
        this.f3468a = gi2Var;
        if (jb0Var == null) {
            C0933v1.m7865l("Null documentKey");
            throw null;
        }
        this.f3469b = jb0Var;
        this.f3470c = i;
    }

    /* JADX INFO: renamed from: c */
    public static C0309ee m2680c(kp1 kp1Var) {
        return new C0309ee(kp1Var.f6893d, kp1Var.f6890a, -1);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C0309ee c0309ee) {
        int iCompareTo = this.f3468a.compareTo(c0309ee.f3468a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = this.f3469b.compareTo(c0309ee.f3469b);
        return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(this.f3470c, c0309ee.f3470c);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0309ee) {
            C0309ee c0309ee = (C0309ee) obj;
            if (this.f3468a.equals(c0309ee.f3468a) && this.f3469b.equals(c0309ee.f3469b) && this.f3470c == c0309ee.f3470c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3470c ^ ((((this.f3468a.f4542a.hashCode() ^ 1000003) * 1000003) ^ this.f3469b.f6106a.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IndexOffset{readTime=");
        sb.append(this.f3468a);
        sb.append(", documentKey=");
        sb.append(this.f3469b);
        sb.append(", largestBatchId=");
        return li2.m5070k(sb, this.f3470c, "}");
    }
}

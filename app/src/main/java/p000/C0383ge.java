package p000;

/* JADX INFO: renamed from: ge */
/* JADX INFO: loaded from: classes.dex */
public final class C0383ge implements Comparable {

    /* JADX INFO: renamed from: a */
    public final nk0 f4452a;

    /* JADX INFO: renamed from: b */
    public final int f4453b;

    public C0383ge(int i, nk0 nk0Var) {
        if (nk0Var == null) {
            C0933v1.m7865l("Null fieldPath");
            throw null;
        }
        this.f4452a = nk0Var;
        if (i != 0) {
            this.f4453b = i;
        } else {
            C0933v1.m7865l("Null kind");
            throw null;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0383ge c0383ge = (C0383ge) obj;
        int iCompareTo = this.f4452a.compareTo(c0383ge.f4452a);
        return iCompareTo != 0 ? iCompareTo : li2.m5060a(this.f4453b, c0383ge.f4453b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0383ge)) {
            return false;
        }
        C0383ge c0383ge = (C0383ge) obj;
        return this.f4452a.equals(c0383ge.f4452a) && li2.m5061b(this.f4453b, c0383ge.f4453b);
    }

    public final int hashCode() {
        return li2.m5079t(this.f4453b) ^ ((this.f4452a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Segment{fieldPath=");
        sb.append(this.f4452a);
        sb.append(", kind=");
        int i = this.f4453b;
        if (i == 1) {
            str = "ASCENDING";
        } else if (i != 2) {
            str = i != 3 ? "null" : "CONTAINS";
        } else {
            str = "DESCENDING";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}

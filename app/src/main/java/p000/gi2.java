package p000;

/* JADX INFO: loaded from: classes.dex */
public final class gi2 implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final gi2 f4541b = new gi2(new fr2(0, 0));

    /* JADX INFO: renamed from: a */
    public final fr2 f4542a;

    public gi2(fr2 fr2Var) {
        this.f4542a = fr2Var;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(gi2 gi2Var) {
        return this.f4542a.compareTo(gi2Var.f4542a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof gi2) && this.f4542a.compareTo(((gi2) obj).f4542a) == 0;
    }

    public final int hashCode() {
        return this.f4542a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SnapshotVersion(seconds=");
        fr2 fr2Var = this.f4542a;
        sb.append(fr2Var.f4184a);
        sb.append(", nanos=");
        return li2.m5070k(sb, fr2Var.f4185b, ")");
    }
}

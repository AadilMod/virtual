package p000;

/* JADX INFO: loaded from: classes.dex */
public final class fi2 {

    /* JADX INFO: renamed from: a */
    public final boolean f3992a;

    /* JADX INFO: renamed from: b */
    public final boolean f3993b;

    public fi2(boolean z, boolean z2) {
        this.f3992a = z;
        this.f3993b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fi2)) {
            return false;
        }
        fi2 fi2Var = (fi2) obj;
        return this.f3992a == fi2Var.f3992a && this.f3993b == fi2Var.f3993b;
    }

    public final int hashCode() {
        return ((this.f3992a ? 1 : 0) * 31) + (this.f3993b ? 1 : 0);
    }

    public final String toString() {
        return "SnapshotMetadata{hasPendingWrites=" + this.f3992a + ", isFromCache=" + this.f3993b + '}';
    }
}

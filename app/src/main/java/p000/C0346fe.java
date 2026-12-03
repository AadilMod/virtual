package p000;

/* JADX INFO: renamed from: fe */
/* JADX INFO: loaded from: classes.dex */
public final class C0346fe {

    /* JADX INFO: renamed from: a */
    public final long f3900a;

    /* JADX INFO: renamed from: b */
    public final C0309ee f3901b;

    public C0346fe(long j, C0309ee c0309ee) {
        this.f3900a = j;
        if (c0309ee != null) {
            this.f3901b = c0309ee;
        } else {
            C0933v1.m7865l("Null offset");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0346fe) {
            C0346fe c0346fe = (C0346fe) obj;
            if (this.f3900a == c0346fe.f3900a && this.f3901b.equals(c0346fe.f3901b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f3900a;
        return this.f3901b.hashCode() ^ ((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "IndexState{sequenceNumber=" + this.f3900a + ", offset=" + this.f3901b + "}";
    }
}

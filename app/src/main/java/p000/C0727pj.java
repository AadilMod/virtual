package p000;

/* JADX INFO: renamed from: pj */
/* JADX INFO: loaded from: classes.dex */
public final class C0727pj {

    /* JADX INFO: renamed from: a */
    public final long f10352a;

    /* JADX INFO: renamed from: b */
    public final long f10353b;

    public C0727pj(long j, long j2) {
        if (j < 0 || j > 4294967295L) {
            throw new IllegalArgumentException("The field 'seconds' value (" + j + ") does not represent an unsigned 32-bit integer.");
        }
        if (j2 >= 0 && j2 <= 4294967295L) {
            this.f10352a = j;
            this.f10353b = j2;
        } else {
            throw new IllegalArgumentException("The field 'increment' value (" + j2 + ") does not represent an unsigned 32-bit integer.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0727pj)) {
            return false;
        }
        C0727pj c0727pj = (C0727pj) obj;
        return this.f10352a == c0727pj.f10352a && this.f10353b == c0727pj.f10353b;
    }

    public final int hashCode() {
        return (int) ((this.f10352a * 31) + this.f10353b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BsonTimestampValue{seconds=");
        sb.append(this.f10352a);
        sb.append(", increment=");
        return hl0.m3744i(sb, this.f10353b, "}");
    }
}

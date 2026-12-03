package p000;

/* JADX INFO: renamed from: af */
/* JADX INFO: loaded from: classes.dex */
public final class C0016af {

    /* JADX INFO: renamed from: a */
    public final long f227a;

    /* JADX INFO: renamed from: b */
    public final long f228b;

    /* JADX INFO: renamed from: c */
    public final long f229c;

    public C0016af(long j, long j2, long j3) {
        this.f227a = j;
        this.f228b = j2;
        this.f229c = j3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0016af) {
            C0016af c0016af = (C0016af) obj;
            if (this.f227a == c0016af.f227a && this.f228b == c0016af.f228b && this.f229c == c0016af.f229c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f227a;
        long j2 = this.f228b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f229c;
        return ((int) ((j3 >>> 32) ^ j3)) ^ i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StartupTime{epochMillis=");
        sb.append(this.f227a);
        sb.append(", elapsedRealtime=");
        sb.append(this.f228b);
        sb.append(", uptimeMillis=");
        return hl0.m3744i(sb, this.f229c, "}");
    }
}

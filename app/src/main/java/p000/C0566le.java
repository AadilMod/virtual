package p000;

/* JADX INFO: renamed from: le */
/* JADX INFO: loaded from: classes.dex */
public final class C0566le {

    /* JADX INFO: renamed from: a */
    public final String f7200a;

    /* JADX INFO: renamed from: b */
    public final long f7201b;

    /* JADX INFO: renamed from: c */
    public final long f7202c;

    public C0566le(String str, long j, long j2) {
        this.f7200a = str;
        this.f7201b = j;
        this.f7202c = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0566le) {
            C0566le c0566le = (C0566le) obj;
            if (this.f7200a.equals(c0566le.f7200a) && this.f7201b == c0566le.f7201b && this.f7202c == c0566le.f7202c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f7200a.hashCode() ^ 1000003) * 1000003;
        long j = this.f7201b;
        long j2 = this.f7202c;
        return ((int) (j2 ^ (j2 >>> 32))) ^ ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationTokenResult{token=");
        sb.append(this.f7200a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f7201b);
        sb.append(", tokenCreationTimestamp=");
        return hl0.m3744i(sb, this.f7202c, "}");
    }
}

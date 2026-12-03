package p000;

/* JADX INFO: renamed from: bf */
/* JADX INFO: loaded from: classes.dex */
public final class C0068bf {

    /* JADX INFO: renamed from: a */
    public final String f1258a;

    /* JADX INFO: renamed from: b */
    public final long f1259b;

    /* JADX INFO: renamed from: c */
    public final int f1260c;

    public C0068bf(String str, long j, int i) {
        this.f1258a = str;
        this.f1259b = j;
        this.f1260c = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0068bf)) {
            return false;
        }
        C0068bf c0068bf = (C0068bf) obj;
        String str = c0068bf.f1258a;
        String str2 = this.f1258a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.f1259b != c0068bf.f1259b) {
            return false;
        }
        int i = c0068bf.f1260c;
        int i2 = this.f1260c;
        if (i2 == 0) {
            return i == 0;
        }
        return li2.m5061b(i2, i);
    }

    public final int hashCode() {
        String str = this.f1258a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f1259b;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        int i2 = this.f1260c;
        return i ^ (i2 != 0 ? li2.m5079t(i2) : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TokenResult{token=");
        sb.append(this.f1258a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f1259b);
        sb.append(", responseCode=");
        int i = this.f1260c;
        if (i == 1) {
            str = "OK";
        } else if (i != 2) {
            str = i != 3 ? "null" : "AUTH_ERROR";
        } else {
            str = "BAD_CONFIG";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}

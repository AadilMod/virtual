package p000;

/* JADX INFO: renamed from: rd */
/* JADX INFO: loaded from: classes.dex */
public final class C0796rd {

    /* JADX INFO: renamed from: a */
    public final int f11474a;

    /* JADX INFO: renamed from: b */
    public final long f11475b;

    /* JADX INFO: renamed from: c */
    public final String f11476c;

    public C0796rd(String str, long j, int i) {
        if (i == 0) {
            C0933v1.m7865l("Null status");
            throw null;
        }
        this.f11474a = i;
        this.f11475b = j;
        this.f11476c = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0796rd)) {
            return false;
        }
        C0796rd c0796rd = (C0796rd) obj;
        if (!li2.m5061b(this.f11474a, c0796rd.f11474a) || this.f11475b != c0796rd.f11475b) {
            return false;
        }
        String str = c0796rd.f11476c;
        String str2 = this.f11476c;
        if (str2 == null) {
            return str == null;
        }
        return str2.equals(str);
    }

    public final int hashCode() {
        int iM5079t = (li2.m5079t(this.f11474a) ^ 1000003) * 1000003;
        long j = this.f11475b;
        int i = (iM5079t ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        String str = this.f11476c;
        return (str == null ? 0 : str.hashCode()) ^ i;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i = this.f11474a;
        if (i == 1) {
            str = "OK";
        } else if (i == 2) {
            str = "TRANSIENT_ERROR";
        } else if (i != 3) {
            str = i != 4 ? "null" : "INVALID_PAYLOAD";
        } else {
            str = "FATAL_ERROR";
        }
        sb.append(str);
        sb.append(", nextRequestWaitMillis=");
        sb.append(this.f11475b);
        sb.append(", updatedPseudonymousId=");
        return li2.m5071l(sb, this.f11476c, "}");
    }
}

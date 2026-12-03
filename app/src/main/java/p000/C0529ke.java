package p000;

/* JADX INFO: renamed from: ke */
/* JADX INFO: loaded from: classes.dex */
public final class C0529ke {

    /* JADX INFO: renamed from: a */
    public final String f6746a;

    /* JADX INFO: renamed from: b */
    public final String f6747b;

    /* JADX INFO: renamed from: c */
    public final String f6748c;

    /* JADX INFO: renamed from: d */
    public final C0068bf f6749d;

    /* JADX INFO: renamed from: e */
    public final int f6750e;

    public C0529ke(String str, String str2, String str3, C0068bf c0068bf, int i) {
        this.f6746a = str;
        this.f6747b = str2;
        this.f6748c = str3;
        this.f6749d = c0068bf;
        this.f6750e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0529ke)) {
            return false;
        }
        C0529ke c0529ke = (C0529ke) obj;
        String str = c0529ke.f6746a;
        String str2 = this.f6746a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = c0529ke.f6747b;
        String str4 = this.f6747b;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = c0529ke.f6748c;
        String str6 = this.f6748c;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        C0068bf c0068bf = c0529ke.f6749d;
        C0068bf c0068bf2 = this.f6749d;
        if (c0068bf2 == null) {
            if (c0068bf != null) {
                return false;
            }
        } else if (!c0068bf2.equals(c0068bf)) {
            return false;
        }
        int i = c0529ke.f6750e;
        int i2 = this.f6750e;
        if (i2 == 0) {
            return i == 0;
        }
        return li2.m5061b(i2, i);
    }

    public final int hashCode() {
        String str = this.f6746a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f6747b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f6748c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        C0068bf c0068bf = this.f6749d;
        int iHashCode4 = (iHashCode3 ^ (c0068bf == null ? 0 : c0068bf.hashCode())) * 1000003;
        int i = this.f6750e;
        return iHashCode4 ^ (i != 0 ? li2.m5079t(i) : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("InstallationResponse{uri=");
        sb.append(this.f6746a);
        sb.append(", fid=");
        sb.append(this.f6747b);
        sb.append(", refreshToken=");
        sb.append(this.f6748c);
        sb.append(", authToken=");
        sb.append(this.f6749d);
        sb.append(", responseCode=");
        int i = this.f6750e;
        if (i != 1) {
            str = i != 2 ? "null" : "BAD_CONFIG";
        } else {
            str = "OK";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}

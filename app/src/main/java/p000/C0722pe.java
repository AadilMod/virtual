package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: pe */
/* JADX INFO: loaded from: classes.dex */
public final class C0722pe extends qf1 {

    /* JADX INFO: renamed from: a */
    public final long f10286a;

    /* JADX INFO: renamed from: b */
    public final long f10287b;

    /* JADX INFO: renamed from: c */
    public final C0871td f10288c;

    /* JADX INFO: renamed from: d */
    public final Integer f10289d;

    /* JADX INFO: renamed from: e */
    public final String f10290e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f10291f;

    public C0722pe(long j, long j2, C0871td c0871td, Integer num, String str, ArrayList arrayList) {
        z12 z12Var = z12.f15214a;
        this.f10286a = j;
        this.f10287b = j2;
        this.f10288c = c0871td;
        this.f10289d = num;
        this.f10290e = str;
        this.f10291f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qf1)) {
            return false;
        }
        C0722pe c0722pe = (C0722pe) ((qf1) obj);
        if (this.f10286a != c0722pe.f10286a || this.f10287b != c0722pe.f10287b || !this.f10288c.equals(c0722pe.f10288c)) {
            return false;
        }
        Integer num = c0722pe.f10289d;
        Integer num2 = this.f10289d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str = c0722pe.f10290e;
        String str2 = this.f10290e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!this.f10291f.equals(c0722pe.f10291f)) {
            return false;
        }
        Object obj2 = z12.f15214a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        long j = this.f10286a;
        long j2 = this.f10287b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f10288c.hashCode()) * 1000003;
        Integer num = this.f10289d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f10290e;
        return ((this.f10291f.hashCode() ^ ((iHashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003)) * 1000003) ^ z12.f15214a.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f10286a + ", requestUptimeMs=" + this.f10287b + ", clientInfo=" + this.f10288c + ", logSource=" + this.f10289d + ", logSourceName=" + this.f10290e + ", logEvents=" + this.f10291f + ", qosTier=" + z12.f15214a + "}";
    }
}

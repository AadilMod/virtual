package p000;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: yd */
/* JADX INFO: loaded from: classes.dex */
public final class C1056yd {

    /* JADX INFO: renamed from: a */
    public final String f14873a;

    /* JADX INFO: renamed from: b */
    public final Integer f14874b;

    /* JADX INFO: renamed from: c */
    public final of0 f14875c;

    /* JADX INFO: renamed from: d */
    public final long f14876d;

    /* JADX INFO: renamed from: e */
    public final long f14877e;

    /* JADX INFO: renamed from: f */
    public final Map f14878f;

    /* JADX INFO: renamed from: g */
    public final Integer f14879g;

    /* JADX INFO: renamed from: h */
    public final String f14880h;

    /* JADX INFO: renamed from: i */
    public final byte[] f14881i;

    /* JADX INFO: renamed from: j */
    public final byte[] f14882j;

    /* JADX INFO: renamed from: k */
    public final List f14883k;

    /* JADX INFO: renamed from: l */
    public final String f14884l;

    public C1056yd(String str, Integer num, of0 of0Var, long j, long j2, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2, List list, String str3) {
        this.f14873a = str;
        this.f14874b = num;
        this.f14875c = of0Var;
        this.f14876d = j;
        this.f14877e = j2;
        this.f14878f = map;
        this.f14879g = num2;
        this.f14880h = str2;
        this.f14881i = bArr;
        this.f14882j = bArr2;
        this.f14883k = list;
        this.f14884l = str3;
    }

    /* JADX INFO: renamed from: a */
    public final String m8808a(String str) {
        String str2 = (String) this.f14878f.get(str);
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: b */
    public final int m8809b(String str) {
        String str2 = (String) this.f14878f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: c */
    public final C1019xd m8810c() {
        C1019xd c1019xd = new C1019xd();
        String str = this.f14873a;
        if (str == null) {
            C0933v1.m7865l("Null transportName");
            return null;
        }
        c1019xd.f14349b = str;
        c1019xd.f14352e = this.f14874b;
        c1019xd.f14353f = this.f14879g;
        c1019xd.f14350c = this.f14880h;
        c1019xd.f14357j = this.f14881i;
        c1019xd.f14358k = this.f14882j;
        c1019xd.f14359l = this.f14883k;
        c1019xd.f14351d = this.f14884l;
        of0 of0Var = this.f14875c;
        if (of0Var == null) {
            C0933v1.m7865l("Null encodedPayload");
            return null;
        }
        c1019xd.f14354g = of0Var;
        c1019xd.f14355h = Long.valueOf(this.f14876d);
        c1019xd.f14356i = Long.valueOf(this.f14877e);
        c1019xd.f14348a = new HashMap(this.f14878f);
        return c1019xd;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1056yd) {
            C1056yd c1056yd = (C1056yd) obj;
            if (this.f14873a.equals(c1056yd.f14873a)) {
                Integer num = c1056yd.f14874b;
                Integer num2 = this.f14874b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    if (this.f14875c.equals(c1056yd.f14875c) && this.f14876d == c1056yd.f14876d && this.f14877e == c1056yd.f14877e && this.f14878f.equals(c1056yd.f14878f)) {
                        Integer num3 = c1056yd.f14879g;
                        Integer num4 = this.f14879g;
                        if (num4 != null ? num4.equals(num3) : num3 == null) {
                            String str = c1056yd.f14880h;
                            String str2 = this.f14880h;
                            if (str2 != null ? str2.equals(str) : str == null) {
                                if (Arrays.equals(this.f14881i, c1056yd.f14881i) && Arrays.equals(this.f14882j, c1056yd.f14882j)) {
                                    List list = c1056yd.f14883k;
                                    List list2 = this.f14883k;
                                    if (list2 != null ? list2.equals(list) : list == null) {
                                        String str3 = c1056yd.f14884l;
                                        String str4 = this.f14884l;
                                        if (str4 != null ? str4.equals(str3) : str3 == null) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f14873a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f14874b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f14875c.hashCode()) * 1000003;
        long j = this.f14876d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f14877e;
        int iHashCode3 = (((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f14878f.hashCode()) * 1000003;
        Integer num2 = this.f14879g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f14880h;
        int iHashCode5 = (((((iHashCode4 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ Arrays.hashCode(this.f14881i)) * 1000003) ^ Arrays.hashCode(this.f14882j)) * 1000003;
        List list = this.f14883k;
        int iHashCode6 = (iHashCode5 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        String str2 = this.f14884l;
        return iHashCode6 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventInternal{transportName=");
        sb.append(this.f14873a);
        sb.append(", code=");
        sb.append(this.f14874b);
        sb.append(", encodedPayload=");
        sb.append(this.f14875c);
        sb.append(", eventMillis=");
        sb.append(this.f14876d);
        sb.append(", uptimeMillis=");
        sb.append(this.f14877e);
        sb.append(", autoMetadata=");
        sb.append(this.f14878f);
        sb.append(", productId=");
        sb.append(this.f14879g);
        sb.append(", pseudonymousId=");
        sb.append(this.f14880h);
        sb.append(", experimentIdsClear=");
        sb.append(Arrays.toString(this.f14881i));
        sb.append(", experimentIdsEncrypted=");
        sb.append(Arrays.toString(this.f14882j));
        sb.append(", experimentIdsEncryptedList=");
        sb.append(this.f14883k);
        sb.append(", pseudonymousIdUpdateReceiverClassName=");
        return li2.m5071l(sb, this.f14884l, "}");
    }
}

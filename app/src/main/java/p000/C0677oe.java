package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: oe */
/* JADX INFO: loaded from: classes.dex */
public final class C0677oe extends mf1 {

    /* JADX INFO: renamed from: a */
    public final long f8957a;

    /* JADX INFO: renamed from: b */
    public final Integer f8958b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1035xt f8959c;

    /* JADX INFO: renamed from: d */
    public final long f8960d;

    /* JADX INFO: renamed from: e */
    public final byte[] f8961e;

    /* JADX INFO: renamed from: f */
    public final String f8962f;

    /* JADX INFO: renamed from: g */
    public final long f8963g;

    /* JADX INFO: renamed from: h */
    public final gr1 f8964h;

    /* JADX INFO: renamed from: i */
    public final fi0 f8965i;

    public C0677oe(long j, Integer num, AbstractC1035xt abstractC1035xt, long j2, byte[] bArr, String str, long j3, gr1 gr1Var, fi0 fi0Var) {
        this.f8957a = j;
        this.f8958b = num;
        this.f8959c = abstractC1035xt;
        this.f8960d = j2;
        this.f8961e = bArr;
        this.f8962f = str;
        this.f8963g = j3;
        this.f8964h = gr1Var;
        this.f8965i = fi0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mf1) {
            mf1 mf1Var = (mf1) obj;
            C0677oe c0677oe = (C0677oe) mf1Var;
            if (this.f8957a == c0677oe.f8957a) {
                Integer num = c0677oe.f8958b;
                Integer num2 = this.f8958b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    AbstractC1035xt abstractC1035xt = c0677oe.f8959c;
                    AbstractC1035xt abstractC1035xt2 = this.f8959c;
                    if (abstractC1035xt2 != null ? abstractC1035xt2.equals(abstractC1035xt) : abstractC1035xt == null) {
                        if (this.f8960d == c0677oe.f8960d) {
                            if (Arrays.equals(this.f8961e, mf1Var instanceof C0677oe ? ((C0677oe) mf1Var).f8961e : c0677oe.f8961e)) {
                                String str = c0677oe.f8962f;
                                String str2 = this.f8962f;
                                if (str2 != null ? str2.equals(str) : str == null) {
                                    if (this.f8963g == c0677oe.f8963g) {
                                        gr1 gr1Var = c0677oe.f8964h;
                                        gr1 gr1Var2 = this.f8964h;
                                        if (gr1Var2 != null ? gr1Var2.equals(gr1Var) : gr1Var == null) {
                                            fi0 fi0Var = c0677oe.f8965i;
                                            fi0 fi0Var2 = this.f8965i;
                                            if (fi0Var2 != null ? fi0Var2.equals(fi0Var) : fi0Var == null) {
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
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f8957a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f8958b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        AbstractC1035xt abstractC1035xt = this.f8959c;
        int iHashCode2 = (iHashCode ^ (abstractC1035xt == null ? 0 : abstractC1035xt.hashCode())) * 1000003;
        long j2 = this.f8960d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f8961e)) * 1000003;
        String str = this.f8962f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.f8963g;
        int i2 = (iHashCode4 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        gr1 gr1Var = this.f8964h;
        int iHashCode5 = (i2 ^ (gr1Var == null ? 0 : gr1Var.hashCode())) * 1000003;
        fi0 fi0Var = this.f8965i;
        return iHashCode5 ^ (fi0Var != null ? fi0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f8957a + ", eventCode=" + this.f8958b + ", complianceData=" + this.f8959c + ", eventUptimeMs=" + this.f8960d + ", sourceExtension=" + Arrays.toString(this.f8961e) + ", sourceExtensionJsonProto3=" + this.f8962f + ", timezoneOffsetSeconds=" + this.f8963g + ", networkConnectionInfo=" + this.f8964h + ", experimentIds=" + this.f8965i + "}";
    }
}

package p000;

/* JADX INFO: renamed from: ud */
/* JADX INFO: loaded from: classes.dex */
public final class C0908ud extends AbstractC1035xt {

    /* JADX INFO: renamed from: a */
    public final C0103ce f12747a;

    public C0908ud(C0103ce c0103ce) {
        EnumC0998wt enumC0998wt = EnumC0998wt.f14037a;
        this.f12747a = c0103ce;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1035xt)) {
            return false;
        }
        if (!this.f12747a.equals(((C0908ud) ((AbstractC1035xt) obj)).f12747a)) {
            return false;
        }
        Object obj2 = EnumC0998wt.f14037a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.f12747a.hashCode() ^ 1000003) * 1000003) ^ EnumC0998wt.f14037a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f12747a + ", productIdOrigin=" + EnumC0998wt.f14037a + "}";
    }
}

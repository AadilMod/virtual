package p000;

/* JADX INFO: renamed from: y2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1045y2 {

    /* JADX INFO: renamed from: a */
    public final String f14686a;

    /* JADX INFO: renamed from: b */
    public final C0109ck f14687b;

    public C1045y2(String str, C0109ck c0109ck) {
        this.f14686a = str;
        this.f14687b = c0109ck;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1045y2)) {
            return false;
        }
        C1045y2 c1045y2 = (C1045y2) obj;
        C0109ck c0109ck = c1045y2.f14687b;
        String str = c1045y2.f14686a;
        if (hashCode() != c1045y2.hashCode()) {
            return false;
        }
        String str2 = this.f14686a;
        if ((str2 == null && str != null) || (str2 != null && !str2.equals(str))) {
            return false;
        }
        C0109ck c0109ck2 = this.f14687b;
        return (c0109ck2 == null && c0109ck == null) || (c0109ck2 != null && c0109ck2.equals(c0109ck));
    }

    public final int hashCode() {
        String str = this.f14686a;
        int iHashCode = str != null ? str.hashCode() : 0;
        C0109ck c0109ck = this.f14687b;
        return iHashCode + (c0109ck != null ? c0109ck.hashCode() : 0);
    }
}

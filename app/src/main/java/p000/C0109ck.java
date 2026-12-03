package p000;

/* JADX INFO: renamed from: ck */
/* JADX INFO: loaded from: classes.dex */
public final class C0109ck {

    /* JADX INFO: renamed from: a */
    public final up2 f1725a;

    /* JADX INFO: renamed from: b */
    public final String f1726b;

    public C0109ck(up2 up2Var, String str) {
        this.f1725a = up2Var;
        this.f1726b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0109ck)) {
            return false;
        }
        C0109ck c0109ck = (C0109ck) obj;
        return hashCode() == c0109ck.hashCode() && this.f1725a.equals(c0109ck.f1725a) && this.f1726b.equals(c0109ck.f1726b);
    }

    public final int hashCode() {
        return this.f1726b.hashCode() + this.f1725a.hashCode();
    }
}

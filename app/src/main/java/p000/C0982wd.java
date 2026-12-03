package p000;

/* JADX INFO: renamed from: wd */
/* JADX INFO: loaded from: classes.dex */
public final class C0982wd {

    /* JADX INFO: renamed from: a */
    public final Object f13838a;

    /* JADX INFO: renamed from: b */
    public final C0983we f13839b;

    public C0982wd(Object obj, C0983we c0983we) {
        if (obj == null) {
            C0933v1.m7865l("Null payload");
            throw null;
        }
        this.f13838a = obj;
        this.f13839b = c0983we;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0982wd) {
            C0982wd c0982wd = (C0982wd) obj;
            if (this.f13838a.equals(c0982wd.f13838a)) {
                Object obj2 = nz1.f8776a;
                if (obj2.equals(obj2)) {
                    C0983we c0983we = c0982wd.f13839b;
                    C0983we c0983we2 = this.f13839b;
                    if (c0983we2 != null ? c0983we2.equals(c0983we) : c0983we == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.f13838a.hashCode()) * 1000003) ^ nz1.f8776a.hashCode()) * 1000003;
        C0983we c0983we = this.f13839b;
        return ((c0983we == null ? 0 : c0983we.hashCode()) ^ iHashCode) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f13838a + ", priority=" + nz1.f8776a + ", productData=" + this.f13839b + ", eventContext=null}";
    }
}

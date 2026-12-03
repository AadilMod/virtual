package p000;

/* JADX INFO: renamed from: we */
/* JADX INFO: loaded from: classes.dex */
public final class C0983we {

    /* JADX INFO: renamed from: a */
    public final Integer f13853a;

    public C0983we(Integer num) {
        this.f13853a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0983we) {
            return this.f13853a.equals(((C0983we) obj).f13853a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13853a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f13853a + "}";
    }
}

package p000;

/* JADX INFO: renamed from: be */
/* JADX INFO: loaded from: classes.dex */
public final class C0067be extends ui0 {

    /* JADX INFO: renamed from: a */
    public final Integer f1254a;

    public C0067be(Integer num) {
        this.f1254a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ui0)) {
            return false;
        }
        Integer num = this.f1254a;
        C0067be c0067be = (C0067be) ((ui0) obj);
        if (num == null) {
            return c0067be.f1254a == null;
        }
        return num.equals(c0067be.f1254a);
    }

    public final int hashCode() {
        Integer num = this.f1254a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f1254a + "}";
    }
}

package p000;

/* JADX INFO: renamed from: oj */
/* JADX INFO: loaded from: classes.dex */
public final class C0682oj {

    /* JADX INFO: renamed from: a */
    public final String f9048a;

    public C0682oj(String str) {
        this.f9048a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0682oj) {
            return this.f9048a.equals(((C0682oj) obj).f9048a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9048a.hashCode();
    }

    public final String toString() {
        return li2.m5071l(new StringBuilder("BsonObjectId{value='"), this.f9048a, "'}");
    }
}

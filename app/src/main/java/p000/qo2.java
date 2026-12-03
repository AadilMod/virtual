package p000;

/* JADX INFO: loaded from: classes.dex */
public final class qo2 {

    /* JADX INFO: renamed from: a */
    public final long f11087a;

    public qo2(long j) {
        this.f11087a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && qo2.class == obj.getClass() && this.f11087a == ((qo2) obj).f11087a;
    }

    public final int hashCode() {
        long j = this.f11087a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Tag{tagNumber=" + this.f11087a + '}';
    }
}

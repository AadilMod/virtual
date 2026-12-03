package p000;

import java.util.Objects;

/* JADX INFO: renamed from: ni */
/* JADX INFO: loaded from: classes.dex */
public final class C0644ni implements Comparable {

    /* JADX INFO: renamed from: a */
    public final AbstractC0074bl f8485a;

    /* JADX INFO: renamed from: b */
    public final int f8486b;

    public C0644ni(int i, AbstractC0074bl abstractC0074bl) {
        this.f8485a = abstractC0074bl;
        this.f8486b = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0644ni c0644ni = (C0644ni) obj;
        int iCompare = Integer.compare(this.f8486b, c0644ni.f8486b);
        return iCompare != 0 ? iCompare : jw2.m4606c(this.f8485a, c0644ni.f8485a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0644ni)) {
            return false;
        }
        C0644ni c0644ni = (C0644ni) obj;
        return this.f8486b == c0644ni.f8486b && this.f8485a.equals(c0644ni.f8485a);
    }

    public final int hashCode() {
        return Objects.hash(this.f8485a, Integer.valueOf(this.f8486b));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Blob { bytes=");
        sb.append(jw2.m4610g(this.f8485a));
        sb.append(", subtype=");
        return li2.m5070k(sb, this.f8486b, " }");
    }
}

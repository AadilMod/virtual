package p000;

/* JADX INFO: loaded from: classes.dex */
public final class w30 implements Comparable {

    /* JADX INFO: renamed from: a */
    public final String f13703a;

    /* JADX INFO: renamed from: b */
    public final String f13704b;

    public w30(String str, String str2) {
        this.f13703a = str;
        this.f13704b = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        w30 w30Var = (w30) obj;
        int iCompareTo = this.f13703a.compareTo(w30Var.f13703a);
        return iCompareTo != 0 ? iCompareTo : this.f13704b.compareTo(w30Var.f13704b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w30.class == obj.getClass()) {
            w30 w30Var = (w30) obj;
            if (this.f13703a.equals(w30Var.f13703a) && this.f13704b.equals(w30Var.f13704b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13704b.hashCode() + (this.f13703a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DatabaseId(");
        sb.append(this.f13703a);
        sb.append(", ");
        return li2.m5071l(sb, this.f13704b, ")");
    }
}

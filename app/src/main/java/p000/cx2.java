package p000;

/* JADX INFO: loaded from: classes.dex */
public final class cx2 {

    /* JADX INFO: renamed from: a */
    public final int f2749a;

    /* JADX INFO: renamed from: b */
    public final String f2750b;

    public cx2(int i, String str) {
        this.f2749a = i;
        this.f2750b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx2)) {
            return false;
        }
        cx2 cx2Var = (cx2) obj;
        return this.f2749a == cx2Var.f2749a && this.f2750b.equals(cx2Var.f2750b);
    }

    public final int hashCode() {
        return this.f2750b.hashCode() + (Integer.hashCode(this.f2749a) * 31);
    }

    public final String toString() {
        return "Slot(id=" + this.f2749a + ", name=" + this.f2750b + ")";
    }
}

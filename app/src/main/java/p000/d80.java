package p000;

/* JADX INFO: loaded from: classes.dex */
public final class d80 {
    private final String label;
    private final String pkg;

    public d80(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.pkg = str;
        this.label = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m2195a() {
        return this.label;
    }

    /* JADX INFO: renamed from: b */
    public final String m2196b() {
        return this.pkg;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d80)) {
            return false;
        }
        d80 d80Var = (d80) obj;
        return mb1.m5298b(this.pkg, d80Var.pkg) && mb1.m5298b(this.label, d80Var.label);
    }

    public final int hashCode() {
        return this.label.hashCode() + (this.pkg.hashCode() * 31);
    }

    public final String toString() {
        return li2.m5069j("DevApp(pkg=", this.pkg, ", label=", this.label, ")");
    }
}

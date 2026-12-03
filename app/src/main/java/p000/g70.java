package p000;

/* JADX INFO: loaded from: classes.dex */
public final class g70 {

    /* JADX INFO: renamed from: a */
    public final d22 f4381a;

    /* JADX INFO: renamed from: b */
    public final int f4382b;

    /* JADX INFO: renamed from: c */
    public final int f4383c;

    public g70(d22 d22Var, int i, int i2) {
        xx0.m8675c(d22Var, "Null dependency anInterface.");
        this.f4381a = d22Var;
        this.f4382b = i;
        this.f4383c = i2;
    }

    /* JADX INFO: renamed from: a */
    public static g70 m3276a(Class cls) {
        return new g70(0, 1, cls);
    }

    /* JADX INFO: renamed from: b */
    public static g70 m3277b(Class cls) {
        return new g70(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g70)) {
            return false;
        }
        g70 g70Var = (g70) obj;
        return this.f4381a.equals(g70Var.f4381a) && this.f4382b == g70Var.f4382b && this.f4383c == g70Var.f4383c;
    }

    public final int hashCode() {
        return this.f4383c ^ ((((this.f4381a.hashCode() ^ 1000003) * 1000003) ^ this.f4382b) * 1000003);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f4381a);
        sb.append(", type=");
        int i = this.f4382b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i2 = this.f4383c;
        if (i2 == 0) {
            str2 = "direct";
        } else if (i2 == 1) {
            str2 = "provider";
        } else {
            if (i2 != 2) {
                C0933v1.m7857d(hl0.m3740e(i2, "Unsupported injection: "));
                return null;
            }
            str2 = "deferred";
        }
        return li2.m5071l(sb, str2, "}");
    }

    public g70(int i, int i2, Class cls) {
        this(d22.m2178a(cls), i, i2);
    }
}

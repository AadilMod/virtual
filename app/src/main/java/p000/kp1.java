package p000;

/* JADX INFO: loaded from: classes.dex */
public final class kp1 {

    /* JADX INFO: renamed from: a */
    public final jb0 f6890a;

    /* JADX INFO: renamed from: b */
    public int f6891b;

    /* JADX INFO: renamed from: c */
    public gi2 f6892c;

    /* JADX INFO: renamed from: d */
    public gi2 f6893d;

    /* JADX INFO: renamed from: e */
    public zs1 f6894e;

    /* JADX INFO: renamed from: f */
    public int f6895f;

    public kp1(jb0 jb0Var, int i, gi2 gi2Var, gi2 gi2Var2, zs1 zs1Var, int i2) {
        this.f6890a = jb0Var;
        this.f6892c = gi2Var;
        this.f6893d = gi2Var2;
        this.f6891b = i;
        this.f6895f = i2;
        this.f6894e = zs1Var;
    }

    /* JADX INFO: renamed from: f */
    public static kp1 m4846f(jb0 jb0Var) {
        gi2 gi2Var = gi2.f4541b;
        return new kp1(jb0Var, 1, gi2Var, gi2Var, new zs1(), 3);
    }

    /* JADX INFO: renamed from: g */
    public static kp1 m4847g(jb0 jb0Var, gi2 gi2Var) {
        kp1 kp1Var = new kp1(jb0Var);
        kp1Var.m4849b(gi2Var);
        return kp1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4848a(gi2 gi2Var, zs1 zs1Var) {
        this.f6892c = gi2Var;
        this.f6891b = 2;
        this.f6894e = zs1Var;
        this.f6895f = 3;
    }

    /* JADX INFO: renamed from: b */
    public final void m4849b(gi2 gi2Var) {
        this.f6892c = gi2Var;
        this.f6891b = 3;
        this.f6894e = new zs1();
        this.f6895f = 3;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4850c() {
        return li2.m5061b(this.f6895f, 1);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4851d() {
        return li2.m5061b(this.f6891b, 2);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4852e() {
        return !li2.m5061b(this.f6891b, 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kp1.class != obj.getClass()) {
            return false;
        }
        kp1 kp1Var = (kp1) obj;
        if (this.f6890a.equals(kp1Var.f6890a) && this.f6892c.equals(kp1Var.f6892c) && li2.m5061b(this.f6891b, kp1Var.f6891b) && li2.m5061b(this.f6895f, kp1Var.f6895f)) {
            return this.f6894e.equals(kp1Var.f6894e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6890a.f6106a.hashCode();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Document{key=");
        sb.append(this.f6890a);
        sb.append(", version=");
        sb.append(this.f6892c);
        sb.append(", readTime=");
        sb.append(this.f6893d);
        sb.append(", type=");
        int i = this.f6891b;
        String str2 = "null";
        if (i == 1) {
            str = "INVALID";
        } else if (i == 2) {
            str = "FOUND_DOCUMENT";
        } else if (i != 3) {
            str = i != 4 ? "null" : "UNKNOWN_DOCUMENT";
        } else {
            str = "NO_DOCUMENT";
        }
        sb.append(str);
        sb.append(", documentState=");
        int i2 = this.f6895f;
        if (i2 == 1) {
            str2 = "HAS_LOCAL_MUTATIONS";
        } else if (i2 == 2) {
            str2 = "HAS_COMMITTED_MUTATIONS";
        } else if (i2 == 3) {
            str2 = "SYNCED";
        }
        sb.append(str2);
        sb.append(", value=");
        sb.append(this.f6894e);
        sb.append('}');
        return sb.toString();
    }

    public kp1(jb0 jb0Var) {
        this.f6890a = jb0Var;
        this.f6893d = gi2.f4541b;
    }
}

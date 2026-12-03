package p000;

/* JADX INFO: loaded from: classes.dex */
public final class f31 {

    /* JADX INFO: renamed from: a */
    public final String f3751a;

    /* JADX INFO: renamed from: b */
    public final int f3752b;

    /* JADX INFO: renamed from: c */
    public final String f3753c;

    public f31(e31 e31Var) {
        String str = e31Var.f3316b;
        this.f3751a = e31Var.f3317c;
        int i = e31Var.f3318d;
        this.f3752b = i == -1 ? str.equals("http") ? 80 : str.equals("https") ? 443 : -1 : i;
        this.f3753c = e31Var.toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m2899a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return c - '7';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f31) && ((f31) obj).f3753c.equals(this.f3753c);
    }

    public final int hashCode() {
        return this.f3753c.hashCode();
    }

    public final String toString() {
        return this.f3753c;
    }
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public final class f42 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0820s0 f3780a;

    /* JADX INFO: renamed from: b */
    public final String f3781b;

    /* JADX INFO: renamed from: c */
    public final Object[] f3782c;

    /* JADX INFO: renamed from: d */
    public final int f3783d;

    public f42(lw0 lw0Var, String str, Object[] objArr) {
        this.f3780a = lw0Var;
        this.f3781b = str;
        this.f3782c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f3783d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.f3783d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m2982a() {
        int i = this.f3783d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ee3 {

    /* JADX INFO: renamed from: a */
    public final bd3 f3474a;

    /* JADX INFO: renamed from: b */
    public final String f3475b;

    /* JADX INFO: renamed from: c */
    public final Object[] f3476c;

    /* JADX INFO: renamed from: d */
    public final int f3477d;

    public ee3(bd3 bd3Var, String str, Object[] objArr) {
        this.f3474a = bd3Var;
        this.f3475b = str;
        this.f3476c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f3477d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 55296) {
                this.f3477d = i | (cCharAt2 << i3);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m2694a() {
        int i = this.f3477d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }
}

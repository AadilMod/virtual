package p000;

/* JADX INFO: loaded from: classes.dex */
public final class e42 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0783r0 f3329a;

    /* JADX INFO: renamed from: b */
    public final String f3330b;

    /* JADX INFO: renamed from: c */
    public final Object[] f3331c;

    /* JADX INFO: renamed from: d */
    public final int f3332d;

    public e42(AbstractC0783r0 abstractC0783r0, String str, Object[] objArr) {
        this.f3329a = abstractC0783r0;
        this.f3330b = str;
        this.f3331c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f3332d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.f3332d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m2588a() {
        int i = this.f3332d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }
}

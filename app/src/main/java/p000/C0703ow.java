package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: ow */
/* JADX INFO: loaded from: classes.dex */
public final class C0703ow {

    /* JADX INFO: renamed from: a */
    public int[] f9995a;

    /* JADX INFO: renamed from: b */
    public int[] f9996b;

    /* JADX INFO: renamed from: c */
    public int f9997c;

    /* JADX INFO: renamed from: d */
    public int[] f9998d;

    /* JADX INFO: renamed from: e */
    public float[] f9999e;

    /* JADX INFO: renamed from: f */
    public int f10000f;

    /* JADX INFO: renamed from: g */
    public int[] f10001g;

    /* JADX INFO: renamed from: h */
    public String[] f10002h;

    /* JADX INFO: renamed from: i */
    public int f10003i;

    /* JADX INFO: renamed from: j */
    public int[] f10004j;

    /* JADX INFO: renamed from: k */
    public boolean[] f10005k;

    /* JADX INFO: renamed from: l */
    public int f10006l;

    /* JADX INFO: renamed from: a */
    public final void m6359a(int i, float f) {
        int i2 = this.f10000f;
        int[] iArr = this.f9998d;
        if (i2 >= iArr.length) {
            this.f9998d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f9999e;
            this.f9999e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f9998d;
        int i3 = this.f10000f;
        iArr2[i3] = i;
        float[] fArr2 = this.f9999e;
        this.f10000f = i3 + 1;
        fArr2[i3] = f;
    }

    /* JADX INFO: renamed from: b */
    public final void m6360b(int i, int i2) {
        int i3 = this.f9997c;
        int[] iArr = this.f9995a;
        if (i3 >= iArr.length) {
            this.f9995a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f9996b;
            this.f9996b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f9995a;
        int i4 = this.f9997c;
        iArr3[i4] = i;
        int[] iArr4 = this.f9996b;
        this.f9997c = i4 + 1;
        iArr4[i4] = i2;
    }

    /* JADX INFO: renamed from: c */
    public final void m6361c(int i, String str) {
        int i2 = this.f10003i;
        int[] iArr = this.f10001g;
        if (i2 >= iArr.length) {
            this.f10001g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f10002h;
            this.f10002h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f10001g;
        int i3 = this.f10003i;
        iArr2[i3] = i;
        String[] strArr2 = this.f10002h;
        this.f10003i = i3 + 1;
        strArr2[i3] = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m6362d(int i, boolean z) {
        int i2 = this.f10006l;
        int[] iArr = this.f10004j;
        if (i2 >= iArr.length) {
            this.f10004j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f10005k;
            this.f10005k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f10004j;
        int i3 = this.f10006l;
        iArr2[i3] = i;
        boolean[] zArr2 = this.f10005k;
        this.f10006l = i3 + 1;
        zArr2[i3] = z;
    }
}

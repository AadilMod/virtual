package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class mi2 implements Comparable {

    /* JADX INFO: renamed from: a */
    public boolean f7816a;

    /* JADX INFO: renamed from: e */
    public float f7820e;

    /* JADX INFO: renamed from: r */
    public int f7827r;

    /* JADX INFO: renamed from: b */
    public int f7817b = -1;

    /* JADX INFO: renamed from: c */
    public int f7818c = -1;

    /* JADX INFO: renamed from: d */
    public int f7819d = 0;

    /* JADX INFO: renamed from: f */
    public boolean f7821f = false;

    /* JADX INFO: renamed from: m */
    public final float[] f7822m = new float[9];

    /* JADX INFO: renamed from: n */
    public final float[] f7823n = new float[9];

    /* JADX INFO: renamed from: o */
    public C0979wa[] f7824o = new C0979wa[16];

    /* JADX INFO: renamed from: p */
    public int f7825p = 0;

    /* JADX INFO: renamed from: q */
    public int f7826q = 0;

    public mi2(int i) {
        this.f7827r = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m5347a(C0979wa c0979wa) {
        int i = 0;
        while (true) {
            int i2 = this.f7825p;
            C0979wa[] c0979waArr = this.f7824o;
            if (i >= i2) {
                if (i2 >= c0979waArr.length) {
                    this.f7824o = (C0979wa[]) Arrays.copyOf(c0979waArr, c0979waArr.length * 2);
                }
                C0979wa[] c0979waArr2 = this.f7824o;
                int i3 = this.f7825p;
                c0979waArr2[i3] = c0979wa;
                this.f7825p = i3 + 1;
                return;
            }
            if (c0979waArr[i] == c0979wa) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5348c(C0979wa c0979wa) {
        int i = this.f7825p;
        int i2 = 0;
        while (i2 < i) {
            if (this.f7824o[i2] == c0979wa) {
                while (i2 < i - 1) {
                    C0979wa[] c0979waArr = this.f7824o;
                    int i3 = i2 + 1;
                    c0979waArr[i2] = c0979waArr[i3];
                    i2 = i3;
                }
                this.f7825p--;
                return;
            }
            i2++;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f7817b - ((mi2) obj).f7817b;
    }

    /* JADX INFO: renamed from: d */
    public final void m5349d() {
        this.f7827r = 5;
        this.f7819d = 0;
        this.f7817b = -1;
        this.f7818c = -1;
        this.f7820e = 0.0f;
        this.f7821f = false;
        int i = this.f7825p;
        for (int i2 = 0; i2 < i; i2++) {
            this.f7824o[i2] = null;
        }
        this.f7825p = 0;
        this.f7826q = 0;
        this.f7816a = false;
        Arrays.fill(this.f7823n, 0.0f);
    }

    /* JADX INFO: renamed from: q */
    public final void m5350q(ed1 ed1Var, float f) {
        this.f7820e = f;
        this.f7821f = true;
        int i = this.f7825p;
        this.f7818c = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.f7824o[i2].m8215h(ed1Var, this, false);
        }
        this.f7825p = 0;
    }

    /* JADX INFO: renamed from: s */
    public final void m5351s(ed1 ed1Var, C0979wa c0979wa) {
        int i = this.f7825p;
        for (int i2 = 0; i2 < i; i2++) {
            this.f7824o[i2].mo6612i(ed1Var, c0979wa, false);
        }
        this.f7825p = 0;
    }

    public final String toString() {
        return "" + this.f7817b;
    }
}

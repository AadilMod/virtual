package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: oa */
/* JADX INFO: loaded from: classes.dex */
public final class C0673oa {

    /* JADX INFO: renamed from: b */
    public final C0979wa f8905b;

    /* JADX INFO: renamed from: c */
    public final o51 f8906c;

    /* JADX INFO: renamed from: a */
    public int f8904a = 0;

    /* JADX INFO: renamed from: d */
    public int f8907d = 8;

    /* JADX INFO: renamed from: e */
    public int[] f8908e = new int[8];

    /* JADX INFO: renamed from: f */
    public int[] f8909f = new int[8];

    /* JADX INFO: renamed from: g */
    public float[] f8910g = new float[8];

    /* JADX INFO: renamed from: h */
    public int f8911h = -1;

    /* JADX INFO: renamed from: i */
    public int f8912i = -1;

    /* JADX INFO: renamed from: j */
    public boolean f8913j = false;

    public C0673oa(C0979wa c0979wa, o51 o51Var) {
        this.f8905b = c0979wa;
        this.f8906c = o51Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m5822a(mi2 mi2Var, float f, boolean z) {
        if (f <= -0.001f || f >= 0.001f) {
            int i = this.f8911h;
            C0979wa c0979wa = this.f8905b;
            if (i == -1) {
                this.f8911h = 0;
                this.f8910g[0] = f;
                this.f8908e[0] = mi2Var.f7817b;
                this.f8909f[0] = -1;
                mi2Var.f7826q++;
                mi2Var.m5347a(c0979wa);
                this.f8904a++;
                if (this.f8913j) {
                    return;
                }
                int i2 = this.f8912i + 1;
                this.f8912i = i2;
                int[] iArr = this.f8908e;
                if (i2 >= iArr.length) {
                    this.f8913j = true;
                    this.f8912i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f8904a; i4++) {
                int i5 = this.f8908e[i];
                int i6 = mi2Var.f7817b;
                if (i5 == i6) {
                    float[] fArr = this.f8910g;
                    float f2 = fArr[i] + f;
                    if (f2 > -0.001f && f2 < 0.001f) {
                        f2 = 0.0f;
                    }
                    fArr[i] = f2;
                    if (f2 == 0.0f) {
                        int i7 = this.f8911h;
                        int[] iArr2 = this.f8909f;
                        if (i == i7) {
                            this.f8911h = iArr2[i];
                        } else {
                            iArr2[i3] = iArr2[i];
                        }
                        if (z) {
                            mi2Var.m5348c(c0979wa);
                        }
                        if (this.f8913j) {
                            this.f8912i = i;
                        }
                        mi2Var.f7826q--;
                        this.f8904a--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = this.f8909f[i];
            }
            int length = this.f8912i;
            int i8 = length + 1;
            if (this.f8913j) {
                int[] iArr3 = this.f8908e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i8;
            }
            int[] iArr4 = this.f8908e;
            if (length >= iArr4.length && this.f8904a < iArr4.length) {
                int i9 = 0;
                while (true) {
                    int[] iArr5 = this.f8908e;
                    if (i9 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i9] == -1) {
                        length = i9;
                        break;
                    }
                    i9++;
                }
            }
            int[] iArr6 = this.f8908e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i10 = this.f8907d * 2;
                this.f8907d = i10;
                this.f8913j = false;
                this.f8912i = length - 1;
                this.f8910g = Arrays.copyOf(this.f8910g, i10);
                this.f8908e = Arrays.copyOf(this.f8908e, this.f8907d);
                this.f8909f = Arrays.copyOf(this.f8909f, this.f8907d);
            }
            this.f8908e[length] = mi2Var.f7817b;
            this.f8910g[length] = f;
            int[] iArr7 = this.f8909f;
            if (i3 != -1) {
                iArr7[length] = iArr7[i3];
                iArr7[i3] = length;
            } else {
                iArr7[length] = this.f8911h;
                this.f8911h = length;
            }
            mi2Var.f7826q++;
            mi2Var.m5347a(c0979wa);
            this.f8904a++;
            if (!this.f8913j) {
                this.f8912i++;
            }
            int i11 = this.f8912i;
            int[] iArr8 = this.f8908e;
            if (i11 >= iArr8.length) {
                this.f8913j = true;
                this.f8912i = iArr8.length - 1;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5823b() {
        int i = this.f8911h;
        for (int i2 = 0; i != -1 && i2 < this.f8904a; i2++) {
            mi2 mi2Var = ((mi2[]) this.f8906c.f8861d)[this.f8908e[i]];
            if (mi2Var != null) {
                mi2Var.m5348c(this.f8905b);
            }
            i = this.f8909f[i];
        }
        this.f8911h = -1;
        this.f8912i = -1;
        this.f8913j = false;
        this.f8904a = 0;
    }

    /* JADX INFO: renamed from: c */
    public final float m5824c(mi2 mi2Var) {
        int i = this.f8911h;
        for (int i2 = 0; i != -1 && i2 < this.f8904a; i2++) {
            if (this.f8908e[i] == mi2Var.f7817b) {
                return this.f8910g[i];
            }
            i = this.f8909f[i];
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final int m5825d() {
        return this.f8904a;
    }

    /* JADX INFO: renamed from: e */
    public final mi2 m5826e(int i) {
        int i2 = this.f8911h;
        for (int i3 = 0; i2 != -1 && i3 < this.f8904a; i3++) {
            if (i3 == i) {
                return ((mi2[]) this.f8906c.f8861d)[this.f8908e[i2]];
            }
            i2 = this.f8909f[i2];
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final float m5827f(int i) {
        int i2 = this.f8911h;
        for (int i3 = 0; i2 != -1 && i3 < this.f8904a; i3++) {
            if (i3 == i) {
                return this.f8910g[i2];
            }
            i2 = this.f8909f[i2];
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: g */
    public final void m5828g(mi2 mi2Var, float f) {
        if (f == 0.0f) {
            m5829h(mi2Var, true);
            return;
        }
        int i = this.f8911h;
        C0979wa c0979wa = this.f8905b;
        if (i == -1) {
            this.f8911h = 0;
            this.f8910g[0] = f;
            this.f8908e[0] = mi2Var.f7817b;
            this.f8909f[0] = -1;
            mi2Var.f7826q++;
            mi2Var.m5347a(c0979wa);
            this.f8904a++;
            if (this.f8913j) {
                return;
            }
            int i2 = this.f8912i + 1;
            this.f8912i = i2;
            int[] iArr = this.f8908e;
            if (i2 >= iArr.length) {
                this.f8913j = true;
                this.f8912i = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f8904a; i4++) {
            int i5 = this.f8908e[i];
            int i6 = mi2Var.f7817b;
            if (i5 == i6) {
                this.f8910g[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.f8909f[i];
        }
        int length = this.f8912i;
        int i7 = length + 1;
        if (this.f8913j) {
            int[] iArr2 = this.f8908e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i7;
        }
        int[] iArr3 = this.f8908e;
        if (length >= iArr3.length && this.f8904a < iArr3.length) {
            int i8 = 0;
            while (true) {
                int[] iArr4 = this.f8908e;
                if (i8 >= iArr4.length) {
                    break;
                }
                if (iArr4[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr5 = this.f8908e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i9 = this.f8907d * 2;
            this.f8907d = i9;
            this.f8913j = false;
            this.f8912i = length - 1;
            this.f8910g = Arrays.copyOf(this.f8910g, i9);
            this.f8908e = Arrays.copyOf(this.f8908e, this.f8907d);
            this.f8909f = Arrays.copyOf(this.f8909f, this.f8907d);
        }
        this.f8908e[length] = mi2Var.f7817b;
        this.f8910g[length] = f;
        int[] iArr6 = this.f8909f;
        if (i3 != -1) {
            iArr6[length] = iArr6[i3];
            iArr6[i3] = length;
        } else {
            iArr6[length] = this.f8911h;
            this.f8911h = length;
        }
        mi2Var.f7826q++;
        mi2Var.m5347a(c0979wa);
        int i10 = this.f8904a + 1;
        this.f8904a = i10;
        if (!this.f8913j) {
            this.f8912i++;
        }
        int[] iArr7 = this.f8908e;
        if (i10 >= iArr7.length) {
            this.f8913j = true;
        }
        if (this.f8912i >= iArr7.length) {
            this.f8913j = true;
            this.f8912i = iArr7.length - 1;
        }
    }

    /* JADX INFO: renamed from: h */
    public final float m5829h(mi2 mi2Var, boolean z) {
        int i = this.f8911h;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f8904a) {
            if (this.f8908e[i] == mi2Var.f7817b) {
                int i4 = this.f8911h;
                int[] iArr = this.f8909f;
                if (i == i4) {
                    this.f8911h = iArr[i];
                } else {
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    mi2Var.m5348c(this.f8905b);
                }
                mi2Var.f7826q--;
                this.f8904a--;
                this.f8908e[i] = -1;
                if (this.f8913j) {
                    this.f8912i = i;
                }
                return this.f8910g[i];
            }
            i2++;
            i3 = i;
            i = this.f8909f[i];
        }
        return 0.0f;
    }

    public final String toString() {
        int i = this.f8911h;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f8904a; i2++) {
            str = (str.concat(" -> ") + this.f8910g[i] + " : ") + ((mi2[]) this.f8906c.f8861d)[this.f8908e[i]];
            i = this.f8909f[i];
        }
        return str;
    }
}

package p000;

import android.view.ViewGroup;

/* JADX INFO: renamed from: lw */
/* JADX INFO: loaded from: classes.dex */
public final class C0584lw extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: A */
    public int f7478A;

    /* JADX INFO: renamed from: B */
    public int f7479B;

    /* JADX INFO: renamed from: C */
    public int f7480C;

    /* JADX INFO: renamed from: D */
    public int f7481D;

    /* JADX INFO: renamed from: E */
    public float f7482E;

    /* JADX INFO: renamed from: F */
    public float f7483F;

    /* JADX INFO: renamed from: G */
    public String f7484G;

    /* JADX INFO: renamed from: H */
    public float f7485H;

    /* JADX INFO: renamed from: I */
    public float f7486I;

    /* JADX INFO: renamed from: J */
    public int f7487J;

    /* JADX INFO: renamed from: K */
    public int f7488K;

    /* JADX INFO: renamed from: L */
    public int f7489L;

    /* JADX INFO: renamed from: M */
    public int f7490M;

    /* JADX INFO: renamed from: N */
    public int f7491N;

    /* JADX INFO: renamed from: O */
    public int f7492O;

    /* JADX INFO: renamed from: P */
    public int f7493P;

    /* JADX INFO: renamed from: Q */
    public int f7494Q;

    /* JADX INFO: renamed from: R */
    public float f7495R;

    /* JADX INFO: renamed from: S */
    public float f7496S;

    /* JADX INFO: renamed from: T */
    public int f7497T;

    /* JADX INFO: renamed from: U */
    public int f7498U;

    /* JADX INFO: renamed from: V */
    public int f7499V;

    /* JADX INFO: renamed from: W */
    public boolean f7500W;

    /* JADX INFO: renamed from: X */
    public boolean f7501X;

    /* JADX INFO: renamed from: Y */
    public String f7502Y;

    /* JADX INFO: renamed from: Z */
    public int f7503Z;

    /* JADX INFO: renamed from: a */
    public int f7504a;

    /* JADX INFO: renamed from: a0 */
    public boolean f7505a0;

    /* JADX INFO: renamed from: b */
    public int f7506b;

    /* JADX INFO: renamed from: b0 */
    public boolean f7507b0;

    /* JADX INFO: renamed from: c */
    public float f7508c;

    /* JADX INFO: renamed from: c0 */
    public boolean f7509c0;

    /* JADX INFO: renamed from: d */
    public boolean f7510d;

    /* JADX INFO: renamed from: d0 */
    public boolean f7511d0;

    /* JADX INFO: renamed from: e */
    public int f7512e;

    /* JADX INFO: renamed from: e0 */
    public boolean f7513e0;

    /* JADX INFO: renamed from: f */
    public int f7514f;

    /* JADX INFO: renamed from: f0 */
    public int f7515f0;

    /* JADX INFO: renamed from: g */
    public int f7516g;

    /* JADX INFO: renamed from: g0 */
    public int f7517g0;

    /* JADX INFO: renamed from: h */
    public int f7518h;

    /* JADX INFO: renamed from: h0 */
    public int f7519h0;

    /* JADX INFO: renamed from: i */
    public int f7520i;

    /* JADX INFO: renamed from: i0 */
    public int f7521i0;

    /* JADX INFO: renamed from: j */
    public int f7522j;

    /* JADX INFO: renamed from: j0 */
    public int f7523j0;

    /* JADX INFO: renamed from: k */
    public int f7524k;

    /* JADX INFO: renamed from: k0 */
    public int f7525k0;

    /* JADX INFO: renamed from: l */
    public int f7526l;

    /* JADX INFO: renamed from: l0 */
    public float f7527l0;

    /* JADX INFO: renamed from: m */
    public int f7528m;

    /* JADX INFO: renamed from: m0 */
    public int f7529m0;

    /* JADX INFO: renamed from: n */
    public int f7530n;

    /* JADX INFO: renamed from: n0 */
    public int f7531n0;

    /* JADX INFO: renamed from: o */
    public int f7532o;

    /* JADX INFO: renamed from: o0 */
    public float f7533o0;

    /* JADX INFO: renamed from: p */
    public int f7534p;

    /* JADX INFO: renamed from: p0 */
    public C0964vw f7535p0;

    /* JADX INFO: renamed from: q */
    public int f7536q;

    /* JADX INFO: renamed from: r */
    public float f7537r;

    /* JADX INFO: renamed from: s */
    public int f7538s;

    /* JADX INFO: renamed from: t */
    public int f7539t;

    /* JADX INFO: renamed from: u */
    public int f7540u;

    /* JADX INFO: renamed from: v */
    public int f7541v;

    /* JADX INFO: renamed from: w */
    public int f7542w;

    /* JADX INFO: renamed from: x */
    public int f7543x;

    /* JADX INFO: renamed from: y */
    public int f7544y;

    /* JADX INFO: renamed from: z */
    public int f7545z;

    /* JADX INFO: renamed from: a */
    public final void m5188a() {
        this.f7511d0 = false;
        this.f7505a0 = true;
        this.f7507b0 = true;
        int i = ((ViewGroup.MarginLayoutParams) this).width;
        if (i == -2 && this.f7500W) {
            this.f7505a0 = false;
            if (this.f7489L == 0) {
                this.f7489L = 1;
            }
        }
        int i2 = ((ViewGroup.MarginLayoutParams) this).height;
        if (i2 == -2 && this.f7501X) {
            this.f7507b0 = false;
            if (this.f7490M == 0) {
                this.f7490M = 1;
            }
        }
        if (i == 0 || i == -1) {
            this.f7505a0 = false;
            if (i == 0 && this.f7489L == 1) {
                ((ViewGroup.MarginLayoutParams) this).width = -2;
                this.f7500W = true;
            }
        }
        if (i2 == 0 || i2 == -1) {
            this.f7507b0 = false;
            if (i2 == 0 && this.f7490M == 1) {
                ((ViewGroup.MarginLayoutParams) this).height = -2;
                this.f7501X = true;
            }
        }
        if (this.f7508c == -1.0f && this.f7504a == -1 && this.f7506b == -1) {
            return;
        }
        this.f7511d0 = true;
        this.f7505a0 = true;
        this.f7507b0 = true;
        if (!(this.f7535p0 instanceof z01)) {
            this.f7535p0 = new z01();
        }
        ((z01) this.f7535p0).m8990O(this.f7499V);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
    public final void resolveLayoutDirection(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
        int i7 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
        super.resolveLayoutDirection(i);
        boolean z = false;
        boolean z2 = 1 == getLayoutDirection();
        this.f7519h0 = -1;
        this.f7521i0 = -1;
        this.f7515f0 = -1;
        this.f7517g0 = -1;
        this.f7523j0 = this.f7542w;
        this.f7525k0 = this.f7544y;
        float f = this.f7482E;
        this.f7527l0 = f;
        int i8 = this.f7504a;
        this.f7529m0 = i8;
        int i9 = this.f7506b;
        this.f7531n0 = i9;
        float f2 = this.f7508c;
        this.f7533o0 = f2;
        int i10 = this.f7538s;
        if (z2) {
            if (i10 != -1) {
                this.f7519h0 = i10;
            } else {
                int i11 = this.f7539t;
                if (i11 != -1) {
                    this.f7521i0 = i11;
                } else {
                    i2 = this.f7540u;
                    if (i2 != -1) {
                        this.f7517g0 = i2;
                        z = true;
                    }
                    i3 = this.f7541v;
                    if (i3 != -1) {
                        this.f7515f0 = i3;
                        z = true;
                    }
                    i4 = this.f7478A;
                    if (i4 != Integer.MIN_VALUE) {
                        this.f7525k0 = i4;
                    }
                    i5 = this.f7479B;
                    if (i5 != Integer.MIN_VALUE) {
                        this.f7523j0 = i5;
                    }
                    if (z) {
                        this.f7527l0 = 1.0f - f;
                    }
                    if (this.f7511d0 && this.f7499V == 1 && this.f7510d) {
                        if (f2 != -1.0f) {
                            this.f7533o0 = 1.0f - f2;
                            this.f7529m0 = -1;
                            this.f7531n0 = -1;
                        } else if (i8 != -1) {
                            this.f7531n0 = i8;
                            this.f7529m0 = -1;
                            this.f7533o0 = -1.0f;
                        } else if (i9 != -1) {
                            this.f7529m0 = i9;
                            this.f7531n0 = -1;
                            this.f7533o0 = -1.0f;
                        }
                    }
                }
            }
            z = true;
            i2 = this.f7540u;
            if (i2 != -1) {
                this.f7517g0 = i2;
                z = true;
            }
            i3 = this.f7541v;
            if (i3 != -1) {
                this.f7515f0 = i3;
                z = true;
            }
            i4 = this.f7478A;
            if (i4 != Integer.MIN_VALUE) {
                this.f7525k0 = i4;
            }
            i5 = this.f7479B;
            if (i5 != Integer.MIN_VALUE) {
                this.f7523j0 = i5;
            }
            if (z) {
                this.f7527l0 = 1.0f - f;
            }
            if (this.f7511d0) {
                if (f2 != -1.0f) {
                    this.f7533o0 = 1.0f - f2;
                    this.f7529m0 = -1;
                    this.f7531n0 = -1;
                } else if (i8 != -1) {
                    this.f7531n0 = i8;
                    this.f7529m0 = -1;
                    this.f7533o0 = -1.0f;
                } else if (i9 != -1) {
                    this.f7529m0 = i9;
                    this.f7531n0 = -1;
                    this.f7533o0 = -1.0f;
                }
            }
        } else {
            if (i10 != -1) {
                this.f7517g0 = i10;
            }
            int i12 = this.f7539t;
            if (i12 != -1) {
                this.f7515f0 = i12;
            }
            int i13 = this.f7540u;
            if (i13 != -1) {
                this.f7519h0 = i13;
            }
            int i14 = this.f7541v;
            if (i14 != -1) {
                this.f7521i0 = i14;
            }
            int i15 = this.f7478A;
            if (i15 != Integer.MIN_VALUE) {
                this.f7523j0 = i15;
            }
            int i16 = this.f7479B;
            if (i16 != Integer.MIN_VALUE) {
                this.f7525k0 = i16;
            }
        }
        if (this.f7540u == -1 && this.f7541v == -1 && this.f7539t == -1 && i10 == -1) {
            int i17 = this.f7516g;
            if (i17 != -1) {
                this.f7519h0 = i17;
                if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                    ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                }
            } else {
                int i18 = this.f7518h;
                if (i18 != -1) {
                    this.f7521i0 = i18;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                    }
                }
            }
            int i19 = this.f7512e;
            if (i19 != -1) {
                this.f7515f0 = i19;
                if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i6 <= 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i6;
                return;
            }
            int i20 = this.f7514f;
            if (i20 != -1) {
                this.f7517g0 = i20;
                if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i6 <= 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i6;
            }
        }
    }
}

package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class xg1 {

    /* JADX INFO: renamed from: a */
    public final n32 f14395a;

    /* JADX INFO: renamed from: b */
    public final C0250cs f14396b;

    /* JADX INFO: renamed from: c */
    public final pp3 f14397c;

    /* JADX INFO: renamed from: d */
    public final pp3 f14398d;

    /* JADX INFO: renamed from: e */
    public wg1[] f14399e = new wg1[10];

    /* JADX INFO: renamed from: f */
    public int f14400f;

    /* JADX INFO: renamed from: g */
    public boolean f14401g;

    /* JADX INFO: renamed from: h */
    public int[] f14402h;

    /* JADX INFO: renamed from: i */
    public int f14403i;

    public xg1(n32 n32Var) {
        C0250cs c0250cs = n32Var.f8175b;
        this.f14396b = c0250cs;
        this.f14395a = n32Var;
        this.f14397c = new pp3(c0250cs.f2549b);
        this.f14398d = new pp3(c0250cs.f2549b);
        int i = c0250cs.f2551d;
        this.f14402h = new int[i < 2 ? 2 : i];
    }

    /* JADX INFO: renamed from: a */
    public final wg1 m8554a(pp3 pp3Var, int i, int i2, int[] iArr, int i3, wg1 wg1Var) {
        wg1 wg1Var2;
        int[] iArr2;
        wg1 wg1Var3;
        if (i == 0) {
            return wg1Var;
        }
        int[] iArr3 = (int[]) pp3Var.f10441e;
        wg1[] wg1VarArr = (wg1[]) pp3Var.f10439c;
        int[] iArr4 = (int[]) pp3Var.f10440d;
        int i4 = iArr3[i];
        int i5 = pp3Var.f10438b;
        if (i4 < i5 && iArr4[i4] == i) {
            return wg1Var;
        }
        pp3Var.f10438b = i5 + 1;
        iArr3[i] = i5;
        wg1VarArr[i5] = null;
        iArr4[i5] = i;
        d61 d61Var = ((d61[]) this.f14396b.f2552e)[i];
        switch (d61Var.f2867a) {
            case 1:
            case 2:
                return m8554a(pp3Var, d61Var.f2869c, i2, iArr, i3, m8554a(pp3Var, d61Var.f2868b, i2, iArr, i3, wg1Var));
            case 3:
                int i6 = d61Var.f2869c;
                if (i6 >= this.f14403i) {
                    return m8554a(pp3Var, d61Var.f2868b, i2, iArr, i3, wg1Var);
                }
                int i7 = iArr[i6];
                iArr[i6] = i2;
                m8554a(pp3Var, d61Var.f2868b, i2, iArr, i3, null);
                iArr[d61Var.f2869c] = i7;
                return wg1Var;
            case 4:
                return (d61Var.f2869c & (~i3)) == 0 ? m8554a(pp3Var, d61Var.f2868b, i2, iArr, i3, wg1Var) : wg1Var;
            case 5:
                return wg1Var;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
                if (wg1Var == null) {
                    int i8 = this.f14400f;
                    if (i8 > 0) {
                        int i9 = i8 - 1;
                        this.f14400f = i9;
                        wg1Var3 = this.f14399e[i9];
                    } else {
                        int length = this.f14402h.length;
                        wg1Var3 = new wg1();
                        wg1Var3.f13874a = new int[length];
                    }
                    wg1Var2 = wg1Var3;
                    wg1Var2.f13875b = d61Var;
                } else {
                    wg1Var.f13875b = d61Var;
                    wg1Var2 = wg1Var;
                }
                int i10 = this.f14403i;
                if (i10 > 0 && (iArr2 = wg1Var2.f13874a) != iArr) {
                    System.arraycopy(iArr, 0, iArr2, 0, i10);
                }
                wg1VarArr[i5] = wg1Var2;
                return null;
            case 7:
                return m8554a(pp3Var, d61Var.f2868b, i2, iArr, i3, wg1Var);
            default:
                C0933v1.m7860g("unhandled");
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8555b(wg1 wg1Var) {
        wg1[] wg1VarArr = this.f14399e;
        if (wg1VarArr.length <= this.f14400f) {
            this.f14399e = (wg1[]) Arrays.copyOf(wg1VarArr, wg1VarArr.length * 2);
        }
        wg1[] wg1VarArr2 = this.f14399e;
        int i = this.f14400f;
        wg1VarArr2[i] = wg1Var;
        this.f14400f = i + 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m8556c(pp3 pp3Var, int i) {
        int i2 = this.f14400f + (pp3Var.f10438b - i);
        wg1[] wg1VarArr = this.f14399e;
        if (wg1VarArr.length < i2) {
            this.f14399e = (wg1[]) Arrays.copyOf(wg1VarArr, Math.max(wg1VarArr.length * 2, i2));
        }
        while (i < pp3Var.f10438b) {
            wg1 wg1Var = ((wg1[]) pp3Var.f10439c)[i];
            if (wg1Var != null) {
                wg1[] wg1VarArr2 = this.f14399e;
                int i3 = this.f14400f;
                wg1VarArr2[i3] = wg1Var;
                this.f14400f = i3 + 1;
            }
            i++;
        }
        pp3Var.f10438b = 0;
    }
}

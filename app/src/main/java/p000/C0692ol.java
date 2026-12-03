package p000;

import android.graphics.Color;

/* JADX INFO: renamed from: ol */
/* JADX INFO: loaded from: classes.dex */
public final class C0692ol {

    /* JADX INFO: renamed from: a */
    public final float f9829a;

    /* JADX INFO: renamed from: b */
    public final float f9830b;

    /* JADX INFO: renamed from: c */
    public final float f9831c;

    /* JADX INFO: renamed from: d */
    public final float f9832d;

    /* JADX INFO: renamed from: e */
    public final float f9833e;

    /* JADX INFO: renamed from: f */
    public final float f9834f;

    public C0692ol(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f9829a = f;
        this.f9830b = f2;
        this.f9831c = f3;
        this.f9832d = f4;
        this.f9833e = f5;
        this.f9834f = f6;
    }

    /* JADX INFO: renamed from: a */
    public static C0692ol m6211a(int i) {
        t03 t03Var = t03.f12173k;
        float fM8683l = xx0.m8683l(Color.red(i));
        float fM8683l2 = xx0.m8683l(Color.green(i));
        float fM8683l3 = xx0.m8683l(Color.blue(i));
        float[][] fArr = xx0.f14608d;
        float[] fArr2 = fArr[0];
        float f = (fArr2[2] * fM8683l3) + (fArr2[1] * fM8683l2) + (fArr2[0] * fM8683l);
        float[] fArr3 = fArr[1];
        float f2 = (fArr3[2] * fM8683l3) + (fArr3[1] * fM8683l2) + (fArr3[0] * fM8683l);
        float[] fArr4 = fArr[2];
        float f3 = (fM8683l3 * fArr4[2]) + (fM8683l2 * fArr4[1]) + (fM8683l * fArr4[0]);
        float[][] fArr5 = xx0.f14605a;
        float[] fArr6 = fArr5[0];
        float f4 = (fArr6[2] * f3) + (fArr6[1] * f2) + (fArr6[0] * f);
        float[] fArr7 = fArr5[1];
        float f5 = (fArr7[2] * f3) + (fArr7[1] * f2) + (fArr7[0] * f);
        float[] fArr8 = fArr5[2];
        float f6 = (f3 * fArr8[2]) + (f2 * fArr8[1]) + (f * fArr8[0]);
        float[] fArr9 = t03Var.f12180g;
        float f7 = t03Var.f12182i;
        float f8 = t03Var.f12177d;
        float f9 = t03Var.f12174a;
        float f10 = fArr9[0] * f4;
        float f11 = fArr9[1] * f5;
        float f12 = fArr9[2] * f6;
        float f13 = t03Var.f12181h;
        float fPow = (float) Math.pow(((double) (Math.abs(f10) * f13)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f11) * f13)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f12) * f13)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f10) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f11) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f12) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f14 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d)) / 11.0f;
        float f15 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f16 = fSignum2 * 20.0f;
        float f17 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f16)) / 20.0f;
        float f18 = (((fSignum * 40.0f) + f16) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f15, f14)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f19 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f18 * t03Var.f12175b) / f9, t03Var.f12183j * f8)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f20 = f9 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, t03Var.f12179f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * t03Var.f12178e) * t03Var.f12176c) * ((float) Math.sqrt((f15 * f15) + (f14 * f14)))) / (f17 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        Math.sqrt((fPow5 * f8) / f20);
        float f21 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f7 * fSqrt * 0.0228f) + 1.0f)) * 43.85965f;
        double d2 = f19;
        return new C0692ol(fAtan2, fSqrt, fPow4, f21, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    /* JADX INFO: renamed from: b */
    public static C0692ol m6212b(float f, float f2, float f3) {
        t03 t03Var = t03.f12173k;
        float f4 = t03Var.f12177d;
        double d = ((double) f) / 100.0d;
        Math.sqrt(d);
        float f5 = t03Var.f12174a + 4.0f;
        float f6 = t03Var.f12182i * f2;
        Math.sqrt(((f2 / ((float) Math.sqrt(d))) * t03Var.f12177d) / f5);
        float f7 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) f6) * 0.0228d) + 1.0d)) * 43.85965f;
        double d2 = (3.1415927f * f3) / 180.0f;
        return new C0692ol(f3, f2, f, f7, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX INFO: renamed from: c */
    public final int m6213c(t03 t03Var) {
        float fSqrt;
        float f = this.f9830b;
        double d = f;
        float f2 = this.f9831c;
        if (d != 0.0d) {
            double d2 = f2;
            if (d2 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f / ((float) Math.sqrt(d2 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float f3 = t03Var.f12179f;
        float f4 = t03Var.f12181h;
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, f3), 0.73d), 1.1111111111111112d);
        double d3 = (this.f9829a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d3) + 3.8d)) * 0.25f;
        float fPow2 = t03Var.f12174a * ((float) Math.pow(((double) f2) / 100.0d, (1.0d / ((double) t03Var.f12177d)) / ((double) t03Var.f12183j)));
        float f5 = fCos * 3846.1538f * t03Var.f12178e * t03Var.f12176c;
        float f6 = fPow2 / t03Var.f12175b;
        float fSin = (float) Math.sin(d3);
        float fCos2 = (float) Math.cos(d3);
        float f7 = (((0.305f + f6) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f5 * 23.0f)));
        float f8 = fCos2 * f7;
        float f9 = f7 * fSin;
        float f10 = f6 * 460.0f;
        float f11 = ((288.0f * f9) + ((451.0f * f8) + f10)) / 1403.0f;
        float f12 = ((f10 - (891.0f * f8)) - (261.0f * f9)) / 1403.0f;
        float f13 = ((f10 - (f8 * 220.0f)) - (f9 * 6300.0f)) / 1403.0f;
        float f14 = 100.0f / f4;
        float fSignum = Math.signum(f11) * f14 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f11)) * 27.13d) / (400.0d - ((double) Math.abs(f11)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f12) * f14 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f12)) * 27.13d) / (400.0d - ((double) Math.abs(f12)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f13) * f14 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f13)) * 27.13d) / (400.0d - ((double) Math.abs(f13)))), 2.380952380952381d));
        float[] fArr = t03Var.f12180g;
        float f15 = fSignum / fArr[0];
        float f16 = fSignum2 / fArr[1];
        float f17 = fSignum3 / fArr[2];
        float[][] fArr2 = xx0.f14606b;
        float[] fArr3 = fArr2[0];
        float f18 = (fArr3[2] * f17) + (fArr3[1] * f16) + (fArr3[0] * f15);
        float[] fArr4 = fArr2[1];
        float f19 = (fArr4[2] * f17) + (fArr4[1] * f16) + (fArr4[0] * f15);
        float[] fArr5 = fArr2[2];
        return AbstractC0997ws.m8322a(f18, f19, (f17 * fArr5[2]) + (f16 * fArr5[1]) + (f15 * fArr5[0]));
    }
}

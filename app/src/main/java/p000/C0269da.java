package p000;

import android.icu.lang.UCharacter;
import com.aadil.virtual.helper.NativeBridge;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: da */
/* JADX INFO: loaded from: classes.dex */
public final class C0269da implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2897a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vt0 f2898b;

    public /* synthetic */ C0269da(vt0 vt0Var, int i) {
        this.f2897a = i;
        this.f2898b = vt0Var;
    }

    /* JADX INFO: renamed from: b */
    private final Object m2203b(Object obj) {
        Object objM8122D;
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        try {
            rg0 rg0Var = (rg0) this.f2898b.invoke(kp1Var);
            if (rg0Var.mo6997b()) {
                return sg0.f11959d;
            }
            gx2 gx2VarMo6996a = rg0Var.mo6996a();
            int iM3559T = gx2VarMo6996a != null ? gx2VarMo6996a.m3559T() : 0;
            int i = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
            if (i == -1 || i == 1) {
                return rg0.f11503c;
            }
            if (iM3559T != 3) {
                return sg0.f11959d;
            }
            try {
                long jM3554O = gx2VarMo6996a.m3554O();
                if (jM3554O < -62135596800000L || jM3554O > 253402300799999L) {
                    objM8122D = sg0.f11959d;
                } else {
                    ug0 ug0Var = rg0.f11501a;
                    objM8122D = w11.m8122D(((int) Math.floorMod(jM3554O, 1000L)) * 1000000, Math.floorDiv(jM3554O, 1000L));
                }
                return objM8122D;
            } catch (Exception unused) {
                return sg0.f11959d;
            }
        } catch (Exception unused2) {
            return sg0.f11959d;
        }
    }

    /* JADX INFO: renamed from: c */
    private final Object m2204c(Object obj) {
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        try {
            rg0 rg0Var = (rg0) this.f2898b.invoke(kp1Var);
            if (rg0Var.mo6997b()) {
                return sg0.f11959d;
            }
            gx2 gx2VarMo6996a = rg0Var.mo6996a();
            int iM3559T = gx2VarMo6996a != null ? gx2VarMo6996a.m3559T() : 0;
            int i = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
            if (i == -1 || i == 1) {
                return rg0.f11503c;
            }
            if (iM3559T != 5) {
                return sg0.f11959d;
            }
            try {
                er2 er2VarM3558S = gx2VarMo6996a.m3558S();
                if (!k61.m4676l(er2VarM3558S.m2797w(), er2VarM3558S.m2798x())) {
                    return sg0.f11959d;
                }
                ug0 ug0Var = rg0.f11501a;
                return w11.m8121C(er2VarM3558S.m2798x() < -9223372036854L ? Math.addExact(Math.multiplyExact(er2VarM3558S.m2798x() + 1, 1000000L), (((long) er2VarM3558S.m2797w()) / 1000) - 1000000) : Math.addExact(Math.multiplyExact(er2VarM3558S.m2798x(), 1000000L), ((long) er2VarM3558S.m2797w()) / 1000));
            } catch (Exception unused) {
                return sg0.f11959d;
            }
        } catch (Exception unused2) {
            return sg0.f11959d;
        }
    }

    /* JADX INFO: renamed from: d */
    private final Object m2205d(Object obj) {
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        try {
            rg0 rg0Var = (rg0) this.f2898b.invoke(kp1Var);
            if (rg0Var.mo6997b()) {
                return sg0.f11959d;
            }
            gx2 gx2VarMo6996a = rg0Var.mo6996a();
            int iM3559T = gx2VarMo6996a != null ? gx2VarMo6996a.m3559T() : 0;
            int i = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
            if (i == -1 || i == 1) {
                return rg0.f11503c;
            }
            if (iM3559T != 5) {
                return sg0.f11959d;
            }
            try {
                er2 er2VarM3558S = gx2VarMo6996a.m3558S();
                if (!k61.m4676l(er2VarM3558S.m2797w(), er2VarM3558S.m2798x())) {
                    return sg0.f11959d;
                }
                ug0 ug0Var = rg0.f11501a;
                return w11.m8121C((er2VarM3558S.m2798x() >= 0 || er2VarM3558S.m2797w() <= 0) ? Math.addExact(Math.multiplyExact(er2VarM3558S.m2798x(), 1000L), ((long) er2VarM3558S.m2797w()) / 1000000) : Math.addExact(Math.multiplyExact(er2VarM3558S.m2798x() + 1, 1000L), (((long) er2VarM3558S.m2797w()) / 1000000) - 1000));
            } catch (Exception unused) {
                return sg0.f11959d;
            }
        } catch (Exception unused2) {
            return sg0.f11959d;
        }
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        Object objM8119A;
        Object objM8119A2;
        Object ug0Var;
        Object ug0Var2;
        ug0 ug0Var3;
        ug0 ug0Var4;
        ug0 ug0Var5;
        ug0 ug0Var6;
        Object objM8122D;
        Object objM8122D2;
        Object objM8121C;
        int i = this.f2897a;
        int iM3559T = 0;
        int i2 = -1;
        vt0 vt0Var = this.f2898b;
        switch (i) {
            case 0:
                kp1 kp1Var = (kp1) obj;
                kp1Var.getClass();
                rg0 rg0Var = (rg0) vt0Var.invoke(kp1Var);
                if (rg0Var.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a = rg0Var.mo6996a();
                iM3559T = gx2VarMo6996a != null ? gx2VarMo6996a.m3559T() : 0;
                int i3 = iM3559T == 0 ? -1 : vw2.f13635a[li2.m5079t(iM3559T)];
                if (i3 == -1 || i3 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T == 3) {
                    try {
                        double dM3554O = gx2VarMo6996a.m3554O();
                        if (dM3554O < 0.0d) {
                            objM8119A = sg0.f11959d;
                        } else {
                            ug0 ug0Var7 = rg0.f11501a;
                            objM8119A = w11.m8119A(Math.sqrt(dM3554O));
                        }
                        return objM8119A;
                    } catch (Exception unused) {
                        return sg0.f11959d;
                    }
                }
                if (iM3559T != 4) {
                    return sg0.f11959d;
                }
                try {
                    double dM3550K = gx2VarMo6996a.m3550K();
                    if (dM3550K < 0.0d) {
                        objM8119A2 = sg0.f11959d;
                    } else {
                        ug0 ug0Var8 = rg0.f11501a;
                        objM8119A2 = w11.m8119A(Math.sqrt(dM3550K));
                    }
                    return objM8119A2;
                } catch (Exception unused2) {
                    return sg0.f11959d;
                }
            case 1:
                kp1 kp1Var2 = (kp1) obj;
                kp1Var2.getClass();
                rg0 rg0Var2 = (rg0) vt0Var.invoke(kp1Var2);
                if (rg0Var2.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a2 = rg0Var2.mo6996a();
                iM3559T = gx2VarMo6996a2 != null ? gx2VarMo6996a2.m3559T() : 0;
                int i4 = iM3559T == 0 ? -1 : vw2.f13635a[li2.m5079t(iM3559T)];
                if (i4 == -1 || i4 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T == 3) {
                    try {
                        long jM3554O = gx2VarMo6996a2.m3554O();
                        ug0 ug0Var9 = rg0.f11501a;
                        return w11.m8121C(jM3554O);
                    } catch (Exception unused3) {
                        return sg0.f11959d;
                    }
                }
                if (iM3559T != 4) {
                    return sg0.f11959d;
                }
                try {
                    double dM3550K2 = gx2VarMo6996a2.m3550K();
                    ug0 ug0Var10 = rg0.f11501a;
                    return w11.m8119A(Math.ceil(dM3550K2));
                } catch (Exception unused4) {
                    return sg0.f11959d;
                }
            case 2:
                kp1 kp1Var3 = (kp1) obj;
                kp1Var3.getClass();
                rg0 rg0Var3 = (rg0) vt0Var.invoke(kp1Var3);
                if (rg0Var3.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a3 = rg0Var3.mo6996a();
                iM3559T = gx2VarMo6996a3 != null ? gx2VarMo6996a3.m3559T() : 0;
                int i5 = iM3559T == 0 ? -1 : vw2.f13635a[li2.m5079t(iM3559T)];
                if (i5 == -1 || i5 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T == 3) {
                    try {
                        long jM3554O2 = gx2VarMo6996a3.m3554O();
                        ug0 ug0Var11 = rg0.f11501a;
                        return w11.m8121C(jM3554O2);
                    } catch (Exception unused5) {
                        return sg0.f11959d;
                    }
                }
                if (iM3559T != 4) {
                    return sg0.f11959d;
                }
                try {
                    double dM3550K3 = gx2VarMo6996a3.m3550K();
                    ug0 ug0Var12 = rg0.f11501a;
                    return w11.m8119A(Math.floor(dM3550K3));
                } catch (Exception unused6) {
                    return sg0.f11959d;
                }
            case 3:
                kp1 kp1Var4 = (kp1) obj;
                kp1Var4.getClass();
                rg0 rg0Var4 = (rg0) vt0Var.invoke(kp1Var4);
                if (rg0Var4.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a4 = rg0Var4.mo6996a();
                iM3559T = gx2VarMo6996a4 != null ? gx2VarMo6996a4.m3559T() : 0;
                int i6 = iM3559T == 0 ? -1 : vw2.f13635a[li2.m5079t(iM3559T)];
                if (i6 == -1 || i6 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T == 3) {
                    try {
                        long jM3554O3 = gx2VarMo6996a4.m3554O();
                        ug0 ug0Var13 = rg0.f11501a;
                        return w11.m8121C(jM3554O3);
                    } catch (Exception unused7) {
                        return sg0.f11959d;
                    }
                }
                if (iM3559T != 4) {
                    return sg0.f11959d;
                }
                try {
                    double dM3550K4 = gx2VarMo6996a4.m3550K();
                    ug0 ug0Var14 = rg0.f11501a;
                    if (Math.abs(dM3550K4) <= Double.MAX_VALUE) {
                        double d = dM3550K4 % 1.0d;
                        double d2 = dM3550K4 - d;
                        dM3550K4 = Math.abs(d) >= 0.5d ? ((double) (dM3550K4 < 0.0d ? -1 : 1)) + d2 : d2;
                    }
                    return w11.m8119A(dM3550K4);
                } catch (Exception unused8) {
                    return sg0.f11959d;
                }
            case 4:
                kp1 kp1Var5 = (kp1) obj;
                kp1Var5.getClass();
                try {
                    gx2 gx2VarMo6996a5 = ((rg0) vt0Var.invoke(kp1Var5)).mo6996a();
                    if (gx2VarMo6996a5 == null) {
                        return rg0.f11503c;
                    }
                    int iM3559T2 = gx2VarMo6996a5.m3559T();
                    if (iM3559T2 != 0) {
                        i2 = qw2.f11257a[li2.m5079t(iM3559T2)];
                    }
                    if (i2 == 1) {
                        return rg0.f11503c;
                    }
                    if (i2 != 2) {
                        return sg0.f11959d;
                    }
                    List listMo2206a = gx2VarMo6996a5.m3547G().mo2206a();
                    listMo2206a.getClass();
                    ug0 ug0Var15 = rg0.f11501a;
                    long size = listMo2206a.size();
                    rx2 rx2Var = rx2.f11715a;
                    fx2 fx2VarM3539b0 = gx2.m3539b0();
                    fx2VarM3539b0.m3192j(size);
                    return new ug0((gx2) fx2VarM3539b0.m3525b());
                } catch (Exception unused9) {
                    return sg0.f11959d;
                }
            case 5:
                kp1 kp1Var6 = (kp1) obj;
                kp1Var6.getClass();
                try {
                    rg0 rg0Var5 = (rg0) vt0Var.invoke(kp1Var6);
                    if (rg0Var5.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a6 = rg0Var5.mo6996a();
                    iM3559T = gx2VarMo6996a6 != null ? gx2VarMo6996a6.m3559T() : 0;
                    int i7 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i7 == -1 || i7 == 1) {
                        return rg0.f11503c;
                    }
                    if (iM3559T != 2) {
                        return sg0.f11959d;
                    }
                    try {
                        boolean zM3548H = gx2VarMo6996a6.m3548H();
                        ug0 ug0Var16 = rg0.f11501a;
                        return w11.m8125z(!zM3548H);
                    } catch (Exception unused10) {
                        return sg0.f11959d;
                    }
                } catch (Exception unused11) {
                    return sg0.f11959d;
                }
            case 6:
                kp1 kp1Var7 = (kp1) obj;
                kp1Var7.getClass();
                try {
                    rg0 rg0Var6 = (rg0) vt0Var.invoke(kp1Var7);
                    ug0 ug0Var17 = rg0.f11501a;
                    return w11.m8125z(rg0Var6.mo6997b());
                } catch (Exception unused12) {
                    return sg0.f11959d;
                }
            case 7:
                kp1 kp1Var8 = (kp1) obj;
                kp1Var8.getClass();
                try {
                    rg0 rg0Var7 = (rg0) vt0Var.invoke(kp1Var8);
                    if (mb1.m5298b(rg0Var7, sg0.f11959d)) {
                        return rg0Var7;
                    }
                    if (mb1.m5298b(rg0Var7, tg0.f12374d)) {
                        return rg0.f11502b;
                    }
                    if (rg0Var7 instanceof ug0) {
                        return rg0.f11501a;
                    }
                    throw new C0961vt(5);
                } catch (Exception unused13) {
                    return sg0.f11959d;
                }
            case 8:
                kp1 kp1Var9 = (kp1) obj;
                kp1Var9.getClass();
                rg0 rg0Var8 = (rg0) vt0Var.invoke(kp1Var9);
                if (rg0Var8.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a7 = rg0Var8.mo6996a();
                iM3559T = gx2VarMo6996a7 != null ? gx2VarMo6996a7.m3559T() : 0;
                int i8 = iM3559T == 0 ? -1 : vw2.f13635a[li2.m5079t(iM3559T)];
                if (i8 == -1 || i8 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T == 3) {
                    try {
                        gx2VarMo6996a7.m3554O();
                        return rg0.f11502b;
                    } catch (Exception unused14) {
                        return sg0.f11959d;
                    }
                }
                if (iM3559T != 4) {
                    return sg0.f11959d;
                }
                try {
                    double dM3550K5 = gx2VarMo6996a7.m3550K();
                    ug0 ug0Var18 = rg0.f11501a;
                    return w11.m8125z(Double.isNaN(dM3550K5));
                } catch (Exception unused15) {
                    return sg0.f11959d;
                }
            case 9:
                kp1 kp1Var10 = (kp1) obj;
                kp1Var10.getClass();
                rg0 rg0Var9 = (rg0) vt0Var.invoke(kp1Var10);
                if (rg0Var9.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a8 = rg0Var9.mo6996a();
                iM3559T = gx2VarMo6996a8 != null ? gx2VarMo6996a8.m3559T() : 0;
                int i9 = iM3559T == 0 ? -1 : vw2.f13635a[li2.m5079t(iM3559T)];
                if (i9 == -1 || i9 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T == 3) {
                    try {
                        gx2VarMo6996a8.m3554O();
                        return rg0.f11501a;
                    } catch (Exception unused16) {
                        return sg0.f11959d;
                    }
                }
                if (iM3559T != 4) {
                    return sg0.f11959d;
                }
                try {
                    double dM3550K6 = gx2VarMo6996a8.m3550K();
                    ug0 ug0Var19 = rg0.f11501a;
                    return w11.m8125z(!Double.isNaN(dM3550K6));
                } catch (Exception unused17) {
                    return sg0.f11959d;
                }
            case 10:
                kp1 kp1Var11 = (kp1) obj;
                kp1Var11.getClass();
                rg0 rg0Var10 = (rg0) vt0Var.invoke(kp1Var11);
                if (rg0Var10.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a9 = rg0Var10.mo6996a();
                iM3559T = gx2VarMo6996a9 != null ? gx2VarMo6996a9.m3559T() : 0;
                int i10 = iM3559T == 0 ? -1 : vw2.f13635a[li2.m5079t(iM3559T)];
                if (i10 == -1 || i10 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T != 7) {
                    if (iM3559T != 6) {
                        return sg0.f11959d;
                    }
                    try {
                        String strM3557R = gx2VarMo6996a9.m3557R();
                        ug0 ug0Var20 = rg0.f11501a;
                        byte[] bytes = strM3557R.getBytes(AbstractC0077bo.f1357a);
                        bytes.getClass();
                        long length = bytes.length;
                        rx2 rx2Var2 = rx2.f11715a;
                        fx2 fx2VarM3539b1 = gx2.m3539b0();
                        fx2VarM3539b1.m3192j(length);
                        ug0Var = new ug0((gx2) fx2VarM3539b1.m3525b());
                    } catch (Exception unused18) {
                        ug0Var = sg0.f11959d;
                    }
                    break;
                } else {
                    try {
                        AbstractC0074bl abstractC0074blM3549I = gx2VarMo6996a9.m3549I();
                        ug0 ug0Var21 = rg0.f11501a;
                        long size2 = abstractC0074blM3549I.size();
                        rx2 rx2Var3 = rx2.f11715a;
                        fx2 fx2VarM3539b2 = gx2.m3539b0();
                        fx2VarM3539b2.m3192j(size2);
                        ug0Var = new ug0((gx2) fx2VarM3539b2.m3525b());
                    } catch (Exception unused19) {
                        ug0Var = sg0.f11959d;
                    }
                    break;
                }
                return ug0Var;
            case 11:
                kp1 kp1Var12 = (kp1) obj;
                kp1Var12.getClass();
                try {
                    rg0 rg0Var11 = (rg0) vt0Var.invoke(kp1Var12);
                    if (rg0Var11.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a10 = rg0Var11.mo6996a();
                    int iM3559T3 = gx2VarMo6996a10 != null ? gx2VarMo6996a10.m3559T() : 0;
                    int i11 = iM3559T3 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T3)];
                    if (i11 == -1 || i11 == 1) {
                        return rg0.f11503c;
                    }
                    if (iM3559T3 != 6) {
                        return sg0.f11959d;
                    }
                    try {
                        String strM3557R2 = gx2VarMo6996a10.m3557R();
                        ug0 ug0Var22 = rg0.f11501a;
                        long jCodePointCount = strM3557R2.codePointCount(0, strM3557R2.length());
                        rx2 rx2Var4 = rx2.f11715a;
                        fx2 fx2VarM3539b3 = gx2.m3539b0();
                        fx2VarM3539b3.m3192j(jCodePointCount);
                        ug0Var2 = new ug0((gx2) fx2VarM3539b3.m3525b());
                        break;
                    } catch (Exception unused20) {
                        ug0Var2 = sg0.f11959d;
                    }
                    return ug0Var2;
                } catch (Exception unused21) {
                    return sg0.f11959d;
                }
            case 12:
                kp1 kp1Var13 = (kp1) obj;
                kp1Var13.getClass();
                try {
                    rg0 rg0Var12 = (rg0) vt0Var.invoke(kp1Var13);
                    if (rg0Var12.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a11 = rg0Var12.mo6996a();
                    int iM3559T4 = gx2VarMo6996a11 != null ? gx2VarMo6996a11.m3559T() : 0;
                    int i12 = iM3559T4 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T4)];
                    if (i12 == -1 || i12 == 1) {
                        return rg0.f11503c;
                    }
                    gx2 gx2VarMo6996a12 = rg0Var12.mo6996a();
                    gx2VarMo6996a12.getClass();
                    int iM3559T5 = gx2VarMo6996a12.m3559T();
                    if (iM3559T5 != 0) {
                        i2 = xk2.f14473a[li2.m5079t(iM3559T5)];
                    }
                    if (i2 == 1) {
                        ug0 ug0Var23 = rg0.f11501a;
                        String strM3557R3 = gx2VarMo6996a12.m3557R();
                        strM3557R3.getClass();
                        String lowerCase = strM3557R3.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        ug0Var3 = new ug0(rx2.m7128n(lowerCase));
                    } else {
                        if (i2 != 2) {
                            return sg0.f11959d;
                        }
                        byte[] bArrM1087H = gx2VarMo6996a12.m3549I().m1087H();
                        int length2 = bArrM1087H.length;
                        while (iM3559T < length2) {
                            bArrM1087H[iM3559T] = UCharacter.isUpperCase(bArrM1087H[iM3559T]) ? (byte) UCharacter.toLowerCase(bArrM1087H[iM3559T]) : bArrM1087H[iM3559T];
                            iM3559T++;
                        }
                        ug0 ug0Var24 = rg0.f11501a;
                        ug0Var3 = new ug0(rx2.m7131q(bArrM1087H));
                    }
                    return ug0Var3;
                } catch (Exception unused22) {
                    return sg0.f11959d;
                }
            case 13:
                kp1 kp1Var14 = (kp1) obj;
                kp1Var14.getClass();
                try {
                    rg0 rg0Var13 = (rg0) vt0Var.invoke(kp1Var14);
                    if (rg0Var13.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a13 = rg0Var13.mo6996a();
                    int iM3559T6 = gx2VarMo6996a13 != null ? gx2VarMo6996a13.m3559T() : 0;
                    int i13 = iM3559T6 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T6)];
                    if (i13 == -1 || i13 == 1) {
                        return rg0.f11503c;
                    }
                    gx2 gx2VarMo6996a14 = rg0Var13.mo6996a();
                    gx2VarMo6996a14.getClass();
                    int iM3559T7 = gx2VarMo6996a14.m3559T();
                    if (iM3559T7 != 0) {
                        i2 = xk2.f14473a[li2.m5079t(iM3559T7)];
                    }
                    if (i2 == 1) {
                        ug0 ug0Var25 = rg0.f11501a;
                        String strM3557R4 = gx2VarMo6996a14.m3557R();
                        strM3557R4.getClass();
                        String upperCase = strM3557R4.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        ug0Var4 = new ug0(rx2.m7128n(upperCase));
                    } else {
                        if (i2 != 2) {
                            return sg0.f11959d;
                        }
                        byte[] bArrM1087H2 = gx2VarMo6996a14.m3549I().m1087H();
                        int length3 = bArrM1087H2.length;
                        while (iM3559T < length3) {
                            bArrM1087H2[iM3559T] = UCharacter.isLowerCase(bArrM1087H2[iM3559T]) ? (byte) UCharacter.toUpperCase(bArrM1087H2[iM3559T]) : bArrM1087H2[iM3559T];
                            iM3559T++;
                        }
                        ug0 ug0Var26 = rg0.f11501a;
                        ug0Var4 = new ug0(rx2.m7131q(bArrM1087H2));
                    }
                    return ug0Var4;
                } catch (Exception unused23) {
                    return sg0.f11959d;
                }
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                kp1 kp1Var15 = (kp1) obj;
                kp1Var15.getClass();
                try {
                    rg0 rg0Var14 = (rg0) vt0Var.invoke(kp1Var15);
                    if (rg0Var14.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a15 = rg0Var14.mo6996a();
                    int iM3559T8 = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3559T() : 0;
                    int i14 = iM3559T8 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T8)];
                    if (i14 == -1 || i14 == 1) {
                        return rg0.f11503c;
                    }
                    gx2 gx2VarMo6996a16 = rg0Var14.mo6996a();
                    gx2VarMo6996a16.getClass();
                    int iM3559T9 = gx2VarMo6996a16.m3559T();
                    if (iM3559T9 != 0) {
                        i2 = xk2.f14473a[li2.m5079t(iM3559T9)];
                    }
                    if (i2 == 1) {
                        ug0 ug0Var27 = rg0.f11501a;
                        String strM3557R5 = gx2VarMo6996a16.m3557R();
                        strM3557R5.getClass();
                        ug0Var5 = new ug0(rx2.m7128n(cy0.m2077f(strM3557R5)));
                    } else if (i2 == 2) {
                        ug0 ug0Var28 = rg0.f11501a;
                        AbstractC0074bl abstractC0074blM3549I2 = gx2VarMo6996a16.m3549I();
                        abstractC0074blM3549I2.getClass();
                        byte[] bArrM2075d = cy0.m2075d(abstractC0074blM3549I2);
                        C1100zk c1100zkM1078w = AbstractC0074bl.m1078w(bArrM2075d, 0, bArrM2075d.length);
                        fx2 fx2VarM3539b4 = gx2.m3539b0();
                        fx2VarM3539b4.m3527d();
                        gx2.m3542v((gx2) fx2VarM3539b4.f4710b, c1100zkM1078w);
                        ug0Var5 = new ug0((gx2) fx2VarM3539b4.m3525b());
                    } else {
                        if (i2 != 3) {
                            return sg0.f11959d;
                        }
                        ug0 ug0Var29 = rg0.f11501a;
                        List listMo2206a2 = gx2VarMo6996a16.m3547G().mo2206a();
                        listMo2206a2.getClass();
                        ug0Var5 = new ug0(rx2.m7129o(AbstractC0617ms.m5435U(listMo2206a2)));
                    }
                    return ug0Var5;
                } catch (Exception unused24) {
                    return sg0.f11959d;
                }
            case 15:
                kp1 kp1Var16 = (kp1) obj;
                kp1Var16.getClass();
                try {
                    rg0 rg0Var15 = (rg0) vt0Var.invoke(kp1Var16);
                    if (rg0Var15.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a17 = rg0Var15.mo6996a();
                    int iM3559T10 = gx2VarMo6996a17 != null ? gx2VarMo6996a17.m3559T() : 0;
                    int i15 = iM3559T10 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T10)];
                    if (i15 == -1 || i15 == 1) {
                        return rg0.f11503c;
                    }
                    gx2 gx2VarMo6996a18 = rg0Var15.mo6996a();
                    gx2VarMo6996a18.getClass();
                    int iM3559T11 = gx2VarMo6996a18.m3559T();
                    if (iM3559T11 != 0) {
                        i2 = xk2.f14473a[li2.m5079t(iM3559T11)];
                    }
                    if (i2 == 1) {
                        ug0 ug0Var30 = rg0.f11501a;
                        C1066yn c1066yn = C1066yn.f15046s;
                        String strM3557R6 = gx2VarMo6996a18.m3557R();
                        c1066yn.getClass();
                        int length4 = strM3557R6.length();
                        while (iM3559T < length4 && c1066yn.mo3374u(strM3557R6.charAt(iM3559T))) {
                            iM3559T++;
                        }
                        int i16 = length4 - 1;
                        while (i16 > iM3559T && c1066yn.mo3374u(strM3557R6.charAt(i16))) {
                            i16--;
                        }
                        String string = strM3557R6.subSequence(iM3559T, i16 + 1).toString();
                        string.getClass();
                        ug0Var6 = new ug0(rx2.m7128n(string));
                    } else {
                        if (i2 != 2) {
                            return sg0.f11959d;
                        }
                        AbstractC0074bl abstractC0074blM3549I3 = gx2VarMo6996a18.m3549I();
                        while (iM3559T < abstractC0074blM3549I3.size() && Character.isWhitespace(abstractC0074blM3549I3.mo1090s(iM3559T))) {
                            iM3559T++;
                        }
                        int size3 = abstractC0074blM3549I3.size() - 1;
                        while (size3 >= iM3559T && Character.isWhitespace(abstractC0074blM3549I3.mo1090s(size3))) {
                            size3--;
                        }
                        if (iM3559T > size3) {
                            ug0 ug0Var31 = rg0.f11501a;
                            ug0Var6 = new ug0(rx2.m7131q(AbstractC0074bl.f1327b.m1087H()));
                        } else {
                            ug0 ug0Var32 = rg0.f11501a;
                            ug0Var6 = new ug0(rx2.m7131q(abstractC0074blM3549I3.mo1085F(iM3559T, size3 + 1).m1087H()));
                        }
                    }
                    return ug0Var6;
                } catch (Exception unused25) {
                    return sg0.f11959d;
                }
            case 16:
                kp1 kp1Var17 = (kp1) obj;
                kp1Var17.getClass();
                try {
                    rg0 rg0Var16 = (rg0) vt0Var.invoke(kp1Var17);
                    if (rg0Var16.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a19 = rg0Var16.mo6996a();
                    iM3559T = gx2VarMo6996a19 != null ? gx2VarMo6996a19.m3559T() : 0;
                    int i17 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i17 == -1 || i17 == 1) {
                        return rg0.f11503c;
                    }
                    if (iM3559T != 3) {
                        return sg0.f11959d;
                    }
                    try {
                        long jM3554O4 = gx2VarMo6996a19.m3554O();
                        if (jM3554O4 < -62135596800000000L || jM3554O4 > 253402300799999999L) {
                            objM8122D = sg0.f11959d;
                        } else {
                            ug0 ug0Var33 = rg0.f11501a;
                            objM8122D = w11.m8122D(((int) Math.floorMod(jM3554O4, 1000000L)) * 1000, Math.floorDiv(jM3554O4, 1000000L));
                        }
                        return objM8122D;
                    } catch (Exception unused26) {
                        return sg0.f11959d;
                    }
                } catch (Exception unused27) {
                    return sg0.f11959d;
                }
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return m2203b(obj);
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                kp1 kp1Var18 = (kp1) obj;
                kp1Var18.getClass();
                try {
                    rg0 rg0Var17 = (rg0) vt0Var.invoke(kp1Var18);
                    if (rg0Var17.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a20 = rg0Var17.mo6996a();
                    int iM3559T12 = gx2VarMo6996a20 != null ? gx2VarMo6996a20.m3559T() : 0;
                    int i18 = iM3559T12 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T12)];
                    if (i18 == -1 || i18 == 1) {
                        return rg0.f11503c;
                    }
                    if (iM3559T12 != 3) {
                        return sg0.f11959d;
                    }
                    try {
                        long jM3554O5 = gx2VarMo6996a20.m3554O();
                        if (jM3554O5 < -62135596800L || jM3554O5 > 253402300799L) {
                            objM8122D2 = sg0.f11959d;
                        } else {
                            ug0 ug0Var34 = rg0.f11501a;
                            objM8122D2 = w11.m8122D(0, jM3554O5);
                        }
                        return objM8122D2;
                    } catch (Exception unused28) {
                        return sg0.f11959d;
                    }
                } catch (Exception unused29) {
                    return sg0.f11959d;
                }
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                return m2204c(obj);
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                return m2205d(obj);
            default:
                kp1 kp1Var19 = (kp1) obj;
                kp1Var19.getClass();
                try {
                    rg0 rg0Var18 = (rg0) vt0Var.invoke(kp1Var19);
                    if (rg0Var18.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a21 = rg0Var18.mo6996a();
                    iM3559T = gx2VarMo6996a21 != null ? gx2VarMo6996a21.m3559T() : 0;
                    int i19 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i19 == -1 || i19 == 1) {
                        return rg0.f11503c;
                    }
                    if (iM3559T != 5) {
                        return sg0.f11959d;
                    }
                    try {
                        er2 er2VarM3558S = gx2VarMo6996a21.m3558S();
                        if (k61.m4676l(er2VarM3558S.m2797w(), er2VarM3558S.m2798x())) {
                            long jM2797w = er2VarM3558S.m2797w();
                            if (0 > jM2797w || jM2797w >= 1000000000) {
                                objM8121C = sg0.f11959d;
                            } else {
                                ug0 ug0Var35 = rg0.f11501a;
                                objM8121C = w11.m8121C(er2VarM3558S.m2798x());
                            }
                        } else {
                            objM8121C = sg0.f11959d;
                        }
                        return objM8121C;
                    } catch (Exception unused30) {
                        return sg0.f11959d;
                    }
                } catch (Exception unused31) {
                    return sg0.f11959d;
                }
        }
    }
}

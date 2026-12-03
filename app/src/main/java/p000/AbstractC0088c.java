package p000;

import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: renamed from: c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0088c {

    /* JADX INFO: renamed from: a */
    public static final C0110cl f1506a;

    /* JADX INFO: renamed from: b */
    public static final C0110cl f1507b;

    /* JADX INFO: renamed from: c */
    public static final C0110cl f1508c;

    /* JADX INFO: renamed from: d */
    public static final C0110cl f1509d;

    /* JADX INFO: renamed from: e */
    public static final C0110cl f1510e;

    static {
        C0110cl c0110cl = C0110cl.f1730d;
        f1506a = po2.m6533D("/");
        f1507b = po2.m6533D("\\");
        f1508c = po2.m6533D("/\\");
        f1509d = po2.m6533D(".");
        f1510e = po2.m6533D("..");
    }

    /* JADX INFO: renamed from: a */
    public static final int m1271a(hw1 hw1Var) {
        C0110cl c0110cl = hw1Var.f5263a;
        if (c0110cl.mo1437q() != 0) {
            if (c0110cl.mo1441w(0) != 47) {
                if (c0110cl.mo1441w(0) == 92) {
                    if (c0110cl.mo1437q() > 2 && c0110cl.mo1441w(1) == 92) {
                        C0110cl c0110cl2 = f1507b;
                        c0110cl2.getClass();
                        int iMo1439t = c0110cl.mo1439t(c0110cl2.mo1440v(), 2);
                        return iMo1439t == -1 ? c0110cl.mo1437q() : iMo1439t;
                    }
                } else if (c0110cl.mo1437q() > 2 && c0110cl.mo1441w(1) == 58 && c0110cl.mo1441w(2) == 92) {
                    char cMo1441w = (char) c0110cl.mo1441w(0);
                    if ('a' <= cMo1441w && cMo1441w < '{') {
                        return 3;
                    }
                    if ('A' <= cMo1441w && cMo1441w < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static final hw1 m1272b(hw1 hw1Var, hw1 hw1Var2, boolean z) {
        hw1Var2.getClass();
        if (m1271a(hw1Var2) != -1 || hw1Var2.m3906d() != null) {
            return hw1Var2;
        }
        C0110cl c0110clM1273c = m1273c(hw1Var);
        if (c0110clM1273c == null && (c0110clM1273c = m1273c(hw1Var2)) == null) {
            c0110clM1273c = m1276f(hw1.f5262b);
        }
        C0802rj c0802rj = new C0802rj();
        c0802rj.m7019H(hw1Var.f5263a);
        if (c0802rj.f11564b > 0) {
            c0802rj.m7019H(c0110clM1273c);
        }
        c0802rj.m7019H(hw1Var2.f5263a);
        return m1274d(c0802rj, z);
    }

    /* JADX INFO: renamed from: c */
    public static final C0110cl m1273c(hw1 hw1Var) {
        C0110cl c0110cl = hw1Var.f5263a;
        C0110cl c0110cl2 = f1506a;
        if (C0110cl.m1425u(c0110cl, c0110cl2) != -1) {
            return c0110cl2;
        }
        C0110cl c0110cl3 = hw1Var.f5263a;
        C0110cl c0110cl4 = f1507b;
        if (C0110cl.m1425u(c0110cl3, c0110cl4) != -1) {
            return c0110cl4;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0294  */
    /* JADX WARN: Code duplicated, block: B:225:0x0298 A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final hw1 m1274d(C0802rj c0802rj, boolean z) throws EOFException {
        hw1 hw1Var;
        int i;
        long j;
        long j2;
        long j3;
        long j4;
        byte b;
        C0110cl c0110cl;
        char cM7033x;
        C0110cl c0110cl2;
        C0110cl c0110clMo5217e;
        int i2;
        long j5;
        de2 de2Var;
        long j6;
        int i3;
        C0802rj c0802rj2 = new C0802rj();
        int i4 = 0;
        C0110cl c0110clM1275e = null;
        while (true) {
            C0110cl c0110cl3 = f1506a;
            c0110cl3.getClass();
            int iMo1437q = c0110cl3.mo1437q();
            long j7 = 1;
            if (iMo1437q < 0) {
                j3 = 1;
                j2 = 0;
                hw1Var = null;
                i = 0;
                j = -1;
            } else {
                hw1Var = null;
                i = 0;
                long j8 = iMo1437q;
                j = -1;
                if (j8 <= c0802rj.f11564b && iMo1437q <= c0110cl3.mo1437q()) {
                    if (iMo1437q != 0) {
                        byte[] bArr = AbstractC0052b.f1065a;
                        do0.m2308k(c0110cl3.mo1437q(), 0L, j8);
                        if (iMo1437q <= 0) {
                            pt1.m6581o("byteCount == 0");
                            return null;
                        }
                        long j9 = c0802rj.f11564b;
                        long j10 = 1 > j9 ? j9 : 1L;
                        if (0 == j10) {
                            j3 = 1;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            de2 de2Var2 = c0802rj.f11563a;
                            if (de2Var2 == null) {
                                j3 = 1;
                            } else {
                                if (j9 < 0) {
                                    while (j9 > 0) {
                                        de2Var2 = de2Var2.f2970g;
                                        de2Var2.getClass();
                                        j9 -= (long) (de2Var2.f2966c - de2Var2.f2965b);
                                        j7 = j7;
                                    }
                                    j3 = j7;
                                    byte[] bArrMo1440v = c0110cl3.mo1440v();
                                    byte b2 = bArrMo1440v[0];
                                    long j11 = j9;
                                    long jMin = Math.min(j10, (c0802rj.f11564b - j8) + j3);
                                    long j12 = 0;
                                    while (true) {
                                        if (j11 < jMin) {
                                            byte[] bArr2 = de2Var2.f2964a;
                                            long j13 = jMin;
                                            int iMin = (int) Math.min(de2Var2.f2966c, (((long) de2Var2.f2965b) + j13) - j11);
                                            for (int i5 = (int) ((((long) de2Var2.f2965b) + j12) - j11); i5 < iMin; i5++) {
                                                if (bArr2[i5] == b2 && AbstractC0052b.m806a(de2Var2, i5 + 1, bArrMo1440v, 1, iMo1437q)) {
                                                    j4 = ((long) (i5 - de2Var2.f2965b)) + j11;
                                                    break;
                                                }
                                            }
                                            j12 = j11 + ((long) (de2Var2.f2966c - de2Var2.f2965b));
                                            de2Var2 = de2Var2.f2969f;
                                            de2Var2.getClass();
                                            j11 = j12;
                                            jMin = j13;
                                        }
                                    }
                                } else {
                                    j3 = 1;
                                    long j14 = 0;
                                    while (true) {
                                        long j15 = ((long) (de2Var2.f2966c - de2Var2.f2965b)) + j14;
                                        if (j15 > 0) {
                                            break;
                                        }
                                        de2Var2 = de2Var2.f2969f;
                                        de2Var2.getClass();
                                        j14 = j15;
                                    }
                                    byte[] bArrMo1440v2 = c0110cl3.mo1440v();
                                    byte b3 = bArrMo1440v2[0];
                                    long jMin2 = Math.min(j10, (c0802rj.f11564b - j8) + 1);
                                    long j16 = 0;
                                    while (true) {
                                        if (j14 < jMin2) {
                                            byte[] bArr3 = de2Var2.f2964a;
                                            long j17 = j14;
                                            long j18 = jMin2;
                                            int iMin2 = (int) Math.min(de2Var2.f2966c, (((long) de2Var2.f2965b) + j18) - j17);
                                            for (int i6 = (int) ((((long) de2Var2.f2965b) + j16) - j17); i6 < iMin2; i6++) {
                                                if (bArr3[i6] == b3 && AbstractC0052b.m806a(de2Var2, i6 + 1, bArrMo1440v2, 1, iMo1437q)) {
                                                    j4 = ((long) (i6 - de2Var2.f2965b)) + j17;
                                                    break;
                                                }
                                            }
                                            j16 = j17 + ((long) (de2Var2.f2966c - de2Var2.f2965b));
                                            de2Var2 = de2Var2.f2969f;
                                            de2Var2.getClass();
                                            j14 = j16;
                                            jMin2 = j18;
                                        }
                                    }
                                }
                                if (j4 == -1) {
                                }
                            }
                        }
                        j4 = -1;
                        if (j4 == -1) {
                        }
                    }
                    b = c0802rj.readByte();
                    if (c0110clM1275e == null) {
                        c0110clM1275e = m1275e(b);
                    }
                    i4++;
                } else {
                    j3 = 1;
                    j2 = 0;
                }
            }
            c0110cl = f1507b;
            c0110cl.getClass();
            int iMo1437q2 = c0110cl.mo1437q();
            if (iMo1437q2 < 0) {
                break;
            }
            long j19 = iMo1437q2;
            if (j19 > c0802rj.f11564b || iMo1437q2 > c0110cl.mo1437q()) {
                break;
            }
            if (iMo1437q2 != 0) {
                byte[] bArr4 = AbstractC0052b.f1065a;
                do0.m2308k(c0110cl.mo1437q(), 0L, j19);
                if (iMo1437q2 <= 0) {
                    pt1.m6581o("byteCount == 0");
                    return hw1Var;
                }
                long j20 = c0802rj.f11564b;
                long j21 = j3 > j20 ? j20 : j3;
                if (j2 == j21 || (de2Var = c0802rj.f11563a) == null) {
                    j5 = j;
                } else if (j20 < j2) {
                    while (j20 > j2) {
                        de2Var = de2Var.f2970g;
                        de2Var.getClass();
                        j20 -= (long) (de2Var.f2966c - de2Var.f2965b);
                    }
                    byte[] bArrMo1440v3 = c0110cl.mo1440v();
                    byte b4 = bArrMo1440v3[i];
                    j6 = j20;
                    long jMin3 = Math.min(j21, (c0802rj.f11564b - j19) + j3);
                    long j22 = j2;
                    while (true) {
                        if (j6 < jMin3) {
                            byte[] bArr5 = de2Var.f2964a;
                            long j23 = jMin3;
                            int iMin3 = (int) Math.min(de2Var.f2966c, (((long) de2Var.f2965b) + j23) - j6);
                            i3 = (int) ((((long) de2Var.f2965b) + j22) - j6);
                            while (true) {
                                if (i3 >= iMin3) {
                                    j22 = j6 + ((long) (de2Var.f2966c - de2Var.f2965b));
                                    de2Var = de2Var.f2969f;
                                    de2Var.getClass();
                                    j6 = j22;
                                    jMin3 = j23;
                                } else if (bArr5[i3] == b4 && AbstractC0052b.m806a(de2Var, i3 + 1, bArrMo1440v3, 1, iMo1437q2)) {
                                    j5 = ((long) (i3 - de2Var.f2965b)) + j6;
                                } else {
                                    i3++;
                                }
                            }
                        } else {
                            j5 = j;
                        }
                    }
                } else {
                    long j24 = j2;
                    while (true) {
                        long j25 = ((long) (de2Var.f2966c - de2Var.f2965b)) + j24;
                        if (j25 > j2) {
                            break;
                        }
                        de2Var = de2Var.f2969f;
                        de2Var.getClass();
                        j24 = j25;
                    }
                    byte[] bArrMo1440v4 = c0110cl.mo1440v();
                    byte b5 = bArrMo1440v4[i];
                    j6 = j24;
                    long jMin4 = Math.min(j21, (c0802rj.f11564b - j19) + j3);
                    long j26 = j2;
                    while (true) {
                        if (j6 < jMin4) {
                            byte[] bArr6 = de2Var.f2964a;
                            long j27 = jMin4;
                            int iMin4 = (int) Math.min(de2Var.f2966c, (((long) de2Var.f2965b) + j27) - j6);
                            i3 = (int) ((((long) de2Var.f2965b) + j26) - j6);
                            while (true) {
                                if (i3 >= iMin4) {
                                    j26 = j6 + ((long) (de2Var.f2966c - de2Var.f2965b));
                                    de2Var = de2Var.f2969f;
                                    de2Var.getClass();
                                    j6 = j26;
                                    jMin4 = j27;
                                } else if (bArr6[i3] == b5 && AbstractC0052b.m806a(de2Var, i3 + 1, bArrMo1440v4, 1, iMo1437q2)) {
                                    j5 = ((long) (i3 - de2Var.f2965b)) + j6;
                                } else {
                                    i3++;
                                }
                            }
                        } else {
                            j5 = j;
                        }
                    }
                }
                if (j5 == j) {
                    break;
                }
            }
            b = c0802rj.readByte();
            if (c0110clM1275e == null) {
                c0110clM1275e = m1275e(b);
            }
            i4++;
        }
        int i7 = (i4 < 2 || !mb1.m5298b(c0110clM1275e, c0110cl)) ? i : 1;
        C0110cl c0110cl4 = f1508c;
        if (i7 != 0) {
            c0110clM1275e.getClass();
            c0802rj2.m7019H(c0110clM1275e);
            c0802rj2.m7019H(c0110clM1275e);
        } else if (i4 > 0) {
            c0110clM1275e.getClass();
            c0802rj2.m7019H(c0110clM1275e);
        } else {
            long jM7035z = c0802rj.m7035z(c0110cl4);
            if (c0110clM1275e == null) {
                c0110clM1275e = jM7035z == j ? m1276f(hw1.f5262b) : m1275e(c0802rj.m7033x(jM7035z));
            }
            if (mb1.m5298b(c0110clM1275e, c0110cl) && c0802rj.f11564b >= 2 && c0802rj.m7033x(j3) == 58 && (('a' <= (cM7033x = (char) c0802rj.m7033x(j2)) && cM7033x < '{') || ('A' <= cM7033x && cM7033x < '['))) {
                if (jM7035z == 2) {
                    c0802rj2.mo142m(3L, c0802rj);
                } else {
                    c0802rj2.mo142m(2L, c0802rj);
                }
            }
        }
        int i8 = c0802rj2.f11564b > 0 ? 1 : i;
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean zMo5222j = c0802rj.mo5222j();
            c0110cl2 = f1509d;
            if (zMo5222j) {
                break;
            }
            long jM7035z2 = c0802rj.m7035z(c0110cl4);
            if (jM7035z2 == j) {
                c0110clMo5217e = c0802rj.mo5217e(c0802rj.f11564b);
            } else {
                c0110clMo5217e = c0802rj.mo5217e(jM7035z2);
                c0802rj.readByte();
            }
            C0110cl c0110cl5 = f1510e;
            if (mb1.m5298b(c0110clMo5217e, c0110cl5)) {
                if (i8 == 0 || !arrayList.isEmpty()) {
                    if (!z || (i8 == 0 && (arrayList.isEmpty() || mb1.m5298b(AbstractC0617ms.m5432R(arrayList), c0110cl5)))) {
                        arrayList.add(c0110clMo5217e);
                    } else {
                        if (i7 != 0) {
                            i2 = 1;
                            if (arrayList.size() != 1) {
                            }
                        } else {
                            i2 = 1;
                        }
                        if (!arrayList.isEmpty()) {
                            arrayList.remove(arrayList.size() - i2);
                        }
                    }
                }
            } else if (!mb1.m5298b(c0110clMo5217e, c0110cl2) && !mb1.m5298b(c0110clMo5217e, C0110cl.f1730d)) {
                arrayList.add(c0110clMo5217e);
            }
        }
        int size = arrayList.size();
        for (int i9 = i; i9 < size; i9++) {
            if (i9 > 0) {
                c0802rj2.m7019H(c0110clM1275e);
            }
            c0802rj2.m7019H((C0110cl) arrayList.get(i9));
        }
        if (c0802rj2.f11564b == 0) {
            c0802rj2.m7019H(c0110cl2);
        }
        return new hw1(c0802rj2.mo5217e(c0802rj2.f11564b));
    }

    /* JADX INFO: renamed from: e */
    public static final C0110cl m1275e(byte b) {
        if (b == 47) {
            return f1506a;
        }
        if (b == 92) {
            return f1507b;
        }
        pt1.m6581o(hl0.m3740e(b, "not a directory separator: "));
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final C0110cl m1276f(String str) {
        if (mb1.m5298b(str, "/")) {
            return f1506a;
        }
        if (mb1.m5298b(str, "\\")) {
            return f1507b;
        }
        pt1.m6581o(li2.m5067h("not a directory separator: ", str));
        return null;
    }
}

package p000;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n32 {

    /* JADX INFO: renamed from: a */
    public final String f8174a;

    /* JADX INFO: renamed from: b */
    public final C0250cs f8175b;

    /* JADX INFO: renamed from: c */
    public final int f8176c;

    /* JADX INFO: renamed from: d */
    public final int f8177d;

    /* JADX INFO: renamed from: e */
    public final boolean f8178e;

    /* JADX INFO: renamed from: f */
    public String f8179f;

    /* JADX INFO: renamed from: g */
    public int f8180g;

    /* JADX INFO: renamed from: h */
    public final ArrayDeque f8181h = new ArrayDeque();

    public n32(String str, C0250cs c0250cs, int i, boolean z) {
        this.f8174a = str;
        this.f8175b = c0250cs;
        this.f8177d = i;
        int i2 = c0250cs.f2550c;
        int i3 = 0;
        while (true) {
            d61 d61Var = ((d61[]) c0250cs.f2552e)[i2];
            int i4 = d61Var.f2867a;
            if (i4 != 3) {
                if (i4 == 4) {
                    i3 |= d61Var.f2869c;
                } else if (i4 == 5) {
                    i3 = -1;
                    break;
                } else if (i4 != 7) {
                    break;
                }
            }
            i2 = d61Var.f2868b;
        }
        this.f8176c = i3;
        this.f8178e = z;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019f  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:116:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:121:0x020d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0212  */
    /* JADX WARN: Code duplicated, block: B:125:0x0220  */
    /* JADX WARN: Code duplicated, block: B:134:0x023e  */
    /* JADX WARN: Code duplicated, block: B:139:0x024d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0251  */
    /* JADX WARN: Code duplicated, block: B:147:0x0266  */
    /* JADX WARN: Code duplicated, block: B:150:0x026d  */
    /* JADX WARN: Code duplicated, block: B:152:0x0277  */
    /* JADX WARN: Code duplicated, block: B:155:0x027c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0284  */
    /* JADX WARN: Code duplicated, block: B:159:0x028a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x028d A[LOOP:3: B:158:0x0288->B:161:0x028d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x0295  */
    /* JADX WARN: Code duplicated, block: B:177:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:179:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:183:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:184:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:186:0x030b  */
    /* JADX WARN: Code duplicated, block: B:190:0x031e  */
    /* JADX WARN: Code duplicated, block: B:192:0x0322  */
    /* JADX WARN: Code duplicated, block: B:193:0x0324  */
    /* JADX WARN: Code duplicated, block: B:198:0x0330  */
    /* JADX WARN: Code duplicated, block: B:201:0x033e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0348  */
    /* JADX WARN: Code duplicated, block: B:234:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:235:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:245:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x0247 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x034d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0253 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0195  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v9, types: [xg1] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v21, types: [int] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r19v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [int] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v1, types: [xg1] */
    /* JADX WARN: Type inference failed for: r9v14, types: [xg1] */
    /* JADX WARN: Type inference failed for: r9v15, types: [xg1] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v22, types: [xg1] */
    /* JADX WARN: Type inference failed for: r9v23, types: [java.lang.Object, xg1] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v5, types: [xg1] */
    /* JADX WARN: Type inference failed for: r9v6, types: [xg1] */
    /* JADX INFO: renamed from: a */
    public final boolean m5540a(ja2 ja2Var, int i, int i2, int i3, int[] iArr, int i4) {
        xg1 xg1Var;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        pp3 pp3Var;
        int i13;
        int iM7693c;
        int i14;
        boolean z2;
        int i15;
        ?? r19;
        ?? r10;
        int i16;
        C0250cs c0250cs;
        wg1[] wg1VarArr;
        int i17;
        n32 n32Var;
        pp3 pp3Var2;
        pp3 pp3Var3;
        ?? r13;
        int i18;
        int i19;
        wg1 wg1VarM8554a;
        int i20;
        d61 d61Var;
        int i21;
        int i22;
        n32 n32Var2;
        pp3 pp3Var4;
        ?? r9;
        pp3 pp3Var5;
        boolean z3;
        int i23;
        char c;
        int[] iArr2;
        ?? r5;
        int[] iArr3;
        int length;
        ?? r7;
        int i24;
        int i25;
        int[] iArr4;
        int i26;
        int i27;
        int iM3811o;
        ?? r11;
        ?? r12;
        boolean z4;
        boolean z5;
        CharSequence charSequence;
        int iIndexOf;
        boolean z6;
        boolean z7;
        ?? r14;
        int i28 = i;
        boolean z8 = false;
        if (i28 > i2) {
            return false;
        }
        ug1 ug1Var = new ug1(i2, (CharSequence) ja2Var.f6097b, 10);
        int i29 = i4 * 2;
        synchronized (this) {
            try {
                xg1Var = !this.f8181h.isEmpty() ? (xg1) this.f8181h.remove() : new xg1(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        xg1 xg1Var2 = xg1Var;
        xg1Var2.f14403i = i29;
        if (i29 > xg1Var2.f14402h.length) {
            for (int i30 = 0; i30 < xg1Var2.f14400f; i30++) {
                xg1Var2.f14399e[i30].f13874a = new int[i29];
            }
            xg1Var2.f14402h = new int[i29];
        } else {
            for (int i31 = 0; i31 < xg1Var2.f14400f; i31++) {
                Arrays.fill(xg1Var2.f14399e[i31].f13874a, 0, i29, 0);
            }
        }
        C0250cs c0250cs2 = xg1Var2.f14396b;
        n32 n32Var3 = xg1Var2.f14395a;
        int i32 = n32Var3.f8176c;
        int[] iArrCopyOf = null;
        if (i32 != -1 && (!(i3 == 1 || i3 == 2) || i28 == 0)) {
            xg1Var2.f14401g = false;
            Arrays.fill(xg1Var2.f14402h, 0, c0250cs2.f2551d, -1);
            pp3 pp3Var6 = xg1Var2.f14397c;
            pp3 pp3Var7 = xg1Var2.f14398d;
            int iM7706s = ug1Var.m7706s(i28);
            int i33 = 1;
            int i34 = iM7706s >> 3;
            int i35 = iM7706s & 7;
            int i36 = 2;
            if (iM7706s != -8) {
                int iM7706s2 = ug1Var.m7706s(i28 + i35);
                i6 = iM7706s2 >> 3;
                i5 = iM7706s2 & 7;
            } else {
                i5 = 0;
                i6 = -1;
            }
            int iM8586d = i28 == 0 ? xk1.m8586d(-1, i34) : ug1Var.m7693c(i28);
            pp3 pp3Var8 = pp3Var7;
            int i37 = i35;
            ?? r15 = xg1Var2;
            while (true) {
                if (pp3Var6.f10438b != 0) {
                    int i38 = i28;
                    z = z8 ? 1 : 0;
                    i7 = i32;
                    i8 = i34;
                    i9 = i6;
                    i10 = i38;
                    i11 = i5;
                    i12 = i37;
                    if (r15.f14401g && (i10 == 0 || i3 == 0)) {
                        if (r15.f14403i > 0) {
                            r15.f14402h[z ? 1 : 0] = i10;
                        }
                        pp3 pp3Var9 = pp3Var6;
                        r15.m8554a(pp3Var9, c0250cs2.f2550c, i10, r15.f14402h, iM8586d, null);
                        pp3Var = pp3Var9;
                    } else {
                        pp3Var = pp3Var6;
                    }
                    i13 = i10 + i12;
                    iM7693c = ug1Var.m7693c(i13);
                    if (i10 == ug1Var.f12785b) {
                        i14 = i33;
                    } else {
                        i14 = z ? 1 : 0;
                    }
                    z2 = n32Var3.f8178e;
                    i15 = z ? 1 : 0;
                    r10 = r15;
                    r19 = z;
                    while (true) {
                        i16 = pp3Var.f10438b;
                        c0250cs = c0250cs2;
                        wg1VarArr = (wg1[]) pp3Var.f10439c;
                        if (i15 < i16) {
                            i19 = i15;
                            wg1VarM8554a = wg1VarArr[i19 == true ? 1 : 0];
                            if (wg1VarM8554a == null) {
                                i20 = i19 == true ? 1 : 0;
                                if (!z2 && r10.f14401g && r10.f14403i > 0) {
                                    if (r10.f14402h[r19] < wg1VarM8554a.f13874a[r19]) {
                                        r10.m8555b(wg1VarM8554a);
                                        i20 = i20 == true ? 1 : 0;
                                    }
                                    i15 = i20 + 1;
                                    z2 = z3;
                                    i11 = i22;
                                    n32Var3 = n32Var2;
                                    i36 = 2;
                                    r19 = 0;
                                    pp3Var8 = pp3Var5;
                                    r10 = r11;
                                    pp3Var = pp3Var4;
                                    c0250cs2 = c0250cs;
                                }
                                d61Var = wg1VarM8554a.f13875b;
                                switch (d61Var.f2867a) {
                                    case 6:
                                        i21 = i36;
                                        i20 = i20 == true ? 1 : 0;
                                        i22 = i11;
                                        n32Var2 = n32Var3;
                                        pp3Var4 = pp3Var;
                                        r9 = r10;
                                        pp3Var5 = pp3Var8;
                                        z3 = z2;
                                        r11 = r9;
                                        if (i3 == i21 || i14 != 0) {
                                            i23 = r9.f14403i;
                                            if (i23 > 0) {
                                                if (z3 || !r9.f14401g) {
                                                    c = 1;
                                                } else {
                                                    c = 1;
                                                    if (r9.f14402h[1] < i10) {
                                                    }
                                                }
                                                int[] iArr5 = wg1VarM8554a.f13874a;
                                                iArr5[c] = i10;
                                                ?? r16 = r19;
                                                System.arraycopy(iArr5, r16 == true ? 1 : 0, r9.f14402h, r16 == true ? 1 : 0, i23);
                                            }
                                            if (!z3) {
                                                r9.m8556c(pp3Var4, (i20 == true ? 1 : 0) + 1);
                                            }
                                            r9.f14401g = true;
                                            r11 = r9;
                                        }
                                        if (wg1VarM8554a != null) {
                                            r11.m8555b(wg1VarM8554a);
                                            wg1VarArr[i20] = null;
                                        }
                                        i15 = i20 + 1;
                                        z2 = z3;
                                        i11 = i22;
                                        n32Var3 = n32Var2;
                                        i36 = 2;
                                        r19 = 0;
                                        pp3Var8 = pp3Var5;
                                        r10 = r11;
                                        pp3Var = pp3Var4;
                                        c0250cs2 = c0250cs;
                                        break;
                                    case 7:
                                    default:
                                        C0933v1.m7860g("bad inst");
                                        return r19;
                                    case 8:
                                        iArr2 = d61Var.f2870d;
                                        i22 = i11;
                                        if (iArr2.length == 1) {
                                            i27 = iArr2[r19];
                                            if (i8 != i27) {
                                                if ((d61Var.f2869c & 1) != 0) {
                                                    iM3811o = ho3.m3811o(i27);
                                                    while (true) {
                                                        if (iM3811o != i27) {
                                                            if (i8 == iM3811o) {
                                                                iM3811o = ho3.m3811o(iM3811o);
                                                            }
                                                        }
                                                    }
                                                }
                                                n32Var2 = n32Var3;
                                                r12 = r10;
                                                pp3Var4 = pp3Var;
                                                r11 = r12;
                                                pp3Var5 = pp3Var8;
                                                z3 = z2;
                                                if (wg1VarM8554a != null) {
                                                    r11.m8555b(wg1VarM8554a);
                                                    wg1VarArr[i20] = null;
                                                }
                                                i15 = i20 + 1;
                                                z2 = z3;
                                                i11 = i22;
                                                n32Var3 = n32Var2;
                                                i36 = 2;
                                                r19 = 0;
                                                pp3Var8 = pp3Var5;
                                                r10 = r11;
                                                pp3Var = pp3Var4;
                                                c0250cs2 = c0250cs;
                                            }
                                            n32Var2 = n32Var3;
                                            int i39 = i10;
                                            i20 = i20;
                                            pp3Var4 = pp3Var;
                                            ?? r17 = r10;
                                            pp3Var5 = pp3Var8;
                                            z3 = z2;
                                            wg1VarM8554a = r17.m8554a(pp3Var5, d61Var.f2868b, i13, wg1VarM8554a.f13874a, iM7693c, wg1VarM8554a);
                                            i10 = i39;
                                            r11 = r17;
                                            if (wg1VarM8554a != null) {
                                                r11.m8555b(wg1VarM8554a);
                                                wg1VarArr[i20] = null;
                                            }
                                            i15 = i20 + 1;
                                            z2 = z3;
                                            i11 = i22;
                                            n32Var3 = n32Var2;
                                            i36 = 2;
                                            r19 = 0;
                                            pp3Var8 = pp3Var5;
                                            r10 = r11;
                                            pp3Var = pp3Var4;
                                            c0250cs2 = c0250cs;
                                        } else {
                                            r5 = r19;
                                            while (true) {
                                                iArr3 = d61Var.f2870d;
                                                n32Var2 = n32Var3;
                                                if (r5 < iArr3.length || r5 > 8) {
                                                    length = iArr3.length / 2;
                                                    r7 = r19;
                                                    r10 = r10;
                                                    while (true) {
                                                        if (r7 < length) {
                                                            i20 = i20;
                                                            r12 = r10;
                                                            pp3Var4 = pp3Var;
                                                            r11 = r12;
                                                            pp3Var5 = pp3Var8;
                                                            z3 = z2;
                                                            if (wg1VarM8554a != null) {
                                                                r11.m8555b(wg1VarM8554a);
                                                                wg1VarArr[i20] = null;
                                                            }
                                                            i15 = i20 + 1;
                                                            z2 = z3;
                                                            i11 = i22;
                                                            n32Var3 = n32Var2;
                                                            i36 = 2;
                                                            r19 = 0;
                                                            pp3Var8 = pp3Var5;
                                                            r10 = r11;
                                                            pp3Var = pp3Var4;
                                                            c0250cs2 = c0250cs;
                                                        } else {
                                                            i24 = ((length - (r7 == true ? 1 : 0)) / 2) + (r7 == true ? 1 : 0);
                                                            i25 = length;
                                                            iArr4 = d61Var.f2870d;
                                                            i26 = i24 * 2;
                                                            if (iArr4[i26] <= i8) {
                                                                i25 = i24;
                                                            } else if (i8 <= iArr4[i26 + 1]) {
                                                                int i310 = i10;
                                                                i20 = i20;
                                                                pp3Var4 = pp3Var;
                                                                ?? r18 = r10;
                                                                pp3Var5 = pp3Var8;
                                                                z3 = z2;
                                                                wg1VarM8554a = r18.m8554a(pp3Var5, d61Var.f2868b, i13, wg1VarM8554a.f13874a, iM7693c, wg1VarM8554a);
                                                                i10 = i310;
                                                                r11 = r18;
                                                                if (wg1VarM8554a != null) {
                                                                    r11.m8555b(wg1VarM8554a);
                                                                    wg1VarArr[i20] = null;
                                                                }
                                                                i15 = i20 + 1;
                                                                z2 = z3;
                                                                i11 = i22;
                                                                n32Var3 = n32Var2;
                                                                i36 = 2;
                                                                r19 = 0;
                                                                pp3Var8 = pp3Var5;
                                                                r10 = r11;
                                                                pp3Var = pp3Var4;
                                                                c0250cs2 = c0250cs;
                                                            } else {
                                                                r7 = i24 + 1;
                                                            }
                                                            z2 = z2;
                                                            i20 = i20 == true ? 1 : 0;
                                                            pp3Var8 = pp3Var8;
                                                            r10 = r10;
                                                            pp3Var = pp3Var;
                                                            length = i25;
                                                            r7 = r7;
                                                        }
                                                        break;
                                                    }
                                                } else if (i8 < iArr3[r5]) {
                                                    i20 = i20;
                                                    r12 = r10;
                                                    pp3Var4 = pp3Var;
                                                    r11 = r12;
                                                    pp3Var5 = pp3Var8;
                                                    z3 = z2;
                                                    if (wg1VarM8554a != null) {
                                                        r11.m8555b(wg1VarM8554a);
                                                        wg1VarArr[i20] = null;
                                                    }
                                                    i15 = i20 + 1;
                                                    z2 = z3;
                                                    i11 = i22;
                                                    n32Var3 = n32Var2;
                                                    i36 = 2;
                                                    r19 = 0;
                                                    pp3Var8 = pp3Var5;
                                                    r10 = r11;
                                                    pp3Var = pp3Var4;
                                                    c0250cs2 = c0250cs;
                                                } else if (i8 <= iArr3[r5 + 1]) {
                                                    int i311 = i10;
                                                    i20 = i20;
                                                    pp3Var4 = pp3Var;
                                                    ?? r110 = r10;
                                                    pp3Var5 = pp3Var8;
                                                    z3 = z2;
                                                    wg1VarM8554a = r110.m8554a(pp3Var5, d61Var.f2868b, i13, wg1VarM8554a.f13874a, iM7693c, wg1VarM8554a);
                                                    i10 = i311;
                                                    r11 = r110;
                                                    if (wg1VarM8554a != null) {
                                                        r11.m8555b(wg1VarM8554a);
                                                        wg1VarArr[i20] = null;
                                                    }
                                                    i15 = i20 + 1;
                                                    z2 = z3;
                                                    i11 = i22;
                                                    n32Var3 = n32Var2;
                                                    i36 = 2;
                                                    r19 = 0;
                                                    pp3Var8 = pp3Var5;
                                                    r10 = r11;
                                                    pp3Var = pp3Var4;
                                                    c0250cs2 = c0250cs;
                                                } else {
                                                    n32Var3 = n32Var2;
                                                    r5 += 2;
                                                }
                                            }
                                        }
                                        break;
                                    case 9:
                                        if (i8 == d61Var.f2870d[r19]) {
                                            i22 = i11;
                                            n32Var2 = n32Var3;
                                            int i312 = i10;
                                            i20 = i20;
                                            pp3Var4 = pp3Var;
                                            ?? r111 = r10;
                                            pp3Var5 = pp3Var8;
                                            z3 = z2;
                                            wg1VarM8554a = r111.m8554a(pp3Var5, d61Var.f2868b, i13, wg1VarM8554a.f13874a, iM7693c, wg1VarM8554a);
                                            i10 = i312;
                                            r11 = r111;
                                            if (wg1VarM8554a != null) {
                                                r11.m8555b(wg1VarM8554a);
                                                wg1VarArr[i20] = null;
                                            }
                                            i15 = i20 + 1;
                                            z2 = z3;
                                            i11 = i22;
                                            n32Var3 = n32Var2;
                                            i36 = 2;
                                            r19 = 0;
                                            pp3Var8 = pp3Var5;
                                            r10 = r11;
                                            pp3Var = pp3Var4;
                                            c0250cs2 = c0250cs;
                                        }
                                        i22 = i11;
                                        n32Var2 = n32Var3;
                                        r12 = r10;
                                        pp3Var4 = pp3Var;
                                        r11 = r12;
                                        pp3Var5 = pp3Var8;
                                        z3 = z2;
                                        if (wg1VarM8554a != null) {
                                            r11.m8555b(wg1VarM8554a);
                                            wg1VarArr[i20] = null;
                                        }
                                        i15 = i20 + 1;
                                        z2 = z3;
                                        i11 = i22;
                                        n32Var3 = n32Var2;
                                        i36 = 2;
                                        r19 = 0;
                                        pp3Var8 = pp3Var5;
                                        r10 = r11;
                                        pp3Var = pp3Var4;
                                        c0250cs2 = c0250cs;
                                        break;
                                    case 10:
                                        i22 = i11;
                                        n32Var2 = n32Var3;
                                        int i313 = i10;
                                        i20 = i20;
                                        pp3Var4 = pp3Var;
                                        ?? r112 = r10;
                                        pp3Var5 = pp3Var8;
                                        z3 = z2;
                                        wg1VarM8554a = r112.m8554a(pp3Var5, d61Var.f2868b, i13, wg1VarM8554a.f13874a, iM7693c, wg1VarM8554a);
                                        i10 = i313;
                                        r11 = r112;
                                        if (wg1VarM8554a != null) {
                                            r11.m8555b(wg1VarM8554a);
                                            wg1VarArr[i20] = null;
                                        }
                                        i15 = i20 + 1;
                                        z2 = z3;
                                        i11 = i22;
                                        n32Var3 = n32Var2;
                                        i36 = 2;
                                        r19 = 0;
                                        pp3Var8 = pp3Var5;
                                        r10 = r11;
                                        pp3Var = pp3Var4;
                                        c0250cs2 = c0250cs;
                                        break;
                                    case 11:
                                        if (i8 != 10) {
                                            i22 = i11;
                                            n32Var2 = n32Var3;
                                            int i314 = i10;
                                            i20 = i20;
                                            pp3Var4 = pp3Var;
                                            ?? r113 = r10;
                                            pp3Var5 = pp3Var8;
                                            z3 = z2;
                                            wg1VarM8554a = r113.m8554a(pp3Var5, d61Var.f2868b, i13, wg1VarM8554a.f13874a, iM7693c, wg1VarM8554a);
                                            i10 = i314;
                                            r11 = r113;
                                            if (wg1VarM8554a != null) {
                                                r11.m8555b(wg1VarM8554a);
                                                wg1VarArr[i20] = null;
                                            }
                                            i15 = i20 + 1;
                                            z2 = z3;
                                            i11 = i22;
                                            n32Var3 = n32Var2;
                                            i36 = 2;
                                            r19 = 0;
                                            pp3Var8 = pp3Var5;
                                            r10 = r11;
                                            pp3Var = pp3Var4;
                                            c0250cs2 = c0250cs;
                                        }
                                        i22 = i11;
                                        n32Var2 = n32Var3;
                                        r12 = r10;
                                        pp3Var4 = pp3Var;
                                        r11 = r12;
                                        pp3Var5 = pp3Var8;
                                        z3 = z2;
                                        if (wg1VarM8554a != null) {
                                            r11.m8555b(wg1VarM8554a);
                                            wg1VarArr[i20] = null;
                                        }
                                        i15 = i20 + 1;
                                        z2 = z3;
                                        i11 = i22;
                                        n32Var3 = n32Var2;
                                        i36 = 2;
                                        r19 = 0;
                                        pp3Var8 = pp3Var5;
                                        r10 = r11;
                                        pp3Var = pp3Var4;
                                        c0250cs2 = c0250cs;
                                        break;
                                }
                            } else {
                                i20 = i19 == true ? 1 : 0;
                            }
                            i22 = i11;
                            n32Var2 = n32Var3;
                            pp3Var4 = pp3Var;
                            r11 = r10;
                            pp3Var5 = pp3Var8;
                            z3 = z2;
                            i15 = i20 + 1;
                            z2 = z3;
                            i11 = i22;
                            n32Var3 = n32Var2;
                            i36 = 2;
                            r19 = 0;
                            pp3Var8 = pp3Var5;
                            r10 = r11;
                            pp3Var = pp3Var4;
                            c0250cs2 = c0250cs;
                        }
                    }
                    i17 = i11;
                    n32Var = n32Var3;
                    pp3Var2 = pp3Var;
                    r15 = r10;
                    pp3Var3 = pp3Var8;
                    r13 = r19;
                    pp3Var2.f10438b = r13 == true ? 1 : 0;
                    if (i12 != 0 && (r15.f14403i != 0 || !r15.f14401g)) {
                        if (i9 != -1) {
                            int iM7706s3 = ug1Var.m7706s(i13 + i17);
                            int i40 = iM7706s3 >> 3;
                            i18 = iM7706s3 & 7;
                            i6 = i40;
                        } else {
                            i6 = i9;
                            i18 = i17;
                        }
                        i33 = 1;
                        pp3Var8 = pp3Var2;
                        i5 = i18;
                        i28 = i13;
                        iM8586d = iM7693c;
                        c0250cs2 = c0250cs;
                        i37 = i17;
                        n32Var3 = n32Var;
                        i36 = 2;
                        i34 = i9;
                        z8 = r13 == true ? 1 : 0;
                        pp3Var6 = pp3Var3;
                        i32 = i7;
                        r15 = r15;
                    }
                } else if (((i32 & 4) == 0 || i28 == 0) && !r15.f14401g) {
                    if (n32Var3.f8179f.isEmpty() || i6 == n32Var3.f8180g) {
                        int i315 = i28;
                        z = z8 ? 1 : 0;
                        i7 = i32;
                        i8 = i34;
                        i9 = i6;
                        i10 = i315;
                    } else {
                        CharSequence charSequence2 = (CharSequence) ug1Var.f12786c;
                        String str = n32Var3.f8179f;
                        if (charSequence2 instanceof String) {
                            iIndexOf = ((String) charSequence2).indexOf(str, i28);
                        } else {
                            if (charSequence2 instanceof StringBuilder) {
                                iIndexOf = ((StringBuilder) charSequence2).indexOf(str, i28);
                            } else {
                                if (i28 < charSequence2.length()) {
                                    int i41 = i28 < 0 ? z8 ? 1 : 0 : i28;
                                    if (str.isEmpty()) {
                                        i28 = i28;
                                        z5 = z8 ? 1 : 0;
                                        i7 = i32;
                                    } else {
                                        char cCharAt = str.charAt(z8 ? 1 : 0);
                                        int length2 = charSequence2.length() - str.length();
                                        z8 = z8;
                                        while (true) {
                                            if (i41 <= length2) {
                                                z5 = z8 ? 1 : 0;
                                                if (charSequence2.charAt(i41) != cCharAt) {
                                                    do {
                                                        i41++;
                                                        if (i41 <= length2) {
                                                        }
                                                    } while (charSequence2.charAt(i41) != cCharAt);
                                                }
                                                if (i41 <= length2) {
                                                    int i42 = i41 + 1;
                                                    int length3 = (str.length() + i42) - 1;
                                                    i28 = i28;
                                                    int i43 = i33;
                                                    while (true) {
                                                        if (i42 < length3) {
                                                            i7 = i32;
                                                            charSequence = charSequence2;
                                                            if (charSequence2.charAt(i42) == str.charAt(i43)) {
                                                                i42++;
                                                                i43++;
                                                                i32 = i7;
                                                                charSequence2 = charSequence;
                                                            }
                                                        } else {
                                                            charSequence = charSequence2;
                                                            i7 = i32;
                                                        }
                                                    }
                                                    if (i42 == length3) {
                                                    }
                                                } else {
                                                    i28 = i28;
                                                    charSequence = charSequence2;
                                                    i7 = i32;
                                                }
                                                i41++;
                                                i28 = i28;
                                                z8 = z5 ? 1 : 0;
                                                i32 = i7;
                                                charSequence2 = charSequence;
                                            }
                                        }
                                    }
                                    iIndexOf = i41;
                                    z6 = z5;
                                } else if (str.isEmpty()) {
                                    iIndexOf = z8 ? 1 : 0;
                                    z7 = iIndexOf == true ? 1 : 0;
                                    i7 = i32;
                                    z6 = z7;
                                }
                                i28 = i28;
                                z6 = z8;
                                i7 = i32;
                                iIndexOf = -1;
                            }
                            if (iIndexOf >= 0) {
                                iIndexOf -= i28;
                            }
                            if (iIndexOf < 0) {
                                pp3Var3 = pp3Var8;
                                r13 = z6 ? 1 : 0;
                            } else {
                                int i44 = i28 + iIndexOf;
                                int iM7706s4 = ug1Var.m7706s(i44);
                                int i45 = iM7706s4 >> 3;
                                i37 = iM7706s4 & 7;
                                int iM7706s5 = ug1Var.m7706s(i44 + i37);
                                i9 = iM7706s5 >> 3;
                                i5 = iM7706s5 & 7;
                                i10 = i44;
                                i8 = i45;
                                z = z6;
                            }
                        }
                        z7 = z8 ? 1 : 0;
                        i7 = i32;
                        z6 = z7;
                        if (iIndexOf >= 0) {
                            iIndexOf -= i28;
                        }
                        if (iIndexOf < 0) {
                            pp3Var3 = pp3Var8;
                            r13 = z6 ? 1 : 0;
                        } else {
                            int i46 = i28 + iIndexOf;
                            int iM7706s6 = ug1Var.m7706s(i46);
                            int i47 = iM7706s6 >> 3;
                            i37 = iM7706s6 & 7;
                            int iM7706s7 = ug1Var.m7706s(i46 + i37);
                            i9 = iM7706s7 >> 3;
                            i5 = iM7706s7 & 7;
                            i10 = i46;
                            i8 = i47;
                            z = z6;
                        }
                    }
                    i11 = i5;
                    i12 = i37;
                    if (r15.f14401g) {
                        pp3Var = pp3Var6;
                    } else {
                        pp3Var = pp3Var6;
                    }
                    i13 = i10 + i12;
                    iM7693c = ug1Var.m7693c(i13);
                    if (i10 == ug1Var.f12785b) {
                        i14 = i33;
                    } else {
                        i14 = z ? 1 : 0;
                    }
                    z2 = n32Var3.f8178e;
                    i15 = z ? 1 : 0;
                    r10 = r15;
                    r19 = z;
                    while (true) {
                        i16 = pp3Var.f10438b;
                        c0250cs = c0250cs2;
                        wg1VarArr = (wg1[]) pp3Var.f10439c;
                        if (i15 < i16) {
                            i19 = i15;
                            wg1VarM8554a = wg1VarArr[i19 == true ? 1 : 0];
                            if (wg1VarM8554a == null) {
                                i20 = i19 == true ? 1 : 0;
                                if (!z2) {
                                }
                                d61Var = wg1VarM8554a.f13875b;
                                switch (d61Var.f2867a) {
                                    case 6:
                                        i21 = i36;
                                        i20 = i20 == true ? 1 : 0;
                                        i22 = i11;
                                        n32Var2 = n32Var3;
                                        pp3Var4 = pp3Var;
                                        r9 = r10;
                                        pp3Var5 = pp3Var8;
                                        z3 = z2;
                                        r11 = r9;
                                        if (i3 == i21) {
                                            i23 = r9.f14403i;
                                            if (i23 > 0) {
                                                if (z3) {
                                                    c = 1;
                                                    int[] iArr6 = wg1VarM8554a.f13874a;
                                                    iArr6[c] = i10;
                                                    ?? r114 = r19;
                                                    System.arraycopy(iArr6, r114 == true ? 1 : 0, r9.f14402h, r114 == true ? 1 : 0, i23);
                                                } else {
                                                    c = 1;
                                                    int[] iArr7 = wg1VarM8554a.f13874a;
                                                    iArr7[c] = i10;
                                                    ?? r115 = r19;
                                                    System.arraycopy(iArr7, r115 == true ? 1 : 0, r9.f14402h, r115 == true ? 1 : 0, i23);
                                                }
                                            }
                                            if (!z3) {
                                                r9.m8556c(pp3Var4, (i20 == true ? 1 : 0) + 1);
                                            }
                                            r9.f14401g = true;
                                            r11 = r9;
                                        } else {
                                            i23 = r9.f14403i;
                                            if (i23 > 0) {
                                                if (z3) {
                                                    c = 1;
                                                    int[] iArr8 = wg1VarM8554a.f13874a;
                                                    iArr8[c] = i10;
                                                    ?? r116 = r19;
                                                    System.arraycopy(iArr8, r116 == true ? 1 : 0, r9.f14402h, r116 == true ? 1 : 0, i23);
                                                } else {
                                                    c = 1;
                                                    int[] iArr9 = wg1VarM8554a.f13874a;
                                                    iArr9[c] = i10;
                                                    ?? r117 = r19;
                                                    System.arraycopy(iArr9, r117 == true ? 1 : 0, r9.f14402h, r117 == true ? 1 : 0, i23);
                                                }
                                            }
                                            if (!z3) {
                                                r9.m8556c(pp3Var4, (i20 == true ? 1 : 0) + 1);
                                            }
                                            r9.f14401g = true;
                                            r11 = r9;
                                        }
                                        if (wg1VarM8554a != null) {
                                            r11.m8555b(wg1VarM8554a);
                                            wg1VarArr[i20] = null;
                                        }
                                        i15 = i20 + 1;
                                        z2 = z3;
                                        i11 = i22;
                                        n32Var3 = n32Var2;
                                        i36 = 2;
                                        r19 = 0;
                                        pp3Var8 = pp3Var5;
                                        r10 = r11;
                                        pp3Var = pp3Var4;
                                        c0250cs2 = c0250cs;
                                        break;
                                    case 7:
                                    default:
                                        C0933v1.m7860g("bad inst");
                                        return r19;
                                    case 8:
                                        iArr2 = d61Var.f2870d;
                                        i22 = i11;
                                        if (iArr2.length == 1) {
                                            i27 = iArr2[r19];
                                            if (i8 != i27) {
                                                if ((d61Var.f2869c & 1) != 0) {
                                                    iM3811o = ho3.m3811o(i27);
                                                    while (true) {
                                                        if (iM3811o != i27) {
                                                            if (i8 == iM3811o) {
                                                                iM3811o = ho3.m3811o(iM3811o);
                                                            }
                                                        }
                                                    }
                                                }
                                                n32Var2 = n32Var3;
                                                r12 = r10;
                                                pp3Var4 = pp3Var;
                                                r11 = r12;
                                                pp3Var5 = pp3Var8;
                                                z3 = z2;
                                                if (wg1VarM8554a != null) {
                                                    r11.m8555b(wg1VarM8554a);
                                                    wg1VarArr[i20] = null;
                                                }
                                                i15 = i20 + 1;
                                                z2 = z3;
                                                i11 = i22;
                                                n32Var3 = n32Var2;
                                                i36 = 2;
                                                r19 = 0;
                                                pp3Var8 = pp3Var5;
                                                r10 = r11;
                                                pp3Var = pp3Var4;
                                                c0250cs2 = c0250cs;
                                            }
                                            n32Var2 = n32Var3;
                                            int i316 = i10;
                                            i20 = i20;
                                            pp3Var4 = pp3Var;
                                            ?? r118 = r10;
                                            pp3Var5 = pp3Var8;
                                            z3 = z2;
                                            wg1VarM8554a = r118.m8554a(pp3Var5, d61Var.f2868b, i13, wg1VarM8554a.f13874a, iM7693c, wg1VarM8554a);
                                            i10 = i316;
                                            r11 = r118;
                                            if (wg1VarM8554a != null) {
                                                r11.m8555b(wg1VarM8554a);
                                                wg1VarArr[i20] = null;
                                            }
                                            i15 = i20 + 1;
                                            z2 = z3;
                                            i11 = i22;
                                            n32Var3 = n32Var2;
                                            i36 = 2;
                                            r19 = 0;
                                            pp3Var8 = pp3Var5;
                                            r10 = r11;
                                            pp3Var = pp3Var4;
                                            c0250cs2 = c0250cs;
                                        } else {
                                            r5 = r19;
                                            while (true) {
                                                iArr3 = d61Var.f2870d;
                                                n32Var2 = n32Var3;
                                                if (r5 < iArr3.length) {
                                                }
                                                length = iArr3.length / 2;
                                                r7 = r19;
                                                r10 = r10;
                                                while (true) {
                                                    if (r7 < length) {
                                                        i20 = i20;
                                                        r12 = r10;
                                                        pp3Var4 = pp3Var;
                                                        r11 = r12;
                                                        pp3Var5 = pp3Var8;
                                                        z3 = z2;
                                                        if (wg1VarM8554a != null) {
                                                            r11.m8555b(wg1VarM8554a);
                                                            wg1VarArr[i20] = null;
                                                        }
                                                        i15 = i20 + 1;
                                                        z2 = z3;
                                                        i11 = i22;
                                                        n32Var3 = n32Var2;
                                                        i36 = 2;
                                                        r19 = 0;
                                                        pp3Var8 = pp3Var5;
                                                        r10 = r11;
                                                        pp3Var = pp3Var4;
                                                        c0250cs2 = c0250cs;
                                                    } else {
                                                        i24 = ((length - (r7 == true ? 1 : 0)) / 2) + (r7 == true ? 1 : 0);
                                                        i25 = length;
                                                        iArr4 = d61Var.f2870d;
                                                        i26 = i24 * 2;
                                                        if (iArr4[i26] <= i8) {
                                                            i25 = i24;
                                                        } else if (i8 <= iArr4[i26 + 1]) {
                                                            int i317 = i10;
                                                            i20 = i20;
                                                            pp3Var4 = pp3Var;
                                                            ?? r119 = r10;
                                                            pp3Var5 = pp3Var8;
                                                            z3 = z2;
                                                            wg1VarM8554a = r119.m8554a(pp3Var5, d61Var.f2868b, i13, wg1VarM8554a.f13874a, iM7693c, wg1VarM8554a);
                                                            i10 = i317;
                                                            r11 = r119;
                                                            if (wg1VarM8554a != null) {
                                                                r11.m8555b(wg1VarM8554a);
                                                                wg1VarArr[i20] = null;
                                                            }
                                                            i15 = i20 + 1;
                                                            z2 = z3;
                                                            i11 = i22;
                                                            n32Var3 = n32Var2;
                                                            i36 = 2;
                                                            r19 = 0;
                                                            pp3Var8 = pp3Var5;
                                                            r10 = r11;
                                                            pp3Var = pp3Var4;
                                                            c0250cs2 = c0250cs;
                                                        } else {
                                                            r7 = i24 + 1;
                                                        }
                                                        z2 = z2;
                                                        i20 = i20 == true ? 1 : 0;
                                                        pp3Var8 = pp3Var8;
                                                        r10 = r10;
                                                        pp3Var = pp3Var;
                                                        length = i25;
                                                        r7 = r7;
                                                    }
                                                    break;
                                                }
                                                n32Var3 = n32Var2;
                                                r5 += 2;
                                            }
                                        }
                                        break;
                                    case 9:
                                        if (i8 == d61Var.f2870d[r19]) {
                                            i22 = i11;
                                            n32Var2 = n32Var3;
                                            int i318 = i10;
                                            i20 = i20;
                                            pp3Var4 = pp3Var;
                                            ?? r1110 = r10;
                                            pp3Var5 = pp3Var8;
                                            z3 = z2;
                                            wg1VarM8554a = r1110.m8554a(pp3Var5, d61Var.f2868b, i13, wg1VarM8554a.f13874a, iM7693c, wg1VarM8554a);
                                            i10 = i318;
                                            r11 = r1110;
                                            if (wg1VarM8554a != null) {
                                                r11.m8555b(wg1VarM8554a);
                                                wg1VarArr[i20] = null;
                                            }
                                            i15 = i20 + 1;
                                            z2 = z3;
                                            i11 = i22;
                                            n32Var3 = n32Var2;
                                            i36 = 2;
                                            r19 = 0;
                                            pp3Var8 = pp3Var5;
                                            r10 = r11;
                                            pp3Var = pp3Var4;
                                            c0250cs2 = c0250cs;
                                        }
                                        i22 = i11;
                                        n32Var2 = n32Var3;
                                        r12 = r10;
                                        pp3Var4 = pp3Var;
                                        r11 = r12;
                                        pp3Var5 = pp3Var8;
                                        z3 = z2;
                                        if (wg1VarM8554a != null) {
                                            r11.m8555b(wg1VarM8554a);
                                            wg1VarArr[i20] = null;
                                        }
                                        i15 = i20 + 1;
                                        z2 = z3;
                                        i11 = i22;
                                        n32Var3 = n32Var2;
                                        i36 = 2;
                                        r19 = 0;
                                        pp3Var8 = pp3Var5;
                                        r10 = r11;
                                        pp3Var = pp3Var4;
                                        c0250cs2 = c0250cs;
                                        break;
                                    case 10:
                                        i22 = i11;
                                        n32Var2 = n32Var3;
                                        int i319 = i10;
                                        i20 = i20;
                                        pp3Var4 = pp3Var;
                                        ?? r1111 = r10;
                                        pp3Var5 = pp3Var8;
                                        z3 = z2;
                                        wg1VarM8554a = r1111.m8554a(pp3Var5, d61Var.f2868b, i13, wg1VarM8554a.f13874a, iM7693c, wg1VarM8554a);
                                        i10 = i319;
                                        r11 = r1111;
                                        if (wg1VarM8554a != null) {
                                            r11.m8555b(wg1VarM8554a);
                                            wg1VarArr[i20] = null;
                                        }
                                        i15 = i20 + 1;
                                        z2 = z3;
                                        i11 = i22;
                                        n32Var3 = n32Var2;
                                        i36 = 2;
                                        r19 = 0;
                                        pp3Var8 = pp3Var5;
                                        r10 = r11;
                                        pp3Var = pp3Var4;
                                        c0250cs2 = c0250cs;
                                        break;
                                    case 11:
                                        if (i8 != 10) {
                                            i22 = i11;
                                            n32Var2 = n32Var3;
                                            int i3110 = i10;
                                            i20 = i20;
                                            pp3Var4 = pp3Var;
                                            ?? r1112 = r10;
                                            pp3Var5 = pp3Var8;
                                            z3 = z2;
                                            wg1VarM8554a = r1112.m8554a(pp3Var5, d61Var.f2868b, i13, wg1VarM8554a.f13874a, iM7693c, wg1VarM8554a);
                                            i10 = i3110;
                                            r11 = r1112;
                                            if (wg1VarM8554a != null) {
                                                r11.m8555b(wg1VarM8554a);
                                                wg1VarArr[i20] = null;
                                            }
                                            i15 = i20 + 1;
                                            z2 = z3;
                                            i11 = i22;
                                            n32Var3 = n32Var2;
                                            i36 = 2;
                                            r19 = 0;
                                            pp3Var8 = pp3Var5;
                                            r10 = r11;
                                            pp3Var = pp3Var4;
                                            c0250cs2 = c0250cs;
                                        }
                                        i22 = i11;
                                        n32Var2 = n32Var3;
                                        r12 = r10;
                                        pp3Var4 = pp3Var;
                                        r11 = r12;
                                        pp3Var5 = pp3Var8;
                                        z3 = z2;
                                        if (wg1VarM8554a != null) {
                                            r11.m8555b(wg1VarM8554a);
                                            wg1VarArr[i20] = null;
                                        }
                                        i15 = i20 + 1;
                                        z2 = z3;
                                        i11 = i22;
                                        n32Var3 = n32Var2;
                                        i36 = 2;
                                        r19 = 0;
                                        pp3Var8 = pp3Var5;
                                        r10 = r11;
                                        pp3Var = pp3Var4;
                                        c0250cs2 = c0250cs;
                                        break;
                                }
                            } else {
                                i20 = i19 == true ? 1 : 0;
                            }
                            i22 = i11;
                            n32Var2 = n32Var3;
                            pp3Var4 = pp3Var;
                            r11 = r10;
                            pp3Var5 = pp3Var8;
                            z3 = z2;
                            i15 = i20 + 1;
                            z2 = z3;
                            i11 = i22;
                            n32Var3 = n32Var2;
                            i36 = 2;
                            r19 = 0;
                            pp3Var8 = pp3Var5;
                            r10 = r11;
                            pp3Var = pp3Var4;
                            c0250cs2 = c0250cs;
                        }
                    }
                    i17 = i11;
                    n32Var = n32Var3;
                    pp3Var2 = pp3Var;
                    r15 = r10;
                    pp3Var3 = pp3Var8;
                    r13 = r19;
                    pp3Var2.f10438b = r13 == true ? 1 : 0;
                    if (i12 != 0) {
                        if (i9 != -1) {
                            int iM7706s8 = ug1Var.m7706s(i13 + i17);
                            int i48 = iM7706s8 >> 3;
                            i18 = iM7706s8 & 7;
                            i6 = i48;
                        } else {
                            i6 = i9;
                            i18 = i17;
                        }
                        i33 = 1;
                        pp3Var8 = pp3Var2;
                        i5 = i18;
                        i28 = i13;
                        iM8586d = iM7693c;
                        c0250cs2 = c0250cs;
                        i37 = i17;
                        n32Var3 = n32Var;
                        i36 = 2;
                        i34 = i9;
                        z8 = r13 == true ? 1 : 0;
                        pp3Var6 = pp3Var3;
                        i32 = i7;
                        r15 = r15;
                    }
                } else {
                    r13 = z8 ? 1 : 0;
                    pp3Var3 = pp3Var8;
                }
            }
            r15.m8556c(pp3Var3, r13);
            z4 = r15.f14401g;
            r14 = r15;
        } else {
            z4 = false;
            r14 = xg1Var2;
        }
        if (z4) {
            int i49 = r14.f14403i;
            iArrCopyOf = i49 == 0 ? xk1.f14468d : Arrays.copyOf(r14.f14402h, i49);
        }
        int[] iArr10 = iArrCopyOf;
        synchronized (this) {
            this.f8181h.add(r14);
        }
        if (iArr10 == null) {
            return false;
        }
        System.arraycopy(iArr10, 0, iArr, 0, iArr10.length);
        return true;
    }

    public final String toString() {
        return this.f8174a;
    }
}

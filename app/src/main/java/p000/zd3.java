package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class zd3 implements fe3 {

    /* JADX INFO: renamed from: j */
    public static final int[] f15401j = new int[0];

    /* JADX INFO: renamed from: k */
    public static final Unsafe f15402k = pe3.m6460e();

    /* JADX INFO: renamed from: a */
    public final int[] f15403a;

    /* JADX INFO: renamed from: b */
    public final Object[] f15404b;

    /* JADX INFO: renamed from: c */
    public final int f15405c;

    /* JADX INFO: renamed from: d */
    public final int f15406d;

    /* JADX INFO: renamed from: e */
    public final bd3 f15407e;

    /* JADX INFO: renamed from: f */
    public final boolean f15408f;

    /* JADX INFO: renamed from: g */
    public final int[] f15409g;

    /* JADX INFO: renamed from: h */
    public final int f15410h;

    /* JADX INFO: renamed from: i */
    public final int f15411i;

    public zd3(int[] iArr, Object[] objArr, int i, int i2, bd3 bd3Var, int[] iArr2, int i3, int i4, di1 di1Var) {
        this.f15403a = iArr;
        this.f15404b = objArr;
        this.f15405c = i;
        this.f15406d = i2;
        this.f15408f = bd3Var instanceof qd3;
        this.f15409g = iArr2;
        this.f15410h = i3;
        this.f15411i = i4;
        this.f15407e = bd3Var;
    }

    /* JADX INFO: renamed from: E */
    public static Field m9112E(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbM5074o = li2.m5074o("Field ", str, " for ", name, " not found. Known fields are ");
            sbM5074o.append(string);
            throw new RuntimeException(sbM5074o.toString(), e);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m9113g(Object obj) {
        if (m9114r(obj)) {
            return;
        }
        pt1.m6581o("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    /* JADX INFO: renamed from: r */
    public static boolean m9114r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof qd3) {
            return ((qd3) obj).m6738m();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x025a  */
    /* JADX WARN: Code duplicated, block: B:129:0x025d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0279  */
    /* JADX WARN: Code duplicated, block: B:133:0x027c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0349  */
    /* JADX WARN: Code duplicated, block: B:175:0x034f  */
    /* JADX WARN: Code duplicated, block: B:177:0x035c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0368 A[LOOP:6: B:178:0x0360->B:180:0x0368, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:184:0x0385  */
    /* JADX WARN: Code duplicated, block: B:185:0x0388  */
    /* JADX WARN: Code duplicated, block: B:187:0x039e  */
    /* JADX WARN: Code duplicated, block: B:189:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:216:0x0372 A[EDGE_INSN: B:216:0x0372->B:181:0x0372 BREAK  A[LOOP:6: B:178:0x0360->B:180:0x0368], SYNTHETIC] */
    /* JADX INFO: renamed from: u */
    public static zd3 m9115u(ee3 ee3Var, di1 di1Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        int i15;
        int i16;
        int i17;
        int iObjectFieldOffset;
        int i18;
        int i19;
        int iObjectFieldOffset2;
        int i20;
        int iCharAt3;
        int i21;
        Object obj;
        Field fieldM9112E;
        int i22;
        int i23;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Object obj2;
        Field fieldM9112E2;
        int i30;
        Object obj3;
        Field fieldM9112E3;
        int i31;
        char cCharAt9;
        int i32;
        char cCharAt10;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        Unsafe unsafe = f15402k;
        if (unsafe == null) {
            pt1.m6575i("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
            return null;
        }
        if (!(ee3Var instanceof ee3)) {
            qm0.m6792b();
            return null;
        }
        String str = ee3Var.f3475b;
        int length = str.length();
        int i35 = 0;
        char c = 55296;
        if (str.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i = i36 + 1;
                if (str.charAt(i36) < 55296) {
                    break;
                }
                i36 = i;
            }
        } else {
            i = 1;
        }
        int i37 = i + 1;
        int iCharAt4 = str.charAt(i);
        if (iCharAt4 >= 55296) {
            int i38 = iCharAt4 & 8191;
            int i39 = 13;
            while (true) {
                i34 = i37 + 1;
                cCharAt12 = str.charAt(i37);
                if (cCharAt12 < 55296) {
                    break;
                }
                i38 |= (cCharAt12 & 8191) << i39;
                i39 += 13;
                i37 = i34;
            }
            iCharAt4 = i38 | (cCharAt12 << i39);
            i37 = i34;
        }
        if (iCharAt4 == 0) {
            iArr = f15401j;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt5 = str.charAt(i37);
            if (iCharAt5 >= 55296) {
                int i41 = iCharAt5 & 8191;
                int i42 = 13;
                while (true) {
                    i13 = i40 + 1;
                    cCharAt7 = str.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i13;
                }
                iCharAt5 = i41 | (cCharAt7 << i42);
                i40 = i13;
            }
            int i43 = i40 + 1;
            int iCharAt6 = str.charAt(i40);
            if (iCharAt6 >= 55296) {
                int i44 = iCharAt6 & 8191;
                int i45 = 13;
                while (true) {
                    i12 = i43 + 1;
                    cCharAt6 = str.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i12;
                }
                iCharAt6 = i44 | (cCharAt6 << i45);
                i43 = i12;
            }
            int i46 = i43 + 1;
            int iCharAt7 = str.charAt(i43);
            if (iCharAt7 >= 55296) {
                int i47 = iCharAt7 & 8191;
                int i48 = 13;
                while (true) {
                    i11 = i46 + 1;
                    cCharAt5 = str.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i11;
                }
                iCharAt7 = i47 | (cCharAt5 << i48);
                i46 = i11;
            }
            int i49 = i46 + 1;
            int iCharAt8 = str.charAt(i46);
            if (iCharAt8 >= 55296) {
                int i50 = iCharAt8 & 8191;
                int i51 = 13;
                while (true) {
                    i10 = i49 + 1;
                    cCharAt4 = str.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i10;
                }
                iCharAt8 = i50 | (cCharAt4 << i51);
                i49 = i10;
            }
            int i52 = i49 + 1;
            iCharAt = str.charAt(i49);
            if (iCharAt >= 55296) {
                int i53 = iCharAt & 8191;
                int i54 = 13;
                while (true) {
                    i9 = i52 + 1;
                    cCharAt3 = str.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i9;
                }
                iCharAt = i53 | (cCharAt3 << i54);
                i52 = i9;
            }
            int i55 = i52 + 1;
            iCharAt2 = str.charAt(i52);
            if (iCharAt2 >= 55296) {
                int i56 = iCharAt2 & 8191;
                int i57 = 13;
                while (true) {
                    i8 = i55 + 1;
                    cCharAt2 = str.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i8;
                }
                iCharAt2 = i56 | (cCharAt2 << i57);
                i55 = i8;
            }
            int i58 = i55 + 1;
            if (str.charAt(i55) >= 55296) {
                while (true) {
                    i7 = i58 + 1;
                    if (str.charAt(i58) < 55296) {
                        break;
                    }
                    i58 = i7;
                }
                i58 = i7;
            }
            int i59 = i58 + 1;
            int iCharAt9 = str.charAt(i58);
            if (iCharAt9 >= 55296) {
                int i60 = iCharAt9 & 8191;
                int i61 = 13;
                while (true) {
                    i6 = i59 + 1;
                    cCharAt = str.charAt(i59);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i60 |= (cCharAt & 8191) << i61;
                    i61 += 13;
                    i59 = i6;
                }
                iCharAt9 = i60 | (cCharAt << i61);
                i59 = i6;
            }
            i2 = iCharAt5 + iCharAt5 + iCharAt6;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt5];
            i35 = iCharAt5;
            i3 = iCharAt7;
            i4 = iCharAt8;
            i37 = i59;
            i5 = iCharAt9;
        }
        int[] iArr2 = iArr;
        Object[] objArr = ee3Var.f3476c;
        Class<?> cls = ee3Var.f3474a.getClass();
        int i62 = i5 + iCharAt2;
        int i63 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[i63];
        int i64 = i5;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (i37 < length) {
            int i68 = i37 + 1;
            int iCharAt10 = str.charAt(i37);
            if (iCharAt10 >= c) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i33 = i70 + 1;
                    cCharAt11 = str.charAt(i70);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i69 |= (cCharAt11 & 8191) << i71;
                    i71 += 13;
                    i70 = i33;
                }
                iCharAt10 = i69 | (cCharAt11 << i71);
                i14 = i33;
            } else {
                i14 = i68;
            }
            int i72 = i14 + 1;
            int iCharAt11 = str.charAt(i14);
            if (iCharAt11 >= c) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i32 = i74 + 1;
                    cCharAt10 = str.charAt(i74);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i73 |= (cCharAt10 & 8191) << i75;
                    i75 += 13;
                    i74 = i32;
                }
                iCharAt11 = i73 | (cCharAt10 << i75);
                i15 = i32;
            } else {
                i15 = i72;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr2[i66] = i67;
                i66++;
            }
            int i76 = iCharAt11 & 255;
            int i77 = length;
            int i78 = iCharAt11 & 2048;
            if (i76 >= 51) {
                int i79 = i15 + 1;
                int iCharAt12 = str.charAt(i15);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i31 = i81 + 1;
                        cCharAt9 = str.charAt(i81);
                        if (cCharAt9 < c2) {
                            break;
                        }
                        i80 |= (cCharAt9 & 8191) << i82;
                        i82 += 13;
                        i81 = i31;
                        c2 = 55296;
                    }
                    iCharAt12 = i80 | (cCharAt9 << i82);
                    i26 = i31;
                } else {
                    i26 = i79;
                }
                int i83 = i26;
                int i84 = i76 - 51;
                i16 = i35;
                if (i84 == 9 || i84 == 17) {
                    i27 = i2 + 1;
                    int i85 = i67 / 3;
                    objArr2[i85 + i85 + 1] = objArr[i2];
                } else {
                    if (i84 != 12) {
                        i28 = i78;
                    } else if (ee3Var.m2694a() == 1 || i78 != 0) {
                        i27 = i2 + 1;
                        int i86 = i67 / 3;
                        objArr2[i86 + i86 + 1] = objArr[i2];
                    } else {
                        i28 = 0;
                    }
                    i29 = iCharAt12 + iCharAt12;
                    obj2 = objArr[i29];
                    int i87 = i28;
                    if (obj2 instanceof Field) {
                        fieldM9112E2 = (Field) obj2;
                    } else {
                        fieldM9112E2 = m9112E(cls, (String) obj2);
                        objArr[i29] = fieldM9112E2;
                        iArr2[i65] = i67;
                        i65++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM9112E2);
                    i30 = i29 + 1;
                    obj3 = objArr[i30];
                    if (obj3 instanceof Field) {
                        fieldM9112E3 = (Field) obj3;
                    } else {
                        fieldM9112E3 = m9112E(cls, (String) obj3);
                        objArr[i30] = fieldM9112E3;
                    }
                    str = str;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM9112E3);
                    i17 = i87;
                    i15 = i83;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i19 = 0;
                    iCharAt10 = iCharAt10;
                    i18 = i76;
                }
                i2 = i27;
                i28 = i78;
                i29 = iCharAt12 + iCharAt12;
                obj2 = objArr[i29];
                int i88 = i28;
                if (obj2 instanceof Field) {
                    fieldM9112E2 = (Field) obj2;
                } else {
                    fieldM9112E2 = m9112E(cls, (String) obj2);
                    objArr[i29] = fieldM9112E2;
                    iArr2[i65] = i67;
                    i65++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM9112E2);
                i30 = i29 + 1;
                obj3 = objArr[i30];
                if (obj3 instanceof Field) {
                    fieldM9112E3 = (Field) obj3;
                } else {
                    fieldM9112E3 = m9112E(cls, (String) obj3);
                    objArr[i30] = fieldM9112E3;
                }
                str = str;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM9112E3);
                i17 = i88;
                i15 = i83;
                iObjectFieldOffset = iObjectFieldOffset4;
                i19 = 0;
                iCharAt10 = iCharAt10;
                i18 = i76;
            } else {
                i16 = i35;
                int i89 = i2 + 1;
                Field fieldM9112E4 = m9112E(cls, (String) objArr[i2]);
                if (i76 == 9 || i76 == 17) {
                    int i90 = i67 / 3;
                    objArr2[i90 + i90 + 1] = fieldM9112E4.getType();
                } else {
                    if (i76 != 27) {
                        if (i76 == 49) {
                            i2 += 2;
                            i25 = 1;
                        } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                            iCharAt10 = iCharAt10;
                            if (ee3Var.m2694a() == 1 || i78 != 0) {
                                i2 += 2;
                                int i91 = i67 / 3;
                                objArr2[i91 + i91 + 1] = objArr[i89];
                                i76 = i76;
                                i17 = i78;
                            } else {
                                i76 = i76;
                                i2 = i89;
                                i17 = 0;
                            }
                        } else if (i76 == 50) {
                            int i92 = i2 + 2;
                            i64++;
                            iArr2[i64] = i67;
                            int i93 = i67 / 3;
                            int i94 = i93 + i93;
                            objArr2[i94] = objArr[i89];
                            if (i78 != 0) {
                                i2 += 3;
                                objArr2[i94 + 1] = objArr[i92];
                                i17 = i78;
                            } else {
                                i2 = i92;
                                i17 = 0;
                            }
                            iCharAt10 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM9112E4);
                        if ((iCharAt11 & 4096) != 0) {
                            i18 = i76;
                            if (i18 <= 17) {
                                i20 = i15 + 1;
                                iCharAt3 = str.charAt(i15);
                                int i95 = i17;
                                if (iCharAt3 >= 55296) {
                                    i22 = iCharAt3 & 8191;
                                    i23 = 13;
                                    while (true) {
                                        i24 = i20 + 1;
                                        cCharAt8 = str.charAt(i20);
                                        if (cCharAt8 < 55296) {
                                            break;
                                        }
                                        i22 |= (cCharAt8 & 8191) << i23;
                                        i23 += 13;
                                        i20 = i24;
                                    }
                                    iCharAt3 = i22 | (cCharAt8 << i23);
                                    i20 = i24;
                                }
                                i21 = (iCharAt3 / 32) + i16 + i16;
                                obj = objArr[i21];
                                str = str;
                                if (obj instanceof Field) {
                                    fieldM9112E = (Field) obj;
                                } else {
                                    fieldM9112E = m9112E(cls, (String) obj);
                                    objArr[i21] = fieldM9112E;
                                }
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM9112E);
                                i19 = iCharAt3 % 32;
                                i17 = i95;
                                i15 = i20;
                            }
                        } else {
                            i18 = i76;
                        }
                        i19 = 0;
                        iObjectFieldOffset2 = 1048575;
                    } else {
                        i25 = 1;
                        i2 += 2;
                    }
                    int i96 = i67 / 3;
                    objArr2[i96 + i96 + i25] = objArr[i89];
                    i76 = i76;
                    i17 = i78;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM9112E4);
                    if ((iCharAt11 & 4096) != 0) {
                        i18 = i76;
                        if (i18 <= 17) {
                            i20 = i15 + 1;
                            iCharAt3 = str.charAt(i15);
                            int i97 = i17;
                            if (iCharAt3 >= 55296) {
                                i22 = iCharAt3 & 8191;
                                i23 = 13;
                                while (true) {
                                    i24 = i20 + 1;
                                    cCharAt8 = str.charAt(i20);
                                    if (cCharAt8 < 55296) {
                                        break;
                                        break;
                                    }
                                    i22 |= (cCharAt8 & 8191) << i23;
                                    i23 += 13;
                                    i20 = i24;
                                }
                                iCharAt3 = i22 | (cCharAt8 << i23);
                                i20 = i24;
                            }
                            i21 = (iCharAt3 / 32) + i16 + i16;
                            obj = objArr[i21];
                            str = str;
                            if (obj instanceof Field) {
                                fieldM9112E = (Field) obj;
                            } else {
                                fieldM9112E = m9112E(cls, (String) obj);
                                objArr[i21] = fieldM9112E;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM9112E);
                            i19 = iCharAt3 % 32;
                            i17 = i97;
                            i15 = i20;
                        }
                    } else {
                        i18 = i76;
                    }
                    i19 = 0;
                    iObjectFieldOffset2 = 1048575;
                }
                i76 = i76;
                i17 = i78;
                i2 = i89;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM9112E4);
                if ((iCharAt11 & 4096) != 0) {
                    i18 = i76;
                    if (i18 <= 17) {
                        i20 = i15 + 1;
                        iCharAt3 = str.charAt(i15);
                        int i98 = i17;
                        if (iCharAt3 >= 55296) {
                            i22 = iCharAt3 & 8191;
                            i23 = 13;
                            while (true) {
                                i24 = i20 + 1;
                                cCharAt8 = str.charAt(i20);
                                if (cCharAt8 < 55296) {
                                    break;
                                    break;
                                }
                                i22 |= (cCharAt8 & 8191) << i23;
                                i23 += 13;
                                i20 = i24;
                            }
                            iCharAt3 = i22 | (cCharAt8 << i23);
                            i20 = i24;
                        }
                        i21 = (iCharAt3 / 32) + i16 + i16;
                        obj = objArr[i21];
                        str = str;
                        if (obj instanceof Field) {
                            fieldM9112E = (Field) obj;
                        } else {
                            fieldM9112E = m9112E(cls, (String) obj);
                            objArr[i21] = fieldM9112E;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM9112E);
                        i19 = iCharAt3 % 32;
                        i17 = i98;
                        i15 = i20;
                    }
                } else {
                    i18 = i76;
                }
                i19 = 0;
                iObjectFieldOffset2 = 1048575;
            }
            int i99 = i67 + 1;
            iArr3[i67] = iCharAt10;
            int i100 = i67 + 2;
            Unsafe unsafe2 = unsafe;
            iArr3[i99] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i17 != 0 ? Integer.MIN_VALUE : 0) | (i18 << 20) | iObjectFieldOffset;
            i67 += 3;
            iArr3[i100] = (i19 << 20) | iObjectFieldOffset2;
            i37 = i15;
            length = i77;
            unsafe = unsafe2;
            str = str;
            i35 = i16;
            c = 55296;
        }
        return new zd3(iArr3, objArr2, i3, i4, ee3Var.f3474a, iArr2, i5, i62, di1Var);
    }

    /* JADX INFO: renamed from: v */
    public static int m9116v(Object obj, long j) {
        return ((Integer) pe3.m6459d(obj, j)).intValue();
    }

    /* JADX INFO: renamed from: y */
    public static long m9117y(Object obj, long j) {
        return ((Long) pe3.m6459d(obj, j)).longValue();
    }

    /* JADX INFO: renamed from: A */
    public final fe3 m9118A(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.f15404b;
        fe3 fe3Var = (fe3) objArr[i3];
        if (fe3Var != null) {
            return fe3Var;
        }
        fe3 fe3VarM1030a = be3.f1256b.m1030a((Class) objArr[i3 + 1]);
        objArr[i3] = fe3VarM1030a;
        return fe3VarM1030a;
    }

    /* JADX INFO: renamed from: B */
    public final void m9119B(int i, Object obj, Object obj2) {
        int i2 = this.f15403a[i];
        if (pe3.m6459d(obj, m9135x(i) & 1048575) == null) {
            return;
        }
        m9136z(i);
    }

    /* JADX INFO: renamed from: C */
    public final Object m9120C(int i, Object obj) {
        fe3 fe3VarM9118A = m9118A(i);
        int iM9135x = m9135x(i) & 1048575;
        if (!m9130p(i, obj)) {
            return fe3VarM9118A.zze();
        }
        Object object = f15402k.getObject(obj, iM9135x);
        if (m9114r(object)) {
            return object;
        }
        qd3 qd3VarZze = fe3VarM9118A.zze();
        if (object != null) {
            fe3VarM9118A.zzg(qd3VarZze, object);
        }
        return qd3VarZze;
    }

    /* JADX INFO: renamed from: D */
    public final Object m9121D(int i, Object obj, int i2) {
        fe3 fe3VarM9118A = m9118A(i2);
        if (!m9132s(i, obj, i2)) {
            return fe3VarM9118A.zze();
        }
        Object object = f15402k.getObject(obj, m9135x(i2) & 1048575);
        if (m9114r(object)) {
            return object;
        }
        qd3 qd3VarZze = fe3VarM9118A.zze();
        if (object != null) {
            fe3VarM9118A.zzg(qd3VarZze, object);
        }
        return qd3VarZze;
    }

    @Override // p000.fe3
    /* JADX INFO: renamed from: a */
    public final void mo175a(Object obj, byte[] bArr, int i, int i2, C0379ga c0379ga) {
        m9133t(obj, bArr, i, i2, 0, c0379ga);
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0655 A[LOOP:2: B:125:0x0653->B:126:0x0655, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x065f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0648 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:? A[RETURN, SYNTHETIC] */
    @Override // p000.fe3
    /* JADX INFO: renamed from: b */
    public final void mo176b(Object obj, C0250cs c0250cs, md3 md3Var) throws Throwable {
        int[] iArr;
        AbstractC0370g1 abstractC0370g1;
        AbstractC0370g1 abstractC0370g2 = (AbstractC0370g1) c0250cs.f2552e;
        int[] iArr2 = this.f15409g;
        int i = this.f15411i;
        int i2 = this.f15410h;
        md3Var.getClass();
        m9113g(obj);
        ke3 ke3VarM8124F = null;
        while (true) {
            try {
                int iM1865r0 = c0250cs.m1865r0();
                int iM9134w = (iM1865r0 < this.f15405c || iM1865r0 > this.f15406d) ? -1 : m9134w(iM1865r0, 0);
                if (iM9134w >= 0) {
                    int iM9135x = m9135x(iM9134w);
                    switch ((iM9135x >>> 20) & 255) {
                        case 0:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(1);
                            pe3.f10297c.mo5330S(obj, iM9135x & 1048575, abstractC0370g1.mo3230e());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 1:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(5);
                            pe3.f10297c.mo5331T(obj, iM9135x & 1048575, abstractC0370g1.mo3231f());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 2:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6464i(obj, iM9135x & 1048575, abstractC0370g1.mo3244u());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 3:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6464i(obj, iM9135x & 1048575, abstractC0370g1.mo3247x());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 4:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6463h(obj, iM9135x & 1048575, abstractC0370g1.mo3237m());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 5:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(1);
                            pe3.m6464i(obj, iM9135x & 1048575, abstractC0370g1.mo3243s());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 6:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(5);
                            pe3.m6463h(obj, iM9135x & 1048575, abstractC0370g1.mo3236l());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 7:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.f10297c.mo5329Q(obj, iM9135x & 1048575, abstractC0370g1.mo3229c());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 8:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            m9124j(iM9135x, c0250cs, obj);
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 9:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            Object obj2 = (bd3) m9120C(iM9134w, obj);
                            fe3 fe3VarM9118A = m9118A(iM9134w);
                            c0250cs.m1863q0(2);
                            c0250cs.m1859o0(obj2, fe3VarM9118A, md3Var);
                            m9127m(iM9134w, obj, obj2);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 10:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(2);
                            pe3.m6465j(obj, iM9135x & 1048575, abstractC0370g1.mo3248y());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 11:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6463h(obj, iM9135x & 1048575, abstractC0370g1.mo3242r());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 12:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            int iMo3235k = abstractC0370g1.mo3235k();
                            m9136z(iM9134w);
                            pe3.m6463h(obj, iM9135x & 1048575, iMo3235k);
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 13:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(5);
                            pe3.m6463h(obj, iM9135x & 1048575, abstractC0370g1.mo3239o());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case NativeBridge.STR_DF_PROJECT /* 14 */:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(1);
                            pe3.m6464i(obj, iM9135x & 1048575, abstractC0370g1.mo3245v());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 15:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6463h(obj, iM9135x & 1048575, abstractC0370g1.mo3240p());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 16:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6464i(obj, iM9135x & 1048575, abstractC0370g1.mo3246w());
                            m9125k(iM9134w, obj);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            Object obj3 = (bd3) m9120C(iM9134w, obj);
                            fe3 fe3VarM9118A2 = m9118A(iM9134w);
                            c0250cs.m1863q0(3);
                            c0250cs.m1857n0(obj3, fe3VarM9118A2, md3Var);
                            m9127m(iM9134w, obj, obj3);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1871u0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1833b0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1839e0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1855m0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1837d0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 23:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1831a0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 24:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1875w0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 25:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1867s0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 26:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            if ((536870912 & iM9135x) != 0) {
                                c0250cs.m1851k0(xk1.m8578N(obj, iM9135x & 1048575), true);
                            } else {
                                c0250cs.m1851k0(xk1.m8578N(obj, iM9135x & 1048575), false);
                            }
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 27:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1841f0(xk1.m8578N(obj, iM9135x & 1048575), m9118A(iM9134w), md3Var);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 28:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1869t0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 29:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1853l0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 30:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1873v0(xk1.m8578N(obj, iM9135x & 1048575));
                            m9136z(iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 31:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1843g0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 32:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1845h0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 33:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1847i0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 34:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1849j0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 35:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1871u0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 36:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1833b0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 37:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1839e0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 38:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1855m0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 39:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1837d0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 40:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1831a0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 41:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1875w0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 42:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1867s0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 43:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1853l0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 44:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1873v0(xk1.m8578N(obj, iM9135x & 1048575));
                            m9136z(iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 45:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1843g0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 46:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1845h0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 47:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1847i0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 48:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1849j0(xk1.m8578N(obj, iM9135x & 1048575));
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 49:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1835c0(xk1.m8578N(obj, iM9135x & 1048575), m9118A(iM9134w), md3Var);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 50:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            int i3 = iM9134w / 3;
                            Object obj4 = this.f15404b[i3 + i3];
                            long jM9135x = m9135x(iM9134w) & 1048575;
                            Object objM6459d = pe3.m6459d(obj, jM9135x);
                            if (objM6459d == null) {
                                objM6459d = xd3.f14361b.m8538b();
                                pe3.m6465j(obj, jM9135x, objM6459d);
                            } else if (!((xd3) objM6459d).f14362a) {
                                Object objM8538b = xd3.f14361b.m8538b();
                                gf2.m3347N(objM8538b, objM6459d);
                                pe3.m6465j(obj, jM9135x, objM8538b);
                                objM6459d = objM8538b;
                            }
                            li2.m5077r(obj4);
                            throw null;
                        case 51:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(1);
                            pe3.m6465j(obj, iM9135x & 1048575, Double.valueOf(abstractC0370g1.mo3230e()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 52:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(5);
                            pe3.m6465j(obj, iM9135x & 1048575, Float.valueOf(abstractC0370g1.mo3231f()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 53:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6465j(obj, iM9135x & 1048575, Long.valueOf(abstractC0370g1.mo3244u()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 54:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6465j(obj, iM9135x & 1048575, Long.valueOf(abstractC0370g1.mo3247x()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 55:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6465j(obj, iM9135x & 1048575, Integer.valueOf(abstractC0370g1.mo3237m()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 56:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(1);
                            pe3.m6465j(obj, iM9135x & 1048575, Long.valueOf(abstractC0370g1.mo3243s()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 57:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(5);
                            pe3.m6465j(obj, iM9135x & 1048575, Integer.valueOf(abstractC0370g1.mo3236l()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 58:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6465j(obj, iM9135x & 1048575, Boolean.valueOf(abstractC0370g1.mo3229c()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 59:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            m9124j(iM9135x, c0250cs, obj);
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 60:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            Object obj5 = (bd3) m9121D(iM1865r0, obj, iM9134w);
                            fe3 fe3VarM9118A3 = m9118A(iM9134w);
                            c0250cs.m1863q0(2);
                            c0250cs.m1859o0(obj5, fe3VarM9118A3, md3Var);
                            m9128n(obj, iM1865r0, iM9134w, obj5);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 61:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(2);
                            pe3.m6465j(obj, iM9135x & 1048575, abstractC0370g1.mo3248y());
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 62:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6465j(obj, iM9135x & 1048575, Integer.valueOf(abstractC0370g1.mo3242r()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 63:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            int iMo3235k2 = abstractC0370g1.mo3235k();
                            m9136z(iM9134w);
                            pe3.m6465j(obj, iM9135x & 1048575, Integer.valueOf(iMo3235k2));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 64:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(5);
                            pe3.m6465j(obj, iM9135x & 1048575, Integer.valueOf(abstractC0370g1.mo3239o()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 65:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(1);
                            pe3.m6465j(obj, iM9135x & 1048575, Long.valueOf(abstractC0370g1.mo3245v()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 66:
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            c0250cs.m1863q0(0);
                            pe3.m6465j(obj, iM9135x & 1048575, Integer.valueOf(abstractC0370g1.mo3240p()));
                            m9126l(iM1865r0, obj, iM9134w);
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 67:
                            int i4 = iM9135x & 1048575;
                            c0250cs.m1863q0(0);
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            try {
                                pe3.m6465j(obj, i4, Long.valueOf(abstractC0370g2.mo3246w()));
                                m9126l(iM1865r0, obj, iM9134w);
                            } catch (ud3 unused) {
                                if (ke3VarM8124F == null) {
                                    try {
                                        ke3VarM8124F = w11.m8124F(obj);
                                    } catch (Throwable th) {
                                        th = th;
                                        while (i2 < i) {
                                            m9119B(iArr[i2], obj, ke3VarM8124F);
                                            i2++;
                                        }
                                        if (ke3VarM8124F != null) {
                                            ((qd3) obj).zzc = ke3VarM8124F;
                                        }
                                        throw th;
                                    }
                                }
                                if (!w11.m8123E(0, c0250cs, ke3VarM8124F)) {
                                    while (i2 < i) {
                                        m9119B(iArr[i2], obj, ke3VarM8124F);
                                        i2++;
                                    }
                                    if (ke3VarM8124F != null) {
                                        ((qd3) obj).zzc = ke3VarM8124F;
                                    }
                                }
                            }
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        case 68:
                            Object obj6 = (bd3) m9121D(iM1865r0, obj, iM9134w);
                            fe3 fe3VarM9118A4 = m9118A(iM9134w);
                            c0250cs.m1863q0(3);
                            c0250cs.m1857n0(obj6, fe3VarM9118A4, md3Var);
                            m9128n(obj, iM1865r0, iM9134w, obj6);
                            abstractC0370g1 = abstractC0370g2;
                            iArr = iArr2;
                            iArr2 = iArr;
                            abstractC0370g2 = abstractC0370g1;
                            break;
                        default:
                            if (ke3VarM8124F == null) {
                                try {
                                    ke3VarM8124F = w11.m8124F(obj);
                                } catch (ud3 unused2) {
                                    abstractC0370g1 = abstractC0370g2;
                                    iArr = iArr2;
                                    if (ke3VarM8124F == null) {
                                        ke3VarM8124F = w11.m8124F(obj);
                                    }
                                    if (!w11.m8123E(0, c0250cs, ke3VarM8124F)) {
                                        while (i2 < i) {
                                            m9119B(iArr[i2], obj, ke3VarM8124F);
                                            i2++;
                                        }
                                    }
                                    iArr2 = iArr;
                                    abstractC0370g2 = abstractC0370g1;
                                }
                                break;
                            }
                            if (!w11.m8123E(0, c0250cs, ke3VarM8124F)) {
                                while (i2 < i) {
                                    m9119B(iArr2[i2], obj, ke3VarM8124F);
                                    i2++;
                                }
                            }
                            break;
                    }
                } else if (iM1865r0 == Integer.MAX_VALUE) {
                    while (i2 < i) {
                        m9119B(iArr2[i2], obj, ke3VarM8124F);
                        i2++;
                    }
                } else {
                    if (ke3VarM8124F == null) {
                        ke3VarM8124F = w11.m8124F(obj);
                    }
                    if (!w11.m8123E(0, c0250cs, ke3VarM8124F)) {
                        while (i2 < i) {
                            m9119B(iArr2[i2], obj, ke3VarM8124F);
                            i2++;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                iArr = iArr2;
            }
        }
        if (ke3VarM8124F != null) {
            ((qd3) obj).zzc = ke3VarM8124F;
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x01d1 A[SYNTHETIC] */
    @Override // p000.fe3
    /* JADX INFO: renamed from: c */
    public final boolean mo177c(qd3 qd3Var, qd3 qd3Var2) {
        boolean zM2911Q;
        int i = 0;
        while (true) {
            int[] iArr = this.f15403a;
            if (i < iArr.length) {
                int iM9135x = m9135x(i);
                int i2 = (iM9135x >>> 20) & 255;
                if (i2 <= 50 || i2 >= 69) {
                    long j = iM9135x & 1048575;
                    switch (i2) {
                        case 0:
                            if (m9129o(qd3Var, qd3Var2, i)) {
                                oe3 oe3Var = pe3.f10297c;
                                if (Double.doubleToLongBits(oe3Var.mo5327N(qd3Var, j)) != Double.doubleToLongBits(oe3Var.mo5327N(qd3Var2, j))) {
                                }
                            }
                            break;
                        case 1:
                            if (m9129o(qd3Var, qd3Var2, i)) {
                                oe3 oe3Var2 = pe3.f10297c;
                                if (Float.floatToIntBits(oe3Var2.mo5328P(qd3Var, j)) != Float.floatToIntBits(oe3Var2.mo5328P(qd3Var2, j))) {
                                }
                            }
                            break;
                        case 2:
                            if (!m9129o(qd3Var, qd3Var2, i) || pe3.m6457b(qd3Var, j) != pe3.m6457b(qd3Var2, j)) {
                            }
                            break;
                        case 3:
                            if (!m9129o(qd3Var, qd3Var2, i) || pe3.m6457b(qd3Var, j) != pe3.m6457b(qd3Var2, j)) {
                            }
                            break;
                        case 4:
                            if (!m9129o(qd3Var, qd3Var2, i) || pe3.m6456a(qd3Var, j) != pe3.m6456a(qd3Var2, j)) {
                            }
                            break;
                        case 5:
                            if (!m9129o(qd3Var, qd3Var2, i) || pe3.m6457b(qd3Var, j) != pe3.m6457b(qd3Var2, j)) {
                            }
                            break;
                        case 6:
                            if (!m9129o(qd3Var, qd3Var2, i) || pe3.m6456a(qd3Var, j) != pe3.m6456a(qd3Var2, j)) {
                            }
                            break;
                        case 7:
                            if (m9129o(qd3Var, qd3Var2, i)) {
                                oe3 oe3Var3 = pe3.f10297c;
                                if (oe3Var3.mo5332V(qd3Var, j) != oe3Var3.mo5332V(qd3Var2, j)) {
                                }
                            }
                            break;
                        case 8:
                            if (!m9129o(qd3Var, qd3Var2, i) || !f40.m2911Q(pe3.m6459d(qd3Var, j), pe3.m6459d(qd3Var2, j))) {
                            }
                            break;
                        case 9:
                            if (!m9129o(qd3Var, qd3Var2, i) || !f40.m2911Q(pe3.m6459d(qd3Var, j), pe3.m6459d(qd3Var2, j))) {
                            }
                            break;
                        case 10:
                            if (!m9129o(qd3Var, qd3Var2, i) || !f40.m2911Q(pe3.m6459d(qd3Var, j), pe3.m6459d(qd3Var2, j))) {
                            }
                            break;
                        case 11:
                            if (!m9129o(qd3Var, qd3Var2, i) || pe3.m6456a(qd3Var, j) != pe3.m6456a(qd3Var2, j)) {
                            }
                            break;
                        case 12:
                            if (!m9129o(qd3Var, qd3Var2, i) || pe3.m6456a(qd3Var, j) != pe3.m6456a(qd3Var2, j)) {
                            }
                            break;
                        case 13:
                            if (!m9129o(qd3Var, qd3Var2, i) || pe3.m6456a(qd3Var, j) != pe3.m6456a(qd3Var2, j)) {
                            }
                            break;
                        case NativeBridge.STR_DF_PROJECT /* 14 */:
                            if (!m9129o(qd3Var, qd3Var2, i) || pe3.m6457b(qd3Var, j) != pe3.m6457b(qd3Var2, j)) {
                            }
                            break;
                        case 15:
                            if (!m9129o(qd3Var, qd3Var2, i) || pe3.m6456a(qd3Var, j) != pe3.m6456a(qd3Var2, j)) {
                            }
                            break;
                        case 16:
                            if (!m9129o(qd3Var, qd3Var2, i) || pe3.m6457b(qd3Var, j) != pe3.m6457b(qd3Var2, j)) {
                            }
                            break;
                        case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                            if (!m9129o(qd3Var, qd3Var2, i) || !f40.m2911Q(pe3.m6459d(qd3Var, j), pe3.m6459d(qd3Var2, j))) {
                            }
                            break;
                        case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                        case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                        case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                        case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            zM2911Q = f40.m2911Q(pe3.m6459d(qd3Var, j), pe3.m6459d(qd3Var2, j));
                            if (zM2911Q) {
                            }
                            break;
                        case 50:
                            zM2911Q = f40.m2911Q(pe3.m6459d(qd3Var, j), pe3.m6459d(qd3Var2, j));
                            if (zM2911Q) {
                            }
                            break;
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                            long j2 = iArr[i + 2] & 1048575;
                            if (pe3.m6456a(qd3Var, j2) == pe3.m6456a(qd3Var2, j2) && f40.m2911Q(pe3.m6459d(qd3Var, j), pe3.m6459d(qd3Var2, j))) {
                            }
                            break;
                        default:
                            continue;
                    }
                }
                i += 3;
            } else {
                int i3 = this.f15411i;
                while (true) {
                    int[] iArr2 = this.f15409g;
                    if (i3 < iArr2.length) {
                        int i4 = iArr2[i3];
                        long j3 = iArr[i4 + 2] & 1048575;
                        if (pe3.m6456a(qd3Var, j3) != pe3.m6456a(qd3Var2, j3)) {
                            return false;
                        }
                        if (!m9132s(0, qd3Var, i4)) {
                            long jM9135x = m9135x(i4) & 1048575;
                            if (!f40.m2911Q(pe3.m6459d(qd3Var, jM9135x), pe3.m6459d(qd3Var2, jM9135x))) {
                            }
                        }
                        i3++;
                    } else if (qd3Var.zzc.equals(qd3Var2.zzc)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p000.fe3
    /* JADX INFO: renamed from: d */
    public final int mo178d(qd3 qd3Var) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int iHashCode = 0;
        for (int i5 = 0; i5 < this.f15403a.length; i5 += 3) {
            int iM9135x = m9135x(i5);
            int i6 = (iM9135x >>> 20) & 255;
            if (i6 <= 50 || i6 >= 69) {
                long j = iM9135x & 1048575;
                int iHashCode2 = 37;
                switch (i6) {
                    case 0:
                        i = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(pe3.f10297c.mo5327N(qd3Var, j));
                        byte[] bArr = td3.f12354a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 1:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(pe3.f10297c.mo5328P(qd3Var, j));
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        jDoubleToLongBits = pe3.m6457b(qd3Var, j);
                        byte[] bArr2 = td3.f12354a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        jDoubleToLongBits = pe3.m6457b(qd3Var, j);
                        byte[] bArr3 = td3.f12354a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 4:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = pe3.m6456a(qd3Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        jDoubleToLongBits = pe3.m6457b(qd3Var, j);
                        byte[] bArr4 = td3.f12354a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 6:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = pe3.m6456a(qd3Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        boolean zMo5332V = pe3.f10297c.mo5332V(qd3Var, j);
                        byte[] bArr5 = td3.f12354a;
                        i3 = zMo5332V ? 1231 : 1237;
                        iHashCode = i + i3;
                        break;
                    case 8:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = ((String) pe3.m6459d(qd3Var, j)).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 9:
                        i4 = iHashCode * 53;
                        Object objM6459d = pe3.m6459d(qd3Var, j);
                        if (objM6459d != null) {
                            iHashCode2 = objM6459d.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
                        break;
                    case 10:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = pe3.m6459d(qd3Var, j).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 11:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = pe3.m6456a(qd3Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 12:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = pe3.m6456a(qd3Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 13:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = pe3.m6456a(qd3Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        i = iHashCode * 53;
                        jDoubleToLongBits = pe3.m6457b(qd3Var, j);
                        byte[] bArr6 = td3.f12354a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 15:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = pe3.m6456a(qd3Var, j);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        jDoubleToLongBits = pe3.m6457b(qd3Var, j);
                        byte[] bArr7 = td3.f12354a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        i4 = iHashCode * 53;
                        Object objM6459d2 = pe3.m6459d(qd3Var, j);
                        if (objM6459d2 != null) {
                            iHashCode2 = objM6459d2.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
                        break;
                    case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                    case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                    case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                    case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = pe3.m6459d(qd3Var, j).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 50:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = pe3.m6459d(qd3Var, j).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i7 = this.f15411i;
        while (true) {
            int[] iArr = this.f15409g;
            if (i7 >= iArr.length) {
                return qd3Var.zzc.hashCode() + (iHashCode * 53);
            }
            int i8 = iArr[i7];
            if (!m9132s(0, qd3Var, i8)) {
                iHashCode = pe3.m6459d(qd3Var, m9135x(i8) & 1048575).hashCode() + (iHashCode * 53);
            }
            i7++;
        }
    }

    @Override // p000.fe3
    /* JADX INFO: renamed from: e */
    public final void mo179e(Object obj, wz1 wz1Var) {
        int i;
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        Unsafe unsafe = f15402k;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.f15403a;
            if (i4 >= iArr.length) {
                ((qd3) obj).zzc.m4741d(wz1Var);
                return;
            }
            int iM9135x = m9135x(i4);
            int i6 = iArr[i4];
            int i7 = (iM9135x >>> 20) & 255;
            if (i7 <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i2;
                if (i9 != i3) {
                    i5 = i9 == i2 ? 0 : unsafe.getInt(obj, i9);
                    i3 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j = iM9135x & i2;
            switch (i7) {
                case 0:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4726Z(i6, Double.doubleToRawLongBits(pe3.f10297c.mo5327N(obj, j)));
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 1:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4724X(i6, Float.floatToRawIntBits(pe3.f10297c.mo5328P(obj, j)));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 2:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4734h0(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 3:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4734h0(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 4:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4728b0(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 5:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4726Z(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 6:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4724X(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 7:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4722U(i6, pe3.f10297c.mo5332V(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 8:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            oe3Var.mo4730d0(i6, (String) object);
                        } else {
                            oe3Var.mo4723W(i6, (hd3) object);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 9:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        wz1Var.m8420x(i6, unsafe.getObject(obj, j), m9118A(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 10:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4723W(i6, (hd3) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 11:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4732f0(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 12:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4728b0(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 13:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4724X(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case NativeBridge.STR_DF_PROJECT /* 14 */:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        oe3Var.mo4726Z(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 15:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        int i10 = unsafe.getInt(obj, j);
                        oe3Var.mo4732f0(i6, (i10 >> 31) ^ (i10 + i10));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 16:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        oe3Var.mo4734h0(i6, (j2 >> 63) ^ (j2 + j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (m9131q(obj, i4, i3, i5, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        oe3Var.mo4731e0(i6, 3);
                        m9118A(i4).mo179e((bd3) object2, wz1Var);
                        oe3Var.mo4731e0(i6, 4);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    f40.m2944p0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                    f40.m2950t0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                    f40.m2953v0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                    f40.m2910P(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                    f40.m2951u0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 23:
                    f40.m2948s0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 24:
                    f40.m2946r0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 25:
                    f40.m2942o0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 26:
                    int i11 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    if (list != null && !list.isEmpty()) {
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            oe3Var.mo4730d0(i11, (String) list.get(i12));
                        }
                    }
                    break;
                case 27:
                    int i13 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    fe3 fe3VarM9118A = m9118A(i4);
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            wz1Var.m8420x(i13, list2.get(i14), fe3VarM9118A);
                        }
                    }
                    break;
                case 28:
                    int i15 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            oe3Var.mo4723W(i15, (hd3) list3.get(i16));
                        }
                    }
                    break;
                case 29:
                    f40.m2909O(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 30:
                    f40.m2945q0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 31:
                    f40.m2955w0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 32:
                    f40.m2957x0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 33:
                    f40.m2958y0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 34:
                    f40.m2908N(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 35:
                    f40.m2944p0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 36:
                    f40.m2950t0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 37:
                    f40.m2953v0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 38:
                    f40.m2910P(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 39:
                    f40.m2951u0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 40:
                    f40.m2948s0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 41:
                    f40.m2946r0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 42:
                    f40.m2942o0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 43:
                    f40.m2909O(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 44:
                    f40.m2945q0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 45:
                    f40.m2955w0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 46:
                    f40.m2957x0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 47:
                    f40.m2958y0(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 48:
                    f40.m2908N(iArr[i4], (List) unsafe.getObject(obj, j), wz1Var, true);
                    break;
                case 49:
                    int i17 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    fe3 fe3VarM9118A2 = m9118A(i4);
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            bd3 bd3Var = (bd3) list4.get(i18);
                            oe3Var.mo4731e0(i17, 3);
                            fe3VarM9118A2.mo179e(bd3Var, wz1Var);
                            oe3Var.mo4731e0(i17, 4);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        int i19 = i4 / 3;
                        throw li2.m5064e(this.f15404b[i19 + i19]);
                    }
                    break;
                case 51:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4726Z(i6, Double.doubleToRawLongBits(((Double) pe3.m6459d(obj, j)).doubleValue()));
                    }
                    break;
                case 52:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4724X(i6, Float.floatToRawIntBits(((Float) pe3.m6459d(obj, j)).floatValue()));
                    }
                    break;
                case 53:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4734h0(i6, m9117y(obj, j));
                    }
                    break;
                case 54:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4734h0(i6, m9117y(obj, j));
                    }
                    break;
                case 55:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4728b0(i6, m9116v(obj, j));
                    }
                    break;
                case 56:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4726Z(i6, m9117y(obj, j));
                    }
                    break;
                case 57:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4724X(i6, m9116v(obj, j));
                    }
                    break;
                case 58:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4722U(i6, ((Boolean) pe3.m6459d(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (m9132s(i6, obj, i4)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            oe3Var.mo4730d0(i6, (String) object3);
                        } else {
                            oe3Var.mo4723W(i6, (hd3) object3);
                        }
                    }
                    break;
                case 60:
                    if (m9132s(i6, obj, i4)) {
                        wz1Var.m8420x(i6, unsafe.getObject(obj, j), m9118A(i4));
                    }
                    break;
                case 61:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4723W(i6, (hd3) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4732f0(i6, m9116v(obj, j));
                    }
                    break;
                case 63:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4728b0(i6, m9116v(obj, j));
                    }
                    break;
                case 64:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4724X(i6, m9116v(obj, j));
                    }
                    break;
                case 65:
                    if (m9132s(i6, obj, i4)) {
                        oe3Var.mo4726Z(i6, m9117y(obj, j));
                    }
                    break;
                case 66:
                    if (m9132s(i6, obj, i4)) {
                        int iM9116v = m9116v(obj, j);
                        oe3Var.mo4732f0(i6, (iM9116v >> 31) ^ (iM9116v + iM9116v));
                    }
                    break;
                case 67:
                    if (m9132s(i6, obj, i4)) {
                        long jM9117y = m9117y(obj, j);
                        oe3Var.mo4734h0(i6, (jM9117y >> 63) ^ (jM9117y + jM9117y));
                    }
                    break;
                case 68:
                    if (m9132s(i6, obj, i4)) {
                        Object object4 = unsafe.getObject(obj, j);
                        oe3Var.mo4731e0(i6, 3);
                        m9118A(i4).mo179e((bd3) object4, wz1Var);
                        oe3Var.mo4731e0(i6, 4);
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:95:0x0225  */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x05ca, code lost:
    
        if (m9131q(r1, r2, r3, r4, r5) != false) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x05cc, code lost:
    
        r0 = (p000.li2.m5062c(r12 << 3, 9, 352) >>> 6) + 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x05df, code lost:
    
        if (m9131q(r1, r2, r3, r4, r5) != false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x05e1, code lost:
    
        r0 = (p000.li2.m5062c(r12 << 3, 9, 352) >>> 6) + 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0697, code lost:
    
        if (m9131q(r1, r2, r3, r4, r5) != false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x069f, code lost:
    
        if (m9131q(r1, r2, r3, r4, r5) != false) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x06ed, code lost:
    
        if (m9131q(r1, r2, r3, r4, r5) != false) goto L230;
     */
    @Override // p000.fe3
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo180f(qd3 qd3Var) {
        int i;
        int iM5062c;
        int iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2;
        int iNumberOfLeadingZeros3;
        int iM6983b;
        int iNumberOfLeadingZeros4;
        int iMo1021c;
        int iNumberOfLeadingZeros5;
        int iNumberOfLeadingZeros6;
        int i2;
        int i3;
        int iM2912R;
        int size;
        int i4;
        int iM2939m0;
        int iM5062c2;
        int iM5062c3;
        int iM5062c4;
        int size2;
        int iNumberOfLeadingZeros7;
        int iNumberOfLeadingZeros8;
        int iNumberOfLeadingZeros9;
        int iNumberOfLeadingZeros10;
        int iNumberOfLeadingZeros11;
        int iNumberOfLeadingZeros12;
        int i5;
        int i6;
        qd3 qd3Var2 = qd3Var;
        Unsafe unsafe = f15402k;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        int size3 = 0;
        while (true) {
            int[] iArr = this.f15403a;
            if (i9 >= iArr.length) {
                return qd3Var2.zzc.m4739a() + size3;
            }
            int iM9135x = m9135x(i9);
            int i11 = iArr[i9];
            int i12 = iArr[i9 + 2];
            int i13 = i12 & i7;
            int i14 = (iM9135x >>> 20) & 255;
            if (i14 <= 17) {
                if (i13 != i8) {
                    i10 = i13 == i7 ? 0 : unsafe.getInt(qd3Var2, i13);
                    i8 = i13;
                }
                i = 1 << (i12 >>> 20);
            } else {
                i = 0;
            }
            int i15 = iM9135x & i7;
            if (i14 >= nd3.f8391b.f8395a) {
                nd3.f8392c.getClass();
            }
            long j = i15;
            switch (i14) {
                case 0:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        iM5062c = (li2.m5062c(i11 << 3, 9, 352) >>> 6) + 8;
                        size3 += iM5062c;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 1:
                    break;
                case 2:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        long j2 = unsafe.getLong(qd3Var2, j);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j2);
                        i2 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i3 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iM5062c = i2 + i3;
                        size3 += iM5062c;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 3:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        long j3 = unsafe.getLong(qd3Var2, j);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j3);
                        i2 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i3 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iM5062c = i2 + i3;
                        size3 += iM5062c;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 4:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        int i16 = unsafe.getInt(qd3Var2, j);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(i16);
                        i2 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i3 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iM5062c = i2 + i3;
                        size3 += iM5062c;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        int iM5062c5 = (li2.m5062c(i11 << 3, 9, 352) >>> 6) + 1;
                        size3 += iM5062c5;
                    }
                    qd3Var2 = qd3Var;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 8:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        int i17 = i11 << 3;
                        Object object = unsafe.getObject(qd3Var2, j);
                        if (object instanceof hd3) {
                            iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i17) * 9;
                            iM6983b = ((hd3) object).mo2674q();
                        } else {
                            iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i17) * 9;
                            iM6983b = re3.m6983b((String) object);
                        }
                        iM5062c = ((352 - iNumberOfLeadingZeros3) >>> 6) + (li2.m5062c(iM6983b, 9, 352) >>> 6) + iM6983b;
                        size3 += iM5062c;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 9:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        Object object2 = unsafe.getObject(qd3Var2, j);
                        fe3 fe3VarM9118A = m9118A(i9);
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iMo1021c = ((bd3) object2).mo1021c(fe3VarM9118A);
                        iM2912R = ((352 - iNumberOfLeadingZeros4) >>> 6) + (li2.m5062c(iMo1021c, 9, 352) >>> 6) + iMo1021c;
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 10:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        hd3 hd3Var = (hd3) unsafe.getObject(qd3Var2, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iM6983b = hd3Var.mo2674q();
                        iM5062c = ((352 - iNumberOfLeadingZeros3) >>> 6) + (li2.m5062c(iM6983b, 9, 352) >>> 6) + iM6983b;
                        size3 += iM5062c;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 11:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        int i18 = unsafe.getInt(qd3Var2, j);
                        iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i18);
                        i2 = (352 - iNumberOfLeadingZeros5) >>> 6;
                        i3 = (352 - (iNumberOfLeadingZeros6 * 9)) >>> 6;
                        iM5062c = i2 + i3;
                        size3 += iM5062c;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 12:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        int i19 = unsafe.getInt(qd3Var2, j);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(i19);
                        i2 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i3 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iM5062c = i2 + i3;
                        size3 += iM5062c;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 13:
                    break;
                case NativeBridge.STR_DF_PROJECT /* 14 */:
                    break;
                case 15:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        int i20 = unsafe.getInt(qd3Var2, j);
                        iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros((i20 >> 31) ^ (i20 + i20));
                        i2 = (352 - iNumberOfLeadingZeros5) >>> 6;
                        i3 = (352 - (iNumberOfLeadingZeros6 * 9)) >>> 6;
                        iM5062c = i2 + i3;
                        size3 += iM5062c;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 16:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        long j4 = unsafe.getLong(qd3Var2, j);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros((j4 >> 63) ^ (j4 + j4));
                        i2 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i3 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iM5062c = i2 + i3;
                        size3 += iM5062c;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (m9131q(qd3Var2, i9, i8, i10, i)) {
                        iM2912R = f40.m2912R(i11, (bd3) unsafe.getObject(qd3Var2, j), m9118A(i9));
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    iM2912R = f40.m2928e0(i11, (List) unsafe.getObject(qd3Var2, j));
                    size3 += iM2912R;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                    iM2912R = f40.m2922b0(i11, (List) unsafe.getObject(qd3Var2, j));
                    size3 += iM2912R;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                    List list = (List) unsafe.getObject(qd3Var2, j);
                    size3 += list.size() == 0 ? 0 : (list.size() * (li2.m5062c(i11 << 3, 9, 352) >>> 6)) + f40.m2933i0(list);
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                    List list2 = (List) unsafe.getObject(qd3Var2, j);
                    size = list2.size();
                    if (size == 0) {
                        iM5062c4 = 0;
                    } else {
                        i4 = i11 << 3;
                        iM2939m0 = f40.m2939m0(list2);
                        iM5062c4 = (size * (li2.m5062c(i4, 9, 352) >>> 6)) + iM2939m0;
                    }
                    size3 += iM5062c4;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                    List list3 = (List) unsafe.getObject(qd3Var2, j);
                    size = list3.size();
                    if (size == 0) {
                        iM5062c4 = 0;
                    } else {
                        i4 = i11 << 3;
                        iM2939m0 = f40.m2931g0(list3);
                        iM5062c4 = (size * (li2.m5062c(i4, 9, 352) >>> 6)) + iM2939m0;
                    }
                    size3 += iM5062c4;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 23:
                    iM2912R = f40.m2928e0(i11, (List) unsafe.getObject(qd3Var2, j));
                    size3 += iM2912R;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 24:
                    iM2912R = f40.m2922b0(i11, (List) unsafe.getObject(qd3Var2, j));
                    size3 += iM2912R;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 25:
                    int size4 = ((List) unsafe.getObject(qd3Var2, j)).size();
                    size3 += size4 == 0 ? 0 : ((li2.m5062c(i11 << 3, 9, 352) >>> 6) + 1) * size4;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 26:
                    List list4 = (List) unsafe.getObject(qd3Var2, j);
                    int size5 = list4.size();
                    if (size5 == 0) {
                        iM5062c2 = 0;
                    } else {
                        iM5062c2 = (li2.m5062c(i11 << 3, 9, 352) >>> 6) * size5;
                        for (int i21 = 0; i21 < size5; i21++) {
                            Object obj = list4.get(i21);
                            int iMo2674q = obj instanceof hd3 ? ((hd3) obj).mo2674q() : re3.m6983b((String) obj);
                            iM5062c2 = (li2.m5062c(iMo2674q, 9, 352) >>> 6) + iMo2674q + iM5062c2;
                        }
                    }
                    size3 += iM5062c2;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 27:
                    List list5 = (List) unsafe.getObject(qd3Var2, j);
                    fe3 fe3VarM9118A2 = m9118A(i9);
                    int size6 = list5.size();
                    if (size6 == 0) {
                        iM5062c3 = 0;
                    } else {
                        iM5062c3 = (li2.m5062c(i11 << 3, 9, 352) >>> 6) * size6;
                        for (int i22 = 0; i22 < size6; i22++) {
                            int iMo1021c2 = ((bd3) list5.get(i22)).mo1021c(fe3VarM9118A2);
                            iM5062c3 += (li2.m5062c(iMo1021c2, 9, 352) >>> 6) + iMo1021c2;
                        }
                    }
                    size3 += iM5062c3;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 28:
                    List list6 = (List) unsafe.getObject(qd3Var2, j);
                    int size7 = list6.size();
                    if (size7 == 0) {
                        iM5062c4 = 0;
                    } else {
                        iM5062c4 = size7 * (li2.m5062c(i11 << 3, 9, 352) >>> 6);
                        for (int i23 = 0; i23 < list6.size(); i23++) {
                            int iMo2674q2 = ((hd3) list6.get(i23)).mo2674q();
                            iM5062c4 += (li2.m5062c(iMo2674q2, 9, 352) >>> 6) + iMo2674q2;
                        }
                    }
                    size3 += iM5062c4;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 29:
                    List list7 = (List) unsafe.getObject(qd3Var2, j);
                    size = list7.size();
                    if (size == 0) {
                        iM5062c4 = 0;
                    } else {
                        i4 = i11 << 3;
                        iM2939m0 = f40.m2938l0(list7);
                        iM5062c4 = (size * (li2.m5062c(i4, 9, 352) >>> 6)) + iM2939m0;
                    }
                    size3 += iM5062c4;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 30:
                    List list8 = (List) unsafe.getObject(qd3Var2, j);
                    size = list8.size();
                    if (size == 0) {
                        iM5062c4 = 0;
                    } else {
                        i4 = i11 << 3;
                        iM2939m0 = f40.m2917X(list8);
                        iM5062c4 = (size * (li2.m5062c(i4, 9, 352) >>> 6)) + iM2939m0;
                    }
                    size3 += iM5062c4;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 31:
                    iM2912R = f40.m2922b0(i11, (List) unsafe.getObject(qd3Var2, j));
                    size3 += iM2912R;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 32:
                    iM2912R = f40.m2928e0(i11, (List) unsafe.getObject(qd3Var2, j));
                    size3 += iM2912R;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 33:
                    List list9 = (List) unsafe.getObject(qd3Var2, j);
                    size = list9.size();
                    if (size == 0) {
                        iM5062c4 = 0;
                    } else {
                        i4 = i11 << 3;
                        iM2939m0 = f40.m2935j0(list9);
                        iM5062c4 = (size * (li2.m5062c(i4, 9, 352) >>> 6)) + iM2939m0;
                    }
                    size3 += iM5062c4;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 34:
                    List list10 = (List) unsafe.getObject(qd3Var2, j);
                    size = list10.size();
                    if (size == 0) {
                        iM5062c4 = 0;
                    } else {
                        i4 = i11 << 3;
                        iM2939m0 = f40.m2936k0(list10);
                        iM5062c4 = (size * (li2.m5062c(i4, 9, 352) >>> 6)) + iM2939m0;
                    }
                    size3 += iM5062c4;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 35:
                    size2 = ((List) unsafe.getObject(qd3Var2, j)).size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 36:
                    size2 = ((List) unsafe.getObject(qd3Var2, j)).size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 37:
                    size2 = f40.m2933i0((List) unsafe.getObject(qd3Var2, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 38:
                    size2 = f40.m2939m0((List) unsafe.getObject(qd3Var2, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 39:
                    size2 = f40.m2931g0((List) unsafe.getObject(qd3Var2, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 40:
                    size2 = ((List) unsafe.getObject(qd3Var2, j)).size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 41:
                    size2 = ((List) unsafe.getObject(qd3Var2, j)).size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 42:
                    size2 = ((List) unsafe.getObject(qd3Var2, j)).size();
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 43:
                    size2 = f40.m2938l0((List) unsafe.getObject(qd3Var2, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 44:
                    size2 = f40.m2917X((List) unsafe.getObject(qd3Var2, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 45:
                    size2 = ((List) unsafe.getObject(qd3Var2, j)).size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 46:
                    size2 = ((List) unsafe.getObject(qd3Var2, j)).size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 47:
                    size2 = f40.m2935j0((List) unsafe.getObject(qd3Var2, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 48:
                    size2 = f40.m2936k0((List) unsafe.getObject(qd3Var2, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(size2);
                        size3 += ((352 - iNumberOfLeadingZeros7) >>> 6) + ((352 - (iNumberOfLeadingZeros8 * 9)) >>> 6) + size2;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 49:
                    List list11 = (List) unsafe.getObject(qd3Var2, j);
                    fe3 fe3VarM9118A3 = m9118A(i9);
                    int size8 = list11.size();
                    if (size8 == 0) {
                        iM5062c2 = 0;
                    } else {
                        iM5062c2 = 0;
                        for (int i24 = 0; i24 < size8; i24++) {
                            iM5062c2 += f40.m2912R(i11, (bd3) list11.get(i24), fe3VarM9118A3);
                        }
                    }
                    size3 += iM5062c2;
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 50:
                    int i25 = i9 / 3;
                    xd3 xd3Var = (xd3) unsafe.getObject(qd3Var2, j);
                    if (this.f15404b[i25 + i25] != null) {
                        qm0.m6792b();
                        return 0;
                    }
                    if (xd3Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = xd3Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 51:
                    if (m9132s(i11, qd3Var2, i9)) {
                        iM2912R = (li2.m5062c(i11 << 3, 9, 352) >>> 6) + 8;
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 52:
                    if (m9132s(i11, qd3Var2, i9)) {
                        iM2912R = (li2.m5062c(i11 << 3, 9, 352) >>> 6) + 4;
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 53:
                    if (m9132s(i11, qd3Var2, i9)) {
                        long jM9117y = m9117y(qd3Var2, j);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros10 = Long.numberOfLeadingZeros(jM9117y);
                        i5 = (352 - iNumberOfLeadingZeros9) >>> 6;
                        i6 = 640 - (iNumberOfLeadingZeros10 * 9);
                        iM2912R = i5 + (i6 >>> 6);
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 54:
                    if (m9132s(i11, qd3Var2, i9)) {
                        long jM9117y2 = m9117y(qd3Var2, j);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros10 = Long.numberOfLeadingZeros(jM9117y2);
                        i5 = (352 - iNumberOfLeadingZeros9) >>> 6;
                        i6 = 640 - (iNumberOfLeadingZeros10 * 9);
                        iM2912R = i5 + (i6 >>> 6);
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 55:
                    if (m9132s(i11, qd3Var2, i9)) {
                        int iM9116v = m9116v(qd3Var2, j);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros10 = Long.numberOfLeadingZeros(iM9116v);
                        i5 = (352 - iNumberOfLeadingZeros9) >>> 6;
                        i6 = 640 - (iNumberOfLeadingZeros10 * 9);
                        iM2912R = i5 + (i6 >>> 6);
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 56:
                    if (m9132s(i11, qd3Var2, i9)) {
                        iM2912R = (li2.m5062c(i11 << 3, 9, 352) >>> 6) + 8;
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 57:
                    if (m9132s(i11, qd3Var2, i9)) {
                        iM2912R = (li2.m5062c(i11 << 3, 9, 352) >>> 6) + 4;
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 58:
                    if (m9132s(i11, qd3Var2, i9)) {
                        iM2912R = (li2.m5062c(i11 << 3, 9, 352) >>> 6) + 1;
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 59:
                    if (m9132s(i11, qd3Var2, i9)) {
                        int i26 = i11 << 3;
                        Object object3 = unsafe.getObject(qd3Var2, j);
                        if (object3 instanceof hd3) {
                            iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i26) * 9;
                            iMo1021c = ((hd3) object3).mo2674q();
                        } else {
                            iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i26) * 9;
                            iMo1021c = re3.m6983b((String) object3);
                        }
                        iM2912R = ((352 - iNumberOfLeadingZeros4) >>> 6) + (li2.m5062c(iMo1021c, 9, 352) >>> 6) + iMo1021c;
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 60:
                    if (m9132s(i11, qd3Var2, i9)) {
                        Object object4 = unsafe.getObject(qd3Var2, j);
                        fe3 fe3VarM9118A4 = m9118A(i9);
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iMo1021c = ((bd3) object4).mo1021c(fe3VarM9118A4);
                        iM2912R = ((352 - iNumberOfLeadingZeros4) >>> 6) + (li2.m5062c(iMo1021c, 9, 352) >>> 6) + iMo1021c;
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 61:
                    if (m9132s(i11, qd3Var2, i9)) {
                        hd3 hd3Var2 = (hd3) unsafe.getObject(qd3Var2, j);
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iMo1021c = hd3Var2.mo2674q();
                        iM2912R = ((352 - iNumberOfLeadingZeros4) >>> 6) + (li2.m5062c(iMo1021c, 9, 352) >>> 6) + iMo1021c;
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 62:
                    if (m9132s(i11, qd3Var2, i9)) {
                        int iM9116v2 = m9116v(qd3Var2, j);
                        iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(iM9116v2);
                        i5 = (352 - iNumberOfLeadingZeros11) >>> 6;
                        i6 = 352 - (iNumberOfLeadingZeros12 * 9);
                        iM2912R = i5 + (i6 >>> 6);
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 63:
                    if (m9132s(i11, qd3Var2, i9)) {
                        int iM9116v3 = m9116v(qd3Var2, j);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros10 = Long.numberOfLeadingZeros(iM9116v3);
                        i5 = (352 - iNumberOfLeadingZeros9) >>> 6;
                        i6 = 640 - (iNumberOfLeadingZeros10 * 9);
                        iM2912R = i5 + (i6 >>> 6);
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 64:
                    if (m9132s(i11, qd3Var2, i9)) {
                        iM2912R = (li2.m5062c(i11 << 3, 9, 352) >>> 6) + 4;
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 65:
                    if (m9132s(i11, qd3Var2, i9)) {
                        iM2912R = (li2.m5062c(i11 << 3, 9, 352) >>> 6) + 8;
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 66:
                    if (m9132s(i11, qd3Var2, i9)) {
                        int iM9116v4 = m9116v(qd3Var2, j);
                        iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros((iM9116v4 >> 31) ^ (iM9116v4 + iM9116v4));
                        i5 = (352 - iNumberOfLeadingZeros11) >>> 6;
                        i6 = 352 - (iNumberOfLeadingZeros12 * 9);
                        iM2912R = i5 + (i6 >>> 6);
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 67:
                    if (m9132s(i11, qd3Var2, i9)) {
                        long jM9117y3 = m9117y(qd3Var2, j);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i11 << 3) * 9;
                        iNumberOfLeadingZeros10 = Long.numberOfLeadingZeros((jM9117y3 >> 63) ^ (jM9117y3 + jM9117y3));
                        i5 = (352 - iNumberOfLeadingZeros9) >>> 6;
                        i6 = 640 - (iNumberOfLeadingZeros10 * 9);
                        iM2912R = i5 + (i6 >>> 6);
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                case 68:
                    if (m9132s(i11, qd3Var2, i9)) {
                        iM2912R = f40.m2912R(i11, (bd3) unsafe.getObject(qd3Var2, j), m9118A(i9));
                        size3 += iM2912R;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    break;
                default:
                    i9 += 3;
                    i7 = 1048575;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m9122h(int i, Object obj, Object obj2) {
        if (m9130p(i, obj2)) {
            int iM9135x = m9135x(i) & 1048575;
            Unsafe unsafe = f15402k;
            long j = iM9135x;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                xv2.m8661d(this.f15403a[i], obj2);
                return;
            }
            fe3 fe3VarM9118A = m9118A(i);
            if (!m9130p(i, obj)) {
                if (m9114r(object)) {
                    qd3 qd3VarZze = fe3VarM9118A.zze();
                    fe3VarM9118A.zzg(qd3VarZze, object);
                    unsafe.putObject(obj, j, qd3VarZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                m9125k(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!m9114r(object2)) {
                qd3 qd3VarZze2 = fe3VarM9118A.zze();
                fe3VarM9118A.zzg(qd3VarZze2, object2);
                unsafe.putObject(obj, j, qd3VarZze2);
                object2 = qd3VarZze2;
            }
            fe3VarM9118A.zzg(object2, object);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m9123i(int i, Object obj, Object obj2) {
        int[] iArr = this.f15403a;
        int i2 = iArr[i];
        if (m9132s(i2, obj2, i)) {
            int iM9135x = m9135x(i) & 1048575;
            Unsafe unsafe = f15402k;
            long j = iM9135x;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                xv2.m8661d(iArr[i], obj2);
                return;
            }
            fe3 fe3VarM9118A = m9118A(i);
            if (!m9132s(i2, obj, i)) {
                if (m9114r(object)) {
                    qd3 qd3VarZze = fe3VarM9118A.zze();
                    fe3VarM9118A.zzg(qd3VarZze, object);
                    unsafe.putObject(obj, j, qd3VarZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                m9126l(i2, obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!m9114r(object2)) {
                qd3 qd3VarZze2 = fe3VarM9118A.zze();
                fe3VarM9118A.zzg(qd3VarZze2, object2);
                unsafe.putObject(obj, j, qd3VarZze2);
                object2 = qd3VarZze2;
            }
            fe3VarM9118A.zzg(object2, object);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m9124j(int i, C0250cs c0250cs, Object obj) {
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) c0250cs.f2552e;
        long j = i & 1048575;
        if ((536870912 & i) != 0) {
            c0250cs.m1863q0(2);
            pe3.m6465j(obj, j, abstractC0370g1.mo3225A());
        } else if (this.f15408f) {
            c0250cs.m1863q0(2);
            pe3.m6465j(obj, j, abstractC0370g1.mo3249z());
        } else {
            c0250cs.m1863q0(2);
            pe3.m6465j(obj, j, abstractC0370g1.mo3248y());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m9125k(int i, Object obj) {
        int i2 = this.f15403a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        pe3.m6463h(obj, j, (1 << (i2 >>> 20)) | pe3.m6456a(obj, j));
    }

    /* JADX INFO: renamed from: l */
    public final void m9126l(int i, Object obj, int i2) {
        pe3.m6463h(obj, this.f15403a[i2 + 2] & 1048575, i);
    }

    /* JADX INFO: renamed from: m */
    public final void m9127m(int i, Object obj, Object obj2) {
        f15402k.putObject(obj, m9135x(i) & 1048575, obj2);
        m9125k(i, obj);
    }

    /* JADX INFO: renamed from: n */
    public final void m9128n(Object obj, int i, int i2, Object obj2) {
        f15402k.putObject(obj, m9135x(i2) & 1048575, obj2);
        m9126l(i, obj, i2);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m9129o(qd3 qd3Var, qd3 qd3Var2, int i) {
        return m9130p(i, qd3Var) == m9130p(i, qd3Var2);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[RETURN] */
    /* JADX INFO: renamed from: p */
    public final boolean m9130p(int i, Object obj) {
        int i2 = this.f15403a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & pe3.m6456a(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iM9135x = m9135x(i);
        long j2 = iM9135x & 1048575;
        switch ((iM9135x >>> 20) & 255) {
            case 0:
                if (Double.doubleToRawLongBits(pe3.f10297c.mo5327N(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(pe3.f10297c.mo5328P(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (pe3.m6457b(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (pe3.m6457b(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (pe3.m6456a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (pe3.m6457b(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (pe3.m6456a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return pe3.f10297c.mo5332V(obj, j2);
            case 8:
                Object objM6459d = pe3.m6459d(obj, j2);
                if (objM6459d instanceof String) {
                    if (((String) objM6459d).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objM6459d instanceof hd3)) {
                    pt1.m6578l();
                    return false;
                }
                if (hd3.f4940b.equals(objM6459d)) {
                    return false;
                }
                return true;
            case 9:
                if (pe3.m6459d(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                if (hd3.f4940b.equals(pe3.m6459d(obj, j2))) {
                    return false;
                }
                return true;
            case 11:
                if (pe3.m6456a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (pe3.m6456a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (pe3.m6456a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                if (pe3.m6457b(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (pe3.m6456a(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (pe3.m6457b(obj, j2) != 0) {
                    return true;
                }
                return false;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                if (pe3.m6459d(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                pt1.m6578l();
                return false;
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m9131q(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return m9130p(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m9132s(int i, Object obj, int i2) {
        return pe3.m6456a(obj, (long) (this.f15403a[i2 + 2] & 1048575)) == i;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 26701. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: t */
    public final int m9133t(java.lang.Object r30, byte[] r31, int r32, int r33, int r34, p000.C0379ga r35) {
        /*
            Method dump skipped, instruction units count: 2670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zd3.m9133t(java.lang.Object, byte[], int, int, int, ga):int");
    }

    /* JADX INFO: renamed from: w */
    public final int m9134w(int i, int i2) {
        int[] iArr = this.f15403a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: x */
    public final int m9135x(int i) {
        return this.f15403a[i + 1];
    }

    /* JADX INFO: renamed from: z */
    public final void m9136z(int i) {
        int i2 = i / 3;
        if (this.f15404b[i2 + i2 + 1] == null) {
            return;
        }
        qm0.m6792b();
    }

    @Override // p000.fe3
    public final qd3 zze() {
        return ((qd3) this.f15407e).m6740s();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087 A[SYNTHETIC] */
    @Override // p000.fe3
    public final void zzf(Object obj) {
        if (!m9114r(obj)) {
            return;
        }
        if (obj instanceof qd3) {
            qd3 qd3Var = (qd3) obj;
            qd3Var.m6737l(Integer.MAX_VALUE);
            qd3Var.zzb = 0;
            qd3Var.m6736j();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.f15403a;
            if (i >= iArr.length) {
                ke3 ke3Var = ((qd3) obj).zzc;
                if (ke3Var.f6758e) {
                    ke3Var.f6758e = false;
                    return;
                }
                return;
            }
            int iM9135x = m9135x(i);
            int i2 = 1048575 & iM9135x;
            int i3 = (iM9135x >>> 20) & 255;
            long j = i2;
            if (i3 != 9) {
                if (i3 != 60 && i3 != 68) {
                    switch (i3) {
                        case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                            if (m9130p(i, obj)) {
                                m9118A(i).zzf(f15402k.getObject(obj, j));
                            }
                            break;
                        case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                        case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                        case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                        case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            cd3 cd3Var = (cd3) ((sd3) pe3.m6459d(obj, j));
                            if (cd3Var.f1661a) {
                                cd3Var.f1661a = false;
                            }
                            break;
                        case 50:
                            Unsafe unsafe = f15402k;
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((xd3) object).f14362a = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (m9132s(iArr[i], obj, i)) {
                    m9118A(i).zzf(f15402k.getObject(obj, j));
                }
            } else if (m9130p(i, obj)) {
                m9118A(i).zzf(f15402k.getObject(obj, j));
            }
            i += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // p000.fe3
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        m9113g(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f15403a;
            if (i >= iArr.length) {
                f40.m2940n0(obj, obj2);
                return;
            }
            int iM9135x = m9135x(i);
            int i2 = iArr[i];
            long j = 1048575 & iM9135x;
            switch ((iM9135x >>> 20) & 255) {
                case 0:
                    if (!m9130p(i, obj2)) {
                        obj3 = obj;
                    } else {
                        oe3 oe3Var = pe3.f10297c;
                        obj3 = obj;
                        oe3Var.mo5330S(obj3, j, oe3Var.mo5327N(obj2, j));
                        m9125k(i, obj3);
                    }
                    break;
                case 1:
                    if (m9130p(i, obj2)) {
                        oe3 oe3Var2 = pe3.f10297c;
                        oe3Var2.mo5331T(obj, j, oe3Var2.mo5328P(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m9130p(i, obj2)) {
                        pe3.m6464i(obj, j, pe3.m6457b(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m9130p(i, obj2)) {
                        pe3.m6464i(obj, j, pe3.m6457b(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m9130p(i, obj2)) {
                        pe3.m6463h(obj, j, pe3.m6456a(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m9130p(i, obj2)) {
                        pe3.m6464i(obj, j, pe3.m6457b(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m9130p(i, obj2)) {
                        pe3.m6463h(obj, j, pe3.m6456a(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m9130p(i, obj2)) {
                        oe3 oe3Var3 = pe3.f10297c;
                        oe3Var3.mo5329Q(obj, j, oe3Var3.mo5332V(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m9130p(i, obj2)) {
                        pe3.m6465j(obj, j, pe3.m6459d(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m9122h(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m9130p(i, obj2)) {
                        pe3.m6465j(obj, j, pe3.m6459d(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m9130p(i, obj2)) {
                        pe3.m6463h(obj, j, pe3.m6456a(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m9130p(i, obj2)) {
                        pe3.m6463h(obj, j, pe3.m6456a(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m9130p(i, obj2)) {
                        pe3.m6463h(obj, j, pe3.m6456a(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case NativeBridge.STR_DF_PROJECT /* 14 */:
                    if (m9130p(i, obj2)) {
                        pe3.m6464i(obj, j, pe3.m6457b(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m9130p(i, obj2)) {
                        pe3.m6463h(obj, j, pe3.m6456a(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m9130p(i, obj2)) {
                        pe3.m6464i(obj, j, pe3.m6457b(obj2, j));
                        m9125k(i, obj);
                    }
                    obj3 = obj;
                    break;
                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    m9122h(i, obj, obj2);
                    obj3 = obj;
                    break;
                case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    sd3 sd3VarM1381d = (sd3) pe3.m6459d(obj, j);
                    sd3 sd3Var = (sd3) pe3.m6459d(obj2, j);
                    int i3 = ((ce3) sd3VarM1381d).f1675c;
                    int i4 = ((ce3) sd3Var).f1675c;
                    if (i3 > 0 && i4 > 0) {
                        if (!((cd3) sd3VarM1381d).f1661a) {
                            sd3VarM1381d = ((ce3) sd3VarM1381d).m1381d(i4 + i3);
                        }
                        ((cd3) sd3VarM1381d).addAll(sd3Var);
                    }
                    if (i3 > 0) {
                        sd3Var = sd3VarM1381d;
                    }
                    pe3.m6465j(obj, j, sd3Var);
                    obj3 = obj;
                    break;
                case 50:
                    pe3.m6465j(obj, j, gf2.m3347N(pe3.m6459d(obj, j), pe3.m6459d(obj2, j)));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (m9132s(i2, obj2, i)) {
                        pe3.m6465j(obj, j, pe3.m6459d(obj2, j));
                        m9126l(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m9123i(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m9132s(i2, obj2, i)) {
                        pe3.m6465j(obj, j, pe3.m6459d(obj2, j));
                        m9126l(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m9123i(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    @Override // p000.fe3
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.f15410h) {
            int i6 = this.f15409g[i3];
            int iM9135x = this.m9135x(i6);
            int[] iArr = this.f15403a;
            int i7 = iArr[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i5) {
                if (i8 != 1048575) {
                    i4 = f15402k.getInt(obj, i8);
                }
                i2 = i4;
                i = i8;
            } else {
                i = i5;
                i2 = i4;
            }
            zd3 zd3Var = this;
            Object obj2 = obj;
            if ((268435456 & iM9135x) == 0 || zd3Var.m9131q(obj2, i6, i, i2, i9)) {
                int i10 = (iM9135x >>> 20) & 255;
                if (i10 != 9 && i10 != 17) {
                    if (i10 != 27) {
                        if (i10 == 60 || i10 == 68) {
                            if (!zd3Var.m9132s(iArr[i6], obj2, i6) || zd3Var.m9118A(i6).zzl(pe3.m6459d(obj2, iM9135x & 1048575))) {
                            }
                        } else if (i10 != 49) {
                            if (i10 == 50 && !((xd3) pe3.m6459d(obj2, iM9135x & 1048575)).isEmpty()) {
                                int i11 = i6 / 3;
                                throw li2.m5064e(zd3Var.f15404b[i11 + i11]);
                            }
                        }
                        i3++;
                        this = zd3Var;
                        obj = obj2;
                        i5 = i;
                        i4 = i2;
                    }
                    List list = (List) pe3.m6459d(obj2, iM9135x & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        fe3 fe3VarM9118A = zd3Var.m9118A(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (fe3VarM9118A.zzl(list.get(i12))) {
                            }
                        }
                    }
                    i3++;
                    this = zd3Var;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                } else if (!zd3Var.m9131q(obj2, i6, i, i2, i9) || zd3Var.m9118A(i6).zzl(pe3.m6459d(obj2, iM9135x & 1048575))) {
                    i3++;
                    this = zd3Var;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }
}

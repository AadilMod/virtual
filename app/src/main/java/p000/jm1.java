package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class jm1 implements nd2 {

    /* JADX INFO: renamed from: k */
    public static final int[] f6256k = new int[0];

    /* JADX INFO: renamed from: l */
    public static final Unsafe f6257l = yu2.m8955k();

    /* JADX INFO: renamed from: a */
    public final int[] f6258a;

    /* JADX INFO: renamed from: b */
    public final Object[] f6259b;

    /* JADX INFO: renamed from: c */
    public final int f6260c;

    /* JADX INFO: renamed from: d */
    public final int f6261d;

    /* JADX INFO: renamed from: e */
    public final AbstractC0783r0 f6262e;

    /* JADX INFO: renamed from: f */
    public final boolean f6263f;

    /* JADX INFO: renamed from: g */
    public final int[] f6264g;

    /* JADX INFO: renamed from: h */
    public final int f6265h;

    /* JADX INFO: renamed from: i */
    public final int f6266i;

    /* JADX INFO: renamed from: j */
    public final vg3 f6267j;

    public jm1(int[] iArr, Object[] objArr, int i, int i2, AbstractC0783r0 abstractC0783r0, int[] iArr2, int i3, int i4, vg3 vg3Var, ae0 ae0Var) {
        this.f6258a = iArr;
        this.f6259b = objArr;
        this.f6260c = i;
        this.f6261d = i2;
        this.f6263f = abstractC0783r0 instanceof kw0;
        this.f6264g = iArr2;
        this.f6265h = i3;
        this.f6266i = i4;
        this.f6267j = vg3Var;
        this.f6262e = abstractC0783r0;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0249  */
    /* JADX WARN: Code duplicated, block: B:120:0x024c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0269  */
    /* JADX WARN: Code duplicated, block: B:124:0x026c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0329  */
    /* JADX WARN: Code duplicated, block: B:176:0x037c  */
    /* JADX INFO: renamed from: A */
    public static jm1 m4497A(e42 e42Var, vg3 vg3Var, ae0 ae0Var) {
        int i;
        int iCharAt;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        int i10;
        char cCharAt2;
        int i11;
        char cCharAt3;
        int i12;
        char cCharAt4;
        int i13;
        char cCharAt5;
        int i14;
        char cCharAt6;
        int i15;
        char cCharAt7;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int i20;
        int iObjectFieldOffset2;
        int i21;
        int i22;
        int i23;
        Field fieldM4501M;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field fieldM4501M2;
        int i28;
        Object obj2;
        Field fieldM4501M3;
        int i29;
        char cCharAt9;
        int i30;
        char cCharAt10;
        int i31;
        char cCharAt11;
        int i32;
        char cCharAt12;
        String str = e42Var.f3330b;
        int length = str.length();
        int i33 = 55296;
        if (str.charAt(0) >= 55296) {
            int i34 = 1;
            while (true) {
                i = i34 + 1;
                if (str.charAt(i34) < 55296) {
                    break;
                }
                i34 = i;
            }
        } else {
            i = 1;
        }
        int i35 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i36 = iCharAt2 & 8191;
            int i37 = 13;
            while (true) {
                i32 = i35 + 1;
                cCharAt12 = str.charAt(i35);
                if (cCharAt12 < 55296) {
                    break;
                }
                i36 |= (cCharAt12 & 8191) << i37;
                i37 += 13;
                i35 = i32;
            }
            iCharAt2 = i36 | (cCharAt12 << i37);
            i35 = i32;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = f6256k;
            i4 = 0;
        } else {
            int i38 = i35 + 1;
            int iCharAt3 = str.charAt(i35);
            if (iCharAt3 >= 55296) {
                int i39 = iCharAt3 & 8191;
                int i40 = 13;
                while (true) {
                    i15 = i38 + 1;
                    cCharAt7 = str.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i15;
                }
                iCharAt3 = i39 | (cCharAt7 << i40);
                i38 = i15;
            }
            int i41 = i38 + 1;
            int iCharAt4 = str.charAt(i38);
            if (iCharAt4 >= 55296) {
                int i42 = iCharAt4 & 8191;
                int i43 = 13;
                while (true) {
                    i14 = i41 + 1;
                    cCharAt6 = str.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i14;
                }
                iCharAt4 = i42 | (cCharAt6 << i43);
                i41 = i14;
            }
            int i44 = i41 + 1;
            int iCharAt5 = str.charAt(i41);
            if (iCharAt5 >= 55296) {
                int i45 = iCharAt5 & 8191;
                int i46 = 13;
                while (true) {
                    i13 = i44 + 1;
                    cCharAt5 = str.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i13;
                }
                iCharAt5 = i45 | (cCharAt5 << i46);
                i44 = i13;
            }
            int i47 = i44 + 1;
            int iCharAt6 = str.charAt(i44);
            if (iCharAt6 >= 55296) {
                int i48 = iCharAt6 & 8191;
                int i49 = 13;
                while (true) {
                    i12 = i47 + 1;
                    cCharAt4 = str.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i12;
                }
                iCharAt6 = i48 | (cCharAt4 << i49);
                i47 = i12;
            }
            int i50 = i47 + 1;
            iCharAt = str.charAt(i47);
            if (iCharAt >= 55296) {
                int i51 = iCharAt & 8191;
                int i52 = 13;
                while (true) {
                    i11 = i50 + 1;
                    cCharAt3 = str.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i11;
                }
                iCharAt = i51 | (cCharAt3 << i52);
                i50 = i11;
            }
            int i53 = i50 + 1;
            int iCharAt7 = str.charAt(i50);
            if (iCharAt7 >= 55296) {
                int i54 = iCharAt7 & 8191;
                int i55 = 13;
                while (true) {
                    i10 = i53 + 1;
                    cCharAt2 = str.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i10;
                }
                iCharAt7 = i54 | (cCharAt2 << i55);
                i53 = i10;
            }
            int i56 = i53 + 1;
            if (str.charAt(i53) >= 55296) {
                while (true) {
                    i9 = i56 + 1;
                    if (str.charAt(i56) < 55296) {
                        break;
                    }
                    i56 = i9;
                }
                i56 = i9;
            }
            int i57 = i56 + 1;
            int iCharAt8 = str.charAt(i56);
            if (iCharAt8 >= 55296) {
                int i58 = iCharAt8 & 8191;
                int i59 = 13;
                while (true) {
                    i8 = i57 + 1;
                    cCharAt = str.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i8;
                }
                iCharAt8 = i58 | (cCharAt << i59);
                i57 = i8;
            }
            iArr = new int[iCharAt8 + iCharAt7 + iCharAt3];
            int i60 = (iCharAt3 * 2) + iCharAt4;
            int i61 = iCharAt7;
            i2 = iCharAt5;
            i3 = i61;
            i4 = iCharAt3;
            i35 = i57;
            i5 = iCharAt6;
            i6 = i60;
            i7 = iCharAt8;
        }
        Unsafe unsafe = f6257l;
        Object[] objArr = e42Var.f3331c;
        Class<?> cls = e42Var.f3329a.getClass();
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i62 = i7 + i3;
        int i63 = i62;
        int i64 = i7;
        int i65 = 0;
        int i66 = 0;
        while (i35 < length) {
            int i67 = i35 + 1;
            int iCharAt9 = str.charAt(i35);
            if (iCharAt9 >= i33) {
                int i68 = iCharAt9 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i31 = i69 + 1;
                    cCharAt11 = str.charAt(i69);
                    i16 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i68 |= (cCharAt11 & 8191) << i70;
                    i70 += 13;
                    i69 = i31;
                    length = i16;
                }
                iCharAt9 = i68 | (cCharAt11 << i70);
                i17 = i31;
            } else {
                i16 = length;
                i17 = i67;
            }
            int i71 = i17 + 1;
            int iCharAt10 = str.charAt(i17);
            Object[] objArr3 = objArr;
            char c = 55296;
            if (iCharAt10 >= 55296) {
                int i72 = iCharAt10 & 8191;
                int i73 = 13;
                while (true) {
                    i30 = i71 + 1;
                    cCharAt10 = str.charAt(i71);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i72 |= (cCharAt10 & 8191) << i73;
                    i73 += 13;
                    i71 = i30;
                    c = 55296;
                }
                iCharAt10 = i72 | (cCharAt10 << i73);
                i71 = i30;
            }
            int i74 = iCharAt10 & 255;
            int i75 = iCharAt9;
            if ((iCharAt10 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            int[] iArr3 = iArr2;
            if (i74 >= 51) {
                int i76 = i71 + 1;
                int iCharAt11 = str.charAt(i71);
                char c2 = 55296;
                if (iCharAt11 >= 55296) {
                    int i77 = iCharAt11 & 8191;
                    int i78 = 13;
                    while (true) {
                        i29 = i76 + 1;
                        cCharAt9 = str.charAt(i76);
                        if (cCharAt9 < c2) {
                            break;
                        }
                        i77 |= (cCharAt9 & 8191) << i78;
                        i78 += 13;
                        i76 = i29;
                        c2 = 55296;
                    }
                    iCharAt11 = i77 | (cCharAt9 << i78);
                    i76 = i29;
                }
                int i79 = i74 - 51;
                i22 = i76;
                if (i79 == 9 || i79 == 17) {
                    i26 = i6 + 1;
                    objArr2[((i66 / 3) * 2) + 1] = objArr3[i6];
                } else {
                    if (i79 == 12 && (li2.m5061b(e42Var.m2588a(), 1) || (iCharAt10 & 2048) != 0)) {
                        i26 = i6 + 1;
                        objArr2[((i66 / 3) * 2) + 1] = objArr3[i6];
                    }
                    i27 = iCharAt11 * 2;
                    obj = objArr3[i27];
                    if (obj instanceof Field) {
                        fieldM4501M2 = (Field) obj;
                    } else {
                        fieldM4501M2 = m4501M(cls, (String) obj);
                        objArr3[i27] = fieldM4501M2;
                        iArr[i63] = i66;
                        i63++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM4501M2);
                    i28 = i27 + 1;
                    obj2 = objArr3[i28];
                    if (obj2 instanceof Field) {
                        fieldM4501M3 = (Field) obj2;
                    } else {
                        fieldM4501M3 = m4501M(cls, (String) obj2);
                        objArr3[i28] = fieldM4501M3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM4501M3);
                    i20 = i6;
                    i21 = iObjectFieldOffset3;
                    i23 = 0;
                    i18 = i4;
                    cls = cls;
                }
                i6 = i26;
                i27 = iCharAt11 * 2;
                obj = objArr3[i27];
                if (obj instanceof Field) {
                    fieldM4501M2 = (Field) obj;
                } else {
                    fieldM4501M2 = m4501M(cls, (String) obj);
                    objArr3[i27] = fieldM4501M2;
                    iArr[i63] = i66;
                    i63++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM4501M2);
                i28 = i27 + 1;
                obj2 = objArr3[i28];
                if (obj2 instanceof Field) {
                    fieldM4501M3 = (Field) obj2;
                } else {
                    fieldM4501M3 = m4501M(cls, (String) obj2);
                    objArr3[i28] = fieldM4501M3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM4501M3);
                i20 = i6;
                i21 = iObjectFieldOffset4;
                i23 = 0;
                i18 = i4;
                cls = cls;
            } else {
                int i80 = i6 + 1;
                Field fieldM4501M4 = m4501M(cls, (String) objArr3[i6]);
                if (i74 == 9 || i74 == 17) {
                    i18 = i4;
                    objArr2[((i66 / 3) * 2) + 1] = fieldM4501M4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        i18 = i4;
                        i25 = i6 + 2;
                        objArr2[((i66 / 3) * 2) + 1] = objArr3[i80];
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        i18 = i4;
                        if (e42Var.m2588a() == 1 || (iCharAt10 & 2048) != 0) {
                            i25 = i6 + 2;
                            objArr2[((i66 / 3) * 2) + 1] = objArr3[i80];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4501M4);
                        if ((iCharAt10 & 4096) != 0 || i74 > 17) {
                            i20 = i19;
                            iObjectFieldOffset2 = 1048575;
                            i21 = iObjectFieldOffset;
                            i22 = i71;
                            i23 = 0;
                        } else {
                            int i81 = i71 + 1;
                            int iCharAt12 = str.charAt(i71);
                            if (iCharAt12 >= 55296) {
                                int i82 = iCharAt12 & 8191;
                                int i83 = 13;
                                while (true) {
                                    i24 = i81 + 1;
                                    cCharAt8 = str.charAt(i81);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i82 |= (cCharAt8 & 8191) << i83;
                                    i83 += 13;
                                    i81 = i24;
                                }
                                iCharAt12 = i82 | (cCharAt8 << i83);
                                i81 = i24;
                            }
                            int i84 = (iCharAt12 / 32) + (i18 * 2);
                            Object obj3 = objArr3[i84];
                            if (obj3 instanceof Field) {
                                fieldM4501M = (Field) obj3;
                            } else {
                                fieldM4501M = m4501M(cls, (String) obj3);
                                objArr3[i84] = fieldM4501M;
                            }
                            i20 = i19;
                            i23 = iCharAt12 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM4501M);
                            i21 = iObjectFieldOffset;
                            i22 = i81;
                        }
                    } else {
                        if (i74 == 50) {
                            int i85 = i64 + 1;
                            iArr[i64] = i66;
                            int i86 = (i66 / 3) * 2;
                            int i87 = i6 + 2;
                            objArr2[i86] = objArr3[i80];
                            if ((iCharAt10 & 2048) != 0) {
                                i19 = i6 + 3;
                                objArr2[i86 + 1] = objArr3[i87];
                                i18 = i4;
                                i64 = i85;
                            } else {
                                i19 = i87;
                                i64 = i85;
                                i18 = i4;
                            }
                        } else {
                            i18 = i4;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4501M4);
                        if ((iCharAt10 & 4096) != 0) {
                            i20 = i19;
                            iObjectFieldOffset2 = 1048575;
                            i21 = iObjectFieldOffset;
                            i22 = i71;
                            i23 = 0;
                        } else {
                            i20 = i19;
                            iObjectFieldOffset2 = 1048575;
                            i21 = iObjectFieldOffset;
                            i22 = i71;
                            i23 = 0;
                        }
                    }
                    i19 = i25;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4501M4);
                    if ((iCharAt10 & 4096) != 0) {
                        i20 = i19;
                        iObjectFieldOffset2 = 1048575;
                        i21 = iObjectFieldOffset;
                        i22 = i71;
                        i23 = 0;
                    } else {
                        i20 = i19;
                        iObjectFieldOffset2 = 1048575;
                        i21 = iObjectFieldOffset;
                        i22 = i71;
                        i23 = 0;
                    }
                }
                i19 = i80;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4501M4);
                if ((iCharAt10 & 4096) != 0) {
                    i20 = i19;
                    iObjectFieldOffset2 = 1048575;
                    i21 = iObjectFieldOffset;
                    i22 = i71;
                    i23 = 0;
                } else {
                    i20 = i19;
                    iObjectFieldOffset2 = 1048575;
                    i21 = iObjectFieldOffset;
                    i22 = i71;
                    i23 = 0;
                }
            }
            int i88 = i66 + 1;
            iArr3[i66] = i75;
            int i89 = i66 + 2;
            iArr3[i88] = ((iCharAt10 & 256) != 0 ? 268435456 : 0) | ((iCharAt10 & 512) != 0 ? 536870912 : 0) | ((iCharAt10 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | i21;
            i66 += 3;
            iArr3[i89] = (i23 << 20) | iObjectFieldOffset2;
            cls = cls;
            objArr = objArr3;
            length = i16;
            i4 = i18;
            i6 = i20;
            iArr2 = iArr3;
            str = str;
            i35 = i22;
            i33 = 55296;
        }
        return new jm1(iArr2, objArr2, i2, i5, e42Var.f3329a, iArr, i7, i62, vg3Var, ae0Var);
    }

    /* JADX INFO: renamed from: B */
    public static long m4498B(int i) {
        return i & 1048575;
    }

    /* JADX INFO: renamed from: C */
    public static int m4499C(Object obj, long j) {
        return ((Integer) yu2.f15134c.m8352h(obj, j)).intValue();
    }

    /* JADX INFO: renamed from: D */
    public static long m4500D(Object obj, long j) {
        return ((Long) yu2.f15134c.m8352h(obj, j)).longValue();
    }

    /* JADX INFO: renamed from: M */
    public static Field m4501M(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbM5073n = li2.m5073n("Field ", str, " for ");
            sbM5073n.append(cls.getName());
            sbM5073n.append(" not found. Known fields are ");
            sbM5073n.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbM5073n.toString(), e);
        }
    }

    /* JADX INFO: renamed from: S */
    public static int m4502S(int i) {
        return (i & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: l */
    public static void m4503l(Object obj) {
        if (m4505t(obj)) {
            return;
        }
        p41.m6413m(obj, "Mutating immutable message: ");
    }

    /* JADX INFO: renamed from: m */
    public static int m4504m(byte[] bArr, int i, int i2, n33 n33Var, Class cls, C0379ga c0379ga) throws f81 {
        switch (n33Var.ordinal()) {
            case 0:
                c0379ga.f4410c = Double.valueOf(Double.longBitsToDouble(lt2.m5170o(bArr, i)));
                return i + 8;
            case 1:
                c0379ga.f4410c = Float.valueOf(Float.intBitsToFloat(lt2.m5169n(bArr, i)));
                return i + 4;
            case 2:
            case 3:
                int iM5177v = lt2.m5177v(bArr, i, c0379ga);
                c0379ga.f4410c = Long.valueOf(c0379ga.f4409b);
                return iM5177v;
            case 4:
            case 12:
            case 13:
                int iM5175t = lt2.m5175t(bArr, i, c0379ga);
                c0379ga.f4410c = Integer.valueOf(c0379ga.f4408a);
                return iM5175t;
            case 5:
            case 15:
                c0379ga.f4410c = Long.valueOf(lt2.m5170o(bArr, i));
                return i + 8;
            case 6:
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                c0379ga.f4410c = Integer.valueOf(lt2.m5169n(bArr, i));
                return i + 4;
            case 7:
                int iM5177v2 = lt2.m5177v(bArr, i, c0379ga);
                c0379ga.f4410c = Boolean.valueOf(c0379ga.f4409b != 0);
                return iM5177v2;
            case 8:
                int iM5175t2 = lt2.m5175t(bArr, i, c0379ga);
                int i3 = c0379ga.f4408a;
                if (i3 < 0) {
                    throw f81.m2996e();
                }
                String strMo741o = "";
                if (i3 == 0) {
                    c0379ga.f4410c = "";
                    return iM5175t2;
                }
                if (i3 == 0) {
                    e20 e20Var = fw2.f4243a;
                } else {
                    strMo741o = fw2.f4243a.mo741o(bArr, iM5175t2, i3);
                }
                c0379ga.f4410c = strMo741o;
                return iM5175t2 + i3;
            case 9:
            default:
                pt1.m6575i("unsupported field type.");
                return 0;
            case 10:
                nd2 nd2VarM7612a = u02.f12596c.m7612a(cls);
                kw0 kw0VarMo4523d = nd2VarM7612a.mo4523d();
                int iM5149E = lt2.m5149E(kw0VarMo4523d, nd2VarM7612a, bArr, i, i2, c0379ga);
                nd2VarM7612a.mo4521b(kw0VarMo4523d);
                c0379ga.f4410c = kw0VarMo4523d;
                return iM5149E;
            case 11:
                return lt2.m5168m(bArr, i, c0379ga);
            case 16:
                int iM5175t3 = lt2.m5175t(bArr, i, c0379ga);
                c0379ga.f4410c = Integer.valueOf(AbstractC0044as.m612e(c0379ga.f4408a));
                return iM5175t3;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                int iM5177v3 = lt2.m5177v(bArr, i, c0379ga);
                c0379ga.f4410c = Long.valueOf(AbstractC0044as.m613f(c0379ga.f4409b));
                return iM5177v3;
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m4505t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof kw0) {
            return ((kw0) obj).m4887l();
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    public final int m4506E(Object obj, byte[] bArr, int i, int i2, int i3, long j, C0379ga c0379ga) throws f81 {
        byte[] bArr2;
        C0379ga c0379ga2;
        int i4;
        Unsafe unsafe = f6257l;
        Object objM4533p = m4533p(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((li1) object).f7278a) {
            li1 li1VarM5059d = li1.f7277b.m5059d();
            mb1.m5312t(li1VarM5059d, object);
            unsafe.putObject(obj, j, li1VarM5059d);
            object = li1VarM5059d;
        }
        s31 s31Var = ((ji1) objM4533p).f6197a;
        li1 li1Var = (li1) object;
        int iM5175t = lt2.m5175t(bArr, i, c0379ga);
        int i5 = c0379ga.f4408a;
        if (i5 < 0 || i5 > i2 - iM5175t) {
            throw f81.m2998g();
        }
        int i6 = i5 + iM5175t;
        Object obj2 = s31Var.f11803d;
        Object obj3 = "";
        Object obj4 = obj2;
        while (iM5175t < i6) {
            int iM5174s = iM5175t + 1;
            int i7 = bArr[iM5175t];
            if (i7 < 0) {
                iM5174s = lt2.m5174s(i7, iM5174s, c0379ga, bArr);
                i7 = c0379ga.f4408a;
            }
            int i8 = iM5174s;
            int i9 = i7 >>> 3;
            int i10 = i7 & 7;
            if (i9 != 1) {
                if (i9 == 2) {
                    n33 n33Var = (n33) s31Var.f11802c;
                    if (i10 == n33Var.f8187b) {
                        byte[] bArr3 = bArr;
                        int i11 = i2;
                        C0379ga c0379ga3 = c0379ga;
                        iM5175t = m4504m(bArr3, i8, i11, n33Var, obj2.getClass(), c0379ga3);
                        obj4 = c0379ga3.f4410c;
                        i2 = i11;
                        bArr = bArr3;
                    }
                }
                bArr2 = bArr;
                i4 = i2;
                c0379ga2 = c0379ga;
            } else {
                bArr2 = bArr;
                int i12 = i2;
                c0379ga2 = c0379ga;
                n33 n33Var2 = (n33) s31Var.f11801b;
                if (i10 == n33Var2.f8187b) {
                    i4 = i12;
                    iM5175t = m4504m(bArr2, i8, i4, n33Var2, null, c0379ga2);
                    obj3 = c0379ga2.f4410c;
                } else {
                    i4 = i12;
                }
                bArr = bArr2;
                i2 = i4;
                c0379ga = c0379ga2;
            }
            iM5175t = lt2.m5153I(i7, bArr2, i8, i4, c0379ga2);
            bArr = bArr2;
            i2 = i4;
            c0379ga = c0379ga2;
        }
        if (iM5175t != i6) {
            throw f81.m2997f();
        }
        li1Var.put(obj3, obj4);
        return i6;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 14661. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: F */
    public final int m4507F(java.lang.Object r28, byte[] r29, int r30, int r31, int r32, p000.C0379ga r33) {
        /*
            Method dump skipped, instruction units count: 1466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.jm1.m4507F(java.lang.Object, byte[], int, int, int, ga):int");
    }

    /* JADX INFO: renamed from: G */
    public final int m4508G(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, C0379ga c0379ga) throws f81 {
        Unsafe unsafe = f6257l;
        long j2 = this.f6258a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(lt2.m5170o(bArr, i))));
                int i9 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(lt2.m5169n(bArr, i))));
                int i10 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iM5177v = lt2.m5177v(bArr, i, c0379ga);
                unsafe.putObject(obj, j, Long.valueOf(c0379ga.f4409b));
                unsafe.putInt(obj, j2, i4);
                return iM5177v;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iM5175t = lt2.m5175t(bArr, i, c0379ga);
                unsafe.putObject(obj, j, Integer.valueOf(c0379ga.f4408a));
                unsafe.putInt(obj, j2, i4);
                return iM5175t;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(lt2.m5170o(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(lt2.m5169n(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iM5177v2 = lt2.m5177v(bArr, i, c0379ga);
                unsafe.putObject(obj, j, Boolean.valueOf(c0379ga.f4409b != 0));
                unsafe.putInt(obj, j2, i4);
                return iM5177v2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iM5175t2 = lt2.m5175t(bArr, i, c0379ga);
                int i13 = c0379ga.f4408a;
                if (i13 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !fw2.m3174b(bArr, iM5175t2, iM5175t2 + i13)) {
                        throw f81.m2993b();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iM5175t2, i13, StandardCharsets.UTF_8));
                    iM5175t2 += i13;
                }
                unsafe.putInt(obj, j2, i4);
                return iM5175t2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objM4542z = m4542z(i4, obj, i8);
                int iM5149E = lt2.m5149E(objM4542z, m4534q(i8), bArr, i, i2, c0379ga);
                m4518R(obj, i4, i8, objM4542z);
                return iM5149E;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iM5168m = lt2.m5168m(bArr, i, c0379ga);
                unsafe.putObject(obj, j, c0379ga.f4410c);
                unsafe.putInt(obj, j2, i4);
                return iM5168m;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iM5175t3 = lt2.m5175t(bArr, i, c0379ga);
                int i14 = c0379ga.f4408a;
                ca0 ca0VarM4532o = m4532o(i8);
                if (ca0VarM4532o == null || ca0VarM4532o.m1367a(i14)) {
                    unsafe.putObject(obj, j, Integer.valueOf(i14));
                    unsafe.putInt(obj, j2, i4);
                    return iM5175t3;
                }
                kw0 kw0Var = (kw0) obj;
                ku2 ku2VarM4872c = kw0Var.unknownFields;
                if (ku2VarM4872c == ku2.f6956f) {
                    ku2VarM4872c = ku2.m4872c();
                    kw0Var.unknownFields = ku2VarM4872c;
                }
                ku2VarM4872c.m4875d(i3, Long.valueOf(i14));
                return iM5175t3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iM5175t4 = lt2.m5175t(bArr, i, c0379ga);
                unsafe.putObject(obj, j, Integer.valueOf(AbstractC0044as.m612e(c0379ga.f4408a)));
                unsafe.putInt(obj, j2, i4);
                return iM5175t4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iM5177v3 = lt2.m5177v(bArr, i, c0379ga);
                unsafe.putObject(obj, j, Long.valueOf(AbstractC0044as.m613f(c0379ga.f4409b)));
                unsafe.putInt(obj, j2, i4);
                return iM5177v3;
            case 68:
                if (i5 == 3) {
                    Object objM4542z2 = m4542z(i4, obj, i8);
                    int iM5148D = lt2.m5148D(objM4542z2, m4534q(i8), bArr, i, i2, (i3 & (-8)) | 4, c0379ga);
                    m4518R(obj, i4, i8, objM4542z2);
                    return iM5148D;
                }
                break;
        }
        return i;
    }

    /* JADX INFO: renamed from: H */
    public final int m4509H(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, C0379ga c0379ga) throws f81 {
        int i8;
        int i9;
        int iM5176u;
        Unsafe unsafe = f6257l;
        x61 x61VarMo5804c = (x61) unsafe.getObject(obj, j2);
        if (!((AbstractC0932v0) x61VarMo5804c).f13068a) {
            x61VarMo5804c = x61VarMo5804c.mo5804c(x61VarMo5804c.size() * 2);
            unsafe.putObject(obj, j2, x61VarMo5804c);
        }
        x61 x61Var = x61VarMo5804c;
        switch (i7) {
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
            case 35:
                if (i5 != 2) {
                    if (i5 != 1) {
                        return i;
                    }
                    zb0 zb0Var = (zb0) x61Var;
                    zb0Var.m9109d(Double.longBitsToDouble(lt2.m5170o(bArr, i)));
                    int i10 = i + 8;
                    while (i10 < i2) {
                        int iM5175t = lt2.m5175t(bArr, i10, c0379ga);
                        if (i3 != c0379ga.f4408a) {
                            return i10;
                        }
                        zb0Var.m9109d(Double.longBitsToDouble(lt2.m5170o(bArr, iM5175t)));
                        i10 = iM5175t + 8;
                    }
                    return i10;
                }
                zb0 zb0Var2 = (zb0) x61Var;
                int iM5175t2 = lt2.m5175t(bArr, i, c0379ga);
                int i11 = c0379ga.f4408a;
                if (i11 < 0) {
                    throw f81.m2996e();
                }
                if (i11 > bArr.length - iM5175t2) {
                    throw f81.m2998g();
                }
                int i12 = iM5175t2 + i11;
                int i13 = (i11 / 8) + 0;
                double[] dArr = zb0Var2.f15367b;
                if (i13 > dArr.length) {
                    if (dArr.length == 0) {
                        zb0Var2.f15367b = new double[Math.max(i13, 10)];
                    } else {
                        int length = dArr.length;
                        while (length < i13) {
                            length = ky2.m4901b(length, 3, 2, 1, 10);
                        }
                        zb0Var2.f15367b = Arrays.copyOf(zb0Var2.f15367b, length);
                    }
                }
                while (iM5175t2 < i12) {
                    zb0Var2.m9109d(Double.longBitsToDouble(lt2.m5170o(bArr, iM5175t2)));
                    iM5175t2 += 8;
                }
                if (iM5175t2 == i12) {
                    return iM5175t2;
                }
                throw f81.m2998g();
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
            case 36:
                if (i5 != 2) {
                    if (i5 != 5) {
                        return i;
                    }
                    mo0 mo0Var = (mo0) x61Var;
                    mo0Var.m5386d(Float.intBitsToFloat(lt2.m5169n(bArr, i)));
                    int i14 = i + 4;
                    while (i14 < i2) {
                        int iM5175t3 = lt2.m5175t(bArr, i14, c0379ga);
                        if (i3 != c0379ga.f4408a) {
                            return i14;
                        }
                        mo0Var.m5386d(Float.intBitsToFloat(lt2.m5169n(bArr, iM5175t3)));
                        i14 = iM5175t3 + 4;
                    }
                    return i14;
                }
                mo0 mo0Var2 = (mo0) x61Var;
                int iM5175t4 = lt2.m5175t(bArr, i, c0379ga);
                int i15 = c0379ga.f4408a;
                if (i15 < 0) {
                    throw f81.m2996e();
                }
                if (i15 > bArr.length - iM5175t4) {
                    throw f81.m2998g();
                }
                int i16 = iM5175t4 + i15;
                int i17 = (i15 / 4) + 0;
                float[] fArr = mo0Var2.f7945b;
                if (i17 > fArr.length) {
                    if (fArr.length == 0) {
                        mo0Var2.f7945b = new float[Math.max(i17, 10)];
                    } else {
                        int length2 = fArr.length;
                        while (length2 < i17) {
                            length2 = ky2.m4901b(length2, 3, 2, 1, 10);
                        }
                        mo0Var2.f7945b = Arrays.copyOf(mo0Var2.f7945b, length2);
                    }
                }
                while (iM5175t4 < i16) {
                    mo0Var2.m5386d(Float.intBitsToFloat(lt2.m5169n(bArr, iM5175t4)));
                    iM5175t4 += 4;
                }
                if (iM5175t4 == i16) {
                    return iM5175t4;
                }
                throw f81.m2998g();
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
            case 37:
            case 38:
                if (i5 != 2) {
                    if (i5 != 0) {
                        return i;
                    }
                    bg1 bg1Var = (bg1) x61Var;
                    int iM5177v = lt2.m5177v(bArr, i, c0379ga);
                    bg1Var.m1042d(c0379ga.f4409b);
                    while (iM5177v < i2) {
                        int iM5175t5 = lt2.m5175t(bArr, iM5177v, c0379ga);
                        if (i3 != c0379ga.f4408a) {
                            return iM5177v;
                        }
                        iM5177v = lt2.m5177v(bArr, iM5175t5, c0379ga);
                        bg1Var.m1042d(c0379ga.f4409b);
                    }
                    return iM5177v;
                }
                bg1 bg1Var2 = (bg1) x61Var;
                int iM5175t6 = lt2.m5175t(bArr, i, c0379ga);
                int i18 = c0379ga.f4408a;
                if (i18 < 0) {
                    throw f81.m2996e();
                }
                if (i18 > bArr.length - iM5175t6) {
                    throw f81.m2998g();
                }
                int i19 = i18 + iM5175t6;
                while (iM5175t6 < i19) {
                    iM5175t6 = lt2.m5177v(bArr, iM5175t6, c0379ga);
                    bg1Var2.m1042d(c0379ga.f4409b);
                }
                if (iM5175t6 == i19) {
                    return iM5175t6;
                }
                throw f81.m2998g();
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return lt2.m5172q(bArr, i, x61Var, c0379ga);
                }
                return i5 == 0 ? lt2.m5176u(i3, bArr, i, i2, x61Var, c0379ga) : i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                    if (i5 != 1) {
                        return i;
                    }
                    bg1 bg1Var3 = (bg1) x61Var;
                    bg1Var3.m1042d(lt2.m5170o(bArr, i));
                    int i20 = i + 8;
                    while (i20 < i2) {
                        int iM5175t7 = lt2.m5175t(bArr, i20, c0379ga);
                        if (i3 != c0379ga.f4408a) {
                            return i20;
                        }
                        bg1Var3.m1042d(lt2.m5170o(bArr, iM5175t7));
                        i20 = iM5175t7 + 8;
                    }
                    return i20;
                }
                bg1 bg1Var4 = (bg1) x61Var;
                int iM5175t8 = lt2.m5175t(bArr, i, c0379ga);
                int i21 = c0379ga.f4408a;
                if (i21 < 0) {
                    throw f81.m2996e();
                }
                if (i21 > bArr.length - iM5175t8) {
                    throw f81.m2998g();
                }
                int i22 = iM5175t8 + i21;
                int i23 = (i21 / 8) + 0;
                long[] jArr = bg1Var4.f1285b;
                if (i23 > jArr.length) {
                    if (jArr.length == 0) {
                        bg1Var4.f1285b = new long[Math.max(i23, 10)];
                    } else {
                        int length3 = jArr.length;
                        while (length3 < i23) {
                            length3 = ky2.m4901b(length3, 3, 2, 1, 10);
                        }
                        bg1Var4.f1285b = Arrays.copyOf(bg1Var4.f1285b, length3);
                    }
                }
                while (iM5175t8 < i22) {
                    bg1Var4.m1042d(lt2.m5170o(bArr, iM5175t8));
                    iM5175t8 += 8;
                }
                if (iM5175t8 == i22) {
                    return iM5175t8;
                }
                throw f81.m2998g();
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 != 2) {
                    if (i5 != 5) {
                        return i;
                    }
                    o61 o61Var = (o61) x61Var;
                    o61Var.m5805d(lt2.m5169n(bArr, i));
                    int i24 = i + 4;
                    while (i24 < i2) {
                        int iM5175t9 = lt2.m5175t(bArr, i24, c0379ga);
                        if (i3 != c0379ga.f4408a) {
                            return i24;
                        }
                        o61Var.m5805d(lt2.m5169n(bArr, iM5175t9));
                        i24 = iM5175t9 + 4;
                    }
                    return i24;
                }
                o61 o61Var2 = (o61) x61Var;
                int iM5175t10 = lt2.m5175t(bArr, i, c0379ga);
                int i25 = c0379ga.f4408a;
                if (i25 < 0) {
                    throw f81.m2996e();
                }
                if (i25 > bArr.length - iM5175t10) {
                    throw f81.m2998g();
                }
                int i26 = iM5175t10 + i25;
                int i27 = (i25 / 4) + o61Var2.f8874c;
                int[] iArr = o61Var2.f8873b;
                if (i27 > iArr.length) {
                    if (iArr.length == 0) {
                        o61Var2.f8873b = new int[Math.max(i27, 10)];
                    } else {
                        int length4 = iArr.length;
                        while (length4 < i27) {
                            length4 = ky2.m4901b(length4, 3, 2, 1, 10);
                        }
                        o61Var2.f8873b = Arrays.copyOf(o61Var2.f8873b, length4);
                    }
                }
                while (iM5175t10 < i26) {
                    o61Var2.m5805d(lt2.m5169n(bArr, iM5175t10));
                    iM5175t10 += 4;
                }
                if (iM5175t10 == i26) {
                    return iM5175t10;
                }
                throw f81.m2998g();
            case 25:
            case 42:
                if (i5 != 2) {
                    if (i5 != 0) {
                        return i;
                    }
                    AbstractC0913ui abstractC0913ui = (AbstractC0913ui) x61Var;
                    int iM5177v2 = lt2.m5177v(bArr, i, c0379ga);
                    abstractC0913ui.m7718d(c0379ga.f4409b != 0);
                    while (iM5177v2 < i2) {
                        int iM5175t11 = lt2.m5175t(bArr, iM5177v2, c0379ga);
                        if (i3 != c0379ga.f4408a) {
                            return iM5177v2;
                        }
                        iM5177v2 = lt2.m5177v(bArr, iM5175t11, c0379ga);
                        abstractC0913ui.m7718d(c0379ga.f4409b != 0);
                    }
                    return iM5177v2;
                }
                AbstractC0913ui abstractC0913ui2 = (AbstractC0913ui) x61Var;
                int iM5175t12 = lt2.m5175t(bArr, i, c0379ga);
                int i28 = c0379ga.f4408a;
                if (i28 < 0) {
                    throw f81.m2996e();
                }
                if (i28 > bArr.length - iM5175t12) {
                    throw f81.m2998g();
                }
                int i29 = i28 + iM5175t12;
                while (iM5175t12 < i29) {
                    iM5175t12 = lt2.m5177v(bArr, iM5175t12, c0379ga);
                    abstractC0913ui2.m7718d(c0379ga.f4409b != 0);
                }
                if (iM5175t12 == i29) {
                    return iM5175t12;
                }
                throw f81.m2998g();
            case 26:
                if (i5 != 2) {
                    return i;
                }
                if ((j & 536870912) == 0) {
                    int iM5175t13 = lt2.m5175t(bArr, i, c0379ga);
                    int i30 = c0379ga.f4408a;
                    if (i30 < 0) {
                        throw f81.m2996e();
                    }
                    if (i30 == 0) {
                        x61Var.add("");
                    } else {
                        x61Var.add(new String(bArr, iM5175t13, i30, StandardCharsets.UTF_8));
                        iM5175t13 += i30;
                    }
                    while (iM5175t13 < i2) {
                        int iM5175t14 = lt2.m5175t(bArr, iM5175t13, c0379ga);
                        if (i3 != c0379ga.f4408a) {
                            return iM5175t13;
                        }
                        iM5175t13 = lt2.m5175t(bArr, iM5175t14, c0379ga);
                        int i31 = c0379ga.f4408a;
                        if (i31 < 0) {
                            throw f81.m2996e();
                        }
                        if (i31 == 0) {
                            x61Var.add("");
                        } else {
                            x61Var.add(new String(bArr, iM5175t13, i31, StandardCharsets.UTF_8));
                            iM5175t13 += i31;
                        }
                    }
                    return iM5175t13;
                }
                int iM5175t15 = lt2.m5175t(bArr, i, c0379ga);
                int i32 = c0379ga.f4408a;
                if (i32 < 0) {
                    throw f81.m2996e();
                }
                if (i32 == 0) {
                    x61Var.add("");
                } else {
                    int i33 = iM5175t15 + i32;
                    if (!fw2.m3174b(bArr, iM5175t15, i33)) {
                        throw f81.m2993b();
                    }
                    x61Var.add(new String(bArr, iM5175t15, i32, StandardCharsets.UTF_8));
                    iM5175t15 = i33;
                }
                while (iM5175t15 < i2) {
                    int iM5175t16 = lt2.m5175t(bArr, iM5175t15, c0379ga);
                    if (i3 != c0379ga.f4408a) {
                        return iM5175t15;
                    }
                    iM5175t15 = lt2.m5175t(bArr, iM5175t16, c0379ga);
                    int i34 = c0379ga.f4408a;
                    if (i34 < 0) {
                        throw f81.m2996e();
                    }
                    if (i34 == 0) {
                        x61Var.add("");
                    } else {
                        int i35 = iM5175t15 + i34;
                        if (!fw2.m3174b(bArr, iM5175t15, i35)) {
                            throw f81.m2993b();
                        }
                        x61Var.add(new String(bArr, iM5175t15, i34, StandardCharsets.UTF_8));
                        iM5175t15 = i35;
                    }
                }
                return iM5175t15;
            case 27:
                i8 = i;
                if (i5 == 2) {
                    return lt2.m5171p(m4534q(i6), i3, bArr, i8, i2, x61Var, c0379ga);
                }
                return i8;
            case 28:
                i8 = i;
                if (i5 == 2) {
                    int iM5175t17 = lt2.m5175t(bArr, i8, c0379ga);
                    int i36 = c0379ga.f4408a;
                    if (i36 < 0) {
                        throw f81.m2996e();
                    }
                    if (i36 > bArr.length - iM5175t17) {
                        throw f81.m2998g();
                    }
                    if (i36 == 0) {
                        x61Var.add(AbstractC0074bl.f1327b);
                    } else {
                        x61Var.add(AbstractC0074bl.m1078w(bArr, iM5175t17, i36));
                        iM5175t17 += i36;
                    }
                    while (iM5175t17 < i2) {
                        int iM5175t18 = lt2.m5175t(bArr, iM5175t17, c0379ga);
                        if (i3 != c0379ga.f4408a) {
                            return iM5175t17;
                        }
                        iM5175t17 = lt2.m5175t(bArr, iM5175t18, c0379ga);
                        int i37 = c0379ga.f4408a;
                        if (i37 < 0) {
                            throw f81.m2996e();
                        }
                        if (i37 > bArr.length - iM5175t17) {
                            throw f81.m2998g();
                        }
                        if (i37 == 0) {
                            x61Var.add(AbstractC0074bl.f1327b);
                        } else {
                            x61Var.add(AbstractC0074bl.m1078w(bArr, iM5175t17, i37));
                            iM5175t17 += i37;
                        }
                    }
                    return iM5175t17;
                }
                return i8;
            case 30:
            case 44:
                i9 = i;
                if (i5 != 2) {
                    if (i5 == 0) {
                        iM5176u = lt2.m5176u(i3, bArr, i9, i2, x61Var, c0379ga);
                    }
                    return i9;
                }
                iM5176u = lt2.m5172q(bArr, i9, x61Var, c0379ga);
                rd2.m6962j(obj, i4, x61Var, m4532o(i6), null, this.f6267j);
                return iM5176u;
            case 33:
            case 47:
                i9 = i;
                if (i5 != 2) {
                    if (i5 == 0) {
                        o61 o61Var3 = (o61) x61Var;
                        int iM5175t19 = lt2.m5175t(bArr, i9, c0379ga);
                        o61Var3.m5805d(AbstractC0044as.m612e(c0379ga.f4408a));
                        while (iM5175t19 < i2) {
                            int iM5175t20 = lt2.m5175t(bArr, iM5175t19, c0379ga);
                            if (i3 != c0379ga.f4408a) {
                                return iM5175t19;
                            }
                            iM5175t19 = lt2.m5175t(bArr, iM5175t20, c0379ga);
                            o61Var3.m5805d(AbstractC0044as.m612e(c0379ga.f4408a));
                        }
                        return iM5175t19;
                    }
                    return i9;
                }
                o61 o61Var4 = (o61) x61Var;
                int iM5175t21 = lt2.m5175t(bArr, i9, c0379ga);
                int i38 = c0379ga.f4408a;
                if (i38 < 0) {
                    throw f81.m2996e();
                }
                if (i38 > bArr.length - iM5175t21) {
                    throw f81.m2998g();
                }
                int i39 = i38 + iM5175t21;
                while (iM5175t21 < i39) {
                    iM5175t21 = lt2.m5175t(bArr, iM5175t21, c0379ga);
                    o61Var4.m5805d(AbstractC0044as.m612e(c0379ga.f4408a));
                }
                if (iM5175t21 == i39) {
                    return iM5175t21;
                }
                throw f81.m2998g();
            case 34:
            case 48:
                i9 = i;
                if (i5 != 2) {
                    if (i5 == 0) {
                        bg1 bg1Var5 = (bg1) x61Var;
                        int iM5177v3 = lt2.m5177v(bArr, i9, c0379ga);
                        bg1Var5.m1042d(AbstractC0044as.m613f(c0379ga.f4409b));
                        while (iM5177v3 < i2) {
                            int iM5175t22 = lt2.m5175t(bArr, iM5177v3, c0379ga);
                            if (i3 != c0379ga.f4408a) {
                                return iM5177v3;
                            }
                            iM5177v3 = lt2.m5177v(bArr, iM5175t22, c0379ga);
                            bg1Var5.m1042d(AbstractC0044as.m613f(c0379ga.f4409b));
                        }
                        return iM5177v3;
                    }
                    return i9;
                }
                bg1 bg1Var6 = (bg1) x61Var;
                int iM5175t23 = lt2.m5175t(bArr, i9, c0379ga);
                int i40 = c0379ga.f4408a;
                if (i40 < 0) {
                    throw f81.m2996e();
                }
                if (i40 > bArr.length - iM5175t23) {
                    throw f81.m2998g();
                }
                int i41 = i40 + iM5175t23;
                while (iM5175t23 < i41) {
                    iM5175t23 = lt2.m5177v(bArr, iM5175t23, c0379ga);
                    bg1Var6.m1042d(AbstractC0044as.m613f(c0379ga.f4409b));
                }
                if (iM5175t23 == i41) {
                    return iM5175t23;
                }
                throw f81.m2998g();
            case 49:
                if (i5 == 3) {
                    nd2 nd2VarM4534q = m4534q(i6);
                    int i42 = (i3 & (-8)) | 4;
                    kw0 kw0VarMo4523d = nd2VarM4534q.mo4523d();
                    int iM5148D = lt2.m5148D(kw0VarMo4523d, nd2VarM4534q, bArr, i, i2, i42, c0379ga);
                    byte[] bArr2 = bArr;
                    int i43 = i42;
                    nd2VarM4534q.mo4521b(kw0VarMo4523d);
                    c0379ga.f4410c = kw0VarMo4523d;
                    x61Var.add(kw0VarMo4523d);
                    while (iM5148D < i2) {
                        int iM5175t24 = lt2.m5175t(bArr2, iM5148D, c0379ga);
                        if (i3 != c0379ga.f4408a) {
                            return iM5148D;
                        }
                        kw0 kw0VarMo4523d2 = nd2VarM4534q.mo4523d();
                        byte[] bArr3 = bArr2;
                        int i44 = i43;
                        iM5148D = lt2.m5148D(kw0VarMo4523d2, nd2VarM4534q, bArr3, iM5175t24, i2, i44, c0379ga);
                        nd2VarM4534q.mo4521b(kw0VarMo4523d2);
                        c0379ga.f4410c = kw0VarMo4523d2;
                        x61Var.add(kw0VarMo4523d2);
                        i43 = i44;
                        bArr2 = bArr3;
                    }
                    return iM5148D;
                }
            default:
                return i;
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m4510I(Object obj, long j, C0250cs c0250cs, nd2 nd2Var, qi0 qi0Var) throws f81 {
        int iMo620E;
        x61 x61VarM6244l = AbstractC0694on.m6244l(obj, j);
        AbstractC0044as abstractC0044as = (AbstractC0044as) c0250cs.f2552e;
        int i = c0250cs.f2549b;
        if ((i & 7) != 3) {
            throw f81.m2994c();
        }
        do {
            kw0 kw0VarMo4523d = nd2Var.mo4523d();
            c0250cs.m1840f(kw0VarMo4523d, nd2Var, qi0Var);
            nd2Var.mo4521b(kw0VarMo4523d);
            x61VarM6244l.add(kw0VarMo4523d);
            if (abstractC0044as.mo634k() || c0250cs.f2551d != 0) {
                return;
            } else {
                iMo620E = abstractC0044as.mo620E();
            }
        } while (iMo620E == i);
        c0250cs.f2551d = iMo620E;
    }

    /* JADX INFO: renamed from: J */
    public final void m4511J(Object obj, int i, C0250cs c0250cs, nd2 nd2Var, qi0 qi0Var) throws f81 {
        int iMo620E;
        x61 x61VarM6244l = AbstractC0694on.m6244l(obj, 1048575 & i);
        AbstractC0044as abstractC0044as = (AbstractC0044as) c0250cs.f2552e;
        int i2 = c0250cs.f2549b;
        if ((i2 & 7) != 2) {
            throw f81.m2994c();
        }
        do {
            kw0 kw0VarMo4523d = nd2Var.mo4523d();
            c0250cs.m1844h(kw0VarMo4523d, nd2Var, qi0Var);
            nd2Var.mo4521b(kw0VarMo4523d);
            x61VarM6244l.add(kw0VarMo4523d);
            if (abstractC0044as.mo634k() || c0250cs.f2551d != 0) {
                return;
            } else {
                iMo620E = abstractC0044as.mo620E();
            }
        } while (iMo620E == i2);
        c0250cs.f2551d = iMo620E;
    }

    /* JADX INFO: renamed from: K */
    public final void m4512K(int i, C0250cs c0250cs, Object obj) {
        AbstractC0044as abstractC0044as = (AbstractC0044as) c0250cs.f2552e;
        if ((536870912 & i) != 0) {
            c0250cs.m1828W(2);
            yu2.m8958n(obj, i & 1048575, abstractC0044as.mo619D());
        } else if (!this.f6263f) {
            yu2.m8958n(obj, i & 1048575, c0250cs.m1856n());
        } else {
            c0250cs.m1828W(2);
            yu2.m8958n(obj, i & 1048575, abstractC0044as.mo618C());
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m4513L(int i, C0250cs c0250cs, Object obj) throws d81 {
        if ((536870912 & i) != 0) {
            c0250cs.m1820O(AbstractC0694on.m6244l(obj, i & 1048575), true);
        } else {
            c0250cs.m1820O(AbstractC0694on.m6244l(obj, i & 1048575), false);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m4514N(int i, Object obj) {
        int i2 = this.f6258a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        yu2.m8956l(obj, j, (1 << (i2 >>> 20)) | yu2.f15134c.m8350f(obj, j));
    }

    /* JADX INFO: renamed from: O */
    public final void m4515O(int i, Object obj, int i2) {
        yu2.m8956l(obj, this.f6258a[i2 + 2] & 1048575, i);
    }

    /* JADX INFO: renamed from: P */
    public final int m4516P(int i, int i2) {
        int[] iArr = this.f6258a;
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

    /* JADX INFO: renamed from: Q */
    public final void m4517Q(int i, Object obj, Object obj2) {
        f6257l.putObject(obj, m4519T(i) & 1048575, obj2);
        m4514N(i, obj);
    }

    /* JADX INFO: renamed from: R */
    public final void m4518R(Object obj, int i, int i2, Object obj2) {
        f6257l.putObject(obj, m4519T(i2) & 1048575, obj2);
        m4515O(i, obj, i2);
    }

    /* JADX INFO: renamed from: T */
    public final int m4519T(int i) {
        return this.f6258a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // p000.nd2
    /* JADX INFO: renamed from: a */
    public final void mo4520a(Object obj, Object obj2) {
        Object obj3;
        m4503l(obj);
        byte[] bArr = z61.f15270a;
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f6258a;
            if (i >= iArr.length) {
                rd2.m6963k(this.f6267j, obj, obj2);
                return;
            }
            int iM4519T = m4519T(i);
            long j = 1048575 & iM4519T;
            int i2 = iArr[i];
            switch (m4502S(iM4519T)) {
                case 0:
                    if (!m4535r(i, obj2)) {
                        obj3 = obj;
                    } else {
                        wu2 wu2Var = yu2.f15134c;
                        obj3 = obj;
                        wu2Var.mo7358k(obj3, j, wu2Var.mo7355d(obj2, j));
                        m4514N(i, obj3);
                    }
                    break;
                case 1:
                    if (m4535r(i, obj2)) {
                        wu2 wu2Var2 = yu2.f15134c;
                        wu2Var2.mo7359l(obj, j, wu2Var2.mo7356e(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m4535r(i, obj2)) {
                        yu2.m8957m(obj, j, yu2.f15134c.m8351g(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m4535r(i, obj2)) {
                        yu2.m8957m(obj, j, yu2.f15134c.m8351g(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m4535r(i, obj2)) {
                        yu2.m8956l(obj, j, yu2.f15134c.m8350f(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m4535r(i, obj2)) {
                        yu2.m8957m(obj, j, yu2.f15134c.m8351g(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m4535r(i, obj2)) {
                        yu2.m8956l(obj, j, yu2.f15134c.m8350f(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m4535r(i, obj2)) {
                        wu2 wu2Var3 = yu2.f15134c;
                        wu2Var3.mo7357j(obj, j, wu2Var3.mo7354c(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m4535r(i, obj2)) {
                        yu2.m8958n(obj, j, yu2.f15134c.m8352h(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m4539w(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m4535r(i, obj2)) {
                        yu2.m8958n(obj, j, yu2.f15134c.m8352h(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m4535r(i, obj2)) {
                        yu2.m8956l(obj, j, yu2.f15134c.m8350f(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m4535r(i, obj2)) {
                        yu2.m8956l(obj, j, yu2.f15134c.m8350f(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m4535r(i, obj2)) {
                        yu2.m8956l(obj, j, yu2.f15134c.m8350f(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case NativeBridge.STR_DF_PROJECT /* 14 */:
                    if (m4535r(i, obj2)) {
                        yu2.m8957m(obj, j, yu2.f15134c.m8351g(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m4535r(i, obj2)) {
                        yu2.m8956l(obj, j, yu2.f15134c.m8350f(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m4535r(i, obj2)) {
                        yu2.m8957m(obj, j, yu2.f15134c.m8351g(obj2, j));
                        m4514N(i, obj);
                    }
                    obj3 = obj;
                    break;
                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    m4539w(i, obj, obj2);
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
                    wu2 wu2Var4 = yu2.f15134c;
                    x61 x61VarMo5804c = (x61) wu2Var4.m8352h(obj, j);
                    x61 x61Var = (x61) wu2Var4.m8352h(obj2, j);
                    int size = x61VarMo5804c.size();
                    int size2 = x61Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((AbstractC0932v0) x61VarMo5804c).f13068a) {
                            x61VarMo5804c = x61VarMo5804c.mo5804c(size2 + size);
                        }
                        x61VarMo5804c.addAll(x61Var);
                    }
                    if (size > 0) {
                        x61Var = x61VarMo5804c;
                    }
                    yu2.m8958n(obj, j, x61Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = rd2.f11480a;
                    wu2 wu2Var5 = yu2.f15134c;
                    yu2.m8958n(obj, j, mb1.m5312t(wu2Var5.m8352h(obj, j), wu2Var5.m8352h(obj2, j)));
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
                    if (m4537u(i2, obj2, i)) {
                        yu2.m8958n(obj, j, yu2.f15134c.m8352h(obj2, j));
                        m4515O(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m4540x(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m4537u(i2, obj2, i)) {
                        yu2.m8958n(obj, j, yu2.f15134c.m8352h(obj2, j));
                        m4515O(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m4540x(i, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[SYNTHETIC] */
    @Override // p000.nd2
    /* JADX INFO: renamed from: b */
    public final void mo4521b(Object obj) {
        if (m4505t(obj)) {
            if (obj instanceof kw0) {
                kw0 kw0Var = (kw0) obj;
                kw0Var.m4890r(Integer.MAX_VALUE);
                kw0Var.memoizedHashCode = 0;
                kw0Var.m4888m();
            }
            int[] iArr = this.f6258a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iM4519T = m4519T(i);
                long j = 1048575 & iM4519T;
                int iM4502S = m4502S(iM4519T);
                if (iM4502S != 9) {
                    if (iM4502S != 60 && iM4502S != 68) {
                        switch (iM4502S) {
                            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                                if (m4535r(i, obj)) {
                                    m4534q(i).mo4521b(f6257l.getObject(obj, j));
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
                                AbstractC0932v0 abstractC0932v0 = (AbstractC0932v0) ((x61) yu2.f15134c.m8352h(obj, j));
                                if (abstractC0932v0.f13068a) {
                                    abstractC0932v0.f13068a = false;
                                }
                                break;
                            case 50:
                                Unsafe unsafe = f6257l;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((li1) object).f7278a = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (m4537u(iArr[i], obj, i)) {
                        m4534q(i).mo4521b(f6257l.getObject(obj, j));
                    }
                } else if (m4535r(i, obj)) {
                    m4534q(i).mo4521b(f6257l.getObject(obj, j));
                }
            }
            this.f6267j.getClass();
            ku2 ku2Var = ((kw0) obj).unknownFields;
            if (ku2Var.f6961e) {
                ku2Var.f6961e = false;
            }
        }
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: c */
    public final boolean mo4522c(Object obj) {
        int i;
        int i2;
        jm1 jm1Var;
        Object obj2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.f6265h) {
            int i6 = this.f6264g[i4];
            int iM4519T = this.m4519T(i6);
            int[] iArr = this.f6258a;
            int i7 = iArr[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i5 = f6257l.getInt(obj, i8);
                }
                i2 = i5;
                i = i8;
            } else {
                i = i3;
                i2 = i5;
            }
            if ((268435456 & iM4519T) != 0) {
                jm1Var = this;
                obj2 = obj;
                if (!jm1Var.m4536s(obj2, i6, i, i2, i9)) {
                }
                return false;
            }
            jm1Var = this;
            obj2 = obj;
            int iM4502S = m4502S(iM4519T);
            if (iM4502S == 9 || iM4502S == 17) {
                if (jm1Var.m4536s(obj2, i6, i, i2, i9)) {
                    if (!jm1Var.m4534q(i6).mo4522c(yu2.f15134c.m8352h(obj2, iM4519T & 1048575))) {
                        return false;
                    }
                } else {
                    continue;
                }
                i4++;
                this = jm1Var;
                obj = obj2;
                i3 = i;
                i5 = i2;
            } else {
                if (iM4502S != 27) {
                    if (iM4502S == 60 || iM4502S == 68) {
                        if (jm1Var.m4537u(iArr[i6], obj2, i6)) {
                            if (!jm1Var.m4534q(i6).mo4522c(yu2.f15134c.m8352h(obj2, iM4519T & 1048575))) {
                                return false;
                            }
                        } else {
                            continue;
                        }
                        i4++;
                        this = jm1Var;
                        obj = obj2;
                        i3 = i;
                        i5 = i2;
                    } else if (iM4502S != 49) {
                        if (iM4502S != 50) {
                            continue;
                        } else {
                            li1 li1Var = (li1) yu2.f15134c.m8352h(obj2, iM4519T & 1048575);
                            if (!li1Var.isEmpty() && ((n33) ((ji1) jm1Var.m4533p(i6)).f6197a.f11802c).f8186a == p33.f10134o) {
                                nd2 nd2VarM7612a = null;
                                for (Object obj3 : li1Var.values()) {
                                    if (nd2VarM7612a == null) {
                                        nd2VarM7612a = u02.f12596c.m7612a(((kw0) obj3).getClass());
                                    }
                                    if (!nd2VarM7612a.mo4522c(obj3)) {
                                        return false;
                                    }
                                }
                            }
                        }
                        i4++;
                        this = jm1Var;
                        obj = obj2;
                        i3 = i;
                        i5 = i2;
                    }
                }
                List list = (List) yu2.f15134c.m8352h(obj2, iM4519T & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    nd2 nd2VarM4534q = jm1Var.m4534q(i6);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!nd2VarM4534q.mo4522c(list.get(i10))) {
                            return false;
                        }
                    }
                }
                i4++;
                this = jm1Var;
                obj = obj2;
                i3 = i;
                i5 = i2;
            }
        }
        return true;
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: d */
    public final kw0 mo4523d() {
        return ((kw0) this.f6262e).m4889n();
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: e */
    public final int mo4524e(kw0 kw0Var) {
        int i;
        int iM9077a;
        int length = this.f6258a.length;
        int iHashCode = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int iM4519T = m4519T(i2);
            int iM4502S = m4502S(iM4519T);
            if (iM4502S <= 50 || iM4502S >= 69) {
                long j = 1048575 & iM4519T;
                int iHashCode2 = 37;
                switch (iM4502S) {
                    case 0:
                        i = iHashCode * 53;
                        iM9077a = z61.m9077a(Double.doubleToLongBits(yu2.f15134c.mo7355d(kw0Var, j)));
                        iHashCode = i + iM9077a;
                        break;
                    case 1:
                        i = iHashCode * 53;
                        iM9077a = Float.floatToIntBits(yu2.f15134c.mo7356e(kw0Var, j));
                        iHashCode = i + iM9077a;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        iM9077a = z61.m9077a(yu2.f15134c.m8351g(kw0Var, j));
                        iHashCode = i + iM9077a;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        iM9077a = z61.m9077a(yu2.f15134c.m8351g(kw0Var, j));
                        iHashCode = i + iM9077a;
                        break;
                    case 4:
                        i = iHashCode * 53;
                        iM9077a = yu2.f15134c.m8350f(kw0Var, j);
                        iHashCode = i + iM9077a;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        iM9077a = z61.m9077a(yu2.f15134c.m8351g(kw0Var, j));
                        iHashCode = i + iM9077a;
                        break;
                    case 6:
                        i = iHashCode * 53;
                        iM9077a = yu2.f15134c.m8350f(kw0Var, j);
                        iHashCode = i + iM9077a;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        boolean zMo7354c = yu2.f15134c.mo7354c(kw0Var, j);
                        byte[] bArr = z61.f15270a;
                        iM9077a = zMo7354c ? 1231 : 1237;
                        iHashCode = i + iM9077a;
                        break;
                    case 8:
                        i = iHashCode * 53;
                        iM9077a = ((String) yu2.f15134c.m8352h(kw0Var, j)).hashCode();
                        iHashCode = i + iM9077a;
                        break;
                    case 9:
                        Object objM8352h = yu2.f15134c.m8352h(kw0Var, j);
                        if (objM8352h != null) {
                            iHashCode2 = objM8352h.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
                        break;
                    case 10:
                        i = iHashCode * 53;
                        iM9077a = yu2.f15134c.m8352h(kw0Var, j).hashCode();
                        iHashCode = i + iM9077a;
                        break;
                    case 11:
                        i = iHashCode * 53;
                        iM9077a = yu2.f15134c.m8350f(kw0Var, j);
                        iHashCode = i + iM9077a;
                        break;
                    case 12:
                        i = iHashCode * 53;
                        iM9077a = yu2.f15134c.m8350f(kw0Var, j);
                        iHashCode = i + iM9077a;
                        break;
                    case 13:
                        i = iHashCode * 53;
                        iM9077a = yu2.f15134c.m8350f(kw0Var, j);
                        iHashCode = i + iM9077a;
                        break;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        i = iHashCode * 53;
                        iM9077a = z61.m9077a(yu2.f15134c.m8351g(kw0Var, j));
                        iHashCode = i + iM9077a;
                        break;
                    case 15:
                        i = iHashCode * 53;
                        iM9077a = yu2.f15134c.m8350f(kw0Var, j);
                        iHashCode = i + iM9077a;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        iM9077a = z61.m9077a(yu2.f15134c.m8351g(kw0Var, j));
                        iHashCode = i + iM9077a;
                        break;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        Object objM8352h2 = yu2.f15134c.m8352h(kw0Var, j);
                        if (objM8352h2 != null) {
                            iHashCode2 = objM8352h2.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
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
                        i = iHashCode * 53;
                        iM9077a = yu2.f15134c.m8352h(kw0Var, j).hashCode();
                        iHashCode = i + iM9077a;
                        break;
                    case 50:
                        i = iHashCode * 53;
                        iM9077a = yu2.f15134c.m8352h(kw0Var, j).hashCode();
                        iHashCode = i + iM9077a;
                        break;
                }
            }
        }
        int i3 = this.f6266i;
        while (true) {
            int[] iArr = this.f6264g;
            if (i3 >= iArr.length) {
                this.f6267j.getClass();
                return kw0Var.unknownFields.hashCode() + (iHashCode * 53);
            }
            int i4 = iArr[i3];
            if (!m4537u(0, kw0Var, i4)) {
                iHashCode = yu2.f15134c.m8352h(kw0Var, m4519T(i4) & 1048575).hashCode() + (iHashCode * 53);
            }
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:231:0x080a A[Catch: all -> 0x0654, TryCatch #28 {all -> 0x0654, blocks: (B:229:0x0805, B:231:0x080a, B:232:0x080f, B:193:0x063e, B:197:0x065b, B:199:0x0675, B:202:0x067c, B:204:0x0683, B:205:0x068e, B:206:0x06ac, B:207:0x06c3, B:208:0x06df, B:209:0x06ee, B:210:0x070f, B:211:0x072e, B:212:0x074d, B:213:0x076d, B:214:0x078d, B:215:0x07ad, B:216:0x07ce, B:217:0x07e5, B:221:0x07f0), top: B:283:0x0805 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x0819 A[LOOP:2: B:235:0x0817->B:236:0x0819, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:243:0x083a A[LOOP:3: B:242:0x0838->B:243:0x083a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:245:0x084b  */
    /* JADX WARN: Code duplicated, block: B:302:0x0816 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:? A[RETURN, SYNTHETIC] */
    @Override // p000.nd2
    /* JADX INFO: renamed from: f */
    public final void mo4525f(Object obj, C0250cs c0250cs, qi0 qi0Var) throws Throwable {
        vg3 vg3Var;
        Object objM4531n;
        Object objM4531n2;
        ku2 ku2Var;
        kw0 kw0Var;
        vg3 vg3Var2;
        Object obj2;
        C0250cs c0250cs2;
        C0250cs c0250cs3;
        vg3 vg3Var3;
        C0250cs c0250cs4;
        C0250cs c0250cs5;
        C0250cs c0250cs6;
        vg3 vg3Var4;
        C0250cs c0250cs7;
        Object obj3;
        vg3 vg3Var5;
        Object obj4;
        this = this;
        C0250cs c0250cs8 = c0250cs;
        qi0 qi0Var2 = qi0Var;
        byte[] bArr = z61.f15270a;
        qi0Var2.getClass();
        m4503l(obj);
        vg3 vg3Var6 = this.f6267j;
        int[] iArr = this.f6264g;
        int i = this.f6266i;
        int i2 = this.f6265h;
        Object objM7985t = null;
        while (true) {
            try {
                int iM1838e = c0250cs8.m1838e();
                int iM4516P = (iM1838e < this.f6260c || iM1838e > this.f6261d) ? -1 : this.m4516P(iM1838e, 0);
                if (iM4516P >= 0) {
                    int iM4519T = this.m4519T(iM4516P);
                    try {
                        try {
                            switch (m4502S(iM4519T)) {
                                case 0:
                                    obj2 = obj;
                                    this = this;
                                    vg3Var2 = vg3Var6;
                                    C0250cs c0250cs9 = c0250cs8;
                                    long jM4498B = m4498B(iM4519T);
                                    c0250cs9.m1828W(1);
                                    try {
                                        c0250cs2 = c0250cs;
                                        try {
                                            yu2.f15134c.mo7358k(obj2, jM4498B, ((AbstractC0044as) c0250cs9.f2552e).mo639r());
                                            obj2 = obj2;
                                            try {
                                                this.m4514N(iM4516P, obj2);
                                                break;
                                            } catch (d81 unused) {
                                                try {
                                                    vg3Var2.getClass();
                                                    if (objM7985t == null) {
                                                        objM7985t = vg3.m7985t(obj2);
                                                    }
                                                    if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                                        objM4531n2 = objM7985t;
                                                        while (i2 < i) {
                                                            objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                            i2++;
                                                            this = this;
                                                            obj2 = obj;
                                                        }
                                                        if (objM4531n2 == null) {
                                                            return;
                                                        }
                                                        ku2Var = (ku2) objM4531n2;
                                                        kw0Var = (kw0) obj;
                                                        kw0Var.unknownFields = ku2Var;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    vg3Var = vg3Var2;
                                                    objM4531n = objM7985t;
                                                    while (i2 < i) {
                                                        objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                                        i2++;
                                                    }
                                                    if (objM4531n != null) {
                                                        vg3Var.getClass();
                                                        ((kw0) obj).unknownFields = (ku2) objM4531n;
                                                    }
                                                    throw th;
                                                }
                                            }
                                        } catch (d81 unused2) {
                                            obj2 = obj2;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            vg3Var = vg3Var2;
                                            objM4531n = objM7985t;
                                            while (i2 < i) {
                                                objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                                i2++;
                                            }
                                            if (objM4531n != null) {
                                                vg3Var.getClass();
                                                ((kw0) obj).unknownFields = (ku2) objM4531n;
                                            }
                                            throw th;
                                        }
                                    } catch (d81 unused3) {
                                        c0250cs2 = c0250cs;
                                    }
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 1:
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    long jM4498B2 = m4498B(iM4519T);
                                    c0250cs3.m1828W(5);
                                    yu2.f15134c.mo7359l(obj, jM4498B2, ((AbstractC0044as) c0250cs3.f2552e).mo643v());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 2:
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    long jM4498B3 = m4498B(iM4519T);
                                    c0250cs3.m1828W(0);
                                    yu2.m8957m(obj, jM4498B3, ((AbstractC0044as) c0250cs3.f2552e).mo645x());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 3:
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    long jM4498B4 = m4498B(iM4519T);
                                    c0250cs3.m1828W(0);
                                    yu2.m8957m(obj, jM4498B4, ((AbstractC0044as) c0250cs3.f2552e).mo622G());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 4:
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    long jM4498B5 = m4498B(iM4519T);
                                    c0250cs3.m1828W(0);
                                    yu2.m8956l(obj, jM4498B5, ((AbstractC0044as) c0250cs3.f2552e).mo644w());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 5:
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    long jM4498B6 = m4498B(iM4519T);
                                    c0250cs3.m1828W(1);
                                    yu2.m8957m(obj, jM4498B6, ((AbstractC0044as) c0250cs3.f2552e).mo642u());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 6:
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    long jM4498B7 = m4498B(iM4519T);
                                    c0250cs3.m1828W(5);
                                    yu2.m8956l(obj, jM4498B7, ((AbstractC0044as) c0250cs3.f2552e).mo641t());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 7:
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    long jM4498B8 = m4498B(iM4519T);
                                    c0250cs3.m1828W(0);
                                    yu2.f15134c.mo7357j(obj, jM4498B8, ((AbstractC0044as) c0250cs3.f2552e).mo637p());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 8:
                                    jm1 jm1Var = this;
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    jm1Var.m4512K(iM4519T, c0250cs3, obj);
                                    jm1Var.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 9:
                                    jm1 jm1Var2 = this;
                                    c0250cs3 = c0250cs8;
                                    vg3Var2 = vg3Var6;
                                    AbstractC0783r0 abstractC0783r0 = (AbstractC0783r0) jm1Var2.m4541y(iM4516P, obj);
                                    nd2 nd2VarM4534q = jm1Var2.m4534q(iM4516P);
                                    c0250cs3.m1828W(2);
                                    c0250cs3.m1844h(abstractC0783r0, nd2VarM4534q, qi0Var2);
                                    jm1Var2.m4517Q(iM4516P, obj, abstractC0783r0);
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 10:
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    yu2.m8958n(obj, m4498B(iM4519T), c0250cs3.m1856n());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 11:
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    long jM4498B9 = m4498B(iM4519T);
                                    c0250cs3.m1828W(0);
                                    yu2.m8956l(obj, jM4498B9, ((AbstractC0044as) c0250cs3.f2552e).mo621F());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 12:
                                    jm1 jm1Var3 = this;
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    c0250cs3.m1828W(0);
                                    int iMo640s = ((AbstractC0044as) c0250cs3.f2552e).mo640s();
                                    ca0 ca0VarM4532o = jm1Var3.m4532o(iM4516P);
                                    if (ca0VarM4532o == null || ca0VarM4532o.m1367a(iMo640s)) {
                                        yu2.m8956l(obj, m4498B(iM4519T), iMo640s);
                                        jm1Var3.m4514N(iM4516P, obj);
                                    } else {
                                        objM7985t = rd2.m6965m(obj, iM1838e, iMo640s, objM7985t, vg3Var2);
                                    }
                                    c0250cs2 = c0250cs3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 13:
                                    obj2 = obj;
                                    this = this;
                                    vg3Var2 = vg3Var6;
                                    c0250cs3 = c0250cs8;
                                    try {
                                        long jM4498B10 = m4498B(iM4519T);
                                        c0250cs3.m1828W(5);
                                        yu2.m8956l(obj2, jM4498B10, ((AbstractC0044as) c0250cs3.f2552e).mo646y());
                                        this.m4514N(iM4516P, obj2);
                                        c0250cs2 = c0250cs3;
                                    } catch (d81 unused4) {
                                        c0250cs2 = c0250cs3;
                                        vg3Var2.getClass();
                                        if (objM7985t == null) {
                                            objM7985t = vg3.m7985t(obj2);
                                        }
                                        if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                            objM4531n2 = objM7985t;
                                            while (i2 < i) {
                                                objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                i2++;
                                                this = this;
                                                obj2 = obj;
                                            }
                                            if (objM4531n2 == null) {
                                                return;
                                            }
                                            ku2Var = (ku2) objM4531n2;
                                            kw0Var = (kw0) obj;
                                            kw0Var.unknownFields = ku2Var;
                                        }
                                    }
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case NativeBridge.STR_DF_PROJECT /* 14 */:
                                    vg3Var3 = vg3Var6;
                                    c0250cs4 = c0250cs8;
                                    long jM4498B11 = m4498B(iM4519T);
                                    c0250cs4.m1828W(1);
                                    yu2.m8957m(obj, jM4498B11, ((AbstractC0044as) c0250cs4.f2552e).mo647z());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 15:
                                    vg3Var3 = vg3Var6;
                                    c0250cs4 = c0250cs8;
                                    long jM4498B12 = m4498B(iM4519T);
                                    c0250cs4.m1828W(0);
                                    yu2.m8956l(obj, jM4498B12, ((AbstractC0044as) c0250cs4.f2552e).mo616A());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 16:
                                    vg3Var3 = vg3Var6;
                                    c0250cs4 = c0250cs8;
                                    long jM4498B13 = m4498B(iM4519T);
                                    c0250cs4.m1828W(0);
                                    yu2.m8957m(obj, jM4498B13, ((AbstractC0044as) c0250cs4.f2552e).mo617B());
                                    this.m4514N(iM4516P, obj);
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                                    jm1 jm1Var4 = this;
                                    c0250cs4 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    AbstractC0783r0 abstractC0783r1 = (AbstractC0783r0) jm1Var4.m4541y(iM4516P, obj);
                                    nd2 nd2VarM4534q2 = jm1Var4.m4534q(iM4516P);
                                    c0250cs4.m1828W(3);
                                    c0250cs4.m1840f(abstractC0783r1, nd2VarM4534q2, qi0Var2);
                                    jm1Var4.m4517Q(iM4516P, obj, abstractC0783r1);
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                                    c0250cs4 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    c0250cs4.m1862q(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                                    c0250cs4 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    c0250cs4.m1806A(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                                    c0250cs4 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    c0250cs4.m1810E(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                                    c0250cs4 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    c0250cs4.m1824S(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                                    c0250cs4 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    c0250cs4.m1808C(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 23:
                                    c0250cs4 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    c0250cs4.m1877y(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 24:
                                    c0250cs4 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    c0250cs4.m1874w(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 25:
                                    c0250cs4 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    c0250cs4.m1850k(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs4;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 26:
                                    obj2 = obj;
                                    this = this;
                                    c0250cs4 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    try {
                                        this.m4513L(iM4519T, c0250cs4, obj2);
                                        c0250cs2 = c0250cs4;
                                        vg3Var2 = vg3Var3;
                                    } catch (d81 unused5) {
                                        c0250cs2 = c0250cs4;
                                        vg3Var2 = vg3Var3;
                                        vg3Var2.getClass();
                                        if (objM7985t == null) {
                                            objM7985t = vg3.m7985t(obj2);
                                        }
                                        if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                            objM4531n2 = objM7985t;
                                            while (i2 < i) {
                                                objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                i2++;
                                                this = this;
                                                obj2 = obj;
                                            }
                                            if (objM4531n2 == null) {
                                                return;
                                            }
                                            ku2Var = (ku2) objM4531n2;
                                            kw0Var = (kw0) obj;
                                            kw0Var.unknownFields = ku2Var;
                                        }
                                    }
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 27:
                                    obj2 = obj;
                                    this = this;
                                    c0250cs5 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    try {
                                        try {
                                            this.m4511J(obj2, iM4519T, c0250cs8, this.m4534q(iM4516P), qi0Var);
                                            c0250cs4 = c0250cs8;
                                            c0250cs2 = c0250cs4;
                                            vg3Var2 = vg3Var3;
                                        } catch (d81 unused6) {
                                            this = this;
                                            c0250cs2 = c0250cs8;
                                            vg3Var2 = vg3Var3;
                                            vg3Var2.getClass();
                                            if (objM7985t == null) {
                                                objM7985t = vg3.m7985t(obj2);
                                            }
                                            if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                                objM4531n2 = objM7985t;
                                                while (i2 < i) {
                                                    objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                    i2++;
                                                    this = this;
                                                    obj2 = obj;
                                                }
                                                if (objM4531n2 == null) {
                                                    return;
                                                }
                                                ku2Var = (ku2) objM4531n2;
                                                kw0Var = (kw0) obj;
                                                kw0Var.unknownFields = ku2Var;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            vg3Var = vg3Var3;
                                            objM4531n = objM7985t;
                                            while (i2 < i) {
                                                objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                                i2++;
                                            }
                                            if (objM4531n != null) {
                                                vg3Var.getClass();
                                                ((kw0) obj).unknownFields = (ku2) objM4531n;
                                            }
                                            throw th;
                                        }
                                    } catch (d81 unused7) {
                                        c0250cs2 = c0250cs5;
                                        vg3Var2 = vg3Var3;
                                        vg3Var2.getClass();
                                        if (objM7985t == null) {
                                            objM7985t = vg3.m7985t(obj2);
                                        }
                                        if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                            objM4531n2 = objM7985t;
                                            while (i2 < i) {
                                                objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                i2++;
                                                this = this;
                                                obj2 = obj;
                                            }
                                            if (objM4531n2 == null) {
                                                return;
                                            }
                                            ku2Var = (ku2) objM4531n2;
                                            kw0Var = (kw0) obj;
                                            kw0Var.unknownFields = ku2Var;
                                        }
                                        vg3Var6 = vg3Var2;
                                        c0250cs8 = c0250cs2;
                                        qi0Var2 = qi0Var;
                                        break;
                                    }
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 28:
                                    c0250cs5 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    c0250cs5.m1858o(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs5;
                                    vg3Var2 = vg3Var3;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 29:
                                    obj2 = obj;
                                    this = this;
                                    c0250cs5 = c0250cs8;
                                    vg3Var3 = vg3Var6;
                                    try {
                                        try {
                                            c0250cs5.m1822Q(AbstractC0694on.m6244l(obj2, m4498B(iM4519T)));
                                            c0250cs2 = c0250cs5;
                                            vg3Var2 = vg3Var3;
                                        } catch (d81 unused8) {
                                            c0250cs2 = c0250cs5;
                                            vg3Var2 = vg3Var3;
                                            vg3Var2.getClass();
                                            if (objM7985t == null) {
                                                objM7985t = vg3.m7985t(obj2);
                                            }
                                            if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                                objM4531n2 = objM7985t;
                                                while (i2 < i) {
                                                    objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                    i2++;
                                                    this = this;
                                                    obj2 = obj;
                                                }
                                                if (objM4531n2 == null) {
                                                    return;
                                                }
                                                ku2Var = (ku2) objM4531n2;
                                                kw0Var = (kw0) obj;
                                                kw0Var.unknownFields = ku2Var;
                                            }
                                        }
                                        vg3Var6 = vg3Var2;
                                        c0250cs8 = c0250cs2;
                                        qi0Var2 = qi0Var;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        vg3Var = vg3Var3;
                                        objM4531n = objM7985t;
                                        while (i2 < i) {
                                            objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                            i2++;
                                        }
                                        if (objM4531n != null) {
                                            vg3Var.getClass();
                                            ((kw0) obj).unknownFields = (ku2) objM4531n;
                                        }
                                        throw th;
                                    }
                                    break;
                                case 30:
                                    jm1 jm1Var5 = this;
                                    c0250cs5 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    try {
                                        x61 x61VarM6244l = AbstractC0694on.m6244l(obj, m4498B(iM4519T));
                                        c0250cs5.m1866s(x61VarM6244l);
                                        Object obj5 = objM7985t;
                                        try {
                                            objM7985t = rd2.m6962j(obj, iM1838e, x61VarM6244l, jm1Var5.m4532o(iM4516P), obj5, vg3Var);
                                            vg3Var3 = vg3Var;
                                            c0250cs2 = c0250cs5;
                                            vg3Var2 = vg3Var3;
                                            vg3Var6 = vg3Var2;
                                            c0250cs8 = c0250cs2;
                                            qi0Var2 = qi0Var;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            objM7985t = obj5;
                                            vg3Var3 = vg3Var;
                                            vg3Var = vg3Var3;
                                            objM4531n = objM7985t;
                                            while (i2 < i) {
                                                objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                                i2++;
                                            }
                                            if (objM4531n != null) {
                                                vg3Var.getClass();
                                                ((kw0) obj).unknownFields = (ku2) objM4531n;
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        objM4531n = objM7985t;
                                        while (i2 < i) {
                                            objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                            i2++;
                                        }
                                        if (objM4531n != null) {
                                            vg3Var.getClass();
                                            ((kw0) obj).unknownFields = (ku2) objM4531n;
                                        }
                                        throw th;
                                    }
                                    break;
                                case 31:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1812G(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 32:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1814I(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 33:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1816K(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 34:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1818M(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 35:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1862q(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 36:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1806A(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 37:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1810E(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 38:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1824S(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 39:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1808C(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 40:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1877y(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 41:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1874w(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 42:
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    c0250cs6.m1850k(AbstractC0694on.m6244l(obj, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs6;
                                    vg3Var2 = vg3Var;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 43:
                                    obj2 = obj;
                                    this = this;
                                    c0250cs6 = c0250cs8;
                                    vg3Var = vg3Var6;
                                    try {
                                        try {
                                            c0250cs6.m1822Q(AbstractC0694on.m6244l(obj2, m4498B(iM4519T)));
                                            c0250cs2 = c0250cs6;
                                            vg3Var2 = vg3Var;
                                        } catch (d81 unused9) {
                                            c0250cs2 = c0250cs6;
                                            vg3Var2 = vg3Var;
                                            vg3Var2.getClass();
                                            if (objM7985t == null) {
                                                objM7985t = vg3.m7985t(obj2);
                                            }
                                            if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                                objM4531n2 = objM7985t;
                                                while (i2 < i) {
                                                    objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                    i2++;
                                                    this = this;
                                                    obj2 = obj;
                                                }
                                                if (objM4531n2 == null) {
                                                    return;
                                                }
                                                ku2Var = (ku2) objM4531n2;
                                                kw0Var = (kw0) obj;
                                                kw0Var.unknownFields = ku2Var;
                                            }
                                        }
                                        vg3Var6 = vg3Var2;
                                        c0250cs8 = c0250cs2;
                                        qi0Var2 = qi0Var;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        objM4531n = objM7985t;
                                        while (i2 < i) {
                                            objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                            i2++;
                                        }
                                        if (objM4531n != null) {
                                            vg3Var.getClass();
                                            ((kw0) obj).unknownFields = (ku2) objM4531n;
                                        }
                                        throw th;
                                    }
                                    break;
                                case 44:
                                    this = this;
                                    c0250cs6 = c0250cs8;
                                    vg3Var4 = vg3Var6;
                                    try {
                                        x61 x61VarM6244l2 = AbstractC0694on.m6244l(obj, m4498B(iM4519T));
                                        c0250cs6.m1866s(x61VarM6244l2);
                                        Object obj6 = objM7985t;
                                        vg3Var6 = vg3Var4;
                                        try {
                                            try {
                                                objM7985t = rd2.m6962j(obj, iM1838e, x61VarM6244l2, this.m4532o(iM4516P), obj6, vg3Var6);
                                                vg3Var = vg3Var6;
                                                c0250cs2 = c0250cs6;
                                                vg3Var2 = vg3Var;
                                            } catch (d81 unused10) {
                                                objM7985t = obj6;
                                                obj2 = obj;
                                                c0250cs2 = c0250cs6;
                                                vg3Var2 = vg3Var6;
                                                vg3Var2.getClass();
                                                if (objM7985t == null) {
                                                    objM7985t = vg3.m7985t(obj2);
                                                }
                                                if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                                    objM4531n2 = objM7985t;
                                                    while (i2 < i) {
                                                        objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                        i2++;
                                                        this = this;
                                                        obj2 = obj;
                                                    }
                                                    if (objM4531n2 == null) {
                                                        return;
                                                    }
                                                    ku2Var = (ku2) objM4531n2;
                                                    kw0Var = (kw0) obj;
                                                    kw0Var.unknownFields = ku2Var;
                                                }
                                            }
                                            vg3Var6 = vg3Var2;
                                            c0250cs8 = c0250cs2;
                                            qi0Var2 = qi0Var;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            objM7985t = obj6;
                                            vg3Var = vg3Var6;
                                            objM4531n = objM7985t;
                                            while (i2 < i) {
                                                objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                                i2++;
                                            }
                                            if (objM4531n != null) {
                                                vg3Var.getClass();
                                                ((kw0) obj).unknownFields = (ku2) objM4531n;
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        vg3Var = vg3Var4;
                                        objM4531n = objM7985t;
                                        while (i2 < i) {
                                            objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                            i2++;
                                        }
                                        if (objM4531n != null) {
                                            vg3Var.getClass();
                                            ((kw0) obj).unknownFields = (ku2) objM4531n;
                                        }
                                        throw th;
                                    }
                                    break;
                                case 45:
                                    c0250cs7 = c0250cs8;
                                    vg3Var4 = vg3Var6;
                                    obj3 = obj;
                                    c0250cs7.m1812G(AbstractC0694on.m6244l(obj3, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs7;
                                    vg3Var2 = vg3Var4;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 46:
                                    c0250cs7 = c0250cs8;
                                    vg3Var4 = vg3Var6;
                                    obj3 = obj;
                                    c0250cs7.m1814I(AbstractC0694on.m6244l(obj3, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs7;
                                    vg3Var2 = vg3Var4;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 47:
                                    c0250cs7 = c0250cs8;
                                    vg3Var4 = vg3Var6;
                                    obj3 = obj;
                                    c0250cs7.m1816K(AbstractC0694on.m6244l(obj3, m4498B(iM4519T)));
                                    c0250cs2 = c0250cs7;
                                    vg3Var2 = vg3Var4;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 48:
                                    c0250cs7 = c0250cs8;
                                    vg3Var4 = vg3Var6;
                                    obj3 = obj;
                                    try {
                                        try {
                                            c0250cs7.m1818M(AbstractC0694on.m6244l(obj3, m4498B(iM4519T)));
                                            c0250cs2 = c0250cs7;
                                            vg3Var2 = vg3Var4;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            vg3Var = vg3Var4;
                                            objM4531n = objM7985t;
                                            while (i2 < i) {
                                                objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                                i2++;
                                            }
                                            if (objM4531n != null) {
                                                vg3Var.getClass();
                                                ((kw0) obj).unknownFields = (ku2) objM4531n;
                                            }
                                            throw th;
                                        }
                                    } catch (d81 unused11) {
                                        obj2 = obj3;
                                        c0250cs2 = c0250cs7;
                                        vg3Var2 = vg3Var4;
                                        vg3Var2.getClass();
                                        if (objM7985t == null) {
                                            objM7985t = vg3.m7985t(obj2);
                                        }
                                        if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                            objM4531n2 = objM7985t;
                                            while (i2 < i) {
                                                objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                i2++;
                                                this = this;
                                                obj2 = obj;
                                            }
                                            if (objM4531n2 == null) {
                                                return;
                                            }
                                            ku2Var = (ku2) objM4531n2;
                                            kw0Var = (kw0) obj;
                                            kw0Var.unknownFields = ku2Var;
                                        }
                                    }
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 49:
                                    vg3 vg3Var7 = vg3Var6;
                                    try {
                                        obj2 = obj;
                                        vg3Var4 = vg3Var7;
                                        try {
                                            this.m4510I(obj2, m4498B(iM4519T), c0250cs, this.m4534q(iM4516P), qi0Var);
                                            obj3 = obj2;
                                            c0250cs7 = c0250cs;
                                            c0250cs2 = c0250cs7;
                                            vg3Var2 = vg3Var4;
                                        } catch (d81 unused12) {
                                            c0250cs2 = c0250cs;
                                            vg3Var2 = vg3Var4;
                                            vg3Var2.getClass();
                                            if (objM7985t == null) {
                                                objM7985t = vg3.m7985t(obj2);
                                            }
                                            if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                                objM4531n2 = objM7985t;
                                                while (i2 < i) {
                                                    objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                    i2++;
                                                    this = this;
                                                    obj2 = obj;
                                                }
                                                if (objM4531n2 == null) {
                                                    return;
                                                }
                                                ku2Var = (ku2) objM4531n2;
                                                kw0Var = (kw0) obj;
                                                kw0Var.unknownFields = ku2Var;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            vg3Var = vg3Var4;
                                            objM4531n = objM7985t;
                                            while (i2 < i) {
                                                objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                                i2++;
                                            }
                                            if (objM4531n != null) {
                                                vg3Var.getClass();
                                                ((kw0) obj).unknownFields = (ku2) objM4531n;
                                            }
                                            throw th;
                                        }
                                    } catch (d81 unused13) {
                                        vg3Var4 = vg3Var7;
                                        obj2 = obj;
                                        c0250cs2 = c0250cs;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        vg3Var4 = vg3Var7;
                                    }
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 50:
                                    vg3Var5 = vg3Var6;
                                    try {
                                        this.m4538v(obj, iM4516P, this.m4533p(iM4516P), qi0Var2, c0250cs);
                                        c0250cs2 = c0250cs;
                                        vg3Var2 = vg3Var5;
                                    } catch (d81 unused14) {
                                        obj2 = obj;
                                        c0250cs2 = c0250cs;
                                        vg3Var2 = vg3Var5;
                                        this = this;
                                        vg3Var2.getClass();
                                        if (objM7985t == null) {
                                            objM7985t = vg3.m7985t(obj2);
                                        }
                                        if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                            objM4531n2 = objM7985t;
                                            while (i2 < i) {
                                                objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                i2++;
                                                this = this;
                                                obj2 = obj;
                                            }
                                            if (objM4531n2 == null) {
                                                return;
                                            }
                                            ku2Var = (ku2) objM4531n2;
                                            kw0Var = (kw0) obj;
                                            kw0Var.unknownFields = ku2Var;
                                        }
                                    }
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 51:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B14 = m4498B(iM4519T);
                                    c0250cs8.m1828W(1);
                                    yu2.m8958n(obj4, jM4498B14, Double.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo639r()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 52:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B15 = m4498B(iM4519T);
                                    c0250cs8.m1828W(5);
                                    yu2.m8958n(obj4, jM4498B15, Float.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo643v()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 53:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B16 = m4498B(iM4519T);
                                    c0250cs8.m1828W(0);
                                    yu2.m8958n(obj4, jM4498B16, Long.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo645x()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 54:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B17 = m4498B(iM4519T);
                                    c0250cs8.m1828W(0);
                                    yu2.m8958n(obj4, jM4498B17, Long.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo622G()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 55:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B18 = m4498B(iM4519T);
                                    c0250cs8.m1828W(0);
                                    yu2.m8958n(obj4, jM4498B18, Integer.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo644w()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 56:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B19 = m4498B(iM4519T);
                                    c0250cs8.m1828W(1);
                                    yu2.m8958n(obj4, jM4498B19, Long.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo642u()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 57:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B20 = m4498B(iM4519T);
                                    c0250cs8.m1828W(5);
                                    yu2.m8958n(obj4, jM4498B20, Integer.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo641t()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 58:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B21 = m4498B(iM4519T);
                                    c0250cs8.m1828W(0);
                                    yu2.m8958n(obj4, jM4498B21, Boolean.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo637p()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 59:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    this.m4512K(iM4519T, c0250cs8, obj4);
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 60:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    AbstractC0783r0 abstractC0783r2 = (AbstractC0783r0) this.m4542z(iM1838e, obj4, iM4516P);
                                    nd2 nd2VarM4534q3 = this.m4534q(iM4516P);
                                    c0250cs8.m1828W(2);
                                    c0250cs8.m1844h(abstractC0783r2, nd2VarM4534q3, qi0Var2);
                                    this.m4518R(obj4, iM1838e, iM4516P, abstractC0783r2);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 61:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    yu2.m8958n(obj4, m4498B(iM4519T), c0250cs8.m1856n());
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 62:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B22 = m4498B(iM4519T);
                                    c0250cs8.m1828W(0);
                                    yu2.m8958n(obj4, jM4498B22, Integer.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo621F()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 63:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    c0250cs8.m1828W(0);
                                    int iMo640s2 = ((AbstractC0044as) c0250cs8.f2552e).mo640s();
                                    ca0 ca0VarM4532o2 = this.m4532o(iM4516P);
                                    if (ca0VarM4532o2 == null || ca0VarM4532o2.m1367a(iMo640s2)) {
                                        yu2.m8958n(obj4, m4498B(iM4519T), Integer.valueOf(iMo640s2));
                                        this.m4515O(iM1838e, obj4, iM4516P);
                                    } else {
                                        objM7985t = rd2.m6965m(obj4, iM1838e, iMo640s2, objM7985t, vg3Var5);
                                    }
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 64:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B23 = m4498B(iM4519T);
                                    c0250cs8.m1828W(5);
                                    yu2.m8958n(obj4, jM4498B23, Integer.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo646y()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 65:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B24 = m4498B(iM4519T);
                                    c0250cs8.m1828W(1);
                                    yu2.m8958n(obj4, jM4498B24, Long.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo647z()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 66:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B25 = m4498B(iM4519T);
                                    c0250cs8.m1828W(0);
                                    yu2.m8958n(obj4, jM4498B25, Integer.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo616A()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 67:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    long jM4498B26 = m4498B(iM4519T);
                                    c0250cs8.m1828W(0);
                                    yu2.m8958n(obj4, jM4498B26, Long.valueOf(((AbstractC0044as) c0250cs8.f2552e).mo617B()));
                                    this.m4515O(iM1838e, obj4, iM4516P);
                                    c0250cs2 = c0250cs8;
                                    vg3Var2 = vg3Var5;
                                    vg3Var6 = vg3Var2;
                                    c0250cs8 = c0250cs2;
                                    qi0Var2 = qi0Var;
                                    break;
                                case 68:
                                    vg3Var5 = vg3Var6;
                                    obj4 = obj;
                                    try {
                                        try {
                                            AbstractC0783r0 abstractC0783r3 = (AbstractC0783r0) this.m4542z(iM1838e, obj4, iM4516P);
                                            nd2 nd2VarM4534q4 = this.m4534q(iM4516P);
                                            c0250cs8.m1828W(3);
                                            c0250cs8.m1840f(abstractC0783r3, nd2VarM4534q4, qi0Var2);
                                            this.m4518R(obj4, iM1838e, iM4516P, abstractC0783r3);
                                            c0250cs2 = c0250cs8;
                                            vg3Var2 = vg3Var5;
                                        } catch (d81 unused15) {
                                            c0250cs2 = c0250cs8;
                                            obj2 = obj4;
                                            vg3Var2 = vg3Var5;
                                            this = this;
                                            vg3Var2.getClass();
                                            if (objM7985t == null) {
                                                objM7985t = vg3.m7985t(obj2);
                                            }
                                            if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                                objM4531n2 = objM7985t;
                                                while (i2 < i) {
                                                    objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                    i2++;
                                                    this = this;
                                                    obj2 = obj;
                                                }
                                                if (objM4531n2 == null) {
                                                    return;
                                                }
                                                ku2Var = (ku2) objM4531n2;
                                                kw0Var = (kw0) obj;
                                                kw0Var.unknownFields = ku2Var;
                                            }
                                        }
                                        vg3Var6 = vg3Var2;
                                        c0250cs8 = c0250cs2;
                                        qi0Var2 = qi0Var;
                                    } catch (Throwable th13) {
                                        th = th13;
                                        vg3Var = vg3Var5;
                                        objM4531n = objM7985t;
                                        while (i2 < i) {
                                            objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                            i2++;
                                        }
                                        if (objM4531n != null) {
                                            vg3Var.getClass();
                                            ((kw0) obj).unknownFields = (ku2) objM4531n;
                                        }
                                        throw th;
                                    }
                                    break;
                                default:
                                    if (objM7985t == null) {
                                        vg3Var6.getClass();
                                        objM7985t = vg3.m7985t(obj);
                                    }
                                    try {
                                        vg3Var6.getClass();
                                        if (!vg3.m7986u(0, c0250cs8, objM7985t)) {
                                            Object objM4531n3 = objM7985t;
                                            while (i2 < i) {
                                                vg3 vg3Var8 = vg3Var6;
                                                objM4531n3 = this.m4531n(obj, iArr[i2], objM4531n3, vg3Var8, obj);
                                                i2++;
                                                vg3Var6 = vg3Var8;
                                            }
                                            if (objM4531n3 != null) {
                                                ku2Var = (ku2) objM4531n3;
                                                kw0Var = (kw0) obj;
                                                kw0Var.unknownFields = ku2Var;
                                            }
                                            return;
                                        }
                                        c0250cs2 = c0250cs8;
                                        vg3Var2 = vg3Var6;
                                        vg3Var6 = vg3Var2;
                                        c0250cs8 = c0250cs2;
                                        qi0Var2 = qi0Var;
                                    } catch (d81 unused16) {
                                        vg3Var5 = vg3Var6;
                                        obj4 = obj;
                                        c0250cs2 = c0250cs8;
                                        obj2 = obj4;
                                        vg3Var2 = vg3Var5;
                                        this = this;
                                        vg3Var2.getClass();
                                        if (objM7985t == null) {
                                            objM7985t = vg3.m7985t(obj2);
                                        }
                                        if (!vg3.m7986u(0, c0250cs2, objM7985t)) {
                                            objM4531n2 = objM7985t;
                                            while (i2 < i) {
                                                objM4531n2 = this.m4531n(obj2, iArr[i2], objM4531n2, vg3Var2, obj);
                                                i2++;
                                                this = this;
                                                obj2 = obj;
                                            }
                                            if (objM4531n2 == null) {
                                                return;
                                            }
                                            ku2Var = (ku2) objM4531n2;
                                            kw0Var = (kw0) obj;
                                            kw0Var.unknownFields = ku2Var;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        vg3Var5 = vg3Var6;
                                        vg3Var = vg3Var5;
                                        objM4531n = objM7985t;
                                        while (i2 < i) {
                                            objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                                            i2++;
                                        }
                                        if (objM4531n != null) {
                                            vg3Var.getClass();
                                            ((kw0) obj).unknownFields = (ku2) objM4531n;
                                        }
                                        throw th;
                                    }
                                    break;
                            }
                        } catch (d81 unused17) {
                            obj2 = obj;
                            this = this;
                            c0250cs2 = c0250cs8;
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        vg3Var2 = vg3Var6;
                    }
                } else if (iM1838e == Integer.MAX_VALUE) {
                    objM4531n2 = objM7985t;
                    while (i2 < i) {
                        vg3 vg3Var9 = vg3Var6;
                        objM4531n2 = this.m4531n(obj, iArr[i2], objM4531n2, vg3Var9, obj);
                        vg3Var6 = vg3Var9;
                        i2++;
                        this = this;
                    }
                    if (objM4531n2 == null) {
                        return;
                    } else {
                        vg3Var6.getClass();
                    }
                } else {
                    try {
                        vg3Var6.getClass();
                        if (objM7985t == null) {
                            objM7985t = vg3.m7985t(obj);
                        }
                        if (!vg3.m7986u(0, c0250cs8, objM7985t)) {
                            objM4531n2 = objM7985t;
                            while (i2 < i) {
                                vg3 vg3Var10 = vg3Var6;
                                objM4531n2 = m4531n(obj, iArr[i2], objM4531n2, vg3Var10, obj);
                                vg3Var6 = vg3Var10;
                                i2++;
                            }
                            if (objM4531n2 == null) {
                                return;
                            }
                        }
                    } catch (Throwable th16) {
                        th = th16;
                        vg3Var = vg3Var6;
                        objM4531n = objM7985t;
                        while (i2 < i) {
                            objM4531n = m4531n(obj, iArr[i2], objM4531n, vg3Var, obj);
                            i2++;
                        }
                        if (objM4531n != null) {
                            vg3Var.getClass();
                            ((kw0) obj).unknownFields = (ku2) objM4531n;
                        }
                        throw th;
                    }
                }
            } catch (Throwable th17) {
                th = th17;
            }
        }
        ku2Var = (ku2) objM4531n2;
        kw0Var = (kw0) obj;
        kw0Var.unknownFields = ku2Var;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0382  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c3  */
    @Override // p000.nd2
    /* JADX INFO: renamed from: g */
    public final int mo4526g(kw0 kw0Var) {
        int i;
        int iM5861f;
        int iM5861f2;
        int iM5861f3;
        int iM5863h;
        int iM5861f4;
        int iM5863h2;
        int iM5861f5;
        int iM5861f6;
        int iM5858c;
        int iM5861f7;
        int iMo4884c;
        int iM6955c;
        int iM5861f8;
        int size;
        int iM6961i;
        int iM5861f9;
        int iMo2055r;
        int iM5862g;
        int iM5861f10;
        int size2;
        int iM5861f11;
        int iM5862g2;
        int iM5863h3;
        int iMo4884c2;
        int iM5861f12;
        int iM5862g3;
        jm1 jm1Var = this;
        kw0 kw0Var2 = kw0Var;
        Unsafe unsafe = f6257l;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int iM5862g4 = 0;
        while (true) {
            int[] iArr = jm1Var.f6258a;
            if (i3 >= iArr.length) {
                jm1Var.f6267j.getClass();
                return kw0Var2.unknownFields.m4874b() + iM5862g4;
            }
            int iM4519T = jm1Var.m4519T(i3);
            int iM4502S = m4502S(iM4519T);
            int i5 = iArr[i3];
            int i6 = iArr[i3 + 2];
            int i7 = i6 & 1048575;
            if (iM4502S <= 17) {
                if (i7 != i2) {
                    i4 = i7 == 1048575 ? 0 : unsafe.getInt(kw0Var2, i7);
                    i2 = i7;
                }
                i = 1 << (i6 >>> 20);
            } else {
                i = 0;
            }
            long j = iM4519T & 1048575;
            if (iM4502S >= sk0.f12022b.f12026a) {
                int i8 = sk0.f12023c.f12026a;
            }
            switch (iM4502S) {
                case 0:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        iM5861f = oe3.m5861f(i5);
                        iM6955c = iM5861f + 8;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 1:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        iM5861f2 = oe3.m5861f(i5);
                        iM5861f6 = iM5861f2 + 4;
                        iM5862g4 += iM5861f6;
                    }
                    jm1Var = this;
                    kw0Var2 = kw0Var;
                    break;
                case 2:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        long j2 = unsafe.getLong(kw0Var2, j);
                        iM5861f3 = oe3.m5861f(i5);
                        iM5863h = oe3.m5863h(j2);
                        iM5862g4 += iM5863h + iM5861f3;
                    }
                    jm1Var = this;
                    break;
                case 3:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        long j3 = unsafe.getLong(kw0Var2, j);
                        iM5861f3 = oe3.m5861f(i5);
                        iM5863h = oe3.m5863h(j3);
                        iM5862g4 += iM5863h + iM5861f3;
                    }
                    jm1Var = this;
                    break;
                case 4:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        int i9 = unsafe.getInt(kw0Var2, j);
                        iM5861f4 = oe3.m5861f(i5);
                        iM5863h2 = oe3.m5863h(i9);
                        iM5858c = iM5863h2 + iM5861f4;
                        iM5862g4 += iM5858c;
                    }
                    jm1Var = this;
                    break;
                case 5:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        iM5861f5 = oe3.m5861f(i5);
                        iM5861f6 = iM5861f5 + 8;
                        iM5862g4 += iM5861f6;
                    }
                    jm1Var = this;
                    kw0Var2 = kw0Var;
                    break;
                case 6:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        iM5861f2 = oe3.m5861f(i5);
                        iM5861f6 = iM5861f2 + 4;
                        iM5862g4 += iM5861f6;
                    }
                    jm1Var = this;
                    kw0Var2 = kw0Var;
                    break;
                case 7:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        iM5861f6 = oe3.m5861f(i5) + 1;
                        iM5862g4 += iM5861f6;
                    }
                    jm1Var = this;
                    kw0Var2 = kw0Var;
                    break;
                case 8:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        Object object = unsafe.getObject(kw0Var2, j);
                        if (object instanceof AbstractC0074bl) {
                            iM5862g4 = oe3.m5858c(i5, (AbstractC0074bl) object) + iM5862g4;
                        } else {
                            int iM5861f13 = oe3.m5861f(i5);
                            int iMo2055r2 = fw2.f4243a.mo2055r((String) object);
                            iM5862g4 = oe3.m5862g(iMo2055r2) + iMo2055r2 + iM5861f13 + iM5862g4;
                        }
                    }
                    jm1Var = this;
                    break;
                case 9:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        Object object2 = unsafe.getObject(kw0Var2, j);
                        nd2 nd2VarM4534q = jm1Var.m4534q(i3);
                        Class cls = rd2.f11480a;
                        int iM5861f14 = oe3.m5861f(i5);
                        int iMo4884c3 = ((AbstractC0783r0) object2).mo4884c(nd2VarM4534q);
                        iM5862g4 += oe3.m5862g(iMo4884c3) + iMo4884c3 + iM5861f14;
                    }
                    break;
                case 10:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        iM5858c = oe3.m5858c(i5, (AbstractC0074bl) unsafe.getObject(kw0Var2, j));
                        iM5862g4 += iM5858c;
                    }
                    jm1Var = this;
                    break;
                case 11:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        int i10 = unsafe.getInt(kw0Var2, j);
                        iM5861f4 = oe3.m5861f(i5);
                        iM5863h2 = oe3.m5862g(i10);
                        iM5858c = iM5863h2 + iM5861f4;
                        iM5862g4 += iM5858c;
                    }
                    jm1Var = this;
                    break;
                case 12:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        int i11 = unsafe.getInt(kw0Var2, j);
                        iM5861f4 = oe3.m5861f(i5);
                        iM5863h2 = oe3.m5863h(i11);
                        iM5858c = iM5863h2 + iM5861f4;
                        iM5862g4 += iM5858c;
                    }
                    jm1Var = this;
                    break;
                case 13:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        iM5861f2 = oe3.m5861f(i5);
                        iM5861f6 = iM5861f2 + 4;
                        iM5862g4 += iM5861f6;
                    }
                    jm1Var = this;
                    kw0Var2 = kw0Var;
                    break;
                case NativeBridge.STR_DF_PROJECT /* 14 */:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        iM5861f5 = oe3.m5861f(i5);
                        iM5861f6 = iM5861f5 + 8;
                        iM5862g4 += iM5861f6;
                    }
                    jm1Var = this;
                    kw0Var2 = kw0Var;
                    break;
                case 15:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        int i12 = unsafe.getInt(kw0Var2, j);
                        iM5861f4 = oe3.m5861f(i5);
                        iM5863h2 = oe3.m5859d(i12);
                        iM5858c = iM5863h2 + iM5861f4;
                        iM5862g4 += iM5858c;
                    }
                    jm1Var = this;
                    break;
                case 16:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        long j4 = unsafe.getLong(kw0Var2, j);
                        iM5861f3 = oe3.m5861f(i5);
                        iM5863h = oe3.m5860e(j4);
                        iM5862g4 += iM5863h + iM5861f3;
                    }
                    jm1Var = this;
                    break;
                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (jm1Var.m4536s(kw0Var2, i3, i2, i4, i)) {
                        AbstractC0783r0 abstractC0783r0 = (AbstractC0783r0) unsafe.getObject(kw0Var2, j);
                        nd2 nd2VarM4534q2 = jm1Var.m4534q(i3);
                        Class cls2 = rd2.f11480a;
                        iM5861f7 = oe3.m5861f(i5) * 2;
                        iMo4884c = abstractC0783r0.mo4884c(nd2VarM4534q2);
                        iM6955c = iMo4884c + iM5861f7;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    iM6955c = rd2.m6955c(i5, (List) unsafe.getObject(kw0Var2, j));
                    iM5862g4 += iM6955c;
                    break;
                case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                    iM6955c = rd2.m6954b(i5, (List) unsafe.getObject(kw0Var2, j));
                    iM5862g4 += iM6955c;
                    break;
                case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                    List list = (List) unsafe.getObject(kw0Var2, j);
                    Class cls3 = rd2.f11480a;
                    if (list.size() == 0) {
                        iM5861f8 = 0;
                    } else {
                        iM5861f8 = (oe3.m5861f(i5) * list.size()) + rd2.m6957e(list);
                    }
                    iM5862g4 += iM5861f8;
                    break;
                case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                    List list2 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls4 = rd2.f11480a;
                    size = list2.size();
                    if (size == 0) {
                        iM5861f8 = 0;
                    } else {
                        iM6961i = rd2.m6961i(list2);
                        iM5861f9 = oe3.m5861f(i5);
                        iM5861f8 = (iM5861f9 * size) + iM6961i;
                    }
                    iM5862g4 += iM5861f8;
                    break;
                case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                    List list3 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls5 = rd2.f11480a;
                    size = list3.size();
                    if (size == 0) {
                        iM5861f8 = 0;
                    } else {
                        iM6961i = rd2.m6956d(list3);
                        iM5861f9 = oe3.m5861f(i5);
                        iM5861f8 = (iM5861f9 * size) + iM6961i;
                    }
                    iM5862g4 += iM5861f8;
                    break;
                case 23:
                    iM6955c = rd2.m6955c(i5, (List) unsafe.getObject(kw0Var2, j));
                    iM5862g4 += iM6955c;
                    break;
                case 24:
                    iM6955c = rd2.m6954b(i5, (List) unsafe.getObject(kw0Var2, j));
                    iM5862g4 += iM6955c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls6 = rd2.f11480a;
                    int size3 = list4.size();
                    iM5862g4 += size3 == 0 ? 0 : (oe3.m5861f(i5) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls7 = rd2.f11480a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iM5861f8 = 0;
                    } else {
                        iM5861f8 = oe3.m5861f(i5) * size4;
                        for (int i13 = 0; i13 < size4; i13++) {
                            Object obj = list5.get(i13);
                            if (obj instanceof AbstractC0074bl) {
                                iMo2055r = ((AbstractC0074bl) obj).size();
                                iM5862g = oe3.m5862g(iMo2055r);
                            } else {
                                iMo2055r = fw2.f4243a.mo2055r((String) obj);
                                iM5862g = oe3.m5862g(iMo2055r);
                            }
                            iM5861f8 = iM5862g + iMo2055r + iM5861f8;
                        }
                    }
                    iM5862g4 += iM5861f8;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(kw0Var2, j);
                    nd2 nd2VarM4534q3 = jm1Var.m4534q(i3);
                    Class cls8 = rd2.f11480a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iM5861f10 = 0;
                    } else {
                        iM5861f10 = oe3.m5861f(i5) * size5;
                        for (int i14 = 0; i14 < size5; i14++) {
                            int iMo4884c4 = ((AbstractC0783r0) list6.get(i14)).mo4884c(nd2VarM4534q3);
                            iM5861f10 += oe3.m5862g(iMo4884c4) + iMo4884c4;
                        }
                    }
                    iM5862g4 += iM5861f10;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls9 = rd2.f11480a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iM5861f8 = 0;
                    } else {
                        iM5861f8 = oe3.m5861f(i5) * size6;
                        for (int i15 = 0; i15 < list7.size(); i15++) {
                            int size7 = ((AbstractC0074bl) list7.get(i15)).size();
                            iM5861f8 += oe3.m5862g(size7) + size7;
                        }
                    }
                    iM5862g4 += iM5861f8;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls10 = rd2.f11480a;
                    size = list8.size();
                    if (size == 0) {
                        iM5861f8 = 0;
                    } else {
                        iM6961i = rd2.m6960h(list8);
                        iM5861f9 = oe3.m5861f(i5);
                        iM5861f8 = (iM5861f9 * size) + iM6961i;
                    }
                    iM5862g4 += iM5861f8;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls11 = rd2.f11480a;
                    size = list9.size();
                    if (size == 0) {
                        iM5861f8 = 0;
                    } else {
                        iM6961i = rd2.m6953a(list9);
                        iM5861f9 = oe3.m5861f(i5);
                        iM5861f8 = (iM5861f9 * size) + iM6961i;
                    }
                    iM5862g4 += iM5861f8;
                    break;
                case 31:
                    iM6955c = rd2.m6954b(i5, (List) unsafe.getObject(kw0Var2, j));
                    iM5862g4 += iM6955c;
                    break;
                case 32:
                    iM6955c = rd2.m6955c(i5, (List) unsafe.getObject(kw0Var2, j));
                    iM5862g4 += iM6955c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls12 = rd2.f11480a;
                    size = list10.size();
                    if (size == 0) {
                        iM5861f8 = 0;
                    } else {
                        iM6961i = rd2.m6958f(list10);
                        iM5861f9 = oe3.m5861f(i5);
                        iM5861f8 = (iM5861f9 * size) + iM6961i;
                    }
                    iM5862g4 += iM5861f8;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls13 = rd2.f11480a;
                    size = list11.size();
                    if (size == 0) {
                        iM5861f8 = 0;
                    } else {
                        iM6961i = rd2.m6959g(list11);
                        iM5861f9 = oe3.m5861f(i5);
                        iM5861f8 = (iM5861f9 * size) + iM6961i;
                    }
                    iM5862g4 += iM5861f8;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls14 = rd2.f11480a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls15 = rd2.f11480a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 37:
                    size2 = rd2.m6957e((List) unsafe.getObject(kw0Var2, j));
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 38:
                    size2 = rd2.m6961i((List) unsafe.getObject(kw0Var2, j));
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 39:
                    size2 = rd2.m6956d((List) unsafe.getObject(kw0Var2, j));
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls16 = rd2.f11480a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls17 = rd2.f11480a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls18 = rd2.f11480a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 43:
                    size2 = rd2.m6960h((List) unsafe.getObject(kw0Var2, j));
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 44:
                    size2 = rd2.m6953a((List) unsafe.getObject(kw0Var2, j));
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls19 = rd2.f11480a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(kw0Var2, j);
                    Class cls20 = rd2.f11480a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 47:
                    size2 = rd2.m6958f((List) unsafe.getObject(kw0Var2, j));
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 48:
                    size2 = rd2.m6959g((List) unsafe.getObject(kw0Var2, j));
                    if (size2 > 0) {
                        iM5861f11 = oe3.m5861f(i5);
                        iM5862g2 = oe3.m5862g(size2);
                        iM5863h3 = iM5862g2 + iM5861f11;
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(kw0Var2, j);
                    nd2 nd2VarM4534q4 = jm1Var.m4534q(i3);
                    Class cls21 = rd2.f11480a;
                    int size8 = list19.size();
                    if (size8 == 0) {
                        iMo4884c2 = 0;
                    } else {
                        iMo4884c2 = 0;
                        for (int i16 = 0; i16 < size8; i16++) {
                            iMo4884c2 += ((AbstractC0783r0) list19.get(i16)).mo4884c(nd2VarM4534q4) + (oe3.m5861f(i5) * 2);
                        }
                    }
                    iM5862g4 += iMo4884c2;
                    break;
                case 50:
                    li1 li1Var = (li1) unsafe.getObject(kw0Var2, j);
                    ji1 ji1Var = (ji1) jm1Var.m4533p(i3);
                    if (li1Var.isEmpty()) {
                        iM5861f10 = 0;
                    } else {
                        iM5861f10 = 0;
                        for (Map.Entry entry : li1Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            ji1Var.getClass();
                            int iM5861f15 = oe3.m5861f(i5);
                            int iM4485a = ji1.m4485a(ji1Var.f6197a, key, value);
                            iM5861f10 += oe3.m5862g(iM4485a) + iM4485a + iM5861f15;
                        }
                    }
                    iM5862g4 += iM5861f10;
                    break;
                case 51:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        iM5861f = oe3.m5861f(i5);
                        iM6955c = iM5861f + 8;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 52:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        iM5861f12 = oe3.m5861f(i5);
                        iM6955c = iM5861f12 + 4;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 53:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        long jM4500D = m4500D(kw0Var2, j);
                        size2 = oe3.m5861f(i5);
                        iM5863h3 = oe3.m5863h(jM4500D);
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 54:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        long jM4500D2 = m4500D(kw0Var2, j);
                        size2 = oe3.m5861f(i5);
                        iM5863h3 = oe3.m5863h(jM4500D2);
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 55:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        int iM4499C = m4499C(kw0Var2, j);
                        iM5861f7 = oe3.m5861f(i5);
                        iMo4884c = oe3.m5863h(iM4499C);
                        iM6955c = iMo4884c + iM5861f7;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 56:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        iM5861f = oe3.m5861f(i5);
                        iM6955c = iM5861f + 8;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 57:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        iM5861f12 = oe3.m5861f(i5);
                        iM6955c = iM5861f12 + 4;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 58:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        iM6955c = oe3.m5861f(i5) + 1;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 59:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        Object object3 = unsafe.getObject(kw0Var2, j);
                        if (object3 instanceof AbstractC0074bl) {
                            iM5862g4 = oe3.m5858c(i5, (AbstractC0074bl) object3) + iM5862g4;
                        } else {
                            int iM5861f16 = oe3.m5861f(i5);
                            int iMo2055r3 = fw2.f4243a.mo2055r((String) object3);
                            iM5862g4 = oe3.m5862g(iMo2055r3) + iMo2055r3 + iM5861f16 + iM5862g4;
                        }
                    }
                    break;
                case 60:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        Object object4 = unsafe.getObject(kw0Var2, j);
                        nd2 nd2VarM4534q5 = jm1Var.m4534q(i3);
                        Class cls22 = rd2.f11480a;
                        int iM5861f17 = oe3.m5861f(i5);
                        int iMo4884c5 = ((AbstractC0783r0) object4).mo4884c(nd2VarM4534q5);
                        iM5862g3 = oe3.m5862g(iMo4884c5) + iMo4884c5 + iM5861f17;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 61:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        iM6955c = oe3.m5858c(i5, (AbstractC0074bl) unsafe.getObject(kw0Var2, j));
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 62:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        int iM4499C2 = m4499C(kw0Var2, j);
                        iM5861f7 = oe3.m5861f(i5);
                        iMo4884c = oe3.m5862g(iM4499C2);
                        iM6955c = iMo4884c + iM5861f7;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 63:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        int iM4499C3 = m4499C(kw0Var2, j);
                        iM5861f7 = oe3.m5861f(i5);
                        iMo4884c = oe3.m5863h(iM4499C3);
                        iM6955c = iMo4884c + iM5861f7;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 64:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        iM5861f12 = oe3.m5861f(i5);
                        iM6955c = iM5861f12 + 4;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 65:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        iM5861f = oe3.m5861f(i5);
                        iM6955c = iM5861f + 8;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 66:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        int iM4499C4 = m4499C(kw0Var2, j);
                        iM5861f7 = oe3.m5861f(i5);
                        iMo4884c = oe3.m5859d(iM4499C4);
                        iM6955c = iMo4884c + iM5861f7;
                        iM5862g4 += iM6955c;
                    }
                    break;
                case 67:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        long jM4500D3 = m4500D(kw0Var2, j);
                        size2 = oe3.m5861f(i5);
                        iM5863h3 = oe3.m5860e(jM4500D3);
                        iM5862g3 = iM5863h3 + size2;
                        iM5862g4 += iM5862g3;
                    }
                    break;
                case 68:
                    if (jm1Var.m4537u(i5, kw0Var2, i3)) {
                        AbstractC0783r0 abstractC0783r1 = (AbstractC0783r0) unsafe.getObject(kw0Var2, j);
                        nd2 nd2VarM4534q6 = jm1Var.m4534q(i3);
                        Class cls23 = rd2.f11480a;
                        iM6955c = abstractC0783r1.mo4884c(nd2VarM4534q6) + (oe3.m5861f(i5) * 2);
                        iM5862g4 += iM6955c;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    @Override // p000.nd2
    /* JADX INFO: renamed from: h */
    public final void mo4527h(Object obj, byte[] bArr, int i, int i2, C0379ga c0379ga) {
        m4507F(obj, bArr, i, i2, 0, c0379ga);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.nd2
    /* JADX INFO: renamed from: i */
    public final void mo4528i(Object obj, C0777qv c0777qv) {
        char c;
        int i;
        boolean z;
        jm1 jm1Var = this;
        oe3 oe3Var = (oe3) c0777qv.f11180b;
        int[] iArr = jm1Var.f6258a;
        int length = iArr.length;
        Unsafe unsafe = f6257l;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int iM4519T = jm1Var.m4519T(i4);
            int i6 = iArr[i4];
            int iM4502S = m4502S(iM4519T);
            if (iM4502S <= 17) {
                int i7 = iArr[i4 + 2];
                c = 1;
                int i8 = i7 & i2;
                if (i8 != i3) {
                    i5 = i8 == i2 ? 0 : unsafe.getInt(obj, i8);
                    i3 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                c = 1;
                i = 0;
            }
            long j = iM4519T & i2;
            switch (iM4502S) {
                case 0:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        double dMo7355d = yu2.f15134c.mo7355d(obj, j);
                        oe3Var.getClass();
                        oe3Var.mo2363A(i6, Double.doubleToRawLongBits(dMo7355d));
                    }
                    break;
                case 1:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        float fMo7356e = yu2.f15134c.mo7356e(obj, j);
                        oe3Var.getClass();
                        oe3Var.mo2383y(i6, Float.floatToRawIntBits(fMo7356e));
                    }
                    jm1Var = this;
                    break;
                case 2:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        oe3Var.mo2374L(i6, unsafe.getLong(obj, j));
                    }
                    jm1Var = this;
                    break;
                case 3:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        oe3Var.mo2374L(i6, unsafe.getLong(obj, j));
                    }
                    jm1Var = this;
                    break;
                case 4:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        oe3Var.mo2365C(i6, unsafe.getInt(obj, j));
                    }
                    jm1Var = this;
                    break;
                case 5:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        oe3Var.mo2363A(i6, unsafe.getLong(obj, j));
                    }
                    jm1Var = this;
                    break;
                case 6:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        oe3Var.mo2383y(i6, unsafe.getInt(obj, j));
                    }
                    jm1Var = this;
                    break;
                case 7:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        oe3Var.mo2379u(i6, yu2.f15134c.mo7354c(obj, j));
                    }
                    jm1Var = this;
                    break;
                case 8:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            oe3Var.mo2369G(i6, (String) object);
                        } else {
                            oe3Var.mo2381w(i6, (AbstractC0074bl) object);
                        }
                    }
                    jm1Var = this;
                    break;
                case 9:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        c0777qv.m6866I(i6, unsafe.getObject(obj, j), jm1Var.m4534q(i4));
                    }
                    break;
                case 10:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        oe3Var.mo2381w(i6, (AbstractC0074bl) unsafe.getObject(obj, j));
                    }
                    jm1Var = this;
                    break;
                case 11:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        oe3Var.mo2372J(i6, unsafe.getInt(obj, j));
                    }
                    jm1Var = this;
                    break;
                case 12:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        oe3Var.mo2365C(i6, unsafe.getInt(obj, j));
                    }
                    jm1Var = this;
                    break;
                case 13:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        oe3Var.mo2383y(i6, unsafe.getInt(obj, j));
                    }
                    jm1Var = this;
                    break;
                case NativeBridge.STR_DF_PROJECT /* 14 */:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        oe3Var.mo2363A(i6, unsafe.getLong(obj, j));
                    }
                    jm1Var = this;
                    break;
                case 15:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        int i9 = unsafe.getInt(obj, j);
                        oe3Var.mo2372J(i6, (i9 >> 31) ^ (i9 << 1));
                    }
                    jm1Var = this;
                    break;
                case 16:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        oe3Var.mo2374L(i6, (j2 >> 63) ^ (j2 << 1));
                    }
                    jm1Var = this;
                    break;
                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (jm1Var.m4536s(obj, i4, i3, i5, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        oe3Var.mo2371I(i6, 3);
                        jm1Var.m4534q(i4).mo4528i((AbstractC0783r0) object2, c0777qv);
                        oe3Var.mo2371I(i6, 4);
                    }
                    break;
                case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    rd2.m6967o(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                    rd2.m6971s(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                    rd2.m6973u(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                    rd2.m6952A(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                    rd2.m6972t(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case 23:
                    rd2.m6970r(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case 24:
                    rd2.m6969q(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case 25:
                    rd2.m6966n(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case 26:
                    int i10 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = rd2.f11480a;
                    if (list != null && !list.isEmpty()) {
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            oe3Var.mo2369G(i10, (String) list.get(i11));
                        }
                    }
                    break;
                case 27:
                    int i12 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    nd2 nd2VarM4534q = jm1Var.m4534q(i4);
                    Class cls2 = rd2.f11480a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i13 = 0; i13 < list2.size(); i13++) {
                            c0777qv.m6866I(i12, list2.get(i13), nd2VarM4534q);
                        }
                    }
                    break;
                case 28:
                    int i14 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = rd2.f11480a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i15 = 0; i15 < list3.size(); i15++) {
                            oe3Var.mo2381w(i14, (AbstractC0074bl) list3.get(i15));
                        }
                    }
                    break;
                case 29:
                    z = false;
                    rd2.m6978z(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case 30:
                    z = false;
                    rd2.m6968p(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case 31:
                    z = false;
                    rd2.m6974v(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case 32:
                    z = false;
                    rd2.m6975w(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case 33:
                    z = false;
                    rd2.m6976x(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case 34:
                    z = false;
                    rd2.m6977y(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, false);
                    break;
                case 35:
                    rd2.m6967o(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 36:
                    rd2.m6971s(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 37:
                    rd2.m6973u(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 38:
                    rd2.m6952A(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 39:
                    rd2.m6972t(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 40:
                    rd2.m6970r(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 41:
                    rd2.m6969q(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 42:
                    rd2.m6966n(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 43:
                    rd2.m6978z(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 44:
                    rd2.m6968p(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 45:
                    rd2.m6974v(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 46:
                    rd2.m6975w(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 47:
                    rd2.m6976x(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 48:
                    rd2.m6977y(iArr[i4], (List) unsafe.getObject(obj, j), c0777qv, c);
                    break;
                case 49:
                    int i16 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    nd2 nd2VarM4534q2 = jm1Var.m4534q(i4);
                    Class cls4 = rd2.f11480a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i17 = 0; i17 < list4.size(); i17++) {
                            AbstractC0783r0 abstractC0783r0 = (AbstractC0783r0) list4.get(i17);
                            oe3Var.mo2371I(i16, 3);
                            nd2VarM4534q2.mo4528i(abstractC0783r0, c0777qv);
                            oe3Var.mo2371I(i16, 4);
                        }
                    }
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j);
                    if (object3 != null) {
                        s31 s31Var = ((ji1) jm1Var.m4533p(i4)).f6197a;
                        oe3Var.getClass();
                        for (Map.Entry entry : ((li1) object3).entrySet()) {
                            oe3Var.mo2371I(i6, 2);
                            oe3Var.mo2373K(ji1.m4485a(s31Var, entry.getKey(), entry.getValue()));
                            ji1.m4486b(oe3Var, s31Var, entry.getKey(), entry.getValue());
                        }
                    }
                    break;
                case 51:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        double dDoubleValue = ((Double) yu2.f15134c.m8352h(obj, j)).doubleValue();
                        oe3Var.getClass();
                        oe3Var.mo2363A(i6, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        float fFloatValue = ((Float) yu2.f15134c.m8352h(obj, j)).floatValue();
                        oe3Var.getClass();
                        oe3Var.mo2383y(i6, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        oe3Var.mo2374L(i6, m4500D(obj, j));
                    }
                    break;
                case 54:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        oe3Var.mo2374L(i6, m4500D(obj, j));
                    }
                    break;
                case 55:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        oe3Var.mo2365C(i6, m4499C(obj, j));
                    }
                    break;
                case 56:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        oe3Var.mo2363A(i6, m4500D(obj, j));
                    }
                    break;
                case 57:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        oe3Var.mo2383y(i6, m4499C(obj, j));
                    }
                    break;
                case 58:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        oe3Var.mo2379u(i6, ((Boolean) yu2.f15134c.m8352h(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        Object object4 = unsafe.getObject(obj, j);
                        if (object4 instanceof String) {
                            oe3Var.mo2369G(i6, (String) object4);
                        } else {
                            oe3Var.mo2381w(i6, (AbstractC0074bl) object4);
                        }
                    }
                    break;
                case 60:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        c0777qv.m6866I(i6, unsafe.getObject(obj, j), jm1Var.m4534q(i4));
                    }
                    break;
                case 61:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        oe3Var.mo2381w(i6, (AbstractC0074bl) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        oe3Var.mo2372J(i6, m4499C(obj, j));
                    }
                    break;
                case 63:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        oe3Var.mo2365C(i6, m4499C(obj, j));
                    }
                    break;
                case 64:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        oe3Var.mo2383y(i6, m4499C(obj, j));
                    }
                    break;
                case 65:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        oe3Var.mo2363A(i6, m4500D(obj, j));
                    }
                    break;
                case 66:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        int iM4499C = m4499C(obj, j);
                        oe3Var.mo2372J(i6, (iM4499C >> 31) ^ (iM4499C << 1));
                    }
                    break;
                case 67:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        long jM4500D = m4500D(obj, j);
                        oe3Var.mo2374L(i6, (jM4500D >> 63) ^ (jM4500D << c));
                    }
                    break;
                case 68:
                    if (jm1Var.m4537u(i6, obj, i4)) {
                        Object object5 = unsafe.getObject(obj, j);
                        oe3Var.mo2371I(i6, 3);
                        jm1Var.m4534q(i4).mo4528i((AbstractC0783r0) object5, c0777qv);
                        oe3Var.mo2371I(i6, 4);
                    }
                    break;
                default:
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
        jm1Var.f6267j.getClass();
        ((kw0) obj).unknownFields.m4876e(c0777qv);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    @Override // p000.nd2
    /* JADX INFO: renamed from: j */
    public final boolean mo4529j(kw0 kw0Var, kw0 kw0Var2) {
        int[] iArr = this.f6258a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zM6964l = true;
            if (i < length) {
                int iM4519T = m4519T(i);
                int iM4502S = m4502S(iM4519T);
                if (iM4502S <= 50 || iM4502S >= 69) {
                    long j = iM4519T & 1048575;
                    switch (iM4502S) {
                        case 0:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var = yu2.f15134c;
                                if (Double.doubleToLongBits(wu2Var.mo7355d(kw0Var, j)) != Double.doubleToLongBits(wu2Var.mo7355d(kw0Var2, j))) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 1:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var2 = yu2.f15134c;
                                if (Float.floatToIntBits(wu2Var2.mo7356e(kw0Var, j)) != Float.floatToIntBits(wu2Var2.mo7356e(kw0Var2, j))) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 2:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var3 = yu2.f15134c;
                                if (wu2Var3.m8351g(kw0Var, j) != wu2Var3.m8351g(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 3:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var4 = yu2.f15134c;
                                if (wu2Var4.m8351g(kw0Var, j) != wu2Var4.m8351g(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 4:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var5 = yu2.f15134c;
                                if (wu2Var5.m8350f(kw0Var, j) != wu2Var5.m8350f(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 5:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var6 = yu2.f15134c;
                                if (wu2Var6.m8351g(kw0Var, j) != wu2Var6.m8351g(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 6:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var7 = yu2.f15134c;
                                if (wu2Var7.m8350f(kw0Var, j) != wu2Var7.m8350f(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 7:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var8 = yu2.f15134c;
                                if (wu2Var8.mo7354c(kw0Var, j) != wu2Var8.mo7354c(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 8:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var9 = yu2.f15134c;
                                if (!rd2.m6964l(wu2Var9.m8352h(kw0Var, j), wu2Var9.m8352h(kw0Var2, j))) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 9:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var10 = yu2.f15134c;
                                if (!rd2.m6964l(wu2Var10.m8352h(kw0Var, j), wu2Var10.m8352h(kw0Var2, j))) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 10:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var11 = yu2.f15134c;
                                if (!rd2.m6964l(wu2Var11.m8352h(kw0Var, j), wu2Var11.m8352h(kw0Var2, j))) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 11:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var12 = yu2.f15134c;
                                if (wu2Var12.m8350f(kw0Var, j) != wu2Var12.m8350f(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 12:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var13 = yu2.f15134c;
                                if (wu2Var13.m8350f(kw0Var, j) != wu2Var13.m8350f(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 13:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var14 = yu2.f15134c;
                                if (wu2Var14.m8350f(kw0Var, j) != wu2Var14.m8350f(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case NativeBridge.STR_DF_PROJECT /* 14 */:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var15 = yu2.f15134c;
                                if (wu2Var15.m8351g(kw0Var, j) != wu2Var15.m8351g(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 15:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var16 = yu2.f15134c;
                                if (wu2Var16.m8350f(kw0Var, j) != wu2Var16.m8350f(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case 16:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var17 = yu2.f15134c;
                                if (wu2Var17.m8351g(kw0Var, j) != wu2Var17.m8351g(kw0Var2, j)) {
                                    zM6964l = false;
                                }
                            }
                            break;
                        case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                            if (!m4530k(kw0Var, kw0Var2, i)) {
                                zM6964l = false;
                            } else {
                                wu2 wu2Var18 = yu2.f15134c;
                                if (!rd2.m6964l(wu2Var18.m8352h(kw0Var, j), wu2Var18.m8352h(kw0Var2, j))) {
                                    zM6964l = false;
                                }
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
                            wu2 wu2Var19 = yu2.f15134c;
                            zM6964l = rd2.m6964l(wu2Var19.m8352h(kw0Var, j), wu2Var19.m8352h(kw0Var2, j));
                            break;
                        case 50:
                            wu2 wu2Var20 = yu2.f15134c;
                            zM6964l = rd2.m6964l(wu2Var20.m8352h(kw0Var, j), wu2Var20.m8352h(kw0Var2, j));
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
                            long j2 = 1048575 & iArr[i + 2];
                            wu2 wu2Var21 = yu2.f15134c;
                            if (wu2Var21.m8350f(kw0Var, j2) != wu2Var21.m8350f(kw0Var2, j2) || !rd2.m6964l(wu2Var21.m8352h(kw0Var, j), wu2Var21.m8352h(kw0Var2, j))) {
                                zM6964l = false;
                            }
                            break;
                    }
                    if (!zM6964l) {
                    }
                }
                i += 3;
            } else {
                int i2 = this.f6266i;
                while (true) {
                    int[] iArr2 = this.f6264g;
                    if (i2 < iArr2.length) {
                        int i3 = iArr2[i2];
                        long j3 = iArr[i3 + 2] & 1048575;
                        wu2 wu2Var22 = yu2.f15134c;
                        if (wu2Var22.m8350f(kw0Var, j3) != wu2Var22.m8350f(kw0Var2, j3)) {
                            return false;
                        }
                        if (!m4537u(0, kw0Var, i3)) {
                            long jM4519T = m4519T(i3) & 1048575;
                            if (!rd2.m6964l(wu2Var22.m8352h(kw0Var, jM4519T), wu2Var22.m8352h(kw0Var2, jM4519T))) {
                            }
                        }
                        i2++;
                    } else {
                        this.f6267j.getClass();
                        if (kw0Var.unknownFields.equals(kw0Var2.unknownFields)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4530k(kw0 kw0Var, kw0 kw0Var2, int i) {
        return m4535r(i, kw0Var) == m4535r(i, kw0Var2);
    }

    /* JADX INFO: renamed from: n */
    public final Object m4531n(Object obj, int i, Object obj2, vg3 vg3Var, Object obj3) {
        ca0 ca0VarM4532o;
        int i2 = this.f6258a[i];
        Object objM8352h = yu2.f15134c.m8352h(obj, m4519T(i) & 1048575);
        if (objM8352h == null || (ca0VarM4532o = m4532o(i)) == null) {
            return obj2;
        }
        s31 s31Var = ((ji1) m4533p(i)).f6197a;
        Iterator it = ((li1) objM8352h).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!ca0VarM4532o.m1367a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    vg3Var.getClass();
                    obj2 = vg3.m7985t(obj3);
                }
                int iM4485a = ji1.m4485a(s31Var, entry.getKey(), entry.getValue());
                byte[] bArr = new byte[iM4485a];
                C0286ds c0286ds = new C0286ds(bArr, 0, iM4485a);
                try {
                    ji1.m4486b(c0286ds, s31Var, entry.getKey(), entry.getValue());
                    c0286ds.m5864b();
                    C1100zk c1100zk = new C1100zk(bArr);
                    vg3Var.getClass();
                    ((ku2) obj2).m4875d((i2 << 3) | 2, c1100zk);
                    it.remove();
                } catch (IOException e) {
                    qm0.m6797h(e);
                    return null;
                }
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: o */
    public final ca0 m4532o(int i) {
        return (ca0) this.f6259b[((i / 3) * 2) + 1];
    }

    /* JADX INFO: renamed from: p */
    public final Object m4533p(int i) {
        return this.f6259b[(i / 3) * 2];
    }

    /* JADX INFO: renamed from: q */
    public final nd2 m4534q(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.f6259b;
        nd2 nd2Var = (nd2) objArr[i2];
        if (nd2Var != null) {
            return nd2Var;
        }
        nd2 nd2VarM7612a = u02.f12596c.m7612a((Class) objArr[i2 + 1]);
        objArr[i2] = nd2VarM7612a;
        return nd2VarM7612a;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 A[RETURN] */
    /* JADX INFO: renamed from: r */
    public final boolean m4535r(int i, Object obj) {
        int i2 = this.f6258a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & yu2.f15134c.m8350f(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iM4519T = m4519T(i);
        long j2 = iM4519T & 1048575;
        switch (m4502S(iM4519T)) {
            case 0:
                if (Double.doubleToRawLongBits(yu2.f15134c.mo7355d(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(yu2.f15134c.mo7356e(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (yu2.f15134c.m8351g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (yu2.f15134c.m8351g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (yu2.f15134c.m8350f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (yu2.f15134c.m8351g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (yu2.f15134c.m8350f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return yu2.f15134c.mo7354c(obj, j2);
            case 8:
                Object objM8352h = yu2.f15134c.m8352h(obj, j2);
                if (objM8352h instanceof String) {
                    return !((String) objM8352h).isEmpty();
                }
                if (objM8352h instanceof AbstractC0074bl) {
                    return !AbstractC0074bl.f1327b.equals(objM8352h);
                }
                pt1.m6578l();
                return false;
            case 9:
                if (yu2.f15134c.m8352h(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                return !AbstractC0074bl.f1327b.equals(yu2.f15134c.m8352h(obj, j2));
            case 11:
                if (yu2.f15134c.m8350f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (yu2.f15134c.m8350f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (yu2.f15134c.m8350f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                if (yu2.f15134c.m8351g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (yu2.f15134c.m8350f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (yu2.f15134c.m8351g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                if (yu2.f15134c.m8352h(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                pt1.m6578l();
                return false;
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m4536s(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return m4535r(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m4537u(int i, Object obj, int i2) {
        return yu2.f15134c.m8350f(obj, (long) (this.f6258a[i2 + 2] & 1048575)) == i;
    }

    /* JADX INFO: renamed from: v */
    public final void m4538v(Object obj, int i, Object obj2, qi0 qi0Var, C0250cs c0250cs) {
        long jM4519T = m4519T(i) & 1048575;
        Object objM8352h = yu2.f15134c.m8352h(obj, jM4519T);
        if (objM8352h == null) {
            objM8352h = li1.f7277b.m5059d();
            yu2.m8958n(obj, jM4519T, objM8352h);
        } else if (!((li1) objM8352h).f7278a) {
            li1 li1VarM5059d = li1.f7277b.m5059d();
            mb1.m5312t(li1VarM5059d, objM8352h);
            yu2.m8958n(obj, jM4519T, li1VarM5059d);
            objM8352h = li1VarM5059d;
        }
        li1 li1Var = (li1) objM8352h;
        s31 s31Var = ((ji1) obj2).f6197a;
        c0250cs.m1828W(2);
        AbstractC0044as abstractC0044as = (AbstractC0044as) c0250cs.f2552e;
        int iMo636o = abstractC0044as.mo636o(abstractC0044as.mo621F());
        Object obj3 = s31Var.f11803d;
        Object objM1870u = "";
        Object objM1870u2 = obj3;
        while (true) {
            try {
                int iM1838e = c0250cs.m1838e();
                if (iM1838e == Integer.MAX_VALUE || abstractC0044as.mo634k()) {
                    break;
                }
                if (iM1838e == 1) {
                    objM1870u = c0250cs.m1870u((n33) s31Var.f11801b, null, null);
                } else if (iM1838e != 2) {
                    try {
                        if (!c0250cs.m1829X()) {
                            throw new f81("Unable to parse map entry.");
                        }
                    } catch (d81 e) {
                        if (!c0250cs.m1829X()) {
                            throw new f81("Unable to parse map entry.", e);
                        }
                    }
                } else {
                    objM1870u2 = c0250cs.m1870u((n33) s31Var.f11802c, obj3.getClass(), qi0Var);
                }
            } catch (Throwable th) {
                abstractC0044as.mo635n(iMo636o);
                throw th;
            }
        }
        li1Var.put(objM1870u, objM1870u2);
        abstractC0044as.mo635n(iMo636o);
    }

    /* JADX INFO: renamed from: w */
    public final void m4539w(int i, Object obj, Object obj2) {
        if (m4535r(i, obj2)) {
            long jM4519T = m4519T(i) & 1048575;
            Unsafe unsafe = f6257l;
            Object object = unsafe.getObject(obj2, jM4519T);
            if (object == null) {
                p41.m6403b(this.f6258a[i], obj2);
                return;
            }
            nd2 nd2VarM4534q = m4534q(i);
            if (!m4535r(i, obj)) {
                if (m4505t(object)) {
                    kw0 kw0VarMo4523d = nd2VarM4534q.mo4523d();
                    nd2VarM4534q.mo4520a(kw0VarMo4523d, object);
                    unsafe.putObject(obj, jM4519T, kw0VarMo4523d);
                } else {
                    unsafe.putObject(obj, jM4519T, object);
                }
                m4514N(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM4519T);
            if (!m4505t(object2)) {
                kw0 kw0VarMo4523d2 = nd2VarM4534q.mo4523d();
                nd2VarM4534q.mo4520a(kw0VarMo4523d2, object2);
                unsafe.putObject(obj, jM4519T, kw0VarMo4523d2);
                object2 = kw0VarMo4523d2;
            }
            nd2VarM4534q.mo4520a(object2, object);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m4540x(int i, Object obj, Object obj2) {
        int[] iArr = this.f6258a;
        int i2 = iArr[i];
        if (m4537u(i2, obj2, i)) {
            long jM4519T = m4519T(i) & 1048575;
            Unsafe unsafe = f6257l;
            Object object = unsafe.getObject(obj2, jM4519T);
            if (object == null) {
                p41.m6403b(iArr[i], obj2);
                return;
            }
            nd2 nd2VarM4534q = m4534q(i);
            if (!m4537u(i2, obj, i)) {
                if (m4505t(object)) {
                    kw0 kw0VarMo4523d = nd2VarM4534q.mo4523d();
                    nd2VarM4534q.mo4520a(kw0VarMo4523d, object);
                    unsafe.putObject(obj, jM4519T, kw0VarMo4523d);
                } else {
                    unsafe.putObject(obj, jM4519T, object);
                }
                m4515O(i2, obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM4519T);
            if (!m4505t(object2)) {
                kw0 kw0VarMo4523d2 = nd2VarM4534q.mo4523d();
                nd2VarM4534q.mo4520a(kw0VarMo4523d2, object2);
                unsafe.putObject(obj, jM4519T, kw0VarMo4523d2);
                object2 = kw0VarMo4523d2;
            }
            nd2VarM4534q.mo4520a(object2, object);
        }
    }

    /* JADX INFO: renamed from: y */
    public final Object m4541y(int i, Object obj) {
        nd2 nd2VarM4534q = m4534q(i);
        long jM4519T = m4519T(i) & 1048575;
        if (!m4535r(i, obj)) {
            return nd2VarM4534q.mo4523d();
        }
        Object object = f6257l.getObject(obj, jM4519T);
        if (m4505t(object)) {
            return object;
        }
        kw0 kw0VarMo4523d = nd2VarM4534q.mo4523d();
        if (object != null) {
            nd2VarM4534q.mo4520a(kw0VarMo4523d, object);
        }
        return kw0VarMo4523d;
    }

    /* JADX INFO: renamed from: z */
    public final Object m4542z(int i, Object obj, int i2) {
        nd2 nd2VarM4534q = m4534q(i2);
        if (!m4537u(i, obj, i2)) {
            return nd2VarM4534q.mo4523d();
        }
        Object object = f6257l.getObject(obj, m4519T(i2) & 1048575);
        if (m4505t(object)) {
            return object;
        }
        kw0 kw0VarMo4523d = nd2VarM4534q.mo4523d();
        if (object != null) {
            nd2VarM4534q.mo4520a(kw0VarMo4523d, object);
        }
        return kw0VarMo4523d;
    }
}

package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class km1 implements od2 {

    /* JADX INFO: renamed from: n */
    public static final int[] f6845n = new int[0];

    /* JADX INFO: renamed from: o */
    public static final Unsafe f6846o = zu2.m9268i();

    /* JADX INFO: renamed from: a */
    public final int[] f6847a;

    /* JADX INFO: renamed from: b */
    public final Object[] f6848b;

    /* JADX INFO: renamed from: c */
    public final int f6849c;

    /* JADX INFO: renamed from: d */
    public final int f6850d;

    /* JADX INFO: renamed from: e */
    public final AbstractC0820s0 f6851e;

    /* JADX INFO: renamed from: f */
    public final boolean f6852f;

    /* JADX INFO: renamed from: g */
    public final int[] f6853g;

    /* JADX INFO: renamed from: h */
    public final int f6854h;

    /* JADX INFO: renamed from: i */
    public final int f6855i;

    /* JADX INFO: renamed from: j */
    public final hr1 f6856j;

    /* JADX INFO: renamed from: k */
    public final nd1 f6857k;

    /* JADX INFO: renamed from: l */
    public final mu2 f6858l;

    /* JADX INFO: renamed from: m */
    public final ni1 f6859m;

    public km1(int[] iArr, Object[] objArr, int i, int i2, AbstractC0820s0 abstractC0820s0, int[] iArr2, int i3, int i4, hr1 hr1Var, nd1 nd1Var, mu2 mu2Var, si0 si0Var, ni1 ni1Var) {
        this.f6847a = iArr;
        this.f6848b = objArr;
        this.f6849c = i;
        this.f6850d = i2;
        this.f6852f = abstractC0820s0 instanceof lw0;
        this.f6853g = iArr2;
        this.f6854h = i3;
        this.f6855i = i4;
        this.f6856j = hr1Var;
        this.f6857k = nd1Var;
        this.f6858l = mu2Var;
        this.f6851e = abstractC0820s0;
        this.f6859m = ni1Var;
    }

    /* JADX INFO: renamed from: F */
    public static Field m4801F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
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
            throw new RuntimeException(sbM5073n.toString());
        }
    }

    /* JADX INFO: renamed from: K */
    public static int m4802K(int i) {
        return (i & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m4803p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof lw0) {
            return ((lw0) obj).m5195g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x025b  */
    /* JADX WARN: Code duplicated, block: B:121:0x025e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0275  */
    /* JADX WARN: Code duplicated, block: B:125:0x0278  */
    /* JADX WARN: Code duplicated, block: B:162:0x0334  */
    /* JADX WARN: Code duplicated, block: B:177:0x037e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0388  */
    /* JADX WARN: Code duplicated, block: B:183:0x0398  */
    /* JADX INFO: renamed from: w */
    public static km1 m4804w(f42 f42Var, hr1 hr1Var, nd1 nd1Var, mu2 mu2Var, si0 si0Var, ni1 ni1Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        int i22;
        int i23;
        Field fieldM4801F;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldM4801F2;
        int i27;
        Object obj2;
        Field fieldM4801F3;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        String str = f42Var.f3781b;
        int length = str.length();
        int i32 = 55296;
        if (str.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (str.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i35 = iCharAt2 & 8191;
            int i36 = 13;
            while (true) {
                i31 = i34 + 1;
                cCharAt13 = str.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i31;
            }
            iCharAt2 = i35 | (cCharAt13 << i36);
            i34 = i31;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = f6845n;
            i4 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt3 = str.charAt(i34);
            if (iCharAt3 >= 55296) {
                int i38 = iCharAt3 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt8 = str.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i15;
                }
                iCharAt3 = i38 | (cCharAt8 << i39);
                i37 = i15;
            }
            int i40 = i37 + 1;
            int iCharAt4 = str.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt7 = str.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                iCharAt4 = i41 | (cCharAt7 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int iCharAt5 = str.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt6 = str.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                iCharAt5 = i44 | (cCharAt6 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            int iCharAt6 = str.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt5 = str.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                iCharAt6 = i47 | (cCharAt5 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            iCharAt = str.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt4 = str.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            int iCharAt7 = str.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    cCharAt3 = str.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i10;
                }
                iCharAt7 = i53 | (cCharAt3 << i54);
                i52 = i10;
            }
            int i55 = i52 + 1;
            int iCharAt8 = str.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    cCharAt2 = str.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i9;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i9;
            }
            int i58 = i55 + 1;
            int iCharAt9 = str.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i8 = i58 + 1;
                    cCharAt = str.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i8;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i61 = (iCharAt3 * 2) + iCharAt4;
            int i62 = iCharAt7;
            i2 = iCharAt5;
            i3 = i62;
            i4 = iCharAt3;
            i34 = i58;
            iArr = iArr2;
            i5 = iCharAt6;
            i6 = i61;
            i7 = iCharAt9;
        }
        Unsafe unsafe = f6846o;
        Object[] objArr = f42Var.f3782c;
        Class<?> cls = f42Var.f3780a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i63 = i7 + i3;
        int i64 = i63;
        int i65 = i7;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt10 = str.charAt(i34);
            if (iCharAt10 >= i32) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i30 = i70 + 1;
                    cCharAt12 = str.charAt(i70);
                    i16 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i30;
                    length = i16;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i17 = i30;
            } else {
                i16 = length;
                i17 = i68;
            }
            int i72 = i17 + 1;
            int iCharAt11 = str.charAt(i17);
            Object[] objArr3 = objArr;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i73 = iCharAt11 & 8191;
                int i74 = 13;
                while (true) {
                    i29 = i72 + 1;
                    cCharAt11 = str.charAt(i72);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i74;
                    i74 += 13;
                    i72 = i29;
                    c = 55296;
                }
                iCharAt11 = i73 | (cCharAt11 << i74);
                i72 = i29;
            }
            int i75 = iCharAt11 & 255;
            int i76 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int[] iArr4 = iArr3;
            if (i75 >= 51) {
                int i77 = i72 + 1;
                int iCharAt12 = str.charAt(i72);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i78 = iCharAt12 & 8191;
                    int i79 = 13;
                    while (true) {
                        i28 = i77 + 1;
                        cCharAt10 = str.charAt(i77);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i78 |= (cCharAt10 & 8191) << i79;
                        i79 += 13;
                        i77 = i28;
                        c2 = 55296;
                    }
                    iCharAt12 = i78 | (cCharAt10 << i79);
                    i77 = i28;
                }
                int i80 = i75 - 51;
                int i81 = i77;
                if (i80 == 9 || i80 == 17) {
                    i25 = i6 + 1;
                    objArr2[((i67 / 3) * 2) + 1] = objArr3[i6];
                } else {
                    if (i80 == 12 && (li2.m5061b(f42Var.m2982a(), 1) || (iCharAt11 & 2048) != 0)) {
                        i25 = i6 + 1;
                        objArr2[((i67 / 3) * 2) + 1] = objArr3[i6];
                    }
                    i26 = iCharAt12 * 2;
                    obj = objArr3[i26];
                    if (obj instanceof Field) {
                        fieldM4801F2 = (Field) obj;
                    } else {
                        fieldM4801F2 = m4801F(cls, (String) obj);
                        objArr3[i26] = fieldM4801F2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM4801F2);
                    i27 = i26 + 1;
                    obj2 = objArr3[i27];
                    if (obj2 instanceof Field) {
                        fieldM4801F3 = (Field) obj2;
                    } else {
                        fieldM4801F3 = m4801F(cls, (String) obj2);
                        objArr3[i27] = fieldM4801F3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM4801F3);
                    int i82 = i4;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    i23 = iObjectFieldOffset3;
                    i18 = i82;
                    i22 = i6;
                    i20 = i81;
                    i21 = 0;
                    cls = cls;
                }
                i6 = i25;
                i26 = iCharAt12 * 2;
                obj = objArr3[i26];
                if (obj instanceof Field) {
                    fieldM4801F2 = (Field) obj;
                } else {
                    fieldM4801F2 = m4801F(cls, (String) obj);
                    objArr3[i26] = fieldM4801F2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM4801F2);
                i27 = i26 + 1;
                obj2 = objArr3[i27];
                if (obj2 instanceof Field) {
                    fieldM4801F3 = (Field) obj2;
                } else {
                    fieldM4801F3 = m4801F(cls, (String) obj2);
                    objArr3[i27] = fieldM4801F3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldM4801F3);
                int i83 = i4;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                i23 = iObjectFieldOffset5;
                i18 = i83;
                i22 = i6;
                i20 = i81;
                i21 = 0;
                cls = cls;
            } else {
                int i84 = i6 + 1;
                Field fieldM4801F4 = m4801F(cls, (String) objArr3[i6]);
                if (i75 == 9 || i75 == 17) {
                    i18 = i4;
                    objArr2[((i67 / 3) * 2) + 1] = fieldM4801F4.getType();
                } else {
                    if (i75 == 27 || i75 == 49) {
                        i18 = i4;
                        i24 = i6 + 2;
                        objArr2[((i67 / 3) * 2) + 1] = objArr3[i84];
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        i18 = i4;
                        if (f42Var.m2982a() == 1 || (iCharAt11 & 2048) != 0) {
                            i24 = i6 + 2;
                            objArr2[((i67 / 3) * 2) + 1] = objArr3[i84];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4801F4);
                        if ((iCharAt11 & 4096) != 0 || i75 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        } else {
                            int i85 = i72 + 1;
                            int iCharAt13 = str.charAt(i72);
                            if (iCharAt13 >= 55296) {
                                int i86 = iCharAt13 & 8191;
                                int i87 = 13;
                                while (true) {
                                    i20 = i85 + 1;
                                    cCharAt9 = str.charAt(i85);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i86 |= (cCharAt9 & 8191) << i87;
                                    i87 += 13;
                                    i85 = i20;
                                }
                                iCharAt13 = i86 | (cCharAt9 << i87);
                            } else {
                                i20 = i85;
                            }
                            int i88 = (iCharAt13 / 32) + (i18 * 2);
                            Object obj3 = objArr3[i88];
                            if (obj3 instanceof Field) {
                                fieldM4801F = (Field) obj3;
                            } else {
                                fieldM4801F = m4801F(cls, (String) obj3);
                                objArr3[i88] = fieldM4801F;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM4801F);
                            i21 = iCharAt13 % 32;
                        }
                        if (i75 >= 18 || i75 > 49) {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        } else {
                            iArr[i64] = iObjectFieldOffset;
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                            i64++;
                        }
                    } else {
                        if (i75 == 50) {
                            int i89 = i65 + 1;
                            iArr[i65] = i67;
                            int i90 = (i67 / 3) * 2;
                            int i91 = i6 + 2;
                            objArr2[i90] = objArr3[i84];
                            if ((iCharAt11 & 2048) != 0) {
                                i19 = i6 + 3;
                                objArr2[i90 + 1] = objArr3[i91];
                                i18 = i4;
                                i65 = i89;
                            } else {
                                i19 = i91;
                                i65 = i89;
                                i18 = i4;
                            }
                        } else {
                            i18 = i4;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4801F4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        }
                        if (i75 >= 18) {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        } else {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        }
                    }
                    i19 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4801F4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i72;
                        i21 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i72;
                        i21 = 0;
                    }
                    if (i75 >= 18) {
                        i22 = i19;
                        i23 = iObjectFieldOffset;
                    } else {
                        i22 = i19;
                        i23 = iObjectFieldOffset;
                    }
                }
                i19 = i84;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4801F4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i72;
                    i21 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i72;
                    i21 = 0;
                }
                if (i75 >= 18) {
                    i22 = i19;
                    i23 = iObjectFieldOffset;
                } else {
                    i22 = i19;
                    i23 = iObjectFieldOffset;
                }
            }
            int i92 = i67 + 1;
            iArr4[i67] = i76;
            int i93 = i67 + 2;
            String str2 = str;
            iArr4[i92] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | i23;
            i67 += 3;
            iArr4[i93] = (i21 << 20) | iObjectFieldOffset2;
            cls = cls;
            objArr = objArr3;
            str = str2;
            length = i16;
            i4 = i18;
            i34 = i20;
            i32 = 55296;
            i6 = i22;
            iArr3 = iArr4;
        }
        return new km1(iArr3, objArr2, i2, i5, f42Var.f3780a, iArr, i7, i63, hr1Var, nd1Var, mu2Var, si0Var, ni1Var);
    }

    /* JADX INFO: renamed from: x */
    public static long m4805x(int i) {
        return i & 1048575;
    }

    /* JADX INFO: renamed from: y */
    public static int m4806y(Object obj, long j) {
        return ((Integer) zu2.f15743c.m8653h(obj, j)).intValue();
    }

    /* JADX INFO: renamed from: z */
    public static long m4807z(Object obj, long j) {
        return ((Long) zu2.f15743c.m8653h(obj, j)).longValue();
    }

    /* JADX INFO: renamed from: A */
    public final int m4808A(int i) {
        if (i < this.f6849c || i > this.f6850d) {
            return -1;
        }
        int[] iArr = this.f6847a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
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

    /* JADX INFO: renamed from: B */
    public final void m4809B(Object obj, long j, C0250cs c0250cs, od2 od2Var, ri0 ri0Var) throws e81 {
        int iMo1185u;
        this.f6857k.getClass();
        y61 y61VarM5606a = nd1.m5606a(obj, j);
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) c0250cs.f2552e;
        int i = c0250cs.f2549b;
        if ((i & 7) != 3) {
            throw g81.m3283b();
        }
        do {
            lw0 lw0VarMo4822d = od2Var.mo4822d();
            c0250cs.m1842g(lw0VarMo4822d, od2Var, ri0Var);
            od2Var.mo4820b(lw0VarMo4822d);
            ((x02) y61VarM5606a).add(lw0VarMo4822d);
            if (abstractC0081bs.mo1167c() || c0250cs.f2551d != 0) {
                return;
            } else {
                iMo1185u = abstractC0081bs.mo1185u();
            }
        } while (iMo1185u == i);
        c0250cs.f2551d = iMo1185u;
    }

    /* JADX INFO: renamed from: C */
    public final void m4810C(Object obj, int i, C0250cs c0250cs, od2 od2Var, ri0 ri0Var) throws g81 {
        int iMo1185u;
        this.f6857k.getClass();
        y61 y61VarM5606a = nd1.m5606a(obj, i & 1048575);
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) c0250cs.f2552e;
        int i2 = c0250cs.f2549b;
        if ((i2 & 7) != 2) {
            throw g81.m3283b();
        }
        do {
            lw0 lw0VarMo4822d = od2Var.mo4822d();
            c0250cs.m1846i(lw0VarMo4822d, od2Var, ri0Var);
            od2Var.mo4820b(lw0VarMo4822d);
            ((x02) y61VarM5606a).add(lw0VarMo4822d);
            if (abstractC0081bs.mo1167c() || c0250cs.f2551d != 0) {
                return;
            } else {
                iMo1185u = abstractC0081bs.mo1185u();
            }
        } while (iMo1185u == i2);
        c0250cs.f2551d = iMo1185u;
    }

    /* JADX INFO: renamed from: D */
    public final void m4811D(int i, C0250cs c0250cs, Object obj) {
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) c0250cs.f2552e;
        if ((536870912 & i) != 0) {
            c0250cs.m1828W(2);
            zu2.m9274o(obj, i & 1048575, abstractC0081bs.mo1184t());
        } else if (!this.f6852f) {
            zu2.m9274o(obj, i & 1048575, c0250cs.m1854m());
        } else {
            c0250cs.m1828W(2);
            zu2.m9274o(obj, i & 1048575, abstractC0081bs.mo1183s());
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m4812E(int i, C0250cs c0250cs, Object obj) throws e81 {
        boolean z = (536870912 & i) != 0;
        nd1 nd1Var = this.f6857k;
        if (z) {
            nd1Var.getClass();
            c0250cs.m1821P(nd1.m5606a(obj, i & 1048575), true);
        } else {
            nd1Var.getClass();
            c0250cs.m1821P(nd1.m5606a(obj, i & 1048575), false);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m4813G(int i, Object obj) {
        int i2 = this.f6847a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        zu2.m9272m(obj, j, (1 << (i2 >>> 20)) | zu2.f15743c.m8651f(obj, j));
    }

    /* JADX INFO: renamed from: H */
    public final void m4814H(int i, Object obj, int i2) {
        zu2.m9272m(obj, this.f6847a[i2 + 2] & 1048575, i);
    }

    /* JADX INFO: renamed from: I */
    public final void m4815I(Object obj, int i, AbstractC0820s0 abstractC0820s0) {
        f6846o.putObject(obj, m4817L(i) & 1048575, abstractC0820s0);
        m4813G(i, obj);
    }

    /* JADX INFO: renamed from: J */
    public final void m4816J(Object obj, int i, int i2, AbstractC0820s0 abstractC0820s0) {
        f6846o.putObject(obj, m4817L(i2) & 1048575, abstractC0820s0);
        m4814H(i, obj, i2);
    }

    /* JADX INFO: renamed from: L */
    public final int m4817L(int i) {
        return this.f6847a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: M */
    public final void m4818M(Object obj, my0 my0Var) throws IOException {
        int i;
        int i2;
        boolean z;
        km1 km1Var = this;
        int[] iArr = km1Var.f6847a;
        int length = iArr.length;
        Unsafe unsafe = f6846o;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iM4817L = km1Var.m4817L(i5);
            int i7 = iArr[i5];
            int iM4802K = m4802K(iM4817L);
            if (iM4802K <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j = iM4817L & i3;
            switch (iM4802K) {
                case 0:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        double dMo7596d = zu2.f15743c.mo7596d(obj, j);
                        C0397gs c0397gs = (C0397gs) my0Var.f8105b;
                        c0397gs.getClass();
                        c0397gs.m3497t(i7, Double.doubleToRawLongBits(dMo7596d));
                    }
                    break;
                case 1:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        float fMo7597e = zu2.f15743c.mo7597e(obj, j);
                        C0397gs c0397gs2 = (C0397gs) my0Var.f8105b;
                        c0397gs2.getClass();
                        c0397gs2.m3495r(i7, Float.floatToRawIntBits(fMo7597e));
                    }
                    km1Var = this;
                    break;
                case 2:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3481E(i7, unsafe.getLong(obj, j));
                    }
                    km1Var = this;
                    break;
                case 3:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3481E(i7, unsafe.getLong(obj, j));
                    }
                    km1Var = this;
                    break;
                case 4:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3499v(i7, unsafe.getInt(obj, j));
                    }
                    km1Var = this;
                    break;
                case 5:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3497t(i7, unsafe.getLong(obj, j));
                    }
                    km1Var = this;
                    break;
                case 6:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3495r(i7, unsafe.getInt(obj, j));
                    }
                    km1Var = this;
                    break;
                case 7:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3492o(i7, zu2.f15743c.mo7595c(obj, j));
                    }
                    km1Var = this;
                    break;
                case 8:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((C0397gs) my0Var.f8105b).m3503z(i7, (String) object);
                        } else {
                            ((C0397gs) my0Var.f8105b).m3493p(i7, (C0022al) object);
                        }
                    }
                    km1Var = this;
                    break;
                case 9:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3502y(i7, (AbstractC0820s0) unsafe.getObject(obj, j), km1Var.m4831m(i5));
                    }
                    break;
                case 10:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3493p(i7, (C0022al) unsafe.getObject(obj, j));
                    }
                    km1Var = this;
                    break;
                case 11:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3479C(i7, unsafe.getInt(obj, j));
                    }
                    km1Var = this;
                    break;
                case 12:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3499v(i7, unsafe.getInt(obj, j));
                    }
                    km1Var = this;
                    break;
                case 13:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3495r(i7, unsafe.getInt(obj, j));
                    }
                    km1Var = this;
                    break;
                case NativeBridge.STR_DF_PROJECT /* 14 */:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        ((C0397gs) my0Var.f8105b).m3497t(i7, unsafe.getLong(obj, j));
                    }
                    km1Var = this;
                    break;
                case 15:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        int i10 = unsafe.getInt(obj, j);
                        ((C0397gs) my0Var.f8105b).m3479C(i7, (i10 >> 31) ^ (i10 << 1));
                    }
                    km1Var = this;
                    break;
                case 16:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((C0397gs) my0Var.f8105b).m3481E(i7, (j2 >> 63) ^ (j2 << 1));
                    }
                    km1Var = this;
                    break;
                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (km1Var.m4833o(obj, i5, i4, i6, i)) {
                        my0Var.m5492N(i7, unsafe.getObject(obj, j), km1Var.m4831m(i5));
                    }
                    break;
                case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    i4 = i4;
                    sd2.m7251n(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                    i4 = i4;
                    sd2.m7255r(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                    i4 = i4;
                    sd2.m7257t(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                    i4 = i4;
                    sd2.m7263z(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                    i4 = i4;
                    sd2.m7256s(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case 23:
                    i4 = i4;
                    sd2.m7254q(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case 24:
                    i4 = i4;
                    sd2.m7253p(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case 25:
                    i4 = i4;
                    sd2.m7250m(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case 26:
                    i2 = i4;
                    int i11 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = sd2.f11929a;
                    if (list != null && !list.isEmpty()) {
                        my0Var.getClass();
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            ((C0397gs) my0Var.f8105b).m3503z(i11, (String) list.get(i12));
                        }
                    }
                    i4 = i2;
                    break;
                case 27:
                    i2 = i4;
                    int i13 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    od2 od2VarM4831m = km1Var.m4831m(i5);
                    Class cls2 = sd2.f11929a;
                    if (list2 != null && !list2.isEmpty()) {
                        my0Var.getClass();
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ((C0397gs) my0Var.f8105b).m3502y(i13, (AbstractC0820s0) list2.get(i14), od2VarM4831m);
                        }
                    }
                    i4 = i2;
                    break;
                case 28:
                    i2 = i4;
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = sd2.f11929a;
                    if (list3 != null && !list3.isEmpty()) {
                        my0Var.getClass();
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            ((C0397gs) my0Var.f8105b).m3493p(i15, (C0022al) list3.get(i16));
                        }
                    }
                    i4 = i2;
                    break;
                case 29:
                    z = false;
                    sd2.m7262y(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case 30:
                    z = false;
                    sd2.m7252o(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case 31:
                    z = false;
                    sd2.m7258u(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case 32:
                    z = false;
                    sd2.m7259v(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case 33:
                    z = false;
                    sd2.m7260w(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case 34:
                    z = false;
                    sd2.m7261x(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, false);
                    i4 = i4;
                    break;
                case 35:
                    i2 = i4;
                    sd2.m7251n(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 36:
                    i2 = i4;
                    sd2.m7255r(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 37:
                    i2 = i4;
                    sd2.m7257t(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 38:
                    i2 = i4;
                    sd2.m7263z(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 39:
                    i2 = i4;
                    sd2.m7256s(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 40:
                    i2 = i4;
                    sd2.m7254q(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 41:
                    i2 = i4;
                    sd2.m7253p(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 42:
                    i2 = i4;
                    sd2.m7250m(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 43:
                    i2 = i4;
                    sd2.m7262y(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 44:
                    i2 = i4;
                    sd2.m7252o(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 45:
                    i2 = i4;
                    sd2.m7258u(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 46:
                    i2 = i4;
                    sd2.m7259v(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 47:
                    i2 = i4;
                    sd2.m7260w(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 48:
                    i2 = i4;
                    sd2.m7261x(iArr[i5], (List) unsafe.getObject(obj, j), my0Var, true);
                    i4 = i2;
                    break;
                case 49:
                    i2 = i4;
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    od2 od2VarM4831m2 = km1Var.m4831m(i5);
                    Class cls4 = sd2.f11929a;
                    if (list4 != null && !list4.isEmpty()) {
                        my0Var.getClass();
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            my0Var.m5492N(i17, list4.get(i18), od2VarM4831m2);
                        }
                    }
                    i4 = i2;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        int i19 = 2;
                        Object obj2 = km1Var.f6848b[(i5 / 3) * 2];
                        km1Var.f6859m.getClass();
                        s31 s31Var = ((ki1) obj2).f6794a;
                        C0397gs c0397gs3 = (C0397gs) my0Var.f8105b;
                        c0397gs3.getClass();
                        for (Map.Entry entry : ((mi1) object2).entrySet()) {
                            c0397gs3.m3478B(i7, i19);
                            c0397gs3.m3480D(ki1.m4794a(s31Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            qk0.m6777b(c0397gs3, (o33) s31Var.f11801b, 1, key);
                            i19 = 2;
                            qk0.m6777b(c0397gs3, (o33) s31Var.f11802c, 2, value);
                            i4 = i4;
                        }
                    }
                    i2 = i4;
                    i4 = i2;
                    break;
                case 51:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        double dDoubleValue = ((Double) zu2.f15743c.m8653h(obj, j)).doubleValue();
                        C0397gs c0397gs4 = (C0397gs) my0Var.f8105b;
                        c0397gs4.getClass();
                        c0397gs4.m3497t(i7, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        float fFloatValue = ((Float) zu2.f15743c.m8653h(obj, j)).floatValue();
                        C0397gs c0397gs5 = (C0397gs) my0Var.f8105b;
                        c0397gs5.getClass();
                        c0397gs5.m3495r(i7, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3481E(i7, m4807z(obj, j));
                    }
                    break;
                case 54:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3481E(i7, m4807z(obj, j));
                    }
                    break;
                case 55:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3499v(i7, m4806y(obj, j));
                    }
                    break;
                case 56:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3497t(i7, m4807z(obj, j));
                    }
                    break;
                case 57:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3495r(i7, m4806y(obj, j));
                    }
                    break;
                case 58:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3492o(i7, ((Boolean) zu2.f15743c.m8653h(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            ((C0397gs) my0Var.f8105b).m3503z(i7, (String) object3);
                        } else {
                            ((C0397gs) my0Var.f8105b).m3493p(i7, (C0022al) object3);
                        }
                    }
                    break;
                case 60:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3502y(i7, (AbstractC0820s0) unsafe.getObject(obj, j), km1Var.m4831m(i5));
                    }
                    break;
                case 61:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3493p(i7, (C0022al) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3479C(i7, m4806y(obj, j));
                    }
                    break;
                case 63:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3499v(i7, m4806y(obj, j));
                    }
                    break;
                case 64:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3495r(i7, m4806y(obj, j));
                    }
                    break;
                case 65:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        ((C0397gs) my0Var.f8105b).m3497t(i7, m4807z(obj, j));
                    }
                    break;
                case 66:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        int iM4806y = m4806y(obj, j);
                        ((C0397gs) my0Var.f8105b).m3479C(i7, (iM4806y >> 31) ^ (iM4806y << 1));
                    }
                    break;
                case 67:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        long jM4807z = m4807z(obj, j);
                        ((C0397gs) my0Var.f8105b).m3481E(i7, (jM4807z << 1) ^ (jM4807z >> 63));
                    }
                    break;
                case 68:
                    if (km1Var.m4834q(i7, obj, i5)) {
                        my0Var.m5492N(i7, unsafe.getObject(obj, j), km1Var.m4831m(i5));
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
        km1Var.f6858l.getClass();
        ((lw0) obj).unknownFields.m5187d(my0Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // p000.od2
    /* JADX INFO: renamed from: a */
    public final void mo4819a(Object obj, Object obj2) {
        Object obj3;
        if (!m4803p(obj)) {
            p41.m6413m(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f6847a;
            if (i >= iArr.length) {
                sd2.m7248k(this.f6858l, obj, obj2);
                return;
            }
            int iM4817L = m4817L(i);
            long j = 1048575 & iM4817L;
            int i2 = iArr[i];
            switch (m4802K(iM4817L)) {
                case 0:
                    if (!m4832n(i, obj2)) {
                        obj3 = obj;
                    } else {
                        xu2 xu2Var = zu2.f15743c;
                        obj3 = obj;
                        xu2Var.mo7600l(obj3, j, xu2Var.mo7596d(obj2, j));
                        m4813G(i, obj3);
                    }
                    break;
                case 1:
                    if (m4832n(i, obj2)) {
                        xu2 xu2Var2 = zu2.f15743c;
                        xu2Var2.mo7601m(obj, j, xu2Var2.mo7597e(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m4832n(i, obj2)) {
                        zu2.m9273n(obj, j, zu2.f15743c.m8652g(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m4832n(i, obj2)) {
                        zu2.m9273n(obj, j, zu2.f15743c.m8652g(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m4832n(i, obj2)) {
                        zu2.m9272m(obj, j, zu2.f15743c.m8651f(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m4832n(i, obj2)) {
                        zu2.m9273n(obj, j, zu2.f15743c.m8652g(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m4832n(i, obj2)) {
                        zu2.m9272m(obj, j, zu2.f15743c.m8651f(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m4832n(i, obj2)) {
                        xu2 xu2Var3 = zu2.f15743c;
                        xu2Var3.mo7598j(obj, j, xu2Var3.mo7595c(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m4832n(i, obj2)) {
                        zu2.m9274o(obj, j, zu2.f15743c.m8653h(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m4836s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m4832n(i, obj2)) {
                        zu2.m9274o(obj, j, zu2.f15743c.m8653h(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m4832n(i, obj2)) {
                        zu2.m9272m(obj, j, zu2.f15743c.m8651f(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m4832n(i, obj2)) {
                        zu2.m9272m(obj, j, zu2.f15743c.m8651f(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m4832n(i, obj2)) {
                        zu2.m9272m(obj, j, zu2.f15743c.m8651f(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case NativeBridge.STR_DF_PROJECT /* 14 */:
                    if (m4832n(i, obj2)) {
                        zu2.m9273n(obj, j, zu2.f15743c.m8652g(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m4832n(i, obj2)) {
                        zu2.m9272m(obj, j, zu2.f15743c.m8651f(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m4832n(i, obj2)) {
                        zu2.m9273n(obj, j, zu2.f15743c.m8652g(obj2, j));
                        m4813G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    m4836s(i, obj, obj2);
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
                    this.f6857k.getClass();
                    xu2 xu2Var4 = zu2.f15743c;
                    y61 y61VarM8432q = (y61) xu2Var4.m8653h(obj, j);
                    y61 y61Var = (y61) xu2Var4.m8653h(obj2, j);
                    int i3 = ((x02) y61VarM8432q).f14190c;
                    int i4 = ((x02) y61Var).f14190c;
                    if (i3 > 0 && i4 > 0) {
                        if (!((x02) y61VarM8432q).f14188a) {
                            y61VarM8432q = ((x02) y61VarM8432q).m8432q(i4 + i3);
                        }
                        ((x02) y61VarM8432q).addAll(y61Var);
                    }
                    if (i3 > 0) {
                        y61Var = y61VarM8432q;
                    }
                    zu2.m9274o(obj, j, y61Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = sd2.f11929a;
                    xu2 xu2Var5 = zu2.f15743c;
                    Object objM8653h = xu2Var5.m8653h(obj, j);
                    Object objM8653h2 = xu2Var5.m8653h(obj2, j);
                    this.f6859m.getClass();
                    zu2.m9274o(obj, j, ni1.m5628a(objM8653h, objM8653h2));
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
                    if (m4834q(i2, obj2, i)) {
                        zu2.m9274o(obj, j, zu2.f15743c.m8653h(obj2, j));
                        m4814H(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m4837t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m4834q(i2, obj2, i)) {
                        zu2.m9274o(obj, j, zu2.f15743c.m8653h(obj2, j));
                        m4814H(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m4837t(i, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    @Override // p000.od2
    /* JADX INFO: renamed from: b */
    public final void mo4820b(Object obj) {
        if (m4803p(obj)) {
            if (obj instanceof lw0) {
                lw0 lw0Var = (lw0) obj;
                lw0Var.m5198k(Integer.MAX_VALUE);
                lw0Var.memoizedHashCode = 0;
                lw0Var.m5196h();
            }
            int[] iArr = this.f6847a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iM4817L = m4817L(i);
                long j = 1048575 & iM4817L;
                int iM4802K = m4802K(iM4817L);
                if (iM4802K != 9) {
                    if (iM4802K != 60 && iM4802K != 68) {
                        switch (iM4802K) {
                            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                                if (m4832n(i, obj)) {
                                    m4831m(i).mo4820b(f6846o.getObject(obj, j));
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
                                this.f6857k.getClass();
                                x02 x02Var = (x02) ((y61) zu2.f15743c.m8653h(obj, j));
                                if (x02Var.f14188a) {
                                    x02Var.f14188a = false;
                                }
                                break;
                            case 50:
                                Unsafe unsafe = f6846o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f6859m.getClass();
                                    ((mi1) object).f7815a = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (m4834q(iArr[i], obj, i)) {
                        m4831m(i).mo4820b(f6846o.getObject(obj, j));
                    }
                } else if (m4832n(i, obj)) {
                    m4831m(i).mo4820b(f6846o.getObject(obj, j));
                }
            }
            this.f6858l.getClass();
            lu2 lu2Var = ((lw0) obj).unknownFields;
            if (lu2Var.f7466e) {
                lu2Var.f7466e = false;
            }
        }
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: c */
    public final boolean mo4821c(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.f6854h) {
            int i6 = this.f6853g[i5];
            int[] iArr = this.f6847a;
            int i7 = iArr[i6];
            int iM4817L = m4817L(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = f6846o.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                int i11 = i4;
                i = i3;
                i2 = i11;
            }
            if ((268435456 & iM4817L) == 0 || m4833o(obj, i6, i, i2, i10)) {
                int iM4802K = m4802K(iM4817L);
                if (iM4802K == 9 || iM4802K == 17) {
                    if (m4833o(obj, i6, i, i2, i10)) {
                        if (!m4831m(i6).mo4821c(zu2.f15743c.m8653h(obj, iM4817L & 1048575))) {
                        }
                    } else {
                        continue;
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                } else {
                    if (iM4802K != 27) {
                        if (iM4802K == 60 || iM4802K == 68) {
                            if (m4834q(i7, obj, i6)) {
                                if (!m4831m(i6).mo4821c(zu2.f15743c.m8653h(obj, iM4817L & 1048575))) {
                                }
                            } else {
                                continue;
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        } else if (iM4802K != 49) {
                            if (iM4802K != 50) {
                                continue;
                            } else {
                                Object objM8653h = zu2.f15743c.m8653h(obj, iM4817L & 1048575);
                                this.f6859m.getClass();
                                mi1 mi1Var = (mi1) objM8653h;
                                if (mi1Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((o33) ((ki1) this.f6848b[(i6 / 3) * 2]).f6794a.f11802c).f8835a != q33.f10661o) {
                                        continue;
                                    } else {
                                        od2 od2VarM7854a = null;
                                        for (Object obj2 : mi1Var.values()) {
                                            if (od2VarM7854a == null) {
                                                od2VarM7854a = v02.f13073c.m7854a(obj2.getClass());
                                            }
                                            if (!od2VarM7854a.mo4821c(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) zu2.f15743c.m8653h(obj, iM4817L & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        od2 od2VarM4831m = m4831m(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (od2VarM4831m.mo4821c(list.get(i12))) {
                            }
                        }
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: d */
    public final lw0 mo4822d() {
        this.f6856j.getClass();
        return ((lw0) this.f6851e).m5197i();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.od2
    /* JADX INFO: renamed from: e */
    public final int mo4823e(lw0 lw0Var) {
        int i;
        int iM105b;
        int i2;
        int[] iArr = this.f6847a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iM4817L = m4817L(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iM4817L;
            int i6 = 1237;
            int iHashCode = 37;
            switch (m4802K(iM4817L)) {
                case 0:
                    i = i3 * 53;
                    iM105b = a71.m105b(Double.doubleToLongBits(zu2.f15743c.mo7596d(lw0Var, j)));
                    i3 = iM105b + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iM105b = Float.floatToIntBits(zu2.f15743c.mo7597e(lw0Var, j));
                    i3 = iM105b + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iM105b = a71.m105b(zu2.f15743c.m8652g(lw0Var, j));
                    i3 = iM105b + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iM105b = a71.m105b(zu2.f15743c.m8652g(lw0Var, j));
                    i3 = iM105b + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iM105b = zu2.f15743c.m8651f(lw0Var, j);
                    i3 = iM105b + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iM105b = a71.m105b(zu2.f15743c.m8652g(lw0Var, j));
                    i3 = iM105b + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iM105b = zu2.f15743c.m8651f(lw0Var, j);
                    i3 = iM105b + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zMo7595c = zu2.f15743c.mo7595c(lw0Var, j);
                    Charset charset = a71.f92a;
                    if (zMo7595c) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iM105b = ((String) zu2.f15743c.m8653h(lw0Var, j)).hashCode();
                    i3 = iM105b + i;
                    break;
                case 9:
                    Object objM8653h = zu2.f15743c.m8653h(lw0Var, j);
                    if (objM8653h != null) {
                        iHashCode = objM8653h.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iM105b = zu2.f15743c.m8653h(lw0Var, j).hashCode();
                    i3 = iM105b + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iM105b = zu2.f15743c.m8651f(lw0Var, j);
                    i3 = iM105b + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iM105b = zu2.f15743c.m8651f(lw0Var, j);
                    i3 = iM105b + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iM105b = zu2.f15743c.m8651f(lw0Var, j);
                    i3 = iM105b + i;
                    break;
                case NativeBridge.STR_DF_PROJECT /* 14 */:
                    i = i3 * 53;
                    iM105b = a71.m105b(zu2.f15743c.m8652g(lw0Var, j));
                    i3 = iM105b + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iM105b = zu2.f15743c.m8651f(lw0Var, j);
                    i3 = iM105b + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iM105b = a71.m105b(zu2.f15743c.m8652g(lw0Var, j));
                    i3 = iM105b + i;
                    break;
                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    Object objM8653h2 = zu2.f15743c.m8653h(lw0Var, j);
                    if (objM8653h2 != null) {
                        iHashCode = objM8653h2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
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
                    i = i3 * 53;
                    iM105b = zu2.f15743c.m8653h(lw0Var, j).hashCode();
                    i3 = iM105b + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iM105b = zu2.f15743c.m8653h(lw0Var, j).hashCode();
                    i3 = iM105b + i;
                    break;
                case 51:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = a71.m105b(Double.doubleToLongBits(((Double) zu2.f15743c.m8653h(lw0Var, j)).doubleValue()));
                        i3 = iM105b + i;
                    }
                    break;
                case 52:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = Float.floatToIntBits(((Float) zu2.f15743c.m8653h(lw0Var, j)).floatValue());
                        i3 = iM105b + i;
                    }
                    break;
                case 53:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = a71.m105b(m4807z(lw0Var, j));
                        i3 = iM105b + i;
                    }
                    break;
                case 54:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = a71.m105b(m4807z(lw0Var, j));
                        i3 = iM105b + i;
                    }
                    break;
                case 55:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = m4806y(lw0Var, j);
                        i3 = iM105b + i;
                    }
                    break;
                case 56:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = a71.m105b(m4807z(lw0Var, j));
                        i3 = iM105b + i;
                    }
                    break;
                case 57:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = m4806y(lw0Var, j);
                        i3 = iM105b + i;
                    }
                    break;
                case 58:
                    if (m4834q(i5, lw0Var, i4)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) zu2.f15743c.m8653h(lw0Var, j)).booleanValue();
                        Charset charset2 = a71.f92a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = ((String) zu2.f15743c.m8653h(lw0Var, j)).hashCode();
                        i3 = iM105b + i;
                    }
                    break;
                case 60:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = zu2.f15743c.m8653h(lw0Var, j).hashCode();
                        i3 = iM105b + i;
                    }
                    break;
                case 61:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = zu2.f15743c.m8653h(lw0Var, j).hashCode();
                        i3 = iM105b + i;
                    }
                    break;
                case 62:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = m4806y(lw0Var, j);
                        i3 = iM105b + i;
                    }
                    break;
                case 63:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = m4806y(lw0Var, j);
                        i3 = iM105b + i;
                    }
                    break;
                case 64:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = m4806y(lw0Var, j);
                        i3 = iM105b + i;
                    }
                    break;
                case 65:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = a71.m105b(m4807z(lw0Var, j));
                        i3 = iM105b + i;
                    }
                    break;
                case 66:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = m4806y(lw0Var, j);
                        i3 = iM105b + i;
                    }
                    break;
                case 67:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = a71.m105b(m4807z(lw0Var, j));
                        i3 = iM105b + i;
                    }
                    break;
                case 68:
                    if (m4834q(i5, lw0Var, i4)) {
                        i = i3 * 53;
                        iM105b = zu2.f15743c.m8653h(lw0Var, j).hashCode();
                        i3 = iM105b + i;
                    }
                    break;
            }
        }
        this.f6858l.getClass();
        return lw0Var.unknownFields.hashCode() + (i3 * 53);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // p000.od2
    /* JADX INFO: renamed from: f */
    public final void mo4824f(java.lang.Object r19, p000.C0250cs r20, p000.ri0 r21) {
        /*
            Method dump skipped, instruction units count: 1922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.km1.mo4824f(java.lang.Object, cs, ri0):void");
    }

    /* JADX WARN: Code duplicated, block: B:144:0x038c  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cd  */
    @Override // p000.od2
    /* JADX INFO: renamed from: g */
    public final int mo4825g(lw0 lw0Var) {
        int i;
        int iM3474h;
        int iM3474h2;
        int iM3474h3;
        int iM3476j;
        int iM3474h4;
        int iM3476j2;
        int iM3474h5;
        int iM3474h6;
        int iM3472f;
        int iM3474h7;
        int iMo5193a;
        int iM7240c;
        int iM3474h8;
        int size;
        int iM7246i;
        int iM3474h9;
        int iM3474h10;
        int size2;
        int iM3474h11;
        int iM3475i;
        int iM3476j3;
        int iMo5193a2;
        int iM3474h12;
        int iM3475i2;
        km1 km1Var = this;
        lw0 lw0Var2 = lw0Var;
        Unsafe unsafe = f6846o;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int iM3472f2 = 0;
        while (true) {
            int[] iArr = km1Var.f6847a;
            if (i3 >= iArr.length) {
                km1Var.f6858l.getClass();
                return lw0Var2.unknownFields.m5185b() + iM3472f2;
            }
            int iM4817L = km1Var.m4817L(i3);
            int iM4802K = m4802K(iM4817L);
            int i5 = iArr[i3];
            int i6 = iArr[i3 + 2];
            int i7 = i6 & 1048575;
            if (iM4802K <= 17) {
                if (i7 != i2) {
                    i4 = i7 == 1048575 ? 0 : unsafe.getInt(lw0Var2, i7);
                    i2 = i7;
                }
                i = 1 << (i6 >>> 20);
            } else {
                i = 0;
            }
            long j = iM4817L & 1048575;
            if (iM4802K >= tk0.f12424b.f12428a) {
                int i8 = tk0.f12425c.f12428a;
            }
            switch (iM4802K) {
                case 0:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        iM3474h = C0397gs.m3474h(i5);
                        iM7240c = iM3474h + 8;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 1:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        iM3474h2 = C0397gs.m3474h(i5);
                        iM3474h6 = iM3474h2 + 4;
                        iM3472f2 += iM3474h6;
                    }
                    km1Var = this;
                    lw0Var2 = lw0Var;
                    break;
                case 2:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        long j2 = unsafe.getLong(lw0Var2, j);
                        iM3474h3 = C0397gs.m3474h(i5);
                        iM3476j = C0397gs.m3476j(j2);
                        iM3472f2 += iM3476j + iM3474h3;
                    }
                    km1Var = this;
                    break;
                case 3:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        long j3 = unsafe.getLong(lw0Var2, j);
                        iM3474h3 = C0397gs.m3474h(i5);
                        iM3476j = C0397gs.m3476j(j3);
                        iM3472f2 += iM3476j + iM3474h3;
                    }
                    km1Var = this;
                    break;
                case 4:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        int i9 = unsafe.getInt(lw0Var2, j);
                        iM3474h4 = C0397gs.m3474h(i5);
                        iM3476j2 = C0397gs.m3476j(i9);
                        iM3472f = iM3476j2 + iM3474h4;
                        iM3472f2 += iM3472f;
                    }
                    km1Var = this;
                    break;
                case 5:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        iM3474h5 = C0397gs.m3474h(i5);
                        iM3474h6 = iM3474h5 + 8;
                        iM3472f2 += iM3474h6;
                    }
                    km1Var = this;
                    lw0Var2 = lw0Var;
                    break;
                case 6:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        iM3474h2 = C0397gs.m3474h(i5);
                        iM3474h6 = iM3474h2 + 4;
                        iM3472f2 += iM3474h6;
                    }
                    km1Var = this;
                    lw0Var2 = lw0Var;
                    break;
                case 7:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        iM3474h6 = C0397gs.m3474h(i5) + 1;
                        iM3472f2 += iM3474h6;
                    }
                    km1Var = this;
                    lw0Var2 = lw0Var;
                    break;
                case 8:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        Object object = unsafe.getObject(lw0Var2, j);
                        iM3472f2 = (object instanceof C0022al ? C0397gs.m3472f(i5, (C0022al) object) : C0397gs.m3473g((String) object) + C0397gs.m3474h(i5)) + iM3472f2;
                    }
                    km1Var = this;
                    break;
                case 9:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        Object object2 = unsafe.getObject(lw0Var2, j);
                        od2 od2VarM4831m = km1Var.m4831m(i3);
                        Class cls = sd2.f11929a;
                        int iM3474h13 = C0397gs.m3474h(i5);
                        int iMo5193a3 = ((AbstractC0820s0) object2).mo5193a(od2VarM4831m);
                        iM3472f2 += C0397gs.m3475i(iMo5193a3) + iMo5193a3 + iM3474h13;
                    }
                    break;
                case 10:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        iM3472f = C0397gs.m3472f(i5, (C0022al) unsafe.getObject(lw0Var2, j));
                        iM3472f2 += iM3472f;
                    }
                    km1Var = this;
                    break;
                case 11:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        int i10 = unsafe.getInt(lw0Var2, j);
                        iM3474h4 = C0397gs.m3474h(i5);
                        iM3476j2 = C0397gs.m3475i(i10);
                        iM3472f = iM3476j2 + iM3474h4;
                        iM3472f2 += iM3472f;
                    }
                    km1Var = this;
                    break;
                case 12:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        int i11 = unsafe.getInt(lw0Var2, j);
                        iM3474h4 = C0397gs.m3474h(i5);
                        iM3476j2 = C0397gs.m3476j(i11);
                        iM3472f = iM3476j2 + iM3474h4;
                        iM3472f2 += iM3472f;
                    }
                    km1Var = this;
                    break;
                case 13:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        iM3474h2 = C0397gs.m3474h(i5);
                        iM3474h6 = iM3474h2 + 4;
                        iM3472f2 += iM3474h6;
                    }
                    km1Var = this;
                    lw0Var2 = lw0Var;
                    break;
                case NativeBridge.STR_DF_PROJECT /* 14 */:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        iM3474h5 = C0397gs.m3474h(i5);
                        iM3474h6 = iM3474h5 + 8;
                        iM3472f2 += iM3474h6;
                    }
                    km1Var = this;
                    lw0Var2 = lw0Var;
                    break;
                case 15:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        int i12 = unsafe.getInt(lw0Var2, j);
                        iM3474h4 = C0397gs.m3474h(i5);
                        iM3476j2 = C0397gs.m3475i((i12 >> 31) ^ (i12 << 1));
                        iM3472f = iM3476j2 + iM3474h4;
                        iM3472f2 += iM3472f;
                    }
                    km1Var = this;
                    break;
                case 16:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        long j4 = unsafe.getLong(lw0Var2, j);
                        iM3474h3 = C0397gs.m3474h(i5);
                        iM3476j = C0397gs.m3476j((j4 << 1) ^ (j4 >> 63));
                        iM3472f2 += iM3476j + iM3474h3;
                    }
                    km1Var = this;
                    break;
                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (km1Var.m4833o(lw0Var2, i3, i2, i4, i)) {
                        AbstractC0820s0 abstractC0820s0 = (AbstractC0820s0) unsafe.getObject(lw0Var2, j);
                        od2 od2VarM4831m2 = km1Var.m4831m(i3);
                        iM3474h7 = C0397gs.m3474h(i5) * 2;
                        iMo5193a = abstractC0820s0.mo5193a(od2VarM4831m2);
                        iM7240c = iMo5193a + iM3474h7;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    iM7240c = sd2.m7240c(i5, (List) unsafe.getObject(lw0Var2, j));
                    iM3472f2 += iM7240c;
                    break;
                case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                    iM7240c = sd2.m7239b(i5, (List) unsafe.getObject(lw0Var2, j));
                    iM3472f2 += iM7240c;
                    break;
                case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                    List list = (List) unsafe.getObject(lw0Var2, j);
                    Class cls2 = sd2.f11929a;
                    if (list.size() == 0) {
                        iM3474h8 = 0;
                    } else {
                        iM3474h8 = (C0397gs.m3474h(i5) * list.size()) + sd2.m7242e(list);
                    }
                    iM3472f2 += iM3474h8;
                    break;
                case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                    List list2 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls3 = sd2.f11929a;
                    size = list2.size();
                    if (size == 0) {
                        iM3474h8 = 0;
                    } else {
                        iM7246i = sd2.m7246i(list2);
                        iM3474h9 = C0397gs.m3474h(i5);
                        iM3474h8 = (iM3474h9 * size) + iM7246i;
                    }
                    iM3472f2 += iM3474h8;
                    break;
                case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                    List list3 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls4 = sd2.f11929a;
                    size = list3.size();
                    if (size == 0) {
                        iM3474h8 = 0;
                    } else {
                        iM7246i = sd2.m7241d(list3);
                        iM3474h9 = C0397gs.m3474h(i5);
                        iM3474h8 = (iM3474h9 * size) + iM7246i;
                    }
                    iM3472f2 += iM3474h8;
                    break;
                case 23:
                    iM7240c = sd2.m7240c(i5, (List) unsafe.getObject(lw0Var2, j));
                    iM3472f2 += iM7240c;
                    break;
                case 24:
                    iM7240c = sd2.m7239b(i5, (List) unsafe.getObject(lw0Var2, j));
                    iM3472f2 += iM7240c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls5 = sd2.f11929a;
                    int size3 = list4.size();
                    iM3472f2 += size3 == 0 ? 0 : (C0397gs.m3474h(i5) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls6 = sd2.f11929a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iM3474h8 = 0;
                    } else {
                        iM3474h8 = C0397gs.m3474h(i5) * size4;
                        for (int i13 = 0; i13 < size4; i13++) {
                            Object obj = list5.get(i13);
                            if (obj instanceof C0022al) {
                                int size5 = ((C0022al) obj).size();
                                iM3474h8 = C0397gs.m3475i(size5) + size5 + iM3474h8;
                            } else {
                                iM3474h8 = C0397gs.m3473g((String) obj) + iM3474h8;
                            }
                        }
                    }
                    iM3472f2 += iM3474h8;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(lw0Var2, j);
                    od2 od2VarM4831m3 = km1Var.m4831m(i3);
                    Class cls7 = sd2.f11929a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iM3474h10 = 0;
                    } else {
                        iM3474h10 = C0397gs.m3474h(i5) * size6;
                        for (int i14 = 0; i14 < size6; i14++) {
                            int iMo5193a4 = ((AbstractC0820s0) list6.get(i14)).mo5193a(od2VarM4831m3);
                            iM3474h10 += C0397gs.m3475i(iMo5193a4) + iMo5193a4;
                        }
                    }
                    iM3472f2 += iM3474h10;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls8 = sd2.f11929a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iM3474h8 = 0;
                    } else {
                        iM3474h8 = C0397gs.m3474h(i5) * size7;
                        for (int i15 = 0; i15 < list7.size(); i15++) {
                            int size8 = ((C0022al) list7.get(i15)).size();
                            iM3474h8 += C0397gs.m3475i(size8) + size8;
                        }
                    }
                    iM3472f2 += iM3474h8;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls9 = sd2.f11929a;
                    size = list8.size();
                    if (size == 0) {
                        iM3474h8 = 0;
                    } else {
                        iM7246i = sd2.m7245h(list8);
                        iM3474h9 = C0397gs.m3474h(i5);
                        iM3474h8 = (iM3474h9 * size) + iM7246i;
                    }
                    iM3472f2 += iM3474h8;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls10 = sd2.f11929a;
                    size = list9.size();
                    if (size == 0) {
                        iM3474h8 = 0;
                    } else {
                        iM7246i = sd2.m7238a(list9);
                        iM3474h9 = C0397gs.m3474h(i5);
                        iM3474h8 = (iM3474h9 * size) + iM7246i;
                    }
                    iM3472f2 += iM3474h8;
                    break;
                case 31:
                    iM7240c = sd2.m7239b(i5, (List) unsafe.getObject(lw0Var2, j));
                    iM3472f2 += iM7240c;
                    break;
                case 32:
                    iM7240c = sd2.m7240c(i5, (List) unsafe.getObject(lw0Var2, j));
                    iM3472f2 += iM7240c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls11 = sd2.f11929a;
                    size = list10.size();
                    if (size == 0) {
                        iM3474h8 = 0;
                    } else {
                        iM7246i = sd2.m7243f(list10);
                        iM3474h9 = C0397gs.m3474h(i5);
                        iM3474h8 = (iM3474h9 * size) + iM7246i;
                    }
                    iM3472f2 += iM3474h8;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls12 = sd2.f11929a;
                    size = list11.size();
                    if (size == 0) {
                        iM3474h8 = 0;
                    } else {
                        iM7246i = sd2.m7244g(list11);
                        iM3474h9 = C0397gs.m3474h(i5);
                        iM3474h8 = (iM3474h9 * size) + iM7246i;
                    }
                    iM3472f2 += iM3474h8;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls13 = sd2.f11929a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls14 = sd2.f11929a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 37:
                    size2 = sd2.m7242e((List) unsafe.getObject(lw0Var2, j));
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 38:
                    size2 = sd2.m7246i((List) unsafe.getObject(lw0Var2, j));
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 39:
                    size2 = sd2.m7241d((List) unsafe.getObject(lw0Var2, j));
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls15 = sd2.f11929a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls16 = sd2.f11929a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls17 = sd2.f11929a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 43:
                    size2 = sd2.m7245h((List) unsafe.getObject(lw0Var2, j));
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 44:
                    size2 = sd2.m7238a((List) unsafe.getObject(lw0Var2, j));
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls18 = sd2.f11929a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(lw0Var2, j);
                    Class cls19 = sd2.f11929a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 47:
                    size2 = sd2.m7243f((List) unsafe.getObject(lw0Var2, j));
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 48:
                    size2 = sd2.m7244g((List) unsafe.getObject(lw0Var2, j));
                    if (size2 > 0) {
                        iM3474h11 = C0397gs.m3474h(i5);
                        iM3475i = C0397gs.m3475i(size2);
                        iM3476j3 = iM3475i + iM3474h11;
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(lw0Var2, j);
                    od2 od2VarM4831m4 = km1Var.m4831m(i3);
                    Class cls20 = sd2.f11929a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        iMo5193a2 = 0;
                    } else {
                        iMo5193a2 = 0;
                        for (int i16 = 0; i16 < size9; i16++) {
                            iMo5193a2 += ((AbstractC0820s0) list19.get(i16)).mo5193a(od2VarM4831m4) + (C0397gs.m3474h(i5) * 2);
                        }
                    }
                    iM3472f2 += iMo5193a2;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(lw0Var2, j);
                    Object obj2 = km1Var.f6848b[(i3 / 3) * 2];
                    km1Var.f6859m.getClass();
                    mi1 mi1Var = (mi1) object3;
                    ki1 ki1Var = (ki1) obj2;
                    if (mi1Var.isEmpty()) {
                        iM3474h10 = 0;
                    } else {
                        iM3474h10 = 0;
                        for (Map.Entry entry : mi1Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            ki1Var.getClass();
                            int iM3474h14 = C0397gs.m3474h(i5);
                            int iM4794a = ki1.m4794a(ki1Var.f6794a, key, value);
                            iM3474h10 += C0397gs.m3475i(iM4794a) + iM4794a + iM3474h14;
                        }
                    }
                    iM3472f2 += iM3474h10;
                    break;
                case 51:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        iM3474h = C0397gs.m3474h(i5);
                        iM7240c = iM3474h + 8;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 52:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        iM3474h12 = C0397gs.m3474h(i5);
                        iM7240c = iM3474h12 + 4;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 53:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        long jM4807z = m4807z(lw0Var2, j);
                        size2 = C0397gs.m3474h(i5);
                        iM3476j3 = C0397gs.m3476j(jM4807z);
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 54:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        long jM4807z2 = m4807z(lw0Var2, j);
                        size2 = C0397gs.m3474h(i5);
                        iM3476j3 = C0397gs.m3476j(jM4807z2);
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 55:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        int iM4806y = m4806y(lw0Var2, j);
                        iM3474h7 = C0397gs.m3474h(i5);
                        iMo5193a = C0397gs.m3476j(iM4806y);
                        iM7240c = iMo5193a + iM3474h7;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 56:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        iM3474h = C0397gs.m3474h(i5);
                        iM7240c = iM3474h + 8;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 57:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        iM3474h12 = C0397gs.m3474h(i5);
                        iM7240c = iM3474h12 + 4;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 58:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        iM7240c = C0397gs.m3474h(i5) + 1;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 59:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        Object object4 = unsafe.getObject(lw0Var2, j);
                        iM3472f2 = (object4 instanceof C0022al ? C0397gs.m3472f(i5, (C0022al) object4) : C0397gs.m3473g((String) object4) + C0397gs.m3474h(i5)) + iM3472f2;
                    }
                    break;
                case 60:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        Object object5 = unsafe.getObject(lw0Var2, j);
                        od2 od2VarM4831m5 = km1Var.m4831m(i3);
                        Class cls21 = sd2.f11929a;
                        int iM3474h15 = C0397gs.m3474h(i5);
                        int iMo5193a5 = ((AbstractC0820s0) object5).mo5193a(od2VarM4831m5);
                        iM3475i2 = C0397gs.m3475i(iMo5193a5) + iMo5193a5 + iM3474h15;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 61:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        iM7240c = C0397gs.m3472f(i5, (C0022al) unsafe.getObject(lw0Var2, j));
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 62:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        int iM4806y2 = m4806y(lw0Var2, j);
                        iM3474h7 = C0397gs.m3474h(i5);
                        iMo5193a = C0397gs.m3475i(iM4806y2);
                        iM7240c = iMo5193a + iM3474h7;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 63:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        int iM4806y3 = m4806y(lw0Var2, j);
                        iM3474h7 = C0397gs.m3474h(i5);
                        iMo5193a = C0397gs.m3476j(iM4806y3);
                        iM7240c = iMo5193a + iM3474h7;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 64:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        iM3474h12 = C0397gs.m3474h(i5);
                        iM7240c = iM3474h12 + 4;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 65:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        iM3474h = C0397gs.m3474h(i5);
                        iM7240c = iM3474h + 8;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 66:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        int iM4806y4 = m4806y(lw0Var2, j);
                        iM3474h7 = C0397gs.m3474h(i5);
                        iMo5193a = C0397gs.m3475i((iM4806y4 >> 31) ^ (iM4806y4 << 1));
                        iM7240c = iMo5193a + iM3474h7;
                        iM3472f2 += iM7240c;
                    }
                    break;
                case 67:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        long jM4807z3 = m4807z(lw0Var2, j);
                        size2 = C0397gs.m3474h(i5);
                        iM3476j3 = C0397gs.m3476j((jM4807z3 << 1) ^ (jM4807z3 >> 63));
                        iM3475i2 = iM3476j3 + size2;
                        iM3472f2 += iM3475i2;
                    }
                    break;
                case 68:
                    if (km1Var.m4834q(i5, lw0Var2, i3)) {
                        iM7240c = ((AbstractC0820s0) unsafe.getObject(lw0Var2, j)).mo5193a(km1Var.m4831m(i3)) + (C0397gs.m3474h(i5) * 2);
                        iM3472f2 += iM7240c;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // p000.od2
    /* JADX INFO: renamed from: h */
    public final boolean mo4826h(lw0 lw0Var, lw0 lw0Var2) {
        int[] iArr = this.f6847a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zM7249l = true;
            if (i < length) {
                int iM4817L = m4817L(i);
                long j = iM4817L & 1048575;
                switch (m4802K(iM4817L)) {
                    case 0:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var = zu2.f15743c;
                            if (Double.doubleToLongBits(xu2Var.mo7596d(lw0Var, j)) != Double.doubleToLongBits(xu2Var.mo7596d(lw0Var2, j))) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 1:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var2 = zu2.f15743c;
                            if (Float.floatToIntBits(xu2Var2.mo7597e(lw0Var, j)) != Float.floatToIntBits(xu2Var2.mo7597e(lw0Var2, j))) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 2:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var3 = zu2.f15743c;
                            if (xu2Var3.m8652g(lw0Var, j) != xu2Var3.m8652g(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 3:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var4 = zu2.f15743c;
                            if (xu2Var4.m8652g(lw0Var, j) != xu2Var4.m8652g(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 4:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var5 = zu2.f15743c;
                            if (xu2Var5.m8651f(lw0Var, j) != xu2Var5.m8651f(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 5:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var6 = zu2.f15743c;
                            if (xu2Var6.m8652g(lw0Var, j) != xu2Var6.m8652g(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 6:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var7 = zu2.f15743c;
                            if (xu2Var7.m8651f(lw0Var, j) != xu2Var7.m8651f(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 7:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var8 = zu2.f15743c;
                            if (xu2Var8.mo7595c(lw0Var, j) != xu2Var8.mo7595c(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 8:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var9 = zu2.f15743c;
                            if (!sd2.m7249l(xu2Var9.m8653h(lw0Var, j), xu2Var9.m8653h(lw0Var2, j))) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 9:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var10 = zu2.f15743c;
                            if (!sd2.m7249l(xu2Var10.m8653h(lw0Var, j), xu2Var10.m8653h(lw0Var2, j))) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 10:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var11 = zu2.f15743c;
                            if (!sd2.m7249l(xu2Var11.m8653h(lw0Var, j), xu2Var11.m8653h(lw0Var2, j))) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 11:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var12 = zu2.f15743c;
                            if (xu2Var12.m8651f(lw0Var, j) != xu2Var12.m8651f(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 12:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var13 = zu2.f15743c;
                            if (xu2Var13.m8651f(lw0Var, j) != xu2Var13.m8651f(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 13:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var14 = zu2.f15743c;
                            if (xu2Var14.m8651f(lw0Var, j) != xu2Var14.m8651f(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var15 = zu2.f15743c;
                            if (xu2Var15.m8652g(lw0Var, j) != xu2Var15.m8652g(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 15:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var16 = zu2.f15743c;
                            if (xu2Var16.m8651f(lw0Var, j) != xu2Var16.m8651f(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case 16:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var17 = zu2.f15743c;
                            if (xu2Var17.m8652g(lw0Var, j) != xu2Var17.m8652g(lw0Var2, j)) {
                                zM7249l = false;
                            }
                        }
                        break;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        if (!m4828j(lw0Var, lw0Var2, i)) {
                            zM7249l = false;
                        } else {
                            xu2 xu2Var18 = zu2.f15743c;
                            if (!sd2.m7249l(xu2Var18.m8653h(lw0Var, j), xu2Var18.m8653h(lw0Var2, j))) {
                                zM7249l = false;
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
                        xu2 xu2Var19 = zu2.f15743c;
                        zM7249l = sd2.m7249l(xu2Var19.m8653h(lw0Var, j), xu2Var19.m8653h(lw0Var2, j));
                        break;
                    case 50:
                        xu2 xu2Var20 = zu2.f15743c;
                        zM7249l = sd2.m7249l(xu2Var20.m8653h(lw0Var, j), xu2Var20.m8653h(lw0Var2, j));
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
                        xu2 xu2Var21 = zu2.f15743c;
                        if (xu2Var21.m8651f(lw0Var, j2) != xu2Var21.m8651f(lw0Var2, j2) || !sd2.m7249l(xu2Var21.m8653h(lw0Var, j), xu2Var21.m8653h(lw0Var2, j))) {
                            zM7249l = false;
                        }
                        break;
                }
                if (zM7249l) {
                    i += 3;
                }
            } else {
                this.f6858l.getClass();
                if (lw0Var.unknownFields.equals(lw0Var2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.od2
    /* JADX INFO: renamed from: i */
    public final void mo4827i(Object obj, my0 my0Var) throws IOException {
        my0Var.getClass();
        m4818M(obj, my0Var);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m4828j(lw0 lw0Var, lw0 lw0Var2, int i) {
        return m4832n(i, lw0Var) == m4832n(i, lw0Var2);
    }

    /* JADX INFO: renamed from: k */
    public final void m4829k(int i, Object obj, Object obj2) {
        int i2 = this.f6847a[i];
        if (zu2.f15743c.m8653h(obj, m4817L(i) & 1048575) == null) {
            return;
        }
        m4830l(i);
    }

    /* JADX INFO: renamed from: l */
    public final void m4830l(int i) {
        if (this.f6848b[((i / 3) * 2) + 1] == null) {
            return;
        }
        qm0.m6792b();
    }

    /* JADX INFO: renamed from: m */
    public final od2 m4831m(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.f6848b;
        od2 od2Var = (od2) objArr[i2];
        if (od2Var != null) {
            return od2Var;
        }
        od2 od2VarM7854a = v02.f13073c.m7854a((Class) objArr[i2 + 1]);
        objArr[i2] = od2VarM7854a;
        return od2VarM7854a;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 A[RETURN] */
    /* JADX INFO: renamed from: n */
    public final boolean m4832n(int i, Object obj) {
        int i2 = this.f6847a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & zu2.f15743c.m8651f(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iM4817L = m4817L(i);
        long j2 = iM4817L & 1048575;
        switch (m4802K(iM4817L)) {
            case 0:
                if (Double.doubleToRawLongBits(zu2.f15743c.mo7596d(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(zu2.f15743c.mo7597e(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (zu2.f15743c.m8652g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (zu2.f15743c.m8652g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (zu2.f15743c.m8651f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (zu2.f15743c.m8652g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (zu2.f15743c.m8651f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return zu2.f15743c.mo7595c(obj, j2);
            case 8:
                Object objM8653h = zu2.f15743c.m8653h(obj, j2);
                if (objM8653h instanceof String) {
                    return !((String) objM8653h).isEmpty();
                }
                if (objM8653h instanceof C0022al) {
                    return !C0022al.f316c.equals(objM8653h);
                }
                pt1.m6578l();
                return false;
            case 9:
                if (zu2.f15743c.m8653h(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                return !C0022al.f316c.equals(zu2.f15743c.m8653h(obj, j2));
            case 11:
                if (zu2.f15743c.m8651f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (zu2.f15743c.m8651f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (zu2.f15743c.m8651f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                if (zu2.f15743c.m8652g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (zu2.f15743c.m8651f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (zu2.f15743c.m8652g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                if (zu2.f15743c.m8653h(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                pt1.m6578l();
                return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m4833o(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return m4832n(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m4834q(int i, Object obj, int i2) {
        return zu2.f15743c.m8651f(obj, (long) (this.f6847a[i2 + 2] & 1048575)) == i;
    }

    /* JADX INFO: renamed from: r */
    public final void m4835r(Object obj, int i, Object obj2, ri0 ri0Var, C0250cs c0250cs) {
        long jM4817L = m4817L(i) & 1048575;
        Object objM8653h = zu2.f15743c.m8653h(obj, jM4817L);
        ni1 ni1Var = this.f6859m;
        if (objM8653h == null) {
            ni1Var.getClass();
            objM8653h = mi1.f7814b.m5346c();
            zu2.m9274o(obj, jM4817L, objM8653h);
        } else {
            ni1Var.getClass();
            if (!((mi1) objM8653h).f7815a) {
                mi1 mi1VarM5346c = mi1.f7814b.m5346c();
                ni1.m5628a(mi1VarM5346c, objM8653h);
                zu2.m9274o(obj, jM4817L, mi1VarM5346c);
                objM8653h = mi1VarM5346c;
            }
        }
        ni1Var.getClass();
        mi1 mi1Var = (mi1) objM8653h;
        s31 s31Var = ((ki1) obj2).f6794a;
        c0250cs.m1828W(2);
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) c0250cs.f2552e;
        int iMo1169e = abstractC0081bs.mo1169e(abstractC0081bs.mo1186v());
        Object obj3 = s31Var.f11803d;
        Object objM1872v = "";
        Object objM1872v2 = obj3;
        while (true) {
            try {
                int iM1838e = c0250cs.m1838e();
                if (iM1838e == Integer.MAX_VALUE || abstractC0081bs.mo1167c()) {
                    break;
                }
                if (iM1838e == 1) {
                    objM1872v = c0250cs.m1872v((o33) s31Var.f11801b, null, null);
                } else if (iM1838e != 2) {
                    try {
                        if (!c0250cs.m1829X()) {
                            throw new g81("Unable to parse map entry.");
                        }
                    } catch (e81 unused) {
                        if (!c0250cs.m1829X()) {
                            throw new g81("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM1872v2 = c0250cs.m1872v((o33) s31Var.f11802c, obj3.getClass(), ri0Var);
                }
            } catch (Throwable th) {
                abstractC0081bs.mo1168d(iMo1169e);
                throw th;
            }
        }
        mi1Var.put(objM1872v, objM1872v2);
        abstractC0081bs.mo1168d(iMo1169e);
    }

    /* JADX INFO: renamed from: s */
    public final void m4836s(int i, Object obj, Object obj2) {
        if (m4832n(i, obj2)) {
            long jM4817L = m4817L(i) & 1048575;
            Unsafe unsafe = f6846o;
            Object object = unsafe.getObject(obj2, jM4817L);
            if (object == null) {
                p41.m6403b(this.f6847a[i], obj2);
                return;
            }
            od2 od2VarM4831m = m4831m(i);
            if (!m4832n(i, obj)) {
                if (m4803p(object)) {
                    lw0 lw0VarMo4822d = od2VarM4831m.mo4822d();
                    od2VarM4831m.mo4819a(lw0VarMo4822d, object);
                    unsafe.putObject(obj, jM4817L, lw0VarMo4822d);
                } else {
                    unsafe.putObject(obj, jM4817L, object);
                }
                m4813G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM4817L);
            if (!m4803p(object2)) {
                lw0 lw0VarMo4822d2 = od2VarM4831m.mo4822d();
                od2VarM4831m.mo4819a(lw0VarMo4822d2, object2);
                unsafe.putObject(obj, jM4817L, lw0VarMo4822d2);
                object2 = lw0VarMo4822d2;
            }
            od2VarM4831m.mo4819a(object2, object);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m4837t(int i, Object obj, Object obj2) {
        int[] iArr = this.f6847a;
        int i2 = iArr[i];
        if (m4834q(i2, obj2, i)) {
            long jM4817L = m4817L(i) & 1048575;
            Unsafe unsafe = f6846o;
            Object object = unsafe.getObject(obj2, jM4817L);
            if (object == null) {
                p41.m6403b(iArr[i], obj2);
                return;
            }
            od2 od2VarM4831m = m4831m(i);
            if (!m4834q(i2, obj, i)) {
                if (m4803p(object)) {
                    lw0 lw0VarMo4822d = od2VarM4831m.mo4822d();
                    od2VarM4831m.mo4819a(lw0VarMo4822d, object);
                    unsafe.putObject(obj, jM4817L, lw0VarMo4822d);
                } else {
                    unsafe.putObject(obj, jM4817L, object);
                }
                m4814H(i2, obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM4817L);
            if (!m4803p(object2)) {
                lw0 lw0VarMo4822d2 = od2VarM4831m.mo4822d();
                od2VarM4831m.mo4819a(lw0VarMo4822d2, object2);
                unsafe.putObject(obj, jM4817L, lw0VarMo4822d2);
                object2 = lw0VarMo4822d2;
            }
            od2VarM4831m.mo4819a(object2, object);
        }
    }

    /* JADX INFO: renamed from: u */
    public final Object m4838u(int i, Object obj) {
        od2 od2VarM4831m = m4831m(i);
        long jM4817L = m4817L(i) & 1048575;
        if (!m4832n(i, obj)) {
            return od2VarM4831m.mo4822d();
        }
        Object object = f6846o.getObject(obj, jM4817L);
        if (m4803p(object)) {
            return object;
        }
        lw0 lw0VarMo4822d = od2VarM4831m.mo4822d();
        if (object != null) {
            od2VarM4831m.mo4819a(lw0VarMo4822d, object);
        }
        return lw0VarMo4822d;
    }

    /* JADX INFO: renamed from: v */
    public final Object m4839v(int i, Object obj, int i2) {
        od2 od2VarM4831m = m4831m(i2);
        if (!m4834q(i, obj, i2)) {
            return od2VarM4831m.mo4822d();
        }
        Object object = f6846o.getObject(obj, m4817L(i2) & 1048575);
        if (m4803p(object)) {
            return object;
        }
        lw0 lw0VarMo4822d = od2VarM4831m.mo4822d();
        if (object != null) {
            od2VarM4831m.mo4819a(lw0VarMo4822d, object);
        }
        return lw0VarMo4822d;
    }
}

package p000;

import com.aadil.virtual.helper.NativeBridge;

/* JADX INFO: renamed from: ai */
/* JADX INFO: loaded from: classes.dex */
public final class C0019ai {

    /* JADX INFO: renamed from: b */
    public static final String f280b;

    /* JADX INFO: renamed from: c */
    public static final String f281c;

    /* JADX INFO: renamed from: d */
    public static final C0019ai f282d;

    /* JADX INFO: renamed from: e */
    public static final C0019ai f283e;

    /* JADX INFO: renamed from: a */
    public final boolean f284a;

    static {
        C0351fj c0351fj = yp2.f15078c;
        f280b = Character.toString((char) 8206);
        f281c = Character.toString((char) 8207);
        f282d = new C0019ai(false);
        f283e = new C0019ai(true);
    }

    public C0019ai(boolean z) {
        C0351fj c0351fj = yp2.f15076a;
        this.f284a = z;
    }

    /* JADX INFO: renamed from: a */
    public static int m221a(String str) {
        byte directionality;
        C1097zh c1097zh = new C1097zh(str);
        c1097zh.f15495c = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = c1097zh.f15495c;
            if (i4 < c1097zh.f15494b && i == 0) {
                String str2 = c1097zh.f15493a;
                char cCharAt = str2.charAt(i4);
                c1097zh.f15496d = cCharAt;
                boolean zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
                int i5 = c1097zh.f15495c;
                if (zIsHighSurrogate) {
                    int iCodePointAt = Character.codePointAt(str2, i5);
                    c1097zh.f15495c = Character.charCount(iCodePointAt) + c1097zh.f15495c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    c1097zh.f15495c = i5 + 1;
                    char c = c1097zh.f15496d;
                    directionality = c < 1792 ? C1097zh.f15492e[c] : Character.getDirectionality(c);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case NativeBridge.STR_DF_PROJECT /* 14 */:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                                i3++;
                                i2 = 1;
                                continue;
                            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
        }
        if (i != 0) {
            if (i2 == 0) {
                while (c1097zh.f15495c > 0) {
                    switch (c1097zh.m9188a()) {
                        case NativeBridge.STR_DF_PROJECT /* 14 */:
                        case 15:
                            if (i == i3) {
                                return -1;
                            }
                            i3--;
                            break;
                        case 16:
                        case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                            if (i == i3) {
                                return 1;
                            }
                            i3--;
                            break;
                        case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                            i3++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m222b(String str) {
        C1097zh c1097zh = new C1097zh(str);
        c1097zh.f15495c = c1097zh.f15494b;
        int i = 0;
        while (true) {
            int i2 = i;
            while (c1097zh.f15495c > 0) {
                byte bM9188a = c1097zh.m9188a();
                if (bM9188a == 0) {
                    if (i == 0) {
                        return -1;
                    }
                    if (i2 == 0) {
                    }
                } else if (bM9188a == 1 || bM9188a == 2) {
                    if (i == 0) {
                        return 1;
                    }
                    if (i2 == 0) {
                    }
                } else if (bM9188a != 9) {
                    switch (bM9188a) {
                        case NativeBridge.STR_DF_PROJECT /* 14 */:
                        case 15:
                            if (i2 == i) {
                                return -1;
                            }
                            i--;
                            break;
                        case 16:
                        case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                            if (i2 == i) {
                                return 1;
                            }
                            i--;
                            break;
                        case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                            i++;
                            break;
                        default:
                            if (i2 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }
}

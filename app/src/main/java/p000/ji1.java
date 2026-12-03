package p000;

import com.aadil.virtual.helper.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class ji1 {

    /* JADX INFO: renamed from: a */
    public final s31 f6197a;

    /* JADX INFO: renamed from: b */
    public final Object f6198b;

    public ji1(n33 n33Var, n33 n33Var2, Object obj) {
        this.f6197a = new s31(n33Var, n33Var2, obj, 8);
        this.f6198b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x0122  */
    /* JADX WARN: Code duplicated, block: B:50:0x0126  */
    /* JADX WARN: Code duplicated, block: B:51:0x0132  */
    /* JADX WARN: Code duplicated, block: B:52:0x013e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0146  */
    /* JADX WARN: Code duplicated, block: B:56:0x014e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0152  */
    /* JADX WARN: Code duplicated, block: B:59:0x015f  */
    /* JADX WARN: Code duplicated, block: B:60:0x016c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0178  */
    /* JADX WARN: Code duplicated, block: B:63:0x017c  */
    /* JADX WARN: Code duplicated, block: B:65:0x018a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0192  */
    /* JADX WARN: Code duplicated, block: B:68:0x0196  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x0202  */
    /* JADX WARN: Code duplicated, block: B:83:0x0209  */
    /* JADX INFO: renamed from: a */
    public static int m4485a(s31 s31Var, Object obj, Object obj2) {
        int iM5863h;
        int iMo2055r;
        int iM5862g;
        int i;
        n33 n33Var;
        int iM5861f;
        int iMo2055r2;
        int iM5862g2;
        n33 n33Var2 = (n33) s31Var.f11801b;
        int i2 = pk0.f10365c;
        int iM5863h2 = 1;
        int iM5861f2 = oe3.m5861f(1);
        h33 h33Var = n33.f8183d;
        if (n33Var2 == h33Var) {
            iM5861f2 *= 2;
        }
        Object obj3 = null;
        switch (n33Var2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iM5863h = 8;
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 1:
                ((Float) obj).getClass();
                iM5863h = 4;
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 2:
                iM5863h = oe3.m5863h(((Long) obj).longValue());
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 3:
                iM5863h = oe3.m5863h(((Long) obj).longValue());
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 4:
                iM5863h = oe3.m5863h(((Integer) obj).intValue());
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 5:
                ((Long) obj).getClass();
                iM5863h = 8;
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 6:
                ((Integer) obj).getClass();
                iM5863h = 4;
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 7:
                ((Boolean) obj).getClass();
                iM5863h = 1;
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 8:
                if (obj instanceof AbstractC0074bl) {
                    iMo2055r = ((AbstractC0074bl) obj).size();
                    iM5862g = oe3.m5862g(iMo2055r);
                } else {
                    iMo2055r = fw2.f4243a.mo2055r((String) obj);
                    iM5862g = oe3.m5862g(iMo2055r);
                }
                iM5863h = iMo2055r + iM5862g;
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 9:
                iM5863h = ((kw0) ((AbstractC0783r0) obj)).mo4884c(null);
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 10:
                if (obj instanceof i71) {
                    obj3.getClass();
                    throw null;
                }
                iMo2055r = ((kw0) ((AbstractC0783r0) obj)).mo4884c(null);
                iM5862g = oe3.m5862g(iMo2055r);
                iM5863h = iMo2055r + iM5862g;
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 11:
                if (obj instanceof AbstractC0074bl) {
                    iMo2055r = ((AbstractC0074bl) obj).size();
                    iM5862g = oe3.m5862g(iMo2055r);
                } else {
                    iMo2055r = ((byte[]) obj).length;
                    iM5862g = oe3.m5862g(iMo2055r);
                }
                iM5863h = iMo2055r + iM5862g;
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 12:
                iM5863h = oe3.m5862g(((Integer) obj).intValue());
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 13:
                iM5863h = obj instanceof v61 ? oe3.m5863h(((v61) obj).mo928a()) : oe3.m5863h(((Integer) obj).intValue());
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                ((Integer) obj).getClass();
                iM5863h = 4;
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 15:
                ((Long) obj).getClass();
                iM5863h = 8;
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 16:
                iM5863h = oe3.m5859d(((Integer) obj).intValue());
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                iM5863h = oe3.m5860e(((Long) obj).longValue());
                i = iM5863h + iM5861f2;
                n33Var = (n33) s31Var.f11802c;
                iM5861f = oe3.m5861f(2);
                if (n33Var == h33Var) {
                    iM5861f *= 2;
                }
                switch (n33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 2:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 3:
                        iM5863h2 = oe3.m5863h(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    case 4:
                        iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM5863h2 + iM5861f + i;
                    case 8:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = fw2.f4243a.mo2055r((String) obj2);
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 9:
                        iM5863h2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        return iM5863h2 + iM5861f + i;
                    case 10:
                        if (!(obj2 instanceof i71)) {
                            obj3.getClass();
                            throw null;
                        }
                        iMo2055r2 = ((kw0) ((AbstractC0783r0) obj2)).mo4884c(null);
                        iM5862g2 = oe3.m5862g(iMo2055r2);
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 11:
                        if (obj2 instanceof AbstractC0074bl) {
                            iMo2055r2 = ((AbstractC0074bl) obj2).size();
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        } else {
                            iMo2055r2 = ((byte[]) obj2).length;
                            iM5862g2 = oe3.m5862g(iMo2055r2);
                        }
                        iM5863h2 = iM5862g2 + iMo2055r2;
                        return iM5863h2 + iM5861f + i;
                    case 12:
                        iM5863h2 = oe3.m5862g(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case 13:
                        if (obj2 instanceof v61) {
                            iM5863h2 = oe3.m5863h(((v61) obj2).mo928a());
                        } else {
                            iM5863h2 = oe3.m5863h(((Integer) obj2).intValue());
                        }
                        return iM5863h2 + iM5861f + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM5863h2 = 4;
                        return iM5863h2 + iM5861f + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM5863h2 = 8;
                        return iM5863h2 + iM5861f + i;
                    case 16:
                        iM5863h2 = oe3.m5859d(((Integer) obj2).intValue());
                        return iM5863h2 + iM5861f + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        iM5863h2 = oe3.m5860e(((Long) obj2).longValue());
                        return iM5863h2 + iM5861f + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            default:
                pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4486b(oe3 oe3Var, s31 s31Var, Object obj, Object obj2) {
        pk0.m6501b(oe3Var, (n33) s31Var.f11801b, 1, obj);
        pk0.m6501b(oe3Var, (n33) s31Var.f11802c, 2, obj2);
    }
}

package p000;

import com.aadil.virtual.helper.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class ki1 {

    /* JADX INFO: renamed from: a */
    public final s31 f6794a;

    public ki1(o33 o33Var, o33 o33Var2, iz1 iz1Var) {
        this.f6794a = new s31(o33Var, o33Var2, iz1Var, 9);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0109  */
    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    /* JADX WARN: Code duplicated, block: B:43:0x0116  */
    /* JADX WARN: Code duplicated, block: B:44:0x0128  */
    /* JADX WARN: Code duplicated, block: B:45:0x013a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0143  */
    /* JADX WARN: Code duplicated, block: B:49:0x014c  */
    /* JADX WARN: Code duplicated, block: B:50:0x015a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0167  */
    /* JADX WARN: Code duplicated, block: B:53:0x016b  */
    /* JADX WARN: Code duplicated, block: B:55:0x017a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0183  */
    /* JADX WARN: Code duplicated, block: B:57:0x0191  */
    /* JADX WARN: Code duplicated, block: B:58:0x019b  */
    /* JADX WARN: Code duplicated, block: B:60:0x019f  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f6  */
    /* JADX INFO: renamed from: a */
    public static int m4794a(s31 s31Var, Object obj, Object obj2) {
        int iM3476j;
        int size;
        int iM3475i;
        int i;
        o33 o33Var;
        int iM3474h;
        int size2;
        int iM3475i2;
        o33 o33Var2 = (o33) s31Var.f11801b;
        int i2 = qk0.f11029c;
        int iM3476j2 = 1;
        int iM3474h2 = C0397gs.m3474h(1);
        i33 i33Var = o33.f8832d;
        if (o33Var2 == i33Var) {
            iM3474h2 *= 2;
        }
        switch (o33Var2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iM3476j = 8;
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue >> 31) ^ (iIntValue << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue >> 63) ^ (jLongValue << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 1:
                ((Float) obj).getClass();
                iM3476j = 4;
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 2:
                iM3476j = C0397gs.m3476j(((Long) obj).longValue());
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 3:
                iM3476j = C0397gs.m3476j(((Long) obj).longValue());
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 4:
                iM3476j = C0397gs.m3476j(((Integer) obj).intValue());
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 5:
                ((Long) obj).getClass();
                iM3476j = 8;
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 6:
                ((Integer) obj).getClass();
                iM3476j = 4;
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 7:
                ((Boolean) obj).getClass();
                iM3476j = 1;
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 8:
                if (obj instanceof C0022al) {
                    size = ((C0022al) obj).size();
                    iM3475i = C0397gs.m3475i(size);
                    iM3476j = size + iM3475i;
                } else {
                    iM3476j = C0397gs.m3473g((String) obj);
                }
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 9:
                iM3476j = ((lw0) ((AbstractC0820s0) obj)).mo5193a(null);
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 10:
                size = ((lw0) ((AbstractC0820s0) obj)).mo5193a(null);
                iM3475i = C0397gs.m3475i(size);
                iM3476j = size + iM3475i;
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 11:
                if (obj instanceof C0022al) {
                    size = ((C0022al) obj).size();
                    iM3475i = C0397gs.m3475i(size);
                } else {
                    size = ((byte[]) obj).length;
                    iM3475i = C0397gs.m3475i(size);
                }
                iM3476j = size + iM3475i;
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 12:
                iM3476j = C0397gs.m3475i(((Integer) obj).intValue());
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 13:
                iM3476j = C0397gs.m3476j(((Integer) obj).intValue());
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                ((Integer) obj).getClass();
                iM3476j = 4;
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 15:
                ((Long) obj).getClass();
                iM3476j = 8;
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue16 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 16:
                int iIntValue17 = ((Integer) obj).intValue();
                iM3476j = C0397gs.m3475i((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue17 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                long jLongValue18 = ((Long) obj).longValue();
                iM3476j = C0397gs.m3476j((jLongValue18 >> 63) ^ (jLongValue18 << 1));
                i = iM3476j + iM3474h2;
                o33Var = (o33) s31Var.f11802c;
                iM3474h = C0397gs.m3474h(2);
                if (o33Var == i33Var) {
                    iM3474h *= 2;
                }
                switch (o33Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 2:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 3:
                        iM3476j2 = C0397gs.m3476j(((Long) obj2).longValue());
                        return iM3476j2 + iM3474h + i;
                    case 4:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM3476j2 + iM3474h + i;
                    case 8:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                            iM3476j2 = iM3475i2 + size2;
                        } else {
                            iM3476j2 = C0397gs.m3473g((String) obj2);
                        }
                        return iM3476j2 + iM3474h + i;
                    case 9:
                        iM3476j2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        return iM3476j2 + iM3474h + i;
                    case 10:
                        size2 = ((lw0) ((AbstractC0820s0) obj2)).mo5193a(null);
                        iM3475i2 = C0397gs.m3475i(size2);
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 11:
                        if (obj2 instanceof C0022al) {
                            size2 = ((C0022al) obj2).size();
                            iM3475i2 = C0397gs.m3475i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM3475i2 = C0397gs.m3475i(size2);
                        }
                        iM3476j2 = iM3475i2 + size2;
                        return iM3476j2 + iM3474h + i;
                    case 12:
                        iM3476j2 = C0397gs.m3475i(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case 13:
                        iM3476j2 = C0397gs.m3476j(((Integer) obj2).intValue());
                        return iM3476j2 + iM3474h + i;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        ((Integer) obj2).getClass();
                        iM3476j2 = 4;
                        return iM3476j2 + iM3474h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM3476j2 = 8;
                        return iM3476j2 + iM3474h + i;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iM3476j2 = C0397gs.m3475i((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                        return iM3476j2 + iM3474h + i;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iM3476j2 = C0397gs.m3476j((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                        return iM3476j2 + iM3474h + i;
                    default:
                        pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            default:
                pt1.m6575i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }
}

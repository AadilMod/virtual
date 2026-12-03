package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ma */
/* JADX INFO: loaded from: classes.dex */
public final class C0599ma implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7667a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f7668b;

    public C0599ma(List list) {
        this.f7667a = 2;
        ug0 ug0Var = rg0.f11501a;
        this.f7668b = list;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        List<gx2> listMo2206a;
        List<gx2> listMo2206a2;
        List<gx2> listMo2206a3;
        List<gx2> listMo2206a4;
        int iIntValue;
        int iIntValue2;
        int i = this.f7667a;
        gx2 gx2Var = null;
        List list = this.f7668b;
        int iM3559T = 0;
        switch (i) {
            case 0:
                kp1 kp1Var = (kp1) obj;
                kp1Var.getClass();
                rg0 rg0Var = (rg0) ((vt0) list.get(0)).invoke(kp1Var);
                if (rg0Var.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a = rg0Var.mo6996a();
                rg0 rg0Var2 = (rg0) ((vt0) list.get(1)).invoke(kp1Var);
                if (rg0Var2.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a2 = rg0Var2.mo6996a();
                int iM3559T2 = gx2VarMo6996a != null ? gx2VarMo6996a.m3559T() : 0;
                int i2 = iM3559T2 == 0 ? -1 : rw2.f11707a[li2.m5079t(iM3559T2)];
                if (i2 == -1 || i2 == 1) {
                    listMo2206a = null;
                } else {
                    if (i2 != 2) {
                        return sg0.f11959d;
                    }
                    listMo2206a = gx2VarMo6996a.m3547G().mo2206a();
                }
                iM3559T = gx2VarMo6996a2 != null ? gx2VarMo6996a2.m3559T() : 0;
                int i3 = iM3559T == 0 ? -1 : rw2.f11707a[li2.m5079t(iM3559T)];
                if (i3 == -1 || i3 == 1) {
                    listMo2206a2 = null;
                } else {
                    if (i3 != 2) {
                        return sg0.f11959d;
                    }
                    listMo2206a2 = gx2VarMo6996a2.m3547G().mo2206a();
                }
                if (listMo2206a == null || listMo2206a2 == null) {
                    return rg0.f11503c;
                }
                for (gx2 gx2Var2 : listMo2206a) {
                    for (gx2 gx2Var3 : listMo2206a2) {
                        g00 g00Var = ox2.f10017a;
                        boolean zM7132r = rx2.m7132r(gx2Var2, gx2Var3);
                        if (zM7132r) {
                            return rg0.f11501a;
                        }
                        if (zM7132r) {
                            p41.m6402a();
                            return null;
                        }
                    }
                }
                return rg0.f11502b;
            case 1:
                kp1 kp1Var2 = (kp1) obj;
                kp1Var2.getClass();
                rg0 rg0Var3 = (rg0) ((vt0) list.get(0)).invoke(kp1Var2);
                if (rg0Var3.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a3 = rg0Var3.mo6996a();
                rg0 rg0Var4 = (rg0) ((vt0) list.get(1)).invoke(kp1Var2);
                if (rg0Var4.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a4 = rg0Var4.mo6996a();
                int iM3559T3 = gx2VarMo6996a3 != null ? gx2VarMo6996a3.m3559T() : 0;
                int i4 = iM3559T3 == 0 ? -1 : rw2.f11707a[li2.m5079t(iM3559T3)];
                if (i4 == -1 || i4 == 1) {
                    listMo2206a3 = null;
                } else {
                    if (i4 != 2) {
                        return sg0.f11959d;
                    }
                    listMo2206a3 = gx2VarMo6996a3.m3547G().mo2206a();
                }
                iM3559T = gx2VarMo6996a4 != null ? gx2VarMo6996a4.m3559T() : 0;
                int i5 = iM3559T == 0 ? -1 : rw2.f11707a[li2.m5079t(iM3559T)];
                if (i5 == -1 || i5 == 1) {
                    listMo2206a4 = null;
                } else {
                    if (i5 != 2) {
                        return sg0.f11959d;
                    }
                    listMo2206a4 = gx2VarMo6996a4.m3547G().mo2206a();
                }
                if (listMo2206a3 == null || listMo2206a4 == null) {
                    return rg0.f11503c;
                }
                for (gx2 gx2Var4 : listMo2206a4) {
                    for (gx2 gx2Var5 : listMo2206a3) {
                        g00 g00Var2 = ox2.f10017a;
                        boolean zM7132r2 = rx2.m7132r(gx2Var5, gx2Var4);
                        if (!zM7132r2) {
                            if (zM7132r2) {
                                p41.m6402a();
                                return null;
                            }
                        }
                    }
                    return rg0.f11502b;
                }
                return rg0.f11501a;
            case 2:
                kp1 kp1Var3 = (kp1) obj;
                kp1Var3.getClass();
                ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((rg0) ((vt0) it.next()).invoke(kp1Var3));
                }
                try {
                    ArrayList arrayList2 = new ArrayList(AbstractC0699os.m6302H(arrayList, 10));
                    int size = arrayList.size();
                    while (iM3559T < size) {
                        Object obj2 = arrayList.get(iM3559T);
                        iM3559T++;
                        gx2 gx2VarMo6996a5 = ((rg0) obj2).mo6996a();
                        if (gx2VarMo6996a5 == null) {
                            return sg0.f11959d;
                        }
                        arrayList2.add(gx2VarMo6996a5);
                    }
                    ug0 ug0Var = rg0.f11501a;
                    return w11.m8120B(arrayList2);
                } catch (Exception unused) {
                    return sg0.f11959d;
                }
            case 3:
                kp1 kp1Var4 = (kp1) obj;
                kp1Var4.getClass();
                int size2 = list.size();
                boolean[] zArr = new boolean[size2];
                boolean z = false;
                int i6 = 0;
                for (Object obj3 : list) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        AbstractC0654ns.m5684G();
                        throw null;
                    }
                    rg0 rg0Var5 = (rg0) ((vt0) obj3).invoke(kp1Var4);
                    if (rg0Var5.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a6 = rg0Var5.mo6996a();
                    int iM3559T4 = gx2VarMo6996a6 != null ? gx2VarMo6996a6.m3559T() : 0;
                    int i8 = iM3559T4 == 0 ? -1 : ww2.f14139a[li2.m5079t(iM3559T4)];
                    if (i8 == -1 || i8 == 1) {
                        z = true;
                    } else {
                        if (i8 != 2) {
                            return sg0.f11959d;
                        }
                        zArr[i6] = gx2VarMo6996a6.m3548H();
                    }
                    i6 = i7;
                }
                if (z) {
                    return rg0.f11503c;
                }
                try {
                    ug0 ug0Var2 = rg0.f11501a;
                    Boolean boolValueOf = Boolean.FALSE;
                    while (iM3559T < size2) {
                        boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() ^ zArr[iM3559T]);
                        iM3559T++;
                    }
                    return w11.m8125z(boolValueOf.booleanValue());
                } catch (Exception unused2) {
                    return sg0.f11959d;
                }
            case 4:
                kp1 kp1Var5 = (kp1) obj;
                kp1Var5.getClass();
                ArrayList arrayList3 = new ArrayList(AbstractC0699os.m6302H(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList3.add((rg0) ((vt0) it2.next()).invoke(kp1Var5));
                }
                try {
                    if (arrayList3.size() < 2) {
                        return sg0.f11959d;
                    }
                    int size3 = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj4 = arrayList3.get(i9);
                        i9++;
                        rg0 rg0Var6 = (rg0) obj4;
                        if (rg0Var6.mo6997b()) {
                            return sg0.f11959d;
                        }
                        gx2 gx2VarMo6996a7 = rg0Var6.mo6996a();
                        int iM3559T5 = gx2VarMo6996a7 != null ? gx2VarMo6996a7.m3559T() : 0;
                        int i10 = iM3559T5 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T5)];
                        if (i10 != -1 && i10 != 1) {
                            gx2VarMo6996a7.getClass();
                            if (gx2Var == null || ((iIntValue = ((Number) ox2.f10017a.invoke(gx2Var, gx2VarMo6996a7)).intValue()) != 0 && iIntValue <= 0)) {
                                gx2Var = gx2VarMo6996a7;
                            }
                        }
                    }
                    if (gx2Var == null) {
                        return rg0.f11503c;
                    }
                    ug0 ug0Var3 = rg0.f11501a;
                    return new ug0(gx2Var);
                } catch (Exception unused3) {
                    return sg0.f11959d;
                }
            case 5:
                kp1 kp1Var6 = (kp1) obj;
                kp1Var6.getClass();
                ArrayList arrayList4 = new ArrayList(AbstractC0699os.m6302H(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    arrayList4.add((rg0) ((vt0) it3.next()).invoke(kp1Var6));
                }
                try {
                    if (arrayList4.size() < 2) {
                        return sg0.f11959d;
                    }
                    int size4 = arrayList4.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        Object obj5 = arrayList4.get(i11);
                        i11++;
                        rg0 rg0Var7 = (rg0) obj5;
                        if (rg0Var7.mo6997b()) {
                            return sg0.f11959d;
                        }
                        gx2 gx2VarMo6996a8 = rg0Var7.mo6996a();
                        int iM3559T6 = gx2VarMo6996a8 != null ? gx2VarMo6996a8.m3559T() : 0;
                        int i12 = iM3559T6 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T6)];
                        if (i12 != -1 && i12 != 1) {
                            gx2VarMo6996a8.getClass();
                            if (gx2Var == null || ((iIntValue2 = ((Number) ox2.f10017a.invoke(gx2Var, gx2VarMo6996a8)).intValue()) != 0 && iIntValue2 > 0)) {
                                gx2Var = gx2VarMo6996a8;
                            }
                        }
                    }
                    if (gx2Var == null) {
                        return rg0.f11503c;
                    }
                    ug0 ug0Var4 = rg0.f11501a;
                    return new ug0(gx2Var);
                } catch (Exception unused4) {
                    return sg0.f11959d;
                }
            case 6:
                kp1 kp1Var7 = (kp1) obj;
                kp1Var7.getClass();
                rg0 rg0Var8 = (rg0) ((vt0) list.get(0)).invoke(kp1Var7);
                if (rg0Var8.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a9 = rg0Var8.mo6996a();
                rg0 rg0Var9 = (rg0) ((vt0) list.get(1)).invoke(kp1Var7);
                if (rg0Var9.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a10 = rg0Var9.mo6996a();
                int iM3559T7 = gx2VarMo6996a9 != null ? gx2VarMo6996a9.m3559T() : 0;
                int i13 = iM3559T7 == 0 ? -1 : tw2.f12558a[li2.m5079t(iM3559T7)];
                if (i13 == -1 || i13 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T7 != 6) {
                    return sg0.f11959d;
                }
                int iM3559T8 = gx2VarMo6996a10 != null ? gx2VarMo6996a10.m3559T() : 0;
                int i14 = iM3559T8 == 0 ? -1 : tw2.f12558a[li2.m5079t(iM3559T8)];
                if (i14 == -1 || i14 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T8 != 6) {
                    return sg0.f11959d;
                }
                try {
                    String strM3557R = gx2VarMo6996a9.m3557R();
                    String strM3557R2 = gx2VarMo6996a10.m3557R();
                    ug0 ug0Var5 = rg0.f11501a;
                    return w11.m8125z(al2.m253H(strM3557R, strM3557R2, false));
                } catch (Exception unused5) {
                    return sg0.f11959d;
                }
            case 7:
                kp1 kp1Var8 = (kp1) obj;
                kp1Var8.getClass();
                rg0 rg0Var10 = (rg0) ((vt0) list.get(0)).invoke(kp1Var8);
                if (rg0Var10.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a11 = rg0Var10.mo6996a();
                rg0 rg0Var11 = (rg0) ((vt0) list.get(1)).invoke(kp1Var8);
                if (rg0Var11.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a12 = rg0Var11.mo6996a();
                int iM3559T9 = gx2VarMo6996a11 != null ? gx2VarMo6996a11.m3559T() : 0;
                int i15 = iM3559T9 == 0 ? -1 : tw2.f12558a[li2.m5079t(iM3559T9)];
                if (i15 == -1 || i15 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T9 != 6) {
                    return sg0.f11959d;
                }
                int iM3559T10 = gx2VarMo6996a12 != null ? gx2VarMo6996a12.m3559T() : 0;
                int i16 = iM3559T10 == 0 ? -1 : tw2.f12558a[li2.m5079t(iM3559T10)];
                if (i16 == -1 || i16 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T10 != 6) {
                    return sg0.f11959d;
                }
                try {
                    String strM3557R3 = gx2VarMo6996a11.m3557R();
                    String strM3557R4 = gx2VarMo6996a12.m3557R();
                    ug0 ug0Var6 = rg0.f11501a;
                    return w11.m8125z(il2.m4153G(strM3557R3, strM3557R4, false));
                } catch (Exception unused6) {
                    return sg0.f11959d;
                }
            case 8:
                kp1 kp1Var9 = (kp1) obj;
                kp1Var9.getClass();
                rg0 rg0Var12 = (rg0) ((vt0) list.get(0)).invoke(kp1Var9);
                if (rg0Var12.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a13 = rg0Var12.mo6996a();
                rg0 rg0Var13 = (rg0) ((vt0) list.get(1)).invoke(kp1Var9);
                if (rg0Var13.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a14 = rg0Var13.mo6996a();
                int iM3559T11 = gx2VarMo6996a13 != null ? gx2VarMo6996a13.m3559T() : 0;
                int i17 = iM3559T11 == 0 ? -1 : tw2.f12558a[li2.m5079t(iM3559T11)];
                if (i17 == -1 || i17 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T11 != 6) {
                    return sg0.f11959d;
                }
                int iM3559T12 = gx2VarMo6996a14 != null ? gx2VarMo6996a14.m3559T() : 0;
                int i18 = iM3559T12 == 0 ? -1 : tw2.f12558a[li2.m5079t(iM3559T12)];
                if (i18 == -1 || i18 == 1) {
                    return rg0.f11503c;
                }
                if (iM3559T12 != 6) {
                    return sg0.f11959d;
                }
                try {
                    String strM3557R5 = gx2VarMo6996a13.m3557R();
                    String strM3557R6 = gx2VarMo6996a14.m3557R();
                    ug0 ug0Var7 = rg0.f11501a;
                    return w11.m8125z(il2.m4148B(strM3557R5, strM3557R6, false));
                } catch (Exception unused7) {
                    return sg0.f11959d;
                }
            default:
                kp1 kp1Var10 = (kp1) obj;
                kp1Var10.getClass();
                ArrayList arrayList5 = new ArrayList(list.size());
                Iterator it4 = list.iterator();
                boolean z2 = false;
                while (it4.hasNext()) {
                    rg0 rg0Var14 = (rg0) ((vt0) it4.next()).invoke(kp1Var10);
                    if (rg0Var14.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a15 = rg0Var14.mo6996a();
                    int iM3559T13 = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3559T() : 0;
                    int i19 = iM3559T13 == 0 ? -1 : xw2.f14604a[li2.m5079t(iM3559T13)];
                    if (i19 == -1 || i19 == 1) {
                        z2 = true;
                    } else {
                        if (iM3559T13 != 6) {
                            return sg0.f11959d;
                        }
                        gx2 gx2VarMo6996a16 = rg0Var14.mo6996a();
                        gx2VarMo6996a16.getClass();
                        arrayList5.add(gx2VarMo6996a16.m3557R());
                    }
                }
                if (z2) {
                    return rg0.f11503c;
                }
                try {
                    ug0 ug0Var8 = rg0.f11501a;
                    StringBuilder sb = new StringBuilder();
                    int size5 = arrayList5.size();
                    while (iM3559T < size5) {
                        Object obj6 = arrayList5.get(iM3559T);
                        iM3559T++;
                        sb.append((String) obj6);
                    }
                    return new ug0(rx2.m7128n(sb.toString()));
                } catch (Exception unused8) {
                    return sg0.f11959d;
                }
        }
    }

    public /* synthetic */ C0599ma(int i, List list) {
        this.f7667a = i;
        this.f7668b = list;
    }
}

package p000;

import com.aadil.virtual.data.model.DeviceInfo;
import com.aadil.virtual.data.model.Payments;
import com.aadil.virtual.helper.EngineBoot;
import com.aadil.virtual.helper.NativeBridge;
import java.io.File;
import java.net.InetAddress;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: ja */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0488ja implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6083a;

    public /* synthetic */ C0488ja(a21 a21Var) {
        this.f6083a = 20;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        final int i = 2;
        final int i2 = 0;
        final int i3 = 1;
        switch (this.f6083a) {
            case 0:
                final List list = (List) obj;
                list.getClass();
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i4 = i3;
                        int i5 = -1;
                        List list2 = list;
                        int i6 = 1;
                        int i7 = 0;
                        kp1 kp1Var = (kp1) obj2;
                        switch (i4) {
                            case 0:
                                kp1Var.getClass();
                                if (list2.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list2.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list2.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list2.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj3 = listMo2206a.get((int) jLongValue);
                                obj3.getClass();
                                return new ug0((gx2) obj3);
                            case 1:
                                kp1Var.getClass();
                                if (list2.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list2.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list2.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i6 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i6), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i6);
                                    }
                                    i6++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list2.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list2.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list2.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list2.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list2.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list2.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list2.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i6 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i6), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i6);
                                    }
                                    i6++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list2.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list2.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list2.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list2.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list2.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list2.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list2.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list2.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list2.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var8 = rg0.f11501a;
                                        gx2 gx2Var3 = rx2.f11717c;
                                        gx2Var3.getClass();
                                        ug0Var = new ug0(gx2Var3);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i8 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i5 = size5;
                                                        } else if (i8 >= 0) {
                                                            size5 = i8;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i7 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i7), gx2VarMo6996a17)) {
                                                        i5 = i7;
                                                    } else {
                                                        i7++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i5));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var11 = rg0.f11501a;
                                    gx2 gx2Var5 = rx2.f11717c;
                                    gx2Var5.getClass();
                                    ug0Var = new ug0(gx2Var5);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list2.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list2.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list2.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var12 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list2.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list2.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list2.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list2.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var13 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list2.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list2.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list2.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list2.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var14 = rg0.f11501a;
                                        gx2 gx2Var6 = rx2.f11717c;
                                        gx2Var6.getClass();
                                        ug0Var2 = new ug0(gx2Var6);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i7 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i7), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i7));
                                                }
                                                i7++;
                                            }
                                            ug0 ug0Var15 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var16 = rg0.f11501a;
                                        gx2 gx2Var7 = rx2.f11717c;
                                        gx2Var7.getClass();
                                        ug0Var2 = new ug0(gx2Var7);
                                    }
                                } else {
                                    ug0 ug0Var17 = rg0.f11501a;
                                    gx2 gx2Var8 = rx2.f11717c;
                                    gx2Var8.getClass();
                                    ug0Var2 = new ug0(gx2Var8);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list2.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list2.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list2.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list2.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var18 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list2.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list2.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list2.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var19 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list2.iterator();
                                Object[] objArr = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i9 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i9 == -1 || i9 == 1) {
                                        objArr = true;
                                    } else {
                                        if (i9 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list2.iterator();
                                Object[] objArr2 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i10 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i10 == -1 || i10 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i10 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list2.size() / 2);
                                int iM7893m = v41.m7893m(0, list2.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list2.get(i7)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list2.get(i7 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i7 != iM7893m) {
                                            i7 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 1:
                final List list2 = (List) obj;
                list2.getClass();
                final int i4 = 3;
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i5 = i4;
                        int i6 = -1;
                        List list3 = list2;
                        int i7 = 1;
                        int i8 = 0;
                        kp1 kp1Var = (kp1) obj2;
                        switch (i5) {
                            case 0:
                                kp1Var.getClass();
                                if (list3.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list3.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list3.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list3.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj3 = listMo2206a.get((int) jLongValue);
                                obj3.getClass();
                                return new ug0((gx2) obj3);
                            case 1:
                                kp1Var.getClass();
                                if (list3.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list3.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list3.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i7 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i7), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i7);
                                    }
                                    i7++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list3.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list3.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list3.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list3.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list3.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list3.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list3.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i7 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i7), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i7);
                                    }
                                    i7++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list3.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list3.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list3.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list3.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list3.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list3.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list3.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list3.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list3.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var11 = rg0.f11501a;
                                        gx2 gx2Var5 = rx2.f11717c;
                                        gx2Var5.getClass();
                                        ug0Var = new ug0(gx2Var5);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i9 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i6 = size5;
                                                        } else if (i9 >= 0) {
                                                            size5 = i9;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i8 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i8), gx2VarMo6996a17)) {
                                                        i6 = i8;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i6));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var12 = rg0.f11501a;
                                    gx2 gx2Var6 = rx2.f11717c;
                                    gx2Var6.getClass();
                                    ug0Var = new ug0(gx2Var6);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list3.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list3.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list3.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var13 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list3.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list3.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list3.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list3.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var14 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list3.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list3.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list3.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list3.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var17 = rg0.f11501a;
                                        gx2 gx2Var8 = rx2.f11717c;
                                        gx2Var8.getClass();
                                        ug0Var2 = new ug0(gx2Var8);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i8 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i8), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i8));
                                                }
                                                i8++;
                                            }
                                            ug0 ug0Var15 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var16 = rg0.f11501a;
                                        gx2 gx2Var7 = rx2.f11717c;
                                        gx2Var7.getClass();
                                        ug0Var2 = new ug0(gx2Var7);
                                    }
                                } else {
                                    ug0 ug0Var18 = rg0.f11501a;
                                    gx2 gx2Var9 = rx2.f11717c;
                                    gx2Var9.getClass();
                                    ug0Var2 = new ug0(gx2Var9);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list3.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list3.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list3.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list3.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var19 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list3.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list3.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list3.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var110 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list3.iterator();
                                Object[] objArr = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i10 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i10 == -1 || i10 == 1) {
                                        objArr = true;
                                    } else {
                                        if (i10 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list3.iterator();
                                Object[] objArr2 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i11 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i11 == -1 || i11 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i11 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list3.size() / 2);
                                int iM7893m = v41.m7893m(0, list3.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list3.get(i8)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list3.get(i8 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i8 != iM7893m) {
                                            i8 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 2:
                final List list3 = (List) obj;
                list3.getClass();
                final int i5 = 7;
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i6 = i5;
                        int i7 = -1;
                        List list4 = list3;
                        int i8 = 1;
                        int i9 = 0;
                        kp1 kp1Var = (kp1) obj2;
                        switch (i6) {
                            case 0:
                                kp1Var.getClass();
                                if (list4.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list4.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list4.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list4.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj3 = listMo2206a.get((int) jLongValue);
                                obj3.getClass();
                                return new ug0((gx2) obj3);
                            case 1:
                                kp1Var.getClass();
                                if (list4.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list4.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list4.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i8 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i8), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i8);
                                    }
                                    i8++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list4.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list4.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list4.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list4.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list4.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list4.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list4.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i8 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i8), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i8);
                                    }
                                    i8++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list4.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list4.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list4.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list4.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list4.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list4.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list4.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list4.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list4.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var12 = rg0.f11501a;
                                        gx2 gx2Var6 = rx2.f11717c;
                                        gx2Var6.getClass();
                                        ug0Var = new ug0(gx2Var6);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i10 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i7 = size5;
                                                        } else if (i10 >= 0) {
                                                            size5 = i10;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i9 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i9), gx2VarMo6996a17)) {
                                                        i7 = i9;
                                                    } else {
                                                        i9++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i7));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var13 = rg0.f11501a;
                                    gx2 gx2Var7 = rx2.f11717c;
                                    gx2Var7.getClass();
                                    ug0Var = new ug0(gx2Var7);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list4.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list4.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list4.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var14 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list4.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list4.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list4.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list4.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var15 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list4.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list4.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list4.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list4.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var18 = rg0.f11501a;
                                        gx2 gx2Var9 = rx2.f11717c;
                                        gx2Var9.getClass();
                                        ug0Var2 = new ug0(gx2Var9);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i9 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i9), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i9));
                                                }
                                                i9++;
                                            }
                                            ug0 ug0Var16 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var17 = rg0.f11501a;
                                        gx2 gx2Var8 = rx2.f11717c;
                                        gx2Var8.getClass();
                                        ug0Var2 = new ug0(gx2Var8);
                                    }
                                } else {
                                    ug0 ug0Var19 = rg0.f11501a;
                                    gx2 gx2Var10 = rx2.f11717c;
                                    gx2Var10.getClass();
                                    ug0Var2 = new ug0(gx2Var10);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list4.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list4.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list4.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list4.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var110 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list4.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list4.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list4.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var111 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list4.iterator();
                                Object[] objArr = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i11 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i11 == -1 || i11 == 1) {
                                        objArr = true;
                                    } else {
                                        if (i11 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list4.iterator();
                                Object[] objArr2 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i12 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i12 == -1 || i12 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i12 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list4.size() / 2);
                                int iM7893m = v41.m7893m(0, list4.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list4.get(i9)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list4.get(i9 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i9 != iM7893m) {
                                            i9 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 3:
                final List list4 = (List) obj;
                list4.getClass();
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i6 = i;
                        int i7 = -1;
                        List list5 = list4;
                        int i8 = 1;
                        int i9 = 0;
                        kp1 kp1Var = (kp1) obj2;
                        switch (i6) {
                            case 0:
                                kp1Var.getClass();
                                if (list5.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list5.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list5.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list5.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj3 = listMo2206a.get((int) jLongValue);
                                obj3.getClass();
                                return new ug0((gx2) obj3);
                            case 1:
                                kp1Var.getClass();
                                if (list5.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list5.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list5.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i8 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i8), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i8);
                                    }
                                    i8++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list5.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list5.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list5.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list5.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list5.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list5.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list5.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i8 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i8), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i8);
                                    }
                                    i8++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list5.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list5.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list5.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list5.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list5.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list5.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list5.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list5.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list5.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var13 = rg0.f11501a;
                                        gx2 gx2Var7 = rx2.f11717c;
                                        gx2Var7.getClass();
                                        ug0Var = new ug0(gx2Var7);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i10 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i7 = size5;
                                                        } else if (i10 >= 0) {
                                                            size5 = i10;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i9 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i9), gx2VarMo6996a17)) {
                                                        i7 = i9;
                                                    } else {
                                                        i9++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i7));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var14 = rg0.f11501a;
                                    gx2 gx2Var8 = rx2.f11717c;
                                    gx2Var8.getClass();
                                    ug0Var = new ug0(gx2Var8);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list5.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list5.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list5.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var15 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list5.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list5.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list5.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list5.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var16 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list5.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list5.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list5.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list5.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var19 = rg0.f11501a;
                                        gx2 gx2Var10 = rx2.f11717c;
                                        gx2Var10.getClass();
                                        ug0Var2 = new ug0(gx2Var10);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i9 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i9), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i9));
                                                }
                                                i9++;
                                            }
                                            ug0 ug0Var17 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var18 = rg0.f11501a;
                                        gx2 gx2Var9 = rx2.f11717c;
                                        gx2Var9.getClass();
                                        ug0Var2 = new ug0(gx2Var9);
                                    }
                                } else {
                                    ug0 ug0Var110 = rg0.f11501a;
                                    gx2 gx2Var11 = rx2.f11717c;
                                    gx2Var11.getClass();
                                    ug0Var2 = new ug0(gx2Var11);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list5.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list5.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list5.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list5.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var111 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list5.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list5.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list5.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var112 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list5.iterator();
                                Object[] objArr = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i11 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i11 == -1 || i11 == 1) {
                                        objArr = true;
                                    } else {
                                        if (i11 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list5.iterator();
                                Object[] objArr2 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i12 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i12 == -1 || i12 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i12 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list5.size() / 2);
                                int iM7893m = v41.m7893m(0, list5.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list5.get(i9)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list5.get(i9 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i9 != iM7893m) {
                                            i9 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 4:
                final List list5 = (List) obj;
                list5.getClass();
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i6 = i2;
                        int i7 = -1;
                        List list6 = list5;
                        int i8 = 1;
                        int i9 = 0;
                        kp1 kp1Var = (kp1) obj2;
                        switch (i6) {
                            case 0:
                                kp1Var.getClass();
                                if (list6.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list6.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list6.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list6.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj3 = listMo2206a.get((int) jLongValue);
                                obj3.getClass();
                                return new ug0((gx2) obj3);
                            case 1:
                                kp1Var.getClass();
                                if (list6.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list6.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list6.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i8 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i8), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i8);
                                    }
                                    i8++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list6.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list6.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list6.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list6.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list6.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list6.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list6.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i8 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i8), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i8);
                                    }
                                    i8++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list6.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list6.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list6.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list6.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list6.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list6.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list6.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list6.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list6.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var14 = rg0.f11501a;
                                        gx2 gx2Var8 = rx2.f11717c;
                                        gx2Var8.getClass();
                                        ug0Var = new ug0(gx2Var8);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i10 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i7 = size5;
                                                        } else if (i10 >= 0) {
                                                            size5 = i10;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i9 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i9), gx2VarMo6996a17)) {
                                                        i7 = i9;
                                                    } else {
                                                        i9++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i7));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var15 = rg0.f11501a;
                                    gx2 gx2Var9 = rx2.f11717c;
                                    gx2Var9.getClass();
                                    ug0Var = new ug0(gx2Var9);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list6.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list6.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list6.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var16 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list6.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list6.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list6.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list6.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var17 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list6.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list6.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list6.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list6.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var110 = rg0.f11501a;
                                        gx2 gx2Var11 = rx2.f11717c;
                                        gx2Var11.getClass();
                                        ug0Var2 = new ug0(gx2Var11);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i9 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i9), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i9));
                                                }
                                                i9++;
                                            }
                                            ug0 ug0Var18 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var19 = rg0.f11501a;
                                        gx2 gx2Var10 = rx2.f11717c;
                                        gx2Var10.getClass();
                                        ug0Var2 = new ug0(gx2Var10);
                                    }
                                } else {
                                    ug0 ug0Var111 = rg0.f11501a;
                                    gx2 gx2Var12 = rx2.f11717c;
                                    gx2Var12.getClass();
                                    ug0Var2 = new ug0(gx2Var12);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list6.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list6.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list6.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list6.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var112 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list6.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list6.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list6.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var113 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list6.iterator();
                                Object[] objArr = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i11 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i11 == -1 || i11 == 1) {
                                        objArr = true;
                                    } else {
                                        if (i11 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list6.iterator();
                                Object[] objArr2 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i12 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i12 == -1 || i12 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i12 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list6.size() / 2);
                                int iM7893m = v41.m7893m(0, list6.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list6.get(i9)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list6.get(i9 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i9 != iM7893m) {
                                            i9 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 5:
                final List list6 = (List) obj;
                list6.getClass();
                final int i6 = 10;
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i7 = i6;
                        int i8 = -1;
                        List list7 = list6;
                        int i9 = 1;
                        int i10 = 0;
                        kp1 kp1Var = (kp1) obj2;
                        switch (i7) {
                            case 0:
                                kp1Var.getClass();
                                if (list7.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list7.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list7.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list7.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj3 = listMo2206a.get((int) jLongValue);
                                obj3.getClass();
                                return new ug0((gx2) obj3);
                            case 1:
                                kp1Var.getClass();
                                if (list7.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list7.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list7.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i9 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i9), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i9);
                                    }
                                    i9++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list7.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list7.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list7.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list7.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list7.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list7.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list7.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i9 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i9), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i9);
                                    }
                                    i9++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list7.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list7.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list7.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list7.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list7.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list7.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list7.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list7.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list7.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var15 = rg0.f11501a;
                                        gx2 gx2Var9 = rx2.f11717c;
                                        gx2Var9.getClass();
                                        ug0Var = new ug0(gx2Var9);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i11 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i8 = size5;
                                                        } else if (i11 >= 0) {
                                                            size5 = i11;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i10 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i10), gx2VarMo6996a17)) {
                                                        i8 = i10;
                                                    } else {
                                                        i10++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i8));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var16 = rg0.f11501a;
                                    gx2 gx2Var10 = rx2.f11717c;
                                    gx2Var10.getClass();
                                    ug0Var = new ug0(gx2Var10);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list7.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list7.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list7.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var17 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list7.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list7.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list7.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list7.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var18 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list7.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list7.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list7.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list7.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var111 = rg0.f11501a;
                                        gx2 gx2Var12 = rx2.f11717c;
                                        gx2Var12.getClass();
                                        ug0Var2 = new ug0(gx2Var12);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i10 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i10), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i10));
                                                }
                                                i10++;
                                            }
                                            ug0 ug0Var19 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var110 = rg0.f11501a;
                                        gx2 gx2Var11 = rx2.f11717c;
                                        gx2Var11.getClass();
                                        ug0Var2 = new ug0(gx2Var11);
                                    }
                                } else {
                                    ug0 ug0Var112 = rg0.f11501a;
                                    gx2 gx2Var13 = rx2.f11717c;
                                    gx2Var13.getClass();
                                    ug0Var2 = new ug0(gx2Var13);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list7.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list7.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list7.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list7.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var113 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list7.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list7.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list7.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var114 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list7.iterator();
                                Object[] objArr = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i12 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i12 == -1 || i12 == 1) {
                                        objArr = true;
                                    } else {
                                        if (i12 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list7.iterator();
                                Object[] objArr2 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i13 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i13 == -1 || i13 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i13 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list7.size() / 2);
                                int iM7893m = v41.m7893m(0, list7.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list7.get(i10)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list7.get(i10 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i10 != iM7893m) {
                                            i10 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 6:
                final List list7 = (List) obj;
                list7.getClass();
                final int i7 = 5;
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i8 = i7;
                        int i9 = -1;
                        List list8 = list7;
                        int i10 = 1;
                        int i11 = 0;
                        kp1 kp1Var = (kp1) obj2;
                        switch (i8) {
                            case 0:
                                kp1Var.getClass();
                                if (list8.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list8.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list8.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list8.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj3 = listMo2206a.get((int) jLongValue);
                                obj3.getClass();
                                return new ug0((gx2) obj3);
                            case 1:
                                kp1Var.getClass();
                                if (list8.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list8.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list8.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i10 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i10), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i10);
                                    }
                                    i10++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list8.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list8.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list8.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list8.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list8.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list8.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list8.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i10 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i10), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i10);
                                    }
                                    i10++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list8.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list8.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list8.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list8.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list8.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list8.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list8.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list8.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list8.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var16 = rg0.f11501a;
                                        gx2 gx2Var10 = rx2.f11717c;
                                        gx2Var10.getClass();
                                        ug0Var = new ug0(gx2Var10);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i12 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i9 = size5;
                                                        } else if (i12 >= 0) {
                                                            size5 = i12;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i11 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i11), gx2VarMo6996a17)) {
                                                        i9 = i11;
                                                    } else {
                                                        i11++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i9));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var17 = rg0.f11501a;
                                    gx2 gx2Var11 = rx2.f11717c;
                                    gx2Var11.getClass();
                                    ug0Var = new ug0(gx2Var11);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list8.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list8.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list8.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var18 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list8.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list8.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list8.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list8.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var19 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list8.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list8.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list8.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list8.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var112 = rg0.f11501a;
                                        gx2 gx2Var13 = rx2.f11717c;
                                        gx2Var13.getClass();
                                        ug0Var2 = new ug0(gx2Var13);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i11 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i11), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i11));
                                                }
                                                i11++;
                                            }
                                            ug0 ug0Var110 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var111 = rg0.f11501a;
                                        gx2 gx2Var12 = rx2.f11717c;
                                        gx2Var12.getClass();
                                        ug0Var2 = new ug0(gx2Var12);
                                    }
                                } else {
                                    ug0 ug0Var113 = rg0.f11501a;
                                    gx2 gx2Var14 = rx2.f11717c;
                                    gx2Var14.getClass();
                                    ug0Var2 = new ug0(gx2Var14);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list8.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list8.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list8.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list8.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var114 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list8.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list8.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list8.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var115 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list8.iterator();
                                Object[] objArr = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i13 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i13 == -1 || i13 == 1) {
                                        objArr = true;
                                    } else {
                                        if (i13 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list8.iterator();
                                Object[] objArr2 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i14 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i14 == -1 || i14 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i14 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list8.size() / 2);
                                int iM7893m = v41.m7893m(0, list8.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list8.get(i11)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list8.get(i11 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i11 != iM7893m) {
                                            i11 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 7:
                final List list8 = (List) obj;
                list8.getClass();
                final int i8 = 8;
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i9 = i8;
                        int i10 = -1;
                        List list9 = list8;
                        int i11 = 1;
                        int i12 = 0;
                        kp1 kp1Var = (kp1) obj2;
                        switch (i9) {
                            case 0:
                                kp1Var.getClass();
                                if (list9.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list9.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list9.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list9.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj3 = listMo2206a.get((int) jLongValue);
                                obj3.getClass();
                                return new ug0((gx2) obj3);
                            case 1:
                                kp1Var.getClass();
                                if (list9.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list9.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list9.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i11 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i11), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i11);
                                    }
                                    i11++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list9.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list9.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list9.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list9.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list9.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list9.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list9.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i11 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i11), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i11);
                                    }
                                    i11++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list9.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list9.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list9.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list9.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list9.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list9.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list9.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list9.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list9.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var17 = rg0.f11501a;
                                        gx2 gx2Var11 = rx2.f11717c;
                                        gx2Var11.getClass();
                                        ug0Var = new ug0(gx2Var11);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i13 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i10 = size5;
                                                        } else if (i13 >= 0) {
                                                            size5 = i13;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i12 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i12), gx2VarMo6996a17)) {
                                                        i10 = i12;
                                                    } else {
                                                        i12++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i10));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var18 = rg0.f11501a;
                                    gx2 gx2Var12 = rx2.f11717c;
                                    gx2Var12.getClass();
                                    ug0Var = new ug0(gx2Var12);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list9.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list9.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list9.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var19 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list9.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list9.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list9.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list9.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var110 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list9.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list9.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list9.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list9.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var113 = rg0.f11501a;
                                        gx2 gx2Var14 = rx2.f11717c;
                                        gx2Var14.getClass();
                                        ug0Var2 = new ug0(gx2Var14);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i12 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i12), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i12));
                                                }
                                                i12++;
                                            }
                                            ug0 ug0Var111 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var112 = rg0.f11501a;
                                        gx2 gx2Var13 = rx2.f11717c;
                                        gx2Var13.getClass();
                                        ug0Var2 = new ug0(gx2Var13);
                                    }
                                } else {
                                    ug0 ug0Var114 = rg0.f11501a;
                                    gx2 gx2Var15 = rx2.f11717c;
                                    gx2Var15.getClass();
                                    ug0Var2 = new ug0(gx2Var15);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list9.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list9.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list9.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list9.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var115 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list9.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list9.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list9.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var116 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list9.iterator();
                                Object[] objArr = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i14 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i14 == -1 || i14 == 1) {
                                        objArr = true;
                                    } else {
                                        if (i14 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list9.iterator();
                                Object[] objArr2 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i15 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i15 == -1 || i15 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i15 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list9.size() / 2);
                                int iM7893m = v41.m7893m(0, list9.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list9.get(i12)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list9.get(i12 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i12 != iM7893m) {
                                            i12 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 8:
                final List list9 = (List) obj;
                list9.getClass();
                final int i9 = 6;
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i10 = i9;
                        int i11 = -1;
                        List list10 = list9;
                        int i12 = 1;
                        int i13 = 0;
                        kp1 kp1Var = (kp1) obj2;
                        switch (i10) {
                            case 0:
                                kp1Var.getClass();
                                if (list10.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list10.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list10.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list10.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj3 = listMo2206a.get((int) jLongValue);
                                obj3.getClass();
                                return new ug0((gx2) obj3);
                            case 1:
                                kp1Var.getClass();
                                if (list10.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list10.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list10.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i12 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i12), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i12);
                                    }
                                    i12++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list10.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list10.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list10.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list10.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list10.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list10.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list10.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i12 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i12), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i12);
                                    }
                                    i12++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list10.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list10.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list10.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list10.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list10.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list10.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list10.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list10.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list10.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var18 = rg0.f11501a;
                                        gx2 gx2Var12 = rx2.f11717c;
                                        gx2Var12.getClass();
                                        ug0Var = new ug0(gx2Var12);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i14 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i11 = size5;
                                                        } else if (i14 >= 0) {
                                                            size5 = i14;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i13 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i13), gx2VarMo6996a17)) {
                                                        i11 = i13;
                                                    } else {
                                                        i13++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i11));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var19 = rg0.f11501a;
                                    gx2 gx2Var13 = rx2.f11717c;
                                    gx2Var13.getClass();
                                    ug0Var = new ug0(gx2Var13);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list10.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list10.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list10.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var110 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list10.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list10.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list10.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list10.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var111 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list10.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list10.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list10.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list10.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var114 = rg0.f11501a;
                                        gx2 gx2Var15 = rx2.f11717c;
                                        gx2Var15.getClass();
                                        ug0Var2 = new ug0(gx2Var15);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i13 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i13), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i13));
                                                }
                                                i13++;
                                            }
                                            ug0 ug0Var112 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var113 = rg0.f11501a;
                                        gx2 gx2Var14 = rx2.f11717c;
                                        gx2Var14.getClass();
                                        ug0Var2 = new ug0(gx2Var14);
                                    }
                                } else {
                                    ug0 ug0Var115 = rg0.f11501a;
                                    gx2 gx2Var16 = rx2.f11717c;
                                    gx2Var16.getClass();
                                    ug0Var2 = new ug0(gx2Var16);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list10.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list10.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list10.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list10.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var116 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list10.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list10.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list10.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var117 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list10.iterator();
                                Object[] objArr = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i15 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i15 == -1 || i15 == 1) {
                                        objArr = true;
                                    } else {
                                        if (i15 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list10.iterator();
                                Object[] objArr2 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i16 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i16 == -1 || i16 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i16 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list10.size() / 2);
                                int iM7893m = v41.m7893m(0, list10.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list10.get(i13)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list10.get(i13 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i13 != iM7893m) {
                                            i13 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 9:
                final List list10 = (List) obj;
                list10.getClass();
                final int i10 = 9;
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i11 = i10;
                        int i12 = -1;
                        List list11 = list10;
                        int i13 = 1;
                        int i14 = 0;
                        kp1 kp1Var = (kp1) obj2;
                        switch (i11) {
                            case 0:
                                kp1Var.getClass();
                                if (list11.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list11.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list11.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list11.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj3 = listMo2206a.get((int) jLongValue);
                                obj3.getClass();
                                return new ug0((gx2) obj3);
                            case 1:
                                kp1Var.getClass();
                                if (list11.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list11.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list11.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i13 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i13), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i13);
                                    }
                                    i13++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list11.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list11.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list11.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list11.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list11.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list11.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list11.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i13 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i13), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i13);
                                    }
                                    i13++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list11.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list11.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list11.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list11.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list11.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list11.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list11.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list11.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list11.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var19 = rg0.f11501a;
                                        gx2 gx2Var13 = rx2.f11717c;
                                        gx2Var13.getClass();
                                        ug0Var = new ug0(gx2Var13);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i15 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i12 = size5;
                                                        } else if (i15 >= 0) {
                                                            size5 = i15;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i14 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i14), gx2VarMo6996a17)) {
                                                        i12 = i14;
                                                    } else {
                                                        i14++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i12));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var110 = rg0.f11501a;
                                    gx2 gx2Var14 = rx2.f11717c;
                                    gx2Var14.getClass();
                                    ug0Var = new ug0(gx2Var14);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list11.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list11.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list11.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var111 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list11.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list11.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list11.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list11.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var112 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list11.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list11.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list11.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list11.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var115 = rg0.f11501a;
                                        gx2 gx2Var16 = rx2.f11717c;
                                        gx2Var16.getClass();
                                        ug0Var2 = new ug0(gx2Var16);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i14 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i14), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i14));
                                                }
                                                i14++;
                                            }
                                            ug0 ug0Var113 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var114 = rg0.f11501a;
                                        gx2 gx2Var15 = rx2.f11717c;
                                        gx2Var15.getClass();
                                        ug0Var2 = new ug0(gx2Var15);
                                    }
                                } else {
                                    ug0 ug0Var116 = rg0.f11501a;
                                    gx2 gx2Var17 = rx2.f11717c;
                                    gx2Var17.getClass();
                                    ug0Var2 = new ug0(gx2Var17);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list11.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list11.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list11.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list11.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var117 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list11.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list11.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list11.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var118 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list11.iterator();
                                Object[] objArr = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i16 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i16 == -1 || i16 == 1) {
                                        objArr = true;
                                    } else {
                                        if (i16 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list11.iterator();
                                Object[] objArr2 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i17 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i17 == -1 || i17 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i17 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list11.size() / 2);
                                int iM7893m = v41.m7893m(0, list11.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list11.get(i14)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list11.get(i14 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i14 != iM7893m) {
                                            i14 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 10:
                final List list11 = (List) obj;
                list11.getClass();
                final int i11 = 4;
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i12 = i11;
                        int i13 = -1;
                        List list12 = list11;
                        int i14 = 1;
                        int i15 = 0;
                        kp1 kp1Var = (kp1) obj2;
                        switch (i12) {
                            case 0:
                                kp1Var.getClass();
                                if (list12.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list12.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list12.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list12.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj3 = listMo2206a.get((int) jLongValue);
                                obj3.getClass();
                                return new ug0((gx2) obj3);
                            case 1:
                                kp1Var.getClass();
                                if (list12.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list12.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list12.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i14 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i14), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i14);
                                    }
                                    i14++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list12.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list12.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list12.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list12.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list12.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list12.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list12.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i14 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i14), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i14);
                                    }
                                    i14++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list12.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list12.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list12.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list12.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list12.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list12.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list12.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list12.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list12.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var110 = rg0.f11501a;
                                        gx2 gx2Var14 = rx2.f11717c;
                                        gx2Var14.getClass();
                                        ug0Var = new ug0(gx2Var14);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i16 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i13 = size5;
                                                        } else if (i16 >= 0) {
                                                            size5 = i16;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i15 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i15), gx2VarMo6996a17)) {
                                                        i13 = i15;
                                                    } else {
                                                        i15++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i13));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var111 = rg0.f11501a;
                                    gx2 gx2Var15 = rx2.f11717c;
                                    gx2Var15.getClass();
                                    ug0Var = new ug0(gx2Var15);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list12.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list12.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list12.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var112 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list12.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list12.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list12.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list12.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var113 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list12.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list12.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list12.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list12.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var116 = rg0.f11501a;
                                        gx2 gx2Var17 = rx2.f11717c;
                                        gx2Var17.getClass();
                                        ug0Var2 = new ug0(gx2Var17);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i15 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i15), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i15));
                                                }
                                                i15++;
                                            }
                                            ug0 ug0Var114 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var115 = rg0.f11501a;
                                        gx2 gx2Var16 = rx2.f11717c;
                                        gx2Var16.getClass();
                                        ug0Var2 = new ug0(gx2Var16);
                                    }
                                } else {
                                    ug0 ug0Var117 = rg0.f11501a;
                                    gx2 gx2Var18 = rx2.f11717c;
                                    gx2Var18.getClass();
                                    ug0Var2 = new ug0(gx2Var18);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list12.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list12.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list12.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list12.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var118 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list12.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list12.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list12.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var119 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list12.iterator();
                                Object[] objArr = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i17 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i17 == -1 || i17 == 1) {
                                        objArr = true;
                                    } else {
                                        if (i17 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list12.iterator();
                                Object[] objArr2 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i18 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i18 == -1 || i18 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i18 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list12.size() / 2);
                                int iM7893m = v41.m7893m(0, list12.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list12.get(i15)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list12.get(i15 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i15 != iM7893m) {
                                            i15 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 11:
                InterfaceC1039xx interfaceC1039xx = (InterfaceC1039xx) obj;
                if (interfaceC1039xx instanceof AbstractC0256cy) {
                    return (AbstractC0256cy) interfaceC1039xx;
                }
                return null;
            case 12:
                String str = (String) obj;
                str.getClass();
                if (str.equals("google")) {
                    return "Google related";
                }
                if (str.equals("verbose")) {
                    return "Verbose";
                }
                File file = C0661nz.f8742a;
                return C0661nz.m5740q(str);
            case 13:
                Throwable th = (Throwable) obj;
                th.getClass();
                return th.getCause();
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                wv1 wv1Var = (wv1) obj;
                wv1Var.getClass();
                return li2.m5068i((String) wv1Var.f14111a, "=", URLEncoder.encode((String) wv1Var.f14112b, "UTF-8"));
            case 15:
                File file2 = (File) obj;
                file2.getClass();
                try {
                    if (file2.isFile()) {
                        return yl0.m8885Z(file2);
                    }
                } catch (Throwable unused) {
                }
                return "";
            case 16:
                return DeviceInfo.Companion.uniqueId$lambda$1(((Byte) obj).byteValue());
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                InetAddress inetAddress = (InetAddress) obj;
                inetAddress.getClass();
                String hostAddress = inetAddress.getHostAddress();
                hostAddress.getClass();
                return hostAddress;
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return EngineBoot.root$lambda$0((Throwable) obj);
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                mp1 mp1Var = (mp1) obj;
                zy1 zy1Var = a21.f24c;
                Map mapM5405a = mp1Var.m5405a();
                LinkedHashMap linkedHashMap = mp1Var.f7965a;
                long j = 0;
                for (Map.Entry entry : mapM5405a.entrySet()) {
                    if (entry.getValue() instanceof Set) {
                        zy1 zy1Var2 = (zy1) entry.getKey();
                        Set set = (Set) entry.getValue();
                        String strM43b = a21.m43b(System.currentTimeMillis());
                        if (set.contains(strM43b)) {
                            Object[] objArr = {strM43b};
                            HashSet hashSet = new HashSet(1);
                            Object obj2 = objArr[0];
                            Objects.requireNonNull(obj2);
                            if (!hashSet.add(obj2)) {
                                p41.m6413m(obj2, "duplicate element: ");
                                return null;
                            }
                            mp1Var.m5407c(zy1Var2, Collections.unmodifiableSet(hashSet));
                            j++;
                        } else {
                            zy1Var2.getClass();
                            mp1Var.m5406b();
                            linkedHashMap.remove(zy1Var2);
                        }
                    }
                }
                if (j == 0) {
                    zy1Var.getClass();
                    mp1Var.m5406b();
                    linkedHashMap.remove(zy1Var);
                } else {
                    mp1Var.m5407c(zy1Var, Long.valueOf(j));
                }
                return null;
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                final List list12 = (List) obj;
                list12.getClass();
                final int i12 = 11;
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj3) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i13 = i12;
                        int i14 = -1;
                        List list13 = list12;
                        int i15 = 1;
                        int i16 = 0;
                        kp1 kp1Var = (kp1) obj3;
                        switch (i13) {
                            case 0:
                                kp1Var.getClass();
                                if (list13.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list13.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list13.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list13.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj4 = listMo2206a.get((int) jLongValue);
                                obj4.getClass();
                                return new ug0((gx2) obj4);
                            case 1:
                                kp1Var.getClass();
                                if (list13.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list13.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list13.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i15 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i15), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i15);
                                    }
                                    i15++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list13.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list13.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list13.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list13.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list13.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list13.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list13.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i15 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i15), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i15);
                                    }
                                    i15++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list13.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list13.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list13.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list13.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list13.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list13.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list13.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list13.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list13.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var111 = rg0.f11501a;
                                        gx2 gx2Var15 = rx2.f11717c;
                                        gx2Var15.getClass();
                                        ug0Var = new ug0(gx2Var15);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i17 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i14 = size5;
                                                        } else if (i17 >= 0) {
                                                            size5 = i17;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i16 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i16), gx2VarMo6996a17)) {
                                                        i14 = i16;
                                                    } else {
                                                        i16++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i14));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var112 = rg0.f11501a;
                                    gx2 gx2Var16 = rx2.f11717c;
                                    gx2Var16.getClass();
                                    ug0Var = new ug0(gx2Var16);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list13.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list13.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list13.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var113 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list13.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list13.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list13.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list13.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var114 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list13.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list13.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list13.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list13.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var117 = rg0.f11501a;
                                        gx2 gx2Var18 = rx2.f11717c;
                                        gx2Var18.getClass();
                                        ug0Var2 = new ug0(gx2Var18);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i16 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i16), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i16));
                                                }
                                                i16++;
                                            }
                                            ug0 ug0Var115 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var116 = rg0.f11501a;
                                        gx2 gx2Var17 = rx2.f11717c;
                                        gx2Var17.getClass();
                                        ug0Var2 = new ug0(gx2Var17);
                                    }
                                } else {
                                    ug0 ug0Var118 = rg0.f11501a;
                                    gx2 gx2Var19 = rx2.f11717c;
                                    gx2Var19.getClass();
                                    ug0Var2 = new ug0(gx2Var19);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list13.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list13.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list13.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list13.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var119 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list13.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list13.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list13.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var1110 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list13.iterator();
                                Object[] objArr2 = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i18 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i18 == -1 || i18 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i18 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list13.iterator();
                                Object[] objArr3 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i19 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i19 == -1 || i19 == 1) {
                                        objArr3 = true;
                                    } else {
                                        if (i19 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr3 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list13.size() / 2);
                                int iM7893m = v41.m7893m(0, list13.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list13.get(i16)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list13.get(i16 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i16 != iM7893m) {
                                            i16 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 23:
                final List list13 = (List) obj;
                list13.getClass();
                final int i13 = 12;
                return new vt0() { // from class: ka
                    /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                    /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000.vt0
                    public final Object invoke(Object obj3) {
                        gx2 gx2VarMo6996a;
                        C0306eb c0306ebM3547G;
                        gx2 gx2VarMo6996a2;
                        C0306eb c0306ebM3547G2;
                        ug0 ug0Var;
                        gx2 gx2VarMo6996a3;
                        C0306eb c0306ebM3547G3;
                        ug0 ug0Var2;
                        int i14 = i13;
                        int i15 = -1;
                        List list14 = list13;
                        int i16 = 1;
                        int i17 = 0;
                        kp1 kp1Var = (kp1) obj3;
                        switch (i14) {
                            case 0:
                                kp1Var.getClass();
                                if (list14.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list14.size()));
                                    throw null;
                                }
                                rg0 rg0Var = (rg0) ((vt0) list14.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                rg0 rg0Var2 = (rg0) ((vt0) list14.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                if (listMo2206a == null) {
                                    return tg0.f12374d;
                                }
                                lValueOf.getClass();
                                long jLongValue = lValueOf.longValue();
                                if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                    return tg0.f12374d;
                                }
                                if (jLongValue < 0) {
                                    jLongValue += (long) listMo2206a.size();
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                Object obj4 = listMo2206a.get((int) jLongValue);
                                obj4.getClass();
                                return new ug0((gx2) obj4);
                            case 1:
                                kp1Var.getClass();
                                if (list14.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list14.size()));
                                    throw null;
                                }
                                rg0 rg0Var3 = (rg0) ((vt0) list14.get(0)).invoke(kp1Var);
                                if (rg0Var3.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var3.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                gx2VarMo6996a7.getClass();
                                if (gx2VarMo6996a7.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a7.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                if (listMo2206a2.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                int size = listMo2206a2.size();
                                while (i16 < size) {
                                    g00 g00Var = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a2.get(i16), gx2Var) == nx2.f8725a) {
                                        gx2Var = (gx2) listMo2206a2.get(i16);
                                    }
                                    i16++;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                gx2Var.getClass();
                                return new ug0(gx2Var);
                            case 2:
                                kp1Var.getClass();
                                if (list14.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list14.size()));
                                    throw null;
                                }
                                rg0 rg0Var4 = (rg0) ((vt0) list14.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                rg0 rg0Var5 = (rg0) ((vt0) list14.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                if (listMo2206a3 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf.getClass();
                                if (numValueOf.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                int iIntValue = numValueOf.intValue();
                                int size2 = listM5437W.size();
                                if (iIntValue > size2) {
                                    iIntValue = size2;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                return w11.m8120B(listM5437W.subList(0, iIntValue));
                            case 3:
                                kp1Var.getClass();
                                if (list14.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list14.size()));
                                    throw null;
                                }
                                rg0 rg0Var6 = (rg0) ((vt0) list14.get(0)).invoke(kp1Var);
                                if (rg0Var6.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var6.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                gx2VarMo6996a11.getClass();
                                if (gx2VarMo6996a11.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a11.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                if (listMo2206a4.isEmpty()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                int size3 = listMo2206a4.size();
                                while (i16 < size3) {
                                    g00 g00Var2 = ox2.f10017a;
                                    if (ox2.m6364a((gx2) listMo2206a4.get(i16), gx2Var2) == nx2.f8727c) {
                                        gx2Var2 = (gx2) listMo2206a4.get(i16);
                                    }
                                    i16++;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                gx2Var2.getClass();
                                return new ug0(gx2Var2);
                            case 4:
                                kp1Var.getClass();
                                if (list14.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list14.size()));
                                    throw null;
                                }
                                rg0 rg0Var7 = (rg0) ((vt0) list14.get(0)).invoke(kp1Var);
                                if (rg0Var7.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var7.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                gx2VarMo6996a12.getClass();
                                if (gx2VarMo6996a12.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a12.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                rg0 rg0Var8 = (rg0) ((vt0) list14.get(1)).invoke(kp1Var);
                                if (rg0Var8.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                if (iM3554O < 0) {
                                    return sg0.f11959d;
                                }
                                int size4 = listMo2206a5.size();
                                if (iM3554O > size4) {
                                    iM3554O = size4;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                            case 5:
                                kp1Var.getClass();
                                if (list14.size() != 3) {
                                    iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list14.size()));
                                    throw null;
                                }
                                rg0 rg0Var9 = (rg0) ((vt0) list14.get(0)).invoke(kp1Var);
                                rg0 rg0Var10 = (rg0) ((vt0) list14.get(1)).invoke(kp1Var);
                                rg0 rg0Var11 = (rg0) ((vt0) list14.get(2)).invoke(kp1Var);
                                if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                if (gx2VarMo6996a16 != null) {
                                    rx2 rx2Var = rx2.f11715a;
                                    if (gx2VarMo6996a16.m3564Y()) {
                                        ug0 ug0Var112 = rg0.f11501a;
                                        gx2 gx2Var16 = rx2.f11717c;
                                        gx2Var16.getClass();
                                        ug0Var = new ug0(gx2Var16);
                                    } else {
                                        if (!gx2VarMo6996a16.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                        if (gx2VarMo6996a17 == null) {
                                            ug0 ug0Var9 = rg0.f11501a;
                                            gx2 gx2Var4 = rx2.f11717c;
                                            gx2Var4.getClass();
                                            ug0Var = new ug0(gx2Var4);
                                        } else {
                                            List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                            if (mb1.m5298b(strM3557R, "last")) {
                                                int size5 = listMo2206a6.size() - 1;
                                                if (size5 >= 0) {
                                                    while (true) {
                                                        int i18 = size5 - 1;
                                                        g00 g00Var3 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                            i15 = size5;
                                                        } else if (i18 >= 0) {
                                                            size5 = i18;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (!mb1.m5298b(strM3557R, "first")) {
                                                    return sg0.f11959d;
                                                }
                                                int size6 = listMo2206a6.size();
                                                while (i17 < size6) {
                                                    g00 g00Var4 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a6.get(i17), gx2VarMo6996a17)) {
                                                        i15 = i17;
                                                    } else {
                                                        i17++;
                                                    }
                                                }
                                            }
                                            ug0 ug0Var10 = rg0.f11501a;
                                            ug0Var = new ug0(rx2.m7125k(i15));
                                        }
                                    }
                                } else {
                                    ug0 ug0Var113 = rg0.f11501a;
                                    gx2 gx2Var17 = rx2.f11717c;
                                    gx2Var17.getClass();
                                    ug0Var = new ug0(gx2Var17);
                                }
                                return ug0Var;
                            case 6:
                                kp1Var.getClass();
                                if (list14.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list14.size()));
                                    throw null;
                                }
                                rg0 rg0Var12 = (rg0) ((vt0) list14.get(0)).invoke(kp1Var);
                                if (rg0Var12.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var12.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                gx2VarMo6996a18.getClass();
                                if (gx2VarMo6996a18.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a18.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                if (listMo2206a7.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var114 = rg0.f11501a;
                                Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                objM5432R.getClass();
                                return new ug0((gx2) objM5432R);
                            case 7:
                                kp1Var.getClass();
                                if (list14.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list14.size()));
                                    throw null;
                                }
                                rg0 rg0Var13 = (rg0) ((vt0) list14.get(0)).invoke(kp1Var);
                                gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                rg0 rg0Var14 = (rg0) ((vt0) list14.get(1)).invoke(kp1Var);
                                gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                if (listMo2206a8 == null) {
                                    return tg0.f12374d;
                                }
                                numValueOf2.getClass();
                                if (numValueOf2.intValue() < 0) {
                                    return sg0.f11959d;
                                }
                                List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                int iIntValue2 = numValueOf2.intValue();
                                int size7 = listM5437W2.size();
                                if (iIntValue2 > size7) {
                                    iIntValue2 = size7;
                                }
                                ug0 ug0Var115 = rg0.f11501a;
                                return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                            case 8:
                                kp1Var.getClass();
                                if (list14.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list14.size()));
                                    throw null;
                                }
                                rg0 rg0Var15 = (rg0) ((vt0) list14.get(0)).invoke(kp1Var);
                                rg0 rg0Var16 = (rg0) ((vt0) list14.get(1)).invoke(kp1Var);
                                if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                if (gx2VarMo6996a22 != null) {
                                    rx2 rx2Var2 = rx2.f11715a;
                                    if (gx2VarMo6996a22.m3564Y()) {
                                        ug0 ug0Var118 = rg0.f11501a;
                                        gx2 gx2Var19 = rx2.f11717c;
                                        gx2Var19.getClass();
                                        ug0Var2 = new ug0(gx2Var19);
                                    } else {
                                        if (!gx2VarMo6996a22.m3560U()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                        if (gx2VarMo6996a23 != null) {
                                            List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                            ArrayList arrayList = new ArrayList();
                                            int size8 = listMo2206a9.size();
                                            while (i17 < size8) {
                                                g00 g00Var5 = ox2.f10017a;
                                                if (rx2.m7132r((gx2) listMo2206a9.get(i17), gx2VarMo6996a23)) {
                                                    arrayList.add(rx2.m7125k(i17));
                                                }
                                                i17++;
                                            }
                                            ug0 ug0Var116 = rg0.f11501a;
                                            return w11.m8120B(arrayList);
                                        }
                                        ug0 ug0Var117 = rg0.f11501a;
                                        gx2 gx2Var18 = rx2.f11717c;
                                        gx2Var18.getClass();
                                        ug0Var2 = new ug0(gx2Var18);
                                    }
                                } else {
                                    ug0 ug0Var119 = rg0.f11501a;
                                    gx2 gx2Var110 = rx2.f11717c;
                                    gx2Var110.getClass();
                                    ug0Var2 = new ug0(gx2Var110);
                                }
                                return ug0Var2;
                            case 9:
                                kp1Var.getClass();
                                if (list14.size() != 2) {
                                    iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list14.size()));
                                    throw null;
                                }
                                rg0 rg0Var17 = (rg0) ((vt0) list14.get(0)).invoke(kp1Var);
                                if (rg0Var17.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var17.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                gx2VarMo6996a24.getClass();
                                if (gx2VarMo6996a24.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a24.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                rg0 rg0Var18 = (rg0) ((vt0) list14.get(1)).invoke(kp1Var);
                                if (rg0Var18.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                    return sg0.f11959d;
                                }
                                int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                if (iM3554O2 < 0) {
                                    return sg0.f11959d;
                                }
                                int size9 = listMo2206a10.size();
                                if (iM3554O2 > size9) {
                                    iM3554O2 = size9;
                                }
                                ug0 ug0Var1110 = rg0.f11501a;
                                return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                            case 10:
                                kp1Var.getClass();
                                if (list14.size() != 1) {
                                    iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list14.size()));
                                    throw null;
                                }
                                rg0 rg0Var19 = (rg0) ((vt0) list14.get(0)).invoke(kp1Var);
                                if (rg0Var19.mo6997b()) {
                                    return sg0.f11959d;
                                }
                                if (rg0Var19.mo6998c()) {
                                    return rg0.f11503c;
                                }
                                gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                gx2VarMo6996a26.getClass();
                                if (gx2VarMo6996a26.m3564Y()) {
                                    return rg0.f11503c;
                                }
                                if (!gx2VarMo6996a26.m3560U()) {
                                    return sg0.f11959d;
                                }
                                List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                if (listMo2206a11.isEmpty()) {
                                    return tg0.f12374d;
                                }
                                ug0 ug0Var1111 = rg0.f11501a;
                                Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                objM5426L.getClass();
                                return new ug0((gx2) objM5426L);
                            case 11:
                                Iterator it = list14.iterator();
                                Object[] objArr2 = false;
                                while (it.hasNext()) {
                                    rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                    if (rg0Var20.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                    int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                    int i19 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                    if (i19 == -1 || i19 == 1) {
                                        objArr2 = true;
                                    } else {
                                        if (i19 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a27.m3548H()) {
                                            return rg0.f11502b;
                                        }
                                    }
                                }
                                return objArr2 != false ? rg0.f11503c : rg0.f11501a;
                            case 12:
                                Iterator it2 = list14.iterator();
                                Object[] objArr3 = false;
                                while (it2.hasNext()) {
                                    rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                    if (rg0Var21.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                    int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                    int i110 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                    if (i110 == -1 || i110 == 1) {
                                        objArr3 = true;
                                    } else {
                                        if (i110 != 2) {
                                            return sg0.f11959d;
                                        }
                                        if (gx2VarMo6996a28.m3548H()) {
                                            return rg0.f11501a;
                                        }
                                    }
                                }
                                return objArr3 != false ? rg0.f11503c : rg0.f11502b;
                            default:
                                kp1Var.getClass();
                                HashMap map = new HashMap(list14.size() / 2);
                                int iM7893m = v41.m7893m(0, list14.size() - 1, 2);
                                if (iM7893m >= 0) {
                                    while (true) {
                                        gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list14.get(i17)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a29 == null) {
                                            return sg0.f11959d;
                                        }
                                        if (!gx2VarMo6996a29.m3566a0()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list14.get(i17 + 1)).invoke(kp1Var)).mo6996a();
                                        if (gx2VarMo6996a30 == null) {
                                            return sg0.f11959d;
                                        }
                                        String strM3557R2 = gx2VarMo6996a29.m3557R();
                                        strM3557R2.getClass();
                                        if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                            return sg0.f11959d;
                                        }
                                        if (i17 != iM7893m) {
                                            i17 += 2;
                                        }
                                    }
                                }
                                return new ug0(rx2.m7130p(map));
                        }
                    }
                };
            case 24:
                List list14 = (List) obj;
                list14.getClass();
                if (list14.size() == 1) {
                    return new C0330ez((vt0) list14.get(0), i);
                }
                iw2.m4262l("IsNull function should have exactly 1 params, but %d were given.", Integer.valueOf(list14.size()));
                throw null;
            case 25:
                List list15 = (List) obj;
                list15.getClass();
                if (list15.size() == 1) {
                    return new C0330ez((vt0) list15.get(0), i3);
                }
                iw2.m4262l("IsNotNull function should have exactly 1 params, but %d were given.", Integer.valueOf(list15.size()));
                throw null;
            case 26:
                final List list16 = (List) obj;
                list16.getClass();
                if (list16.size() % 2 == 0) {
                    final int i14 = 13;
                    return new vt0() { // from class: ka
                        /* JADX WARN: Code duplicated, block: B:152:0x02c0  */
                        /* JADX WARN: Code duplicated, block: B:258:0x04da  */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000.vt0
                        public final Object invoke(Object obj3) {
                            gx2 gx2VarMo6996a;
                            C0306eb c0306ebM3547G;
                            gx2 gx2VarMo6996a2;
                            C0306eb c0306ebM3547G2;
                            ug0 ug0Var;
                            gx2 gx2VarMo6996a3;
                            C0306eb c0306ebM3547G3;
                            ug0 ug0Var2;
                            int i15 = i14;
                            int i16 = -1;
                            List list17 = list16;
                            int i17 = 1;
                            int i18 = 0;
                            kp1 kp1Var = (kp1) obj3;
                            switch (i15) {
                                case 0:
                                    kp1Var.getClass();
                                    if (list17.size() != 2) {
                                        iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list17.size()));
                                        throw null;
                                    }
                                    rg0 rg0Var = (rg0) ((vt0) list17.get(0)).invoke(kp1Var);
                                    gx2 gx2VarMo6996a4 = rg0Var.mo6996a();
                                    List listMo2206a = (gx2VarMo6996a4 == null || !gx2VarMo6996a4.m3560U() || (gx2VarMo6996a = rg0Var.mo6996a()) == null || (c0306ebM3547G = gx2VarMo6996a.m3547G()) == null) ? null : c0306ebM3547G.mo2206a();
                                    rg0 rg0Var2 = (rg0) ((vt0) list17.get(1)).invoke(kp1Var);
                                    gx2 gx2VarMo6996a5 = rg0Var2.mo6996a();
                                    if (gx2VarMo6996a5 == null || !gx2VarMo6996a5.m3562W()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a6 = rg0Var2.mo6996a();
                                    Long lValueOf = gx2VarMo6996a6 != null ? Long.valueOf(gx2VarMo6996a6.m3554O()) : null;
                                    if (listMo2206a == null) {
                                        return tg0.f12374d;
                                    }
                                    lValueOf.getClass();
                                    long jLongValue = lValueOf.longValue();
                                    if (jLongValue >= listMo2206a.size() || jLongValue < (-listMo2206a.size())) {
                                        return tg0.f12374d;
                                    }
                                    if (jLongValue < 0) {
                                        jLongValue += (long) listMo2206a.size();
                                    }
                                    ug0 ug0Var3 = rg0.f11501a;
                                    Object obj4 = listMo2206a.get((int) jLongValue);
                                    obj4.getClass();
                                    return new ug0((gx2) obj4);
                                case 1:
                                    kp1Var.getClass();
                                    if (list17.size() != 1) {
                                        iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list17.size()));
                                        throw null;
                                    }
                                    rg0 rg0Var3 = (rg0) ((vt0) list17.get(0)).invoke(kp1Var);
                                    if (rg0Var3.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    if (rg0Var3.mo6998c()) {
                                        return rg0.f11503c;
                                    }
                                    gx2 gx2VarMo6996a7 = rg0Var3.mo6996a();
                                    gx2VarMo6996a7.getClass();
                                    if (gx2VarMo6996a7.m3564Y()) {
                                        return rg0.f11503c;
                                    }
                                    if (!gx2VarMo6996a7.m3560U()) {
                                        return sg0.f11959d;
                                    }
                                    List listMo2206a2 = gx2VarMo6996a7.m3547G().mo2206a();
                                    if (listMo2206a2.isEmpty()) {
                                        return rg0.f11503c;
                                    }
                                    gx2 gx2Var = (gx2) listMo2206a2.get(0);
                                    int size = listMo2206a2.size();
                                    while (i17 < size) {
                                        g00 g00Var = ox2.f10017a;
                                        if (ox2.m6364a((gx2) listMo2206a2.get(i17), gx2Var) == nx2.f8725a) {
                                            gx2Var = (gx2) listMo2206a2.get(i17);
                                        }
                                        i17++;
                                    }
                                    ug0 ug0Var4 = rg0.f11501a;
                                    gx2Var.getClass();
                                    return new ug0(gx2Var);
                                case 2:
                                    kp1Var.getClass();
                                    if (list17.size() != 2) {
                                        iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list17.size()));
                                        throw null;
                                    }
                                    rg0 rg0Var4 = (rg0) ((vt0) list17.get(0)).invoke(kp1Var);
                                    gx2 gx2VarMo6996a8 = rg0Var4.mo6996a();
                                    List listMo2206a3 = (gx2VarMo6996a8 == null || !gx2VarMo6996a8.m3560U() || (gx2VarMo6996a2 = rg0Var4.mo6996a()) == null || (c0306ebM3547G2 = gx2VarMo6996a2.m3547G()) == null) ? null : c0306ebM3547G2.mo2206a();
                                    rg0 rg0Var5 = (rg0) ((vt0) list17.get(1)).invoke(kp1Var);
                                    gx2 gx2VarMo6996a9 = rg0Var5.mo6996a();
                                    if (gx2VarMo6996a9 == null || !gx2VarMo6996a9.m3562W()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a10 = rg0Var5.mo6996a();
                                    Integer numValueOf = gx2VarMo6996a10 != null ? Integer.valueOf((int) gx2VarMo6996a10.m3554O()) : null;
                                    if (listMo2206a3 == null) {
                                        return tg0.f12374d;
                                    }
                                    numValueOf.getClass();
                                    if (numValueOf.intValue() < 0) {
                                        return sg0.f11959d;
                                    }
                                    List listM5437W = AbstractC0617ms.m5437W(listMo2206a3, new C0562la(new C0453ia(1), 1));
                                    int iIntValue = numValueOf.intValue();
                                    int size2 = listM5437W.size();
                                    if (iIntValue > size2) {
                                        iIntValue = size2;
                                    }
                                    ug0 ug0Var5 = rg0.f11501a;
                                    return w11.m8120B(listM5437W.subList(0, iIntValue));
                                case 3:
                                    kp1Var.getClass();
                                    if (list17.size() != 1) {
                                        iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list17.size()));
                                        throw null;
                                    }
                                    rg0 rg0Var6 = (rg0) ((vt0) list17.get(0)).invoke(kp1Var);
                                    if (rg0Var6.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    if (rg0Var6.mo6998c()) {
                                        return rg0.f11503c;
                                    }
                                    gx2 gx2VarMo6996a11 = rg0Var6.mo6996a();
                                    gx2VarMo6996a11.getClass();
                                    if (gx2VarMo6996a11.m3564Y()) {
                                        return rg0.f11503c;
                                    }
                                    if (!gx2VarMo6996a11.m3560U()) {
                                        return sg0.f11959d;
                                    }
                                    List listMo2206a4 = gx2VarMo6996a11.m3547G().mo2206a();
                                    if (listMo2206a4.isEmpty()) {
                                        return rg0.f11503c;
                                    }
                                    gx2 gx2Var2 = (gx2) listMo2206a4.get(0);
                                    int size3 = listMo2206a4.size();
                                    while (i17 < size3) {
                                        g00 g00Var2 = ox2.f10017a;
                                        if (ox2.m6364a((gx2) listMo2206a4.get(i17), gx2Var2) == nx2.f8727c) {
                                            gx2Var2 = (gx2) listMo2206a4.get(i17);
                                        }
                                        i17++;
                                    }
                                    ug0 ug0Var6 = rg0.f11501a;
                                    gx2Var2.getClass();
                                    return new ug0(gx2Var2);
                                case 4:
                                    kp1Var.getClass();
                                    if (list17.size() != 2) {
                                        iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list17.size()));
                                        throw null;
                                    }
                                    rg0 rg0Var7 = (rg0) ((vt0) list17.get(0)).invoke(kp1Var);
                                    if (rg0Var7.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    if (rg0Var7.mo6998c()) {
                                        return rg0.f11503c;
                                    }
                                    gx2 gx2VarMo6996a12 = rg0Var7.mo6996a();
                                    gx2VarMo6996a12.getClass();
                                    if (gx2VarMo6996a12.m3564Y()) {
                                        return rg0.f11503c;
                                    }
                                    if (!gx2VarMo6996a12.m3560U()) {
                                        return sg0.f11959d;
                                    }
                                    List listMo2206a5 = gx2VarMo6996a12.m3547G().mo2206a();
                                    rg0 rg0Var8 = (rg0) ((vt0) list17.get(1)).invoke(kp1Var);
                                    if (rg0Var8.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a13 = rg0Var8.mo6996a();
                                    if (gx2VarMo6996a13 == null || !gx2VarMo6996a13.m3562W()) {
                                        return sg0.f11959d;
                                    }
                                    int iM3554O = (int) gx2VarMo6996a13.m3554O();
                                    if (iM3554O < 0) {
                                        return sg0.f11959d;
                                    }
                                    int size4 = listMo2206a5.size();
                                    if (iM3554O > size4) {
                                        iM3554O = size4;
                                    }
                                    ug0 ug0Var7 = rg0.f11501a;
                                    return w11.m8120B(listMo2206a5.subList(listMo2206a5.size() - iM3554O, listMo2206a5.size()));
                                case 5:
                                    kp1Var.getClass();
                                    if (list17.size() != 3) {
                                        iw2.m4262l("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list17.size()));
                                        throw null;
                                    }
                                    rg0 rg0Var9 = (rg0) ((vt0) list17.get(0)).invoke(kp1Var);
                                    rg0 rg0Var10 = (rg0) ((vt0) list17.get(1)).invoke(kp1Var);
                                    rg0 rg0Var11 = (rg0) ((vt0) list17.get(2)).invoke(kp1Var);
                                    if (rg0Var9.mo6997b() || rg0Var10.mo6997b() || rg0Var11.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a14 = rg0Var11.mo6996a();
                                    if (gx2VarMo6996a14 == null || !gx2VarMo6996a14.m3566a0()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a15 = rg0Var11.mo6996a();
                                    String strM3557R = gx2VarMo6996a15 != null ? gx2VarMo6996a15.m3557R() : null;
                                    gx2 gx2VarMo6996a16 = rg0Var9.mo6996a();
                                    if (gx2VarMo6996a16 != null) {
                                        rx2 rx2Var = rx2.f11715a;
                                        if (gx2VarMo6996a16.m3564Y()) {
                                            ug0 ug0Var113 = rg0.f11501a;
                                            gx2 gx2Var17 = rx2.f11717c;
                                            gx2Var17.getClass();
                                            ug0Var = new ug0(gx2Var17);
                                        } else {
                                            if (!gx2VarMo6996a16.m3560U()) {
                                                return sg0.f11959d;
                                            }
                                            gx2 gx2VarMo6996a17 = rg0Var10.mo6996a();
                                            if (gx2VarMo6996a17 == null) {
                                                ug0 ug0Var9 = rg0.f11501a;
                                                gx2 gx2Var4 = rx2.f11717c;
                                                gx2Var4.getClass();
                                                ug0Var = new ug0(gx2Var4);
                                            } else {
                                                List listMo2206a6 = gx2VarMo6996a16.m3547G().mo2206a();
                                                if (mb1.m5298b(strM3557R, "last")) {
                                                    int size5 = listMo2206a6.size() - 1;
                                                    if (size5 >= 0) {
                                                        while (true) {
                                                            int i19 = size5 - 1;
                                                            g00 g00Var3 = ox2.f10017a;
                                                            if (rx2.m7132r((gx2) listMo2206a6.get(size5), gx2VarMo6996a17)) {
                                                                i16 = size5;
                                                            } else if (i19 >= 0) {
                                                                size5 = i19;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (!mb1.m5298b(strM3557R, "first")) {
                                                        return sg0.f11959d;
                                                    }
                                                    int size6 = listMo2206a6.size();
                                                    while (i18 < size6) {
                                                        g00 g00Var4 = ox2.f10017a;
                                                        if (rx2.m7132r((gx2) listMo2206a6.get(i18), gx2VarMo6996a17)) {
                                                            i16 = i18;
                                                        } else {
                                                            i18++;
                                                        }
                                                    }
                                                }
                                                ug0 ug0Var10 = rg0.f11501a;
                                                ug0Var = new ug0(rx2.m7125k(i16));
                                            }
                                        }
                                    } else {
                                        ug0 ug0Var114 = rg0.f11501a;
                                        gx2 gx2Var18 = rx2.f11717c;
                                        gx2Var18.getClass();
                                        ug0Var = new ug0(gx2Var18);
                                    }
                                    return ug0Var;
                                case 6:
                                    kp1Var.getClass();
                                    if (list17.size() != 1) {
                                        iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list17.size()));
                                        throw null;
                                    }
                                    rg0 rg0Var12 = (rg0) ((vt0) list17.get(0)).invoke(kp1Var);
                                    if (rg0Var12.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    if (rg0Var12.mo6998c()) {
                                        return rg0.f11503c;
                                    }
                                    gx2 gx2VarMo6996a18 = rg0Var12.mo6996a();
                                    gx2VarMo6996a18.getClass();
                                    if (gx2VarMo6996a18.m3564Y()) {
                                        return rg0.f11503c;
                                    }
                                    if (!gx2VarMo6996a18.m3560U()) {
                                        return sg0.f11959d;
                                    }
                                    List listMo2206a7 = gx2VarMo6996a18.m3547G().mo2206a();
                                    if (listMo2206a7.isEmpty()) {
                                        return tg0.f12374d;
                                    }
                                    ug0 ug0Var115 = rg0.f11501a;
                                    Object objM5432R = AbstractC0617ms.m5432R(listMo2206a7);
                                    objM5432R.getClass();
                                    return new ug0((gx2) objM5432R);
                                case 7:
                                    kp1Var.getClass();
                                    if (list17.size() != 2) {
                                        iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list17.size()));
                                        throw null;
                                    }
                                    rg0 rg0Var13 = (rg0) ((vt0) list17.get(0)).invoke(kp1Var);
                                    gx2 gx2VarMo6996a19 = rg0Var13.mo6996a();
                                    List listMo2206a8 = (gx2VarMo6996a19 == null || !gx2VarMo6996a19.m3560U() || (gx2VarMo6996a3 = rg0Var13.mo6996a()) == null || (c0306ebM3547G3 = gx2VarMo6996a3.m3547G()) == null) ? null : c0306ebM3547G3.mo2206a();
                                    rg0 rg0Var14 = (rg0) ((vt0) list17.get(1)).invoke(kp1Var);
                                    gx2 gx2VarMo6996a20 = rg0Var14.mo6996a();
                                    if (gx2VarMo6996a20 == null || !gx2VarMo6996a20.m3562W()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a21 = rg0Var14.mo6996a();
                                    Integer numValueOf2 = gx2VarMo6996a21 != null ? Integer.valueOf((int) gx2VarMo6996a21.m3554O()) : null;
                                    if (listMo2206a8 == null) {
                                        return tg0.f12374d;
                                    }
                                    numValueOf2.getClass();
                                    if (numValueOf2.intValue() < 0) {
                                        return sg0.f11959d;
                                    }
                                    List listM5437W2 = AbstractC0617ms.m5437W(listMo2206a8, new C0562la(new C0453ia(0), 0));
                                    int iIntValue2 = numValueOf2.intValue();
                                    int size7 = listM5437W2.size();
                                    if (iIntValue2 > size7) {
                                        iIntValue2 = size7;
                                    }
                                    ug0 ug0Var116 = rg0.f11501a;
                                    return w11.m8120B(listM5437W2.subList(0, iIntValue2));
                                case 8:
                                    kp1Var.getClass();
                                    if (list17.size() != 2) {
                                        iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list17.size()));
                                        throw null;
                                    }
                                    rg0 rg0Var15 = (rg0) ((vt0) list17.get(0)).invoke(kp1Var);
                                    rg0 rg0Var16 = (rg0) ((vt0) list17.get(1)).invoke(kp1Var);
                                    if (rg0Var15.mo6997b() || rg0Var16.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a22 = rg0Var15.mo6996a();
                                    if (gx2VarMo6996a22 != null) {
                                        rx2 rx2Var2 = rx2.f11715a;
                                        if (gx2VarMo6996a22.m3564Y()) {
                                            ug0 ug0Var119 = rg0.f11501a;
                                            gx2 gx2Var110 = rx2.f11717c;
                                            gx2Var110.getClass();
                                            ug0Var2 = new ug0(gx2Var110);
                                        } else {
                                            if (!gx2VarMo6996a22.m3560U()) {
                                                return sg0.f11959d;
                                            }
                                            gx2 gx2VarMo6996a23 = rg0Var16.mo6996a();
                                            if (gx2VarMo6996a23 != null) {
                                                List listMo2206a9 = gx2VarMo6996a22.m3547G().mo2206a();
                                                ArrayList arrayList = new ArrayList();
                                                int size8 = listMo2206a9.size();
                                                while (i18 < size8) {
                                                    g00 g00Var5 = ox2.f10017a;
                                                    if (rx2.m7132r((gx2) listMo2206a9.get(i18), gx2VarMo6996a23)) {
                                                        arrayList.add(rx2.m7125k(i18));
                                                    }
                                                    i18++;
                                                }
                                                ug0 ug0Var117 = rg0.f11501a;
                                                return w11.m8120B(arrayList);
                                            }
                                            ug0 ug0Var118 = rg0.f11501a;
                                            gx2 gx2Var19 = rx2.f11717c;
                                            gx2Var19.getClass();
                                            ug0Var2 = new ug0(gx2Var19);
                                        }
                                    } else {
                                        ug0 ug0Var1110 = rg0.f11501a;
                                        gx2 gx2Var111 = rx2.f11717c;
                                        gx2Var111.getClass();
                                        ug0Var2 = new ug0(gx2Var111);
                                    }
                                    return ug0Var2;
                                case 9:
                                    kp1Var.getClass();
                                    if (list17.size() != 2) {
                                        iw2.m4262l("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list17.size()));
                                        throw null;
                                    }
                                    rg0 rg0Var17 = (rg0) ((vt0) list17.get(0)).invoke(kp1Var);
                                    if (rg0Var17.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    if (rg0Var17.mo6998c()) {
                                        return rg0.f11503c;
                                    }
                                    gx2 gx2VarMo6996a24 = rg0Var17.mo6996a();
                                    gx2VarMo6996a24.getClass();
                                    if (gx2VarMo6996a24.m3564Y()) {
                                        return rg0.f11503c;
                                    }
                                    if (!gx2VarMo6996a24.m3560U()) {
                                        return sg0.f11959d;
                                    }
                                    List listMo2206a10 = gx2VarMo6996a24.m3547G().mo2206a();
                                    rg0 rg0Var18 = (rg0) ((vt0) list17.get(1)).invoke(kp1Var);
                                    if (rg0Var18.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    gx2 gx2VarMo6996a25 = rg0Var18.mo6996a();
                                    if (gx2VarMo6996a25 == null || !gx2VarMo6996a25.m3562W()) {
                                        return sg0.f11959d;
                                    }
                                    int iM3554O2 = (int) gx2VarMo6996a25.m3554O();
                                    if (iM3554O2 < 0) {
                                        return sg0.f11959d;
                                    }
                                    int size9 = listMo2206a10.size();
                                    if (iM3554O2 > size9) {
                                        iM3554O2 = size9;
                                    }
                                    ug0 ug0Var1111 = rg0.f11501a;
                                    return w11.m8120B(listMo2206a10.subList(0, iM3554O2));
                                case 10:
                                    kp1Var.getClass();
                                    if (list17.size() != 1) {
                                        iw2.m4262l("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list17.size()));
                                        throw null;
                                    }
                                    rg0 rg0Var19 = (rg0) ((vt0) list17.get(0)).invoke(kp1Var);
                                    if (rg0Var19.mo6997b()) {
                                        return sg0.f11959d;
                                    }
                                    if (rg0Var19.mo6998c()) {
                                        return rg0.f11503c;
                                    }
                                    gx2 gx2VarMo6996a26 = rg0Var19.mo6996a();
                                    gx2VarMo6996a26.getClass();
                                    if (gx2VarMo6996a26.m3564Y()) {
                                        return rg0.f11503c;
                                    }
                                    if (!gx2VarMo6996a26.m3560U()) {
                                        return sg0.f11959d;
                                    }
                                    List listMo2206a11 = gx2VarMo6996a26.m3547G().mo2206a();
                                    if (listMo2206a11.isEmpty()) {
                                        return tg0.f12374d;
                                    }
                                    ug0 ug0Var1112 = rg0.f11501a;
                                    Object objM5426L = AbstractC0617ms.m5426L(listMo2206a11);
                                    objM5426L.getClass();
                                    return new ug0((gx2) objM5426L);
                                case 11:
                                    Iterator it = list17.iterator();
                                    Object[] objArr2 = false;
                                    while (it.hasNext()) {
                                        rg0 rg0Var20 = (rg0) ((vt0) it.next()).invoke(kp1Var);
                                        if (rg0Var20.mo6997b()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a27 = rg0Var20.mo6996a();
                                        int iM3559T = gx2VarMo6996a27 != null ? gx2VarMo6996a27.m3559T() : 0;
                                        int i110 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                                        if (i110 == -1 || i110 == 1) {
                                            objArr2 = true;
                                        } else {
                                            if (i110 != 2) {
                                                return sg0.f11959d;
                                            }
                                            if (!gx2VarMo6996a27.m3548H()) {
                                                return rg0.f11502b;
                                            }
                                        }
                                    }
                                    return objArr2 != false ? rg0.f11503c : rg0.f11501a;
                                case 12:
                                    Iterator it2 = list17.iterator();
                                    Object[] objArr3 = false;
                                    while (it2.hasNext()) {
                                        rg0 rg0Var21 = (rg0) ((vt0) it2.next()).invoke(kp1Var);
                                        if (rg0Var21.mo6997b()) {
                                            return sg0.f11959d;
                                        }
                                        gx2 gx2VarMo6996a28 = rg0Var21.mo6996a();
                                        int iM3559T2 = gx2VarMo6996a28 != null ? gx2VarMo6996a28.m3559T() : 0;
                                        int i111 = iM3559T2 == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T2)];
                                        if (i111 == -1 || i111 == 1) {
                                            objArr3 = true;
                                        } else {
                                            if (i111 != 2) {
                                                return sg0.f11959d;
                                            }
                                            if (gx2VarMo6996a28.m3548H()) {
                                                return rg0.f11501a;
                                            }
                                        }
                                    }
                                    return objArr3 != false ? rg0.f11503c : rg0.f11502b;
                                default:
                                    kp1Var.getClass();
                                    HashMap map = new HashMap(list17.size() / 2);
                                    int iM7893m = v41.m7893m(0, list17.size() - 1, 2);
                                    if (iM7893m >= 0) {
                                        while (true) {
                                            gx2 gx2VarMo6996a29 = ((rg0) ((vt0) list17.get(i18)).invoke(kp1Var)).mo6996a();
                                            if (gx2VarMo6996a29 == null) {
                                                return sg0.f11959d;
                                            }
                                            if (!gx2VarMo6996a29.m3566a0()) {
                                                return sg0.f11959d;
                                            }
                                            gx2 gx2VarMo6996a30 = ((rg0) ((vt0) list17.get(i18 + 1)).invoke(kp1Var)).mo6996a();
                                            if (gx2VarMo6996a30 == null) {
                                                return sg0.f11959d;
                                            }
                                            String strM3557R2 = gx2VarMo6996a29.m3557R();
                                            strM3557R2.getClass();
                                            if (map.put(strM3557R2, gx2VarMo6996a30) != null) {
                                                return sg0.f11959d;
                                            }
                                            if (i18 != iM7893m) {
                                                i18 += 2;
                                            }
                                        }
                                    }
                                    return new ug0(rx2.m7130p(map));
                            }
                        }
                    };
                }
                iw2.m4262l("Function should have even number of params, but %d were given.", Integer.valueOf(list16.size()));
                throw null;
            case 27:
                return Payments.sortedPlans$lambda$0((Map.Entry) obj);
            case 28:
                return Payments.sortedPlans$lambda$1((Map.Entry) obj);
            default:
                return Payments.sortedMethods$lambda$0((Map.Entry) obj);
        }
    }

    public /* synthetic */ C0488ja(int i) {
        this.f6083a = i;
    }
}

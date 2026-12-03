package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: ca */
/* JADX INFO: loaded from: classes.dex */
public final class C0099ca implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1623a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vt0 f1624b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ vt0 f1625c;

    public /* synthetic */ C0099ca(vt0 vt0Var, vt0 vt0Var2, int i) {
        this.f1623a = i;
        this.f1624b = vt0Var;
        this.f1625c = vt0Var2;
    }

    /* JADX INFO: renamed from: b */
    private final Object m1356b(Object obj) {
        Object jg1Var;
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        rg0 rg0Var = (rg0) this.f1624b.invoke(kp1Var);
        if (rg0Var.mo6997b()) {
            return sg0.f11959d;
        }
        rg0 rg0Var2 = (rg0) this.f1625c.invoke(kp1Var);
        if (rg0Var2.mo6997b()) {
            return sg0.f11959d;
        }
        try {
            gx2 gx2VarMo6996a = rg0Var.mo6996a();
            gx2 gx2VarMo6996a2 = rg0Var2.mo6996a();
            int iM3559T = gx2VarMo6996a != null ? gx2VarMo6996a.m3559T() : 0;
            int i = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
            Object jg1Var2 = null;
            if (i == -1 || i == 1) {
                jg1Var = null;
            } else if (i == 5) {
                jg1Var = new jg1(gx2VarMo6996a.m3554O());
            } else {
                if (i != 6) {
                    return sg0.f11959d;
                }
                jg1Var = new fc0(gx2VarMo6996a.m3550K());
            }
            int iM3559T2 = gx2VarMo6996a2 != null ? gx2VarMo6996a2.m3559T() : 0;
            int i2 = iM3559T2 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T2)];
            if (i2 != -1 && i2 != 1) {
                if (i2 == 5) {
                    jg1Var2 = new jg1(gx2VarMo6996a2.m3554O());
                } else {
                    if (i2 != 6) {
                        return sg0.f11959d;
                    }
                    jg1Var2 = new fc0(gx2VarMo6996a2.m3550K());
                }
            }
            if (jg1Var != null && jg1Var2 != null) {
                if (jg1Var instanceof jg1) {
                    if (jg1Var2 instanceof jg1) {
                        long j = ((jg1) jg1Var).f6177a;
                        long j2 = ((jg1) jg1Var2).f6177a;
                        ug0 ug0Var = rg0.f11501a;
                        return w11.m8121C(Math.subtractExact(j, j2));
                    }
                    if (!(jg1Var2 instanceof fc0)) {
                        throw new C0961vt(5);
                    }
                    double d = ((jg1) jg1Var).f6177a;
                    double d2 = ((fc0) jg1Var2).f3880a;
                    ug0 ug0Var2 = rg0.f11501a;
                    return w11.m8119A(d - d2);
                }
                if (!(jg1Var instanceof fc0)) {
                    throw new C0961vt(5);
                }
                if (jg1Var2 instanceof fc0) {
                    double d3 = ((fc0) jg1Var).f3880a;
                    double d4 = ((fc0) jg1Var2).f3880a;
                    ug0 ug0Var3 = rg0.f11501a;
                    return w11.m8119A(d3 - d4);
                }
                if (!(jg1Var2 instanceof jg1)) {
                    return sg0.f11959d;
                }
                double d5 = ((fc0) jg1Var).f3880a;
                double d6 = ((jg1) jg1Var2).f6177a;
                ug0 ug0Var4 = rg0.f11501a;
                return w11.m8119A(d5 - d6);
            }
            return rg0.f11503c;
        } catch (Exception unused) {
            return sg0.f11959d;
        }
    }

    /* JADX INFO: renamed from: c */
    private final Object m1357c(Object obj) {
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        rg0 rg0Var = (rg0) this.f1624b.invoke(kp1Var);
        if (rg0Var.mo6997b()) {
            return sg0.f11959d;
        }
        rg0 rg0Var2 = (rg0) this.f1625c.invoke(kp1Var);
        if (rg0Var2.mo6997b()) {
            return sg0.f11959d;
        }
        try {
            gx2 gx2VarMo6996a = rg0Var.mo6996a();
            gx2 gx2VarMo6996a2 = rg0Var2.mo6996a();
            int iM3559T = gx2VarMo6996a2 != null ? gx2VarMo6996a2.m3559T() : 0;
            int i = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
            if (i == -1 || i == 1) {
                return rg0.f11503c;
            }
            if (i != 2) {
                return sg0.f11959d;
            }
            List<gx2> listMo2206a = gx2VarMo6996a2.m3547G().mo2206a();
            listMo2206a.getClass();
            if (gx2VarMo6996a == null) {
                return rg0.f11502b;
            }
            uw2 uw2Var = AbstractC0636na.f8301a;
            for (gx2 gx2Var : listMo2206a) {
                g00 g00Var = ox2.f10017a;
                boolean zM7132r = rx2.m7132r(gx2VarMo6996a, gx2Var);
                if (zM7132r) {
                    return rg0.f11502b;
                }
                if (zM7132r) {
                    throw new C0961vt(5);
                }
            }
            return rg0.f11501a;
        } catch (Exception unused) {
            return sg0.f11959d;
        }
    }

    /* JADX INFO: renamed from: d */
    private final Object m1358d(Object obj) {
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        rg0 rg0Var = (rg0) this.f1624b.invoke(kp1Var);
        if (rg0Var.mo6997b()) {
            return sg0.f11959d;
        }
        rg0 rg0Var2 = (rg0) this.f1625c.invoke(kp1Var);
        if (rg0Var2.mo6997b()) {
            return sg0.f11959d;
        }
        try {
            gx2 gx2VarMo6996a = rg0Var.mo6996a();
            gx2 gx2VarMo6996a2 = rg0Var2.mo6996a();
            ug0 ug0Var = rg0.f11501a;
            nx2 nx2VarM6364a = ox2.m6364a(gx2VarMo6996a, gx2VarMo6996a2);
            boolean z = true;
            if (AbstractC0324et.f3665a[nx2VarM6364a.ordinal()] != 1) {
                z = false;
            }
            return w11.m8125z(z);
        } catch (Exception unused) {
            return sg0.f11959d;
        }
    }

    /* JADX INFO: renamed from: e */
    private final Object m1359e(Object obj) {
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        rg0 rg0Var = (rg0) this.f1624b.invoke(kp1Var);
        if (rg0Var.mo6997b()) {
            return sg0.f11959d;
        }
        rg0 rg0Var2 = (rg0) this.f1625c.invoke(kp1Var);
        if (rg0Var2.mo6997b()) {
            return sg0.f11959d;
        }
        try {
            gx2 gx2VarMo6996a = rg0Var.mo6996a();
            gx2 gx2VarMo6996a2 = rg0Var2.mo6996a();
            ug0 ug0Var = rg0.f11501a;
            int iOrdinal = ox2.m6364a(gx2VarMo6996a, gx2VarMo6996a2).ordinal();
            boolean z = true;
            if (iOrdinal != 1 && iOrdinal != 2) {
                z = false;
            }
            return w11.m8125z(z);
        } catch (Exception unused) {
            return sg0.f11959d;
        }
    }

    /* JADX INFO: renamed from: f */
    private final Object m1360f(Object obj) {
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        rg0 rg0Var = (rg0) this.f1624b.invoke(kp1Var);
        if (rg0Var.mo6997b()) {
            return sg0.f11959d;
        }
        rg0 rg0Var2 = (rg0) this.f1625c.invoke(kp1Var);
        if (rg0Var2.mo6997b()) {
            return sg0.f11959d;
        }
        try {
            gx2 gx2VarMo6996a = rg0Var.mo6996a();
            gx2 gx2VarMo6996a2 = rg0Var2.mo6996a();
            ug0 ug0Var = rg0.f11501a;
            return w11.m8125z(AbstractC0324et.f3665a[ox2.m6364a(gx2VarMo6996a, gx2VarMo6996a2).ordinal()] == 3);
        } catch (Exception unused) {
            return sg0.f11959d;
        }
    }

    /* JADX INFO: renamed from: g */
    private final Object m1361g(Object obj) {
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        rg0 rg0Var = (rg0) this.f1624b.invoke(kp1Var);
        if (rg0Var.mo6997b()) {
            return sg0.f11959d;
        }
        rg0 rg0Var2 = (rg0) this.f1625c.invoke(kp1Var);
        if (rg0Var2.mo6997b()) {
            return sg0.f11959d;
        }
        try {
            gx2 gx2VarMo6996a = rg0Var.mo6996a();
            gx2 gx2VarMo6996a2 = rg0Var2.mo6996a();
            ug0 ug0Var = rg0.f11501a;
            int iOrdinal = ox2.m6364a(gx2VarMo6996a, gx2VarMo6996a2).ordinal();
            boolean z = true;
            if (iOrdinal != 0 && iOrdinal != 1) {
                z = false;
            }
            return w11.m8125z(z);
        } catch (Exception unused) {
            return sg0.f11959d;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX INFO: renamed from: h */
    private final Object m1362h(Object obj) {
        Map mapM7004w;
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        rg0 rg0Var = (rg0) this.f1624b.invoke(kp1Var);
        if (rg0Var.mo6997b()) {
            return sg0.f11959d;
        }
        rg0 rg0Var2 = (rg0) this.f1625c.invoke(kp1Var);
        if (rg0Var2.mo6997b()) {
            return sg0.f11959d;
        }
        try {
            gx2 gx2VarMo6996a = rg0Var.mo6996a();
            gx2 gx2VarMo6996a2 = rg0Var2.mo6996a();
            if (gx2VarMo6996a == null) {
                mapM7004w = null;
            } else {
                rx2 rx2Var = rx2.f11715a;
                if (!gx2VarMo6996a.m3563X() || mb1.m5298b(rx2.f11720f, gx2VarMo6996a.m3555P().m7004w().get("__type__"))) {
                    mapM7004w = null;
                } else {
                    mapM7004w = gx2VarMo6996a.m3555P().m7004w();
                }
            }
            int iM3559T = gx2VarMo6996a2 != null ? gx2VarMo6996a2.m3559T() : 0;
            if ((iM3559T == 0 ? -1 : ti1.f12400a[li2.m5079t(iM3559T)]) != 1) {
                return sg0.f11959d;
            }
            gx2 gx2Var = mapM7004w != null ? (gx2) mapM7004w.get(gx2VarMo6996a2.m3557R()) : null;
            return gx2Var == null ? tg0.f12374d : new ug0(gx2Var);
        } catch (Exception unused) {
            return sg0.f11959d;
        }
    }

    /* JADX INFO: renamed from: i */
    private final Object m1363i(Object obj) {
        gx2 gx2VarMo6996a;
        gx2 gx2VarMo6996a2;
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        rg0 rg0Var = (rg0) this.f1624b.invoke(kp1Var);
        if (rg0Var.mo6997b()) {
            return sg0.f11959d;
        }
        rg0 rg0Var2 = (rg0) this.f1625c.invoke(kp1Var);
        if (rg0Var2.mo6997b()) {
            return sg0.f11959d;
        }
        gx2 gx2VarMo6996a3 = rg0Var.mo6996a();
        int iM3559T = gx2VarMo6996a3 != null ? gx2VarMo6996a3.m3559T() : 0;
        int i = iM3559T == 0 ? -1 : sw2.f12135a[li2.m5079t(iM3559T)];
        kw1 kw1VarM4892a = null;
        if (i == -1 || i == 1) {
            gx2VarMo6996a = null;
        } else {
            if (iM3559T != 6) {
                return sg0.f11959d;
            }
            gx2VarMo6996a = rg0Var.mo6996a();
        }
        gx2 gx2VarMo6996a4 = rg0Var2.mo6996a();
        int iM3559T2 = gx2VarMo6996a4 != null ? gx2VarMo6996a4.m3559T() : 0;
        int i2 = iM3559T2 == 0 ? -1 : sw2.f12135a[li2.m5079t(iM3559T2)];
        if (i2 == -1 || i2 == 1) {
            gx2VarMo6996a2 = null;
        } else {
            if (iM3559T2 != 6) {
                return sg0.f11959d;
            }
            gx2VarMo6996a2 = rg0Var2.mo6996a();
        }
        if (gx2VarMo6996a == null || gx2VarMo6996a2 == null) {
            return rg0.f11503c;
        }
        String strM3557R = gx2VarMo6996a.m3557R();
        String strM3557R2 = gx2VarMo6996a2.m3557R();
        strM3557R.getClass();
        strM3557R2.getClass();
        try {
            kw1VarM4892a = kw1.m4892a(strM3557R2);
        } catch (Exception unused) {
        }
        if (kw1VarM4892a == null) {
            return sg0.f11959d;
        }
        n32 n32Var = kw1VarM4892a.f6983b;
        ug0 ug0Var = rg0.f11501a;
        int[] iArr = new int[(n32Var.f8177d * 2) + 2];
        ja2 ja2Var = new ja2(23, false);
        ja2Var.f6097b = strM3557R;
        return w11.m8125z(n32Var.m5540a(ja2Var, 0, strM3557R.length(), 0, iArr, 1));
    }

    /* JADX INFO: renamed from: j */
    private final Object m1364j(Object obj) {
        gx2 gx2VarMo6996a;
        gx2 gx2VarMo6996a2;
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        rg0 rg0Var = (rg0) this.f1624b.invoke(kp1Var);
        if (rg0Var.mo6997b()) {
            return sg0.f11959d;
        }
        rg0 rg0Var2 = (rg0) this.f1625c.invoke(kp1Var);
        if (rg0Var2.mo6997b()) {
            return sg0.f11959d;
        }
        gx2 gx2VarMo6996a3 = rg0Var.mo6996a();
        int iM3559T = gx2VarMo6996a3 != null ? gx2VarMo6996a3.m3559T() : 0;
        int i = iM3559T == 0 ? -1 : sw2.f12135a[li2.m5079t(iM3559T)];
        kw1 kw1VarM4892a = null;
        if (i == -1 || i == 1) {
            gx2VarMo6996a = null;
        } else {
            if (iM3559T != 6) {
                return sg0.f11959d;
            }
            gx2VarMo6996a = rg0Var.mo6996a();
        }
        gx2 gx2VarMo6996a4 = rg0Var2.mo6996a();
        int iM3559T2 = gx2VarMo6996a4 != null ? gx2VarMo6996a4.m3559T() : 0;
        int i2 = iM3559T2 == 0 ? -1 : sw2.f12135a[li2.m5079t(iM3559T2)];
        if (i2 == -1 || i2 == 1) {
            gx2VarMo6996a2 = null;
        } else {
            if (iM3559T2 != 6) {
                return sg0.f11959d;
            }
            gx2VarMo6996a2 = rg0Var2.mo6996a();
        }
        if (gx2VarMo6996a == null || gx2VarMo6996a2 == null) {
            return rg0.f11503c;
        }
        String strM3557R = gx2VarMo6996a.m3557R();
        String strM3557R2 = gx2VarMo6996a2.m3557R();
        strM3557R.getClass();
        strM3557R2.getClass();
        try {
            kw1VarM4892a = kw1.m4892a(strM3557R2);
        } catch (Exception unused) {
        }
        if (kw1VarM4892a == null) {
            return sg0.f11959d;
        }
        ug0 ug0Var = rg0.f11501a;
        return w11.m8125z(kw1VarM4892a.m4893b(strM3557R));
    }

    /* JADX INFO: renamed from: k */
    private final Object m1365k(Object obj) {
        gx2 gx2VarMo6996a;
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        rg0 rg0Var = (rg0) this.f1624b.invoke(kp1Var);
        if (rg0Var.mo6997b()) {
            return sg0.f11959d;
        }
        rg0 rg0Var2 = (rg0) this.f1625c.invoke(kp1Var);
        if (rg0Var2.mo6997b()) {
            return sg0.f11959d;
        }
        gx2 gx2VarMo6996a2 = rg0Var.mo6996a();
        int iM3559T = gx2VarMo6996a2 != null ? gx2VarMo6996a2.m3559T() : 0;
        int i = iM3559T == 0 ? -1 : sw2.f12135a[li2.m5079t(iM3559T)];
        gx2 gx2VarMo6996a3 = null;
        if (i == -1 || i == 1) {
            gx2VarMo6996a = null;
        } else {
            if (iM3559T != 6) {
                return sg0.f11959d;
            }
            gx2VarMo6996a = rg0Var.mo6996a();
        }
        gx2 gx2VarMo6996a4 = rg0Var2.mo6996a();
        int iM3559T2 = gx2VarMo6996a4 != null ? gx2VarMo6996a4.m3559T() : 0;
        int i2 = iM3559T2 == 0 ? -1 : sw2.f12135a[li2.m5079t(iM3559T2)];
        if (i2 != -1 && i2 != 1) {
            if (iM3559T2 != 6) {
                return sg0.f11959d;
            }
            gx2VarMo6996a3 = rg0Var2.mo6996a();
        }
        return (gx2VarMo6996a == null || gx2VarMo6996a3 == null) ? rg0.f11503c : (rg0) yk2.f15012b.invoke(gx2VarMo6996a.m3557R(), gx2VarMo6996a3.m3557R());
    }

    /* JADX INFO: renamed from: l */
    private final Object m1366l(Object obj) {
        gx2 gx2VarMo6996a;
        kp1 kp1Var = (kp1) obj;
        kp1Var.getClass();
        rg0 rg0Var = (rg0) this.f1624b.invoke(kp1Var);
        if (rg0Var.mo6997b()) {
            return sg0.f11959d;
        }
        rg0 rg0Var2 = (rg0) this.f1625c.invoke(kp1Var);
        if (rg0Var2.mo6997b()) {
            return sg0.f11959d;
        }
        gx2 gx2VarMo6996a2 = rg0Var.mo6996a();
        int iM3559T = gx2VarMo6996a2 != null ? gx2VarMo6996a2.m3559T() : 0;
        int i = iM3559T == 0 ? -1 : sw2.f12135a[li2.m5079t(iM3559T)];
        gx2 gx2VarMo6996a3 = null;
        if (i == -1 || i == 1) {
            gx2VarMo6996a = null;
        } else {
            if (iM3559T != 6) {
                return sg0.f11959d;
            }
            gx2VarMo6996a = rg0Var.mo6996a();
        }
        gx2 gx2VarMo6996a4 = rg0Var2.mo6996a();
        int iM3559T2 = gx2VarMo6996a4 != null ? gx2VarMo6996a4.m3559T() : 0;
        int i2 = iM3559T2 == 0 ? -1 : sw2.f12135a[li2.m5079t(iM3559T2)];
        if (i2 != -1 && i2 != 1) {
            if (iM3559T2 != 6) {
                return sg0.f11959d;
            }
            gx2VarMo6996a3 = rg0Var2.mo6996a();
        }
        return (gx2VarMo6996a == null || gx2VarMo6996a3 == null) ? rg0.f11503c : (rg0) yk2.f15013c.invoke(gx2VarMo6996a.m3557R(), gx2VarMo6996a3.m3557R());
    }

    /* JADX WARN: Code restructure failed: missing block: B:448:0x0757, code lost:
    
        if (r2 < 0.0d) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0806, code lost:
    
        if (r2 < 0.0d) goto L517;
     */
    @Override // p000.vt0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        Object jg1Var;
        int iM3559T;
        double d;
        double d2;
        Object jg1Var2;
        Object jg1Var3;
        Object jg1Var4;
        Object jg1Var5;
        gx2 gx2VarMo6996a;
        gx2 gx2VarMo6996a2;
        int i = this.f1623a;
        Object jg1Var6 = null;
        kw1 kw1VarM4892a = null;
        jg1Var = null;
        Object jg1Var7 = null;
        jg1Var = null;
        Object jg1Var8 = null;
        jg1Var = null;
        Object jg1Var9 = null;
        jg1Var = null;
        Object jg1Var10 = null;
        jg1Var6 = null;
        vt0 vt0Var = this.f1625c;
        vt0 vt0Var2 = this.f1624b;
        switch (i) {
            case 0:
                kp1 kp1Var = (kp1) obj;
                kp1Var.getClass();
                rg0 rg0Var = (rg0) vt0Var2.invoke(kp1Var);
                if (rg0Var.mo6997b()) {
                    return sg0.f11959d;
                }
                rg0 rg0Var2 = (rg0) vt0Var.invoke(kp1Var);
                if (rg0Var2.mo6997b()) {
                    return sg0.f11959d;
                }
                try {
                    gx2 gx2VarMo6996a3 = rg0Var.mo6996a();
                    gx2 gx2VarMo6996a4 = rg0Var2.mo6996a();
                    int iM3559T2 = gx2VarMo6996a3 != null ? gx2VarMo6996a3.m3559T() : 0;
                    int i2 = iM3559T2 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T2)];
                    if (i2 == -1 || i2 == 1) {
                        jg1Var = null;
                    } else if (i2 == 5) {
                        jg1Var = new jg1(gx2VarMo6996a3.m3554O());
                    } else {
                        if (i2 != 6) {
                            return sg0.f11959d;
                        }
                        jg1Var = new fc0(gx2VarMo6996a3.m3550K());
                    }
                    iM3559T = gx2VarMo6996a4 != null ? gx2VarMo6996a4.m3559T() : 0;
                    int i3 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i3 != -1 && i3 != 1) {
                        if (i3 == 5) {
                            jg1Var6 = new jg1(gx2VarMo6996a4.m3554O());
                        } else {
                            if (i3 != 6) {
                                return sg0.f11959d;
                            }
                            jg1Var6 = new fc0(gx2VarMo6996a4.m3550K());
                        }
                    }
                    if (jg1Var != null && jg1Var6 != null) {
                        if (jg1Var instanceof jg1) {
                            if (jg1Var6 instanceof jg1) {
                                d = ((jg1) jg1Var).f6177a;
                                d2 = ((jg1) jg1Var6).f6177a;
                                if (d2 != 0.0d && d != 1.0d) {
                                    if (d == -1.0d && Double.isInfinite(d2)) {
                                        ug0 ug0Var = rg0.f11501a;
                                        return w11.m8119A(1.0d);
                                    }
                                    if (!Double.isNaN(d2) && !Double.isNaN(d)) {
                                        if (d < 0.0d && Math.abs(d) <= Double.MAX_VALUE && !dc0.m2215a(d2)) {
                                            return sg0.f11959d;
                                        }
                                        if (d == 0.0d || d == -0.0d) {
                                        }
                                        ug0 ug0Var2 = rg0.f11501a;
                                        return w11.m8119A(Math.pow(d, d2));
                                    }
                                    ug0 ug0Var3 = rg0.f11501a;
                                    return w11.m8119A(Double.NaN);
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                return w11.m8119A(1.0d);
                            }
                            if (!(jg1Var6 instanceof fc0)) {
                                throw new C0961vt(5);
                            }
                            d = ((jg1) jg1Var).f6177a;
                            d2 = ((fc0) jg1Var6).f3880a;
                            if (d2 != 0.0d && d != 1.0d) {
                                if (d == -1.0d && Double.isInfinite(d2)) {
                                    ug0 ug0Var5 = rg0.f11501a;
                                    return w11.m8119A(1.0d);
                                }
                                if (!Double.isNaN(d2) && !Double.isNaN(d)) {
                                    if (d < 0.0d && Math.abs(d) <= Double.MAX_VALUE && !dc0.m2215a(d2)) {
                                        return sg0.f11959d;
                                    }
                                    if (d == 0.0d || d == -0.0d) {
                                        if (d2 < 0.0d) {
                                        }
                                    }
                                    ug0 ug0Var6 = rg0.f11501a;
                                    return w11.m8119A(Math.pow(d, d2));
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                return w11.m8119A(Double.NaN);
                            }
                            ug0 ug0Var8 = rg0.f11501a;
                            return w11.m8119A(1.0d);
                        }
                        if (!(jg1Var instanceof fc0)) {
                            throw new C0961vt(5);
                        }
                        if (jg1Var6 instanceof fc0) {
                            d = ((fc0) jg1Var).f3880a;
                            d2 = ((fc0) jg1Var6).f3880a;
                            if (d2 != 0.0d && d != 1.0d) {
                                if (d == -1.0d && Double.isInfinite(d2)) {
                                    ug0 ug0Var9 = rg0.f11501a;
                                    return w11.m8119A(1.0d);
                                }
                                if (!Double.isNaN(d2) && !Double.isNaN(d)) {
                                    if (d < 0.0d && Math.abs(d) <= Double.MAX_VALUE && !dc0.m2215a(d2)) {
                                        return sg0.f11959d;
                                    }
                                    if (d == 0.0d || d == -0.0d) {
                                    }
                                    ug0 ug0Var10 = rg0.f11501a;
                                    return w11.m8119A(Math.pow(d, d2));
                                }
                                ug0 ug0Var11 = rg0.f11501a;
                                return w11.m8119A(Double.NaN);
                            }
                            ug0 ug0Var12 = rg0.f11501a;
                            return w11.m8119A(1.0d);
                        }
                        if (!(jg1Var6 instanceof jg1)) {
                            return sg0.f11959d;
                        }
                        d = ((fc0) jg1Var).f3880a;
                        d2 = ((jg1) jg1Var6).f6177a;
                        if (d2 != 0.0d && d != 1.0d) {
                            if (d != -1.0d || !Double.isInfinite(d2)) {
                                if (!Double.isNaN(d2) && !Double.isNaN(d)) {
                                    if (d >= 0.0d || Math.abs(d) > Double.MAX_VALUE || dc0.m2215a(d2)) {
                                        if (d == 0.0d || d == -0.0d) {
                                            if (d2 < 0.0d) {
                                            }
                                        }
                                        ug0 ug0Var13 = rg0.f11501a;
                                        return w11.m8119A(Math.pow(d, d2));
                                    }
                                    return sg0.f11959d;
                                }
                                ug0 ug0Var14 = rg0.f11501a;
                                return w11.m8119A(Double.NaN);
                            }
                            ug0 ug0Var15 = rg0.f11501a;
                            return w11.m8119A(1.0d);
                        }
                        ug0 ug0Var16 = rg0.f11501a;
                        return w11.m8119A(1.0d);
                        return sg0.f11959d;
                    }
                    return rg0.f11503c;
                } catch (Exception unused) {
                    return sg0.f11959d;
                }
            case 1:
                kp1 kp1Var2 = (kp1) obj;
                kp1Var2.getClass();
                rg0 rg0Var3 = (rg0) vt0Var2.invoke(kp1Var2);
                if (rg0Var3.mo6997b()) {
                    return sg0.f11959d;
                }
                rg0 rg0Var4 = (rg0) vt0Var.invoke(kp1Var2);
                if (rg0Var4.mo6997b()) {
                    return sg0.f11959d;
                }
                try {
                    gx2 gx2VarMo6996a5 = rg0Var3.mo6996a();
                    gx2 gx2VarMo6996a6 = rg0Var4.mo6996a();
                    int iM3559T3 = gx2VarMo6996a5 != null ? gx2VarMo6996a5.m3559T() : 0;
                    int i4 = iM3559T3 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T3)];
                    if (i4 == -1 || i4 == 1) {
                        jg1Var2 = null;
                    } else if (i4 == 5) {
                        jg1Var2 = new jg1(gx2VarMo6996a5.m3554O());
                    } else {
                        if (i4 != 6) {
                            return sg0.f11959d;
                        }
                        jg1Var2 = new fc0(gx2VarMo6996a5.m3550K());
                    }
                    iM3559T = gx2VarMo6996a6 != null ? gx2VarMo6996a6.m3559T() : 0;
                    int i5 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i5 != -1 && i5 != 1) {
                        if (i5 == 5) {
                            jg1Var10 = new jg1(gx2VarMo6996a6.m3554O());
                        } else {
                            if (i5 != 6) {
                                return sg0.f11959d;
                            }
                            jg1Var10 = new fc0(gx2VarMo6996a6.m3550K());
                        }
                    }
                    if (jg1Var2 != null && jg1Var10 != null) {
                        if (jg1Var2 instanceof jg1) {
                            if (jg1Var10 instanceof jg1) {
                                long j = ((jg1) jg1Var2).f6177a;
                                long j2 = ((jg1) jg1Var10).f6177a;
                                ug0 ug0Var17 = rg0.f11501a;
                                return w11.m8121C(Math.addExact(j, j2));
                            }
                            if (!(jg1Var10 instanceof fc0)) {
                                throw new C0961vt(5);
                            }
                            double d3 = ((jg1) jg1Var2).f6177a;
                            double d4 = ((fc0) jg1Var10).f3880a;
                            ug0 ug0Var18 = rg0.f11501a;
                            return w11.m8119A(d3 + d4);
                        }
                        if (!(jg1Var2 instanceof fc0)) {
                            throw new C0961vt(5);
                        }
                        if (jg1Var10 instanceof fc0) {
                            double d5 = ((fc0) jg1Var2).f3880a;
                            double d6 = ((fc0) jg1Var10).f3880a;
                            ug0 ug0Var19 = rg0.f11501a;
                            return w11.m8119A(d5 + d6);
                        }
                        if (!(jg1Var10 instanceof jg1)) {
                            return sg0.f11959d;
                        }
                        double d7 = ((fc0) jg1Var2).f3880a;
                        double d8 = ((jg1) jg1Var10).f6177a;
                        ug0 ug0Var20 = rg0.f11501a;
                        return w11.m8119A(d7 + d8);
                    }
                    return rg0.f11503c;
                } catch (Exception unused2) {
                    return sg0.f11959d;
                }
            case 2:
                kp1 kp1Var3 = (kp1) obj;
                kp1Var3.getClass();
                rg0 rg0Var5 = (rg0) vt0Var2.invoke(kp1Var3);
                if (rg0Var5.mo6997b()) {
                    return sg0.f11959d;
                }
                rg0 rg0Var6 = (rg0) vt0Var.invoke(kp1Var3);
                if (rg0Var6.mo6997b()) {
                    return sg0.f11959d;
                }
                try {
                    gx2 gx2VarMo6996a7 = rg0Var5.mo6996a();
                    gx2 gx2VarMo6996a8 = rg0Var6.mo6996a();
                    int iM3559T4 = gx2VarMo6996a7 != null ? gx2VarMo6996a7.m3559T() : 0;
                    int i6 = iM3559T4 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T4)];
                    if (i6 == -1 || i6 == 1) {
                        jg1Var3 = null;
                    } else if (i6 == 5) {
                        jg1Var3 = new jg1(gx2VarMo6996a7.m3554O());
                    } else {
                        if (i6 != 6) {
                            return sg0.f11959d;
                        }
                        jg1Var3 = new fc0(gx2VarMo6996a7.m3550K());
                    }
                    iM3559T = gx2VarMo6996a8 != null ? gx2VarMo6996a8.m3559T() : 0;
                    int i7 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i7 != -1 && i7 != 1) {
                        if (i7 == 5) {
                            jg1Var9 = new jg1(gx2VarMo6996a8.m3554O());
                        } else {
                            if (i7 != 6) {
                                return sg0.f11959d;
                            }
                            jg1Var9 = new fc0(gx2VarMo6996a8.m3550K());
                        }
                    }
                    if (jg1Var3 != null && jg1Var9 != null) {
                        if (jg1Var3 instanceof jg1) {
                            if (jg1Var9 instanceof jg1) {
                                long j3 = ((jg1) jg1Var3).f6177a;
                                long j4 = ((jg1) jg1Var9).f6177a;
                                ug0 ug0Var21 = rg0.f11501a;
                                return w11.m8121C(j3 / j4);
                            }
                            if (!(jg1Var9 instanceof fc0)) {
                                throw new C0961vt(5);
                            }
                            double d9 = ((jg1) jg1Var3).f6177a;
                            double d10 = ((fc0) jg1Var9).f3880a;
                            ug0 ug0Var22 = rg0.f11501a;
                            return w11.m8119A(d9 / d10);
                        }
                        if (!(jg1Var3 instanceof fc0)) {
                            throw new C0961vt(5);
                        }
                        if (jg1Var9 instanceof fc0) {
                            double d11 = ((fc0) jg1Var3).f3880a;
                            double d12 = ((fc0) jg1Var9).f3880a;
                            ug0 ug0Var23 = rg0.f11501a;
                            return w11.m8119A(d11 / d12);
                        }
                        if (!(jg1Var9 instanceof jg1)) {
                            return sg0.f11959d;
                        }
                        double d13 = ((fc0) jg1Var3).f3880a;
                        double d14 = ((jg1) jg1Var9).f6177a;
                        ug0 ug0Var24 = rg0.f11501a;
                        return w11.m8119A(d13 / d14);
                    }
                    return rg0.f11503c;
                } catch (Exception unused3) {
                    return sg0.f11959d;
                }
            case 3:
                kp1 kp1Var4 = (kp1) obj;
                kp1Var4.getClass();
                rg0 rg0Var7 = (rg0) vt0Var2.invoke(kp1Var4);
                if (rg0Var7.mo6997b()) {
                    return sg0.f11959d;
                }
                rg0 rg0Var8 = (rg0) vt0Var.invoke(kp1Var4);
                if (rg0Var8.mo6997b()) {
                    return sg0.f11959d;
                }
                try {
                    gx2 gx2VarMo6996a9 = rg0Var7.mo6996a();
                    gx2 gx2VarMo6996a10 = rg0Var8.mo6996a();
                    int iM3559T5 = gx2VarMo6996a9 != null ? gx2VarMo6996a9.m3559T() : 0;
                    int i8 = iM3559T5 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T5)];
                    if (i8 == -1 || i8 == 1) {
                        jg1Var4 = null;
                    } else if (i8 == 5) {
                        jg1Var4 = new jg1(gx2VarMo6996a9.m3554O());
                    } else {
                        if (i8 != 6) {
                            return sg0.f11959d;
                        }
                        jg1Var4 = new fc0(gx2VarMo6996a9.m3550K());
                    }
                    iM3559T = gx2VarMo6996a10 != null ? gx2VarMo6996a10.m3559T() : 0;
                    int i9 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i9 != -1 && i9 != 1) {
                        if (i9 == 5) {
                            jg1Var8 = new jg1(gx2VarMo6996a10.m3554O());
                        } else {
                            if (i9 != 6) {
                                return sg0.f11959d;
                            }
                            jg1Var8 = new fc0(gx2VarMo6996a10.m3550K());
                        }
                    }
                    if (jg1Var4 != null && jg1Var8 != null) {
                        if (jg1Var4 instanceof jg1) {
                            if (jg1Var8 instanceof jg1) {
                                long j5 = ((jg1) jg1Var4).f6177a;
                                long j6 = ((jg1) jg1Var8).f6177a;
                                ug0 ug0Var25 = rg0.f11501a;
                                return w11.m8121C(j5 % j6);
                            }
                            if (!(jg1Var8 instanceof fc0)) {
                                throw new C0961vt(5);
                            }
                            double d15 = ((jg1) jg1Var4).f6177a;
                            double d16 = ((fc0) jg1Var8).f3880a;
                            ug0 ug0Var26 = rg0.f11501a;
                            return w11.m8119A(d15 % d16);
                        }
                        if (!(jg1Var4 instanceof fc0)) {
                            throw new C0961vt(5);
                        }
                        if (jg1Var8 instanceof fc0) {
                            double d17 = ((fc0) jg1Var4).f3880a;
                            double d18 = ((fc0) jg1Var8).f3880a;
                            ug0 ug0Var27 = rg0.f11501a;
                            return w11.m8119A(d17 % d18);
                        }
                        if (!(jg1Var8 instanceof jg1)) {
                            return sg0.f11959d;
                        }
                        double d19 = ((fc0) jg1Var4).f3880a;
                        double d20 = ((jg1) jg1Var8).f6177a;
                        ug0 ug0Var28 = rg0.f11501a;
                        return w11.m8119A(d19 % d20);
                    }
                    return rg0.f11503c;
                } catch (Exception unused4) {
                    return sg0.f11959d;
                }
            case 4:
                kp1 kp1Var5 = (kp1) obj;
                kp1Var5.getClass();
                rg0 rg0Var9 = (rg0) vt0Var2.invoke(kp1Var5);
                if (rg0Var9.mo6997b()) {
                    return sg0.f11959d;
                }
                rg0 rg0Var10 = (rg0) vt0Var.invoke(kp1Var5);
                if (rg0Var10.mo6997b()) {
                    return sg0.f11959d;
                }
                try {
                    gx2 gx2VarMo6996a11 = rg0Var9.mo6996a();
                    gx2 gx2VarMo6996a12 = rg0Var10.mo6996a();
                    int iM3559T6 = gx2VarMo6996a11 != null ? gx2VarMo6996a11.m3559T() : 0;
                    int i10 = iM3559T6 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T6)];
                    if (i10 == -1 || i10 == 1) {
                        jg1Var5 = null;
                    } else if (i10 == 5) {
                        jg1Var5 = new jg1(gx2VarMo6996a11.m3554O());
                    } else {
                        if (i10 != 6) {
                            return sg0.f11959d;
                        }
                        jg1Var5 = new fc0(gx2VarMo6996a11.m3550K());
                    }
                    iM3559T = gx2VarMo6996a12 != null ? gx2VarMo6996a12.m3559T() : 0;
                    int i11 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i11 != -1 && i11 != 1) {
                        if (i11 == 5) {
                            jg1Var7 = new jg1(gx2VarMo6996a12.m3554O());
                        } else {
                            if (i11 != 6) {
                                return sg0.f11959d;
                            }
                            jg1Var7 = new fc0(gx2VarMo6996a12.m3550K());
                        }
                    }
                    if (jg1Var5 != null && jg1Var7 != null) {
                        if (jg1Var5 instanceof jg1) {
                            if (jg1Var7 instanceof jg1) {
                                long j7 = ((jg1) jg1Var5).f6177a;
                                long j8 = ((jg1) jg1Var7).f6177a;
                                ug0 ug0Var29 = rg0.f11501a;
                                return w11.m8121C(Math.multiplyExact(j7, j8));
                            }
                            if (!(jg1Var7 instanceof fc0)) {
                                throw new C0961vt(5);
                            }
                            double d21 = ((jg1) jg1Var5).f6177a;
                            double d22 = ((fc0) jg1Var7).f3880a;
                            ug0 ug0Var30 = rg0.f11501a;
                            return w11.m8119A(d21 * d22);
                        }
                        if (!(jg1Var5 instanceof fc0)) {
                            throw new C0961vt(5);
                        }
                        if (jg1Var7 instanceof fc0) {
                            double d23 = ((fc0) jg1Var5).f3880a;
                            double d24 = ((fc0) jg1Var7).f3880a;
                            ug0 ug0Var31 = rg0.f11501a;
                            return w11.m8119A(d23 * d24);
                        }
                        if (!(jg1Var7 instanceof jg1)) {
                            return sg0.f11959d;
                        }
                        double d25 = ((fc0) jg1Var5).f3880a;
                        double d26 = ((jg1) jg1Var7).f6177a;
                        ug0 ug0Var32 = rg0.f11501a;
                        return w11.m8119A(d25 * d26);
                    }
                    return rg0.f11503c;
                } catch (Exception unused5) {
                    return sg0.f11959d;
                }
            case 5:
                return m1356b(obj);
            case 6:
                kp1 kp1Var6 = (kp1) obj;
                kp1Var6.getClass();
                rg0 rg0Var11 = (rg0) vt0Var2.invoke(kp1Var6);
                if (rg0Var11.mo6997b()) {
                    return sg0.f11959d;
                }
                rg0 rg0Var12 = (rg0) vt0Var.invoke(kp1Var6);
                if (rg0Var12.mo6997b()) {
                    return sg0.f11959d;
                }
                try {
                    gx2 gx2VarMo6996a13 = rg0Var11.mo6996a();
                    gx2 gx2VarMo6996a14 = rg0Var12.mo6996a();
                    iM3559T = gx2VarMo6996a13 != null ? gx2VarMo6996a13.m3559T() : 0;
                    int i12 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i12 == -1 || i12 == 1) {
                        return rg0.f11503c;
                    }
                    if (i12 != 2) {
                        return sg0.f11959d;
                    }
                    List listMo2206a = gx2VarMo6996a13.m3547G().mo2206a();
                    listMo2206a.getClass();
                    return gx2VarMo6996a14 == null ? rg0.f11502b : AbstractC0636na.m5583a(gx2VarMo6996a14, (x61) listMo2206a);
                } catch (Exception unused6) {
                    return sg0.f11959d;
                }
            case 7:
                kp1 kp1Var7 = (kp1) obj;
                kp1Var7.getClass();
                rg0 rg0Var13 = (rg0) vt0Var2.invoke(kp1Var7);
                if (rg0Var13.mo6997b()) {
                    return sg0.f11959d;
                }
                rg0 rg0Var14 = (rg0) vt0Var.invoke(kp1Var7);
                if (rg0Var14.mo6997b()) {
                    return sg0.f11959d;
                }
                try {
                    gx2 gx2VarMo6996a15 = rg0Var13.mo6996a();
                    gx2 gx2VarMo6996a16 = rg0Var14.mo6996a();
                    iM3559T = gx2VarMo6996a16 != null ? gx2VarMo6996a16.m3559T() : 0;
                    int i13 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i13 == -1 || i13 == 1) {
                        return rg0.f11503c;
                    }
                    if (i13 != 2) {
                        return sg0.f11959d;
                    }
                    List listMo2206a2 = gx2VarMo6996a16.m3547G().mo2206a();
                    listMo2206a2.getClass();
                    return gx2VarMo6996a15 == null ? rg0.f11502b : AbstractC0636na.m5583a(gx2VarMo6996a15, (x61) listMo2206a2);
                } catch (Exception unused7) {
                    return sg0.f11959d;
                }
            case 8:
                return m1357c(obj);
            case 9:
                kp1 kp1Var8 = (kp1) obj;
                kp1Var8.getClass();
                rg0 rg0Var15 = (rg0) vt0Var2.invoke(kp1Var8);
                if (rg0Var15.mo6997b()) {
                    return sg0.f11959d;
                }
                rg0 rg0Var16 = (rg0) vt0Var.invoke(kp1Var8);
                if (rg0Var16.mo6997b()) {
                    return sg0.f11959d;
                }
                try {
                    gx2 gx2VarMo6996a17 = rg0Var15.mo6996a();
                    gx2 gx2VarMo6996a18 = rg0Var16.mo6996a();
                    ug0 ug0Var33 = rg0.f11501a;
                    g00 g00Var = ox2.f10017a;
                    return w11.m8125z(rx2.m7132r(gx2VarMo6996a17, gx2VarMo6996a18));
                } catch (Exception unused8) {
                    return sg0.f11959d;
                }
            case 10:
                kp1 kp1Var9 = (kp1) obj;
                kp1Var9.getClass();
                rg0 rg0Var17 = (rg0) vt0Var2.invoke(kp1Var9);
                if (rg0Var17.mo6997b()) {
                    return sg0.f11959d;
                }
                rg0 rg0Var18 = (rg0) vt0Var.invoke(kp1Var9);
                if (rg0Var18.mo6997b()) {
                    return sg0.f11959d;
                }
                try {
                    gx2 gx2VarMo6996a19 = rg0Var17.mo6996a();
                    gx2 gx2VarMo6996a20 = rg0Var18.mo6996a();
                    ug0 ug0Var34 = rg0.f11501a;
                    g00 g00Var2 = ox2.f10017a;
                    return w11.m8125z(!rx2.m7132r(gx2VarMo6996a19, gx2VarMo6996a20));
                } catch (Exception unused9) {
                    return sg0.f11959d;
                }
            case 11:
                return m1358d(obj);
            case 12:
                return m1359e(obj);
            case 13:
                return m1360f(obj);
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return m1361g(obj);
            case 15:
                return m1362h(obj);
            case 16:
                return m1363i(obj);
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return m1364j(obj);
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return m1365k(obj);
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                return m1366l(obj);
            default:
                kp1 kp1Var10 = (kp1) obj;
                kp1Var10.getClass();
                rg0 rg0Var19 = (rg0) vt0Var2.invoke(kp1Var10);
                if (rg0Var19.mo6997b()) {
                    return sg0.f11959d;
                }
                rg0 rg0Var20 = (rg0) vt0Var.invoke(kp1Var10);
                if (rg0Var20.mo6997b()) {
                    return sg0.f11959d;
                }
                gx2 gx2VarMo6996a21 = rg0Var19.mo6996a();
                int iM3559T7 = gx2VarMo6996a21 != null ? gx2VarMo6996a21.m3559T() : 0;
                int i14 = iM3559T7 == 0 ? -1 : sw2.f12135a[li2.m5079t(iM3559T7)];
                if (i14 == -1 || i14 == 1) {
                    gx2VarMo6996a = null;
                } else {
                    if (iM3559T7 != 6) {
                        return sg0.f11959d;
                    }
                    gx2VarMo6996a = rg0Var19.mo6996a();
                }
                gx2 gx2VarMo6996a22 = rg0Var20.mo6996a();
                iM3559T = gx2VarMo6996a22 != null ? gx2VarMo6996a22.m3559T() : 0;
                int i15 = iM3559T == 0 ? -1 : sw2.f12135a[li2.m5079t(iM3559T)];
                if (i15 == -1 || i15 == 1) {
                    gx2VarMo6996a2 = null;
                } else {
                    if (iM3559T != 6) {
                        return sg0.f11959d;
                    }
                    gx2VarMo6996a2 = rg0Var20.mo6996a();
                }
                if (gx2VarMo6996a == null || gx2VarMo6996a2 == null) {
                    return rg0.f11503c;
                }
                String strM3557R = gx2VarMo6996a.m3557R();
                String strM3557R2 = gx2VarMo6996a2.m3557R();
                strM3557R.getClass();
                strM3557R2.getClass();
                try {
                    kw1VarM4892a = kw1.m4892a(cy0.m2076e(strM3557R2));
                    break;
                } catch (Exception unused10) {
                }
                if (kw1VarM4892a == null) {
                    return sg0.f11959d;
                }
                ug0 ug0Var35 = rg0.f11501a;
                return w11.m8125z(kw1VarM4892a.m4893b(strM3557R));
        }
    }
}

package p000;

import android.os.Build;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public final class vf1 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13353a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vt0 f13354b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ vt0 f13355c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ vt0 f13356d;

    public /* synthetic */ vf1(vt0 vt0Var, vt0 vt0Var2, vt0 vt0Var3, int i) {
        this.f13353a = i;
        this.f13354b = vt0Var;
        this.f13355c = vt0Var2;
        this.f13356d = vt0Var3;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x035c A[Catch: Exception -> 0x0384, TryCatch #2 {Exception -> 0x0384, blocks: (B:91:0x01df, B:93:0x01eb, B:94:0x01ef, B:96:0x0205, B:97:0x0209, B:99:0x021f, B:100:0x0223, B:102:0x022f, B:110:0x0248, B:111:0x024c, B:114:0x0255, B:120:0x026a, B:122:0x0273, B:129:0x0289, B:130:0x028d, B:134:0x029b, B:136:0x02a3, B:138:0x02ca, B:139:0x02ce, B:140:0x02de, B:141:0x02e2, B:165:0x0341, B:143:0x02e6, B:146:0x02ed, B:167:0x034e, B:169:0x035c, B:170:0x035f, B:147:0x02f8, B:150:0x02ff, B:151:0x030a, B:154:0x0311, B:155:0x031d, B:158:0x0324, B:159:0x032f, B:162:0x0336, B:163:0x033b, B:166:0x0344, B:171:0x037e, B:125:0x027b, B:172:0x0381, B:118:0x0260, B:106:0x023a), top: B:201:0x01df }] */
    /* JADX WARN: Code duplicated, block: B:170:0x035f A[Catch: Exception -> 0x0384, TryCatch #2 {Exception -> 0x0384, blocks: (B:91:0x01df, B:93:0x01eb, B:94:0x01ef, B:96:0x0205, B:97:0x0209, B:99:0x021f, B:100:0x0223, B:102:0x022f, B:110:0x0248, B:111:0x024c, B:114:0x0255, B:120:0x026a, B:122:0x0273, B:129:0x0289, B:130:0x028d, B:134:0x029b, B:136:0x02a3, B:138:0x02ca, B:139:0x02ce, B:140:0x02de, B:141:0x02e2, B:165:0x0341, B:143:0x02e6, B:146:0x02ed, B:167:0x034e, B:169:0x035c, B:170:0x035f, B:147:0x02f8, B:150:0x02ff, B:151:0x030a, B:154:0x0311, B:155:0x031d, B:158:0x0324, B:159:0x032f, B:162:0x0336, B:163:0x033b, B:166:0x0344, B:171:0x037e, B:125:0x027b, B:172:0x0381, B:118:0x0260, B:106:0x023a), top: B:201:0x01df }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ad A[Catch: Exception -> 0x01d5, TryCatch #1 {Exception -> 0x01d5, blocks: (B:5:0x0030, B:7:0x003c, B:8:0x0040, B:10:0x0056, B:11:0x005a, B:13:0x0070, B:14:0x0074, B:16:0x0080, B:24:0x0099, B:25:0x009d, B:28:0x00a6, B:34:0x00bb, B:36:0x00c4, B:43:0x00da, B:44:0x00de, B:48:0x00ec, B:50:0x00f4, B:52:0x011b, B:53:0x011f, B:54:0x012f, B:55:0x0133, B:79:0x0192, B:57:0x0137, B:60:0x013e, B:81:0x019f, B:83:0x01ad, B:84:0x01b0, B:61:0x0149, B:64:0x0150, B:65:0x015b, B:68:0x0162, B:69:0x016e, B:72:0x0175, B:73:0x0180, B:76:0x0187, B:77:0x018c, B:80:0x0195, B:85:0x01cf, B:39:0x00cc, B:86:0x01d2, B:32:0x00b1, B:20:0x008b), top: B:200:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b0 A[Catch: Exception -> 0x01d5, TryCatch #1 {Exception -> 0x01d5, blocks: (B:5:0x0030, B:7:0x003c, B:8:0x0040, B:10:0x0056, B:11:0x005a, B:13:0x0070, B:14:0x0074, B:16:0x0080, B:24:0x0099, B:25:0x009d, B:28:0x00a6, B:34:0x00bb, B:36:0x00c4, B:43:0x00da, B:44:0x00de, B:48:0x00ec, B:50:0x00f4, B:52:0x011b, B:53:0x011f, B:54:0x012f, B:55:0x0133, B:79:0x0192, B:57:0x0137, B:60:0x013e, B:81:0x019f, B:83:0x01ad, B:84:0x01b0, B:61:0x0149, B:64:0x0150, B:65:0x015b, B:68:0x0162, B:69:0x016e, B:72:0x0175, B:73:0x0180, B:76:0x0187, B:77:0x018c, B:80:0x0195, B:85:0x01cf, B:39:0x00cc, B:86:0x01d2, B:32:0x00b1, B:20:0x008b), top: B:200:0x0030 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.vt0
    public final Object invoke(Object obj) {
        int iM3559T;
        er2 er2VarM3558S;
        er2 er2VarM4680p;
        er2 er2VarM3558S2;
        er2 er2VarM4677m;
        int i = this.f13353a;
        Long lValueOf = null;
        vt0 vt0Var = this.f13356d;
        vt0 vt0Var2 = this.f13355c;
        vt0 vt0Var3 = this.f13354b;
        switch (i) {
            case 0:
                kp1 kp1Var = (kp1) obj;
                kp1Var.getClass();
                try {
                    rg0 rg0Var = (rg0) vt0Var3.invoke(kp1Var);
                    if (rg0Var.mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a = rg0Var.mo6996a();
                    iM3559T = gx2VarMo6996a != null ? gx2VarMo6996a.m3559T() : 0;
                    int i2 = iM3559T == 0 ? -1 : uf1.f12767a[li2.m5079t(iM3559T)];
                    if (i2 == -1 || i2 == 1) {
                        return (rg0) vt0Var.invoke(kp1Var);
                    }
                    if (i2 != 2) {
                        return sg0.f11959d;
                    }
                    return gx2VarMo6996a.m3548H() ? (rg0) vt0Var2.invoke(kp1Var) : (rg0) vt0Var.invoke(kp1Var);
                } catch (Exception unused) {
                    return sg0.f11959d;
                }
            case 1:
                kp1 kp1Var2 = (kp1) obj;
                kp1Var2.getClass();
                try {
                    if (((rg0) vt0Var3.invoke(kp1Var2)).mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a2 = ((rg0) vt0Var3.invoke(kp1Var2)).mo6996a();
                    if (((rg0) vt0Var2.invoke(kp1Var2)).mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a3 = ((rg0) vt0Var2.invoke(kp1Var2)).mo6996a();
                    if (((rg0) vt0Var.invoke(kp1Var2)).mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a4 = ((rg0) vt0Var.invoke(kp1Var2)).mo6996a();
                    int iM3559T2 = gx2VarMo6996a2 != null ? gx2VarMo6996a2.m3559T() : 0;
                    int i3 = iM3559T2 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T2)];
                    if (i3 == -1 || i3 == 1) {
                        er2VarM3558S = null;
                    } else {
                        if (i3 != 3) {
                            return sg0.f11959d;
                        }
                        er2VarM3558S = gx2VarMo6996a2.m3558S();
                    }
                    int iM3559T3 = gx2VarMo6996a3 != null ? gx2VarMo6996a3.m3559T() : 0;
                    if ((iM3559T3 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T3)]) != 4) {
                        return sg0.f11959d;
                    }
                    String strM3557R = gx2VarMo6996a3.m3557R();
                    strM3557R.getClass();
                    iM3559T = gx2VarMo6996a4 != null ? gx2VarMo6996a4.m3559T() : 0;
                    int i4 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i4 != -1 && i4 != 1) {
                        if (i4 != 5) {
                            return sg0.f11959d;
                        }
                        lValueOf = Long.valueOf(gx2VarMo6996a4.m3554O());
                    }
                    if (er2VarM3558S != null && lValueOf != null) {
                        long jLongValue = lValueOf.longValue();
                        if (Build.VERSION.SDK_INT >= 26) {
                            Instant instantPlus = Instant.ofEpochSecond(er2VarM3558S.m2798x(), er2VarM3558S.m2797w()).plus(jLongValue, gr2.m3468g(k61.m4669c(strM3557R)));
                            if (!k61.m4676l(instantPlus.getNano(), instantPlus.getEpochSecond())) {
                                return sg0.f11959d;
                            }
                            ug0 ug0Var = rg0.f11501a;
                            return w11.m8122D(instantPlus.getNano(), instantPlus.getEpochSecond());
                        }
                        switch (strM3557R.hashCode()) {
                            case -1074026988:
                                if (strM3557R.equals("minute")) {
                                    er2VarM4680p = k61.m4680p(er2VarM3558S, Math.multiplyExact(jLongValue, 60L));
                                    if (!k61.m4676l(er2VarM4680p.m2797w(), er2VarM4680p.m2798x())) {
                                        return sg0.f11959d;
                                    }
                                    ug0 ug0Var2 = rg0.f11501a;
                                    rx2 rx2Var = rx2.f11715a;
                                    fx2 fx2VarM3539b0 = gx2.m3539b0();
                                    fx2VarM3539b0.m3527d();
                                    gx2.m3540t((gx2) fx2VarM3539b0.f4710b, er2VarM4680p);
                                    return new ug0((gx2) fx2VarM3539b0.m3525b());
                                }
                                return sg0.f11959d;
                            case -906279820:
                                if (!strM3557R.equals("second")) {
                                    return sg0.f11959d;
                                }
                                er2VarM4680p = k61.m4680p(er2VarM3558S, jLongValue);
                                if (!k61.m4676l(er2VarM4680p.m2797w(), er2VarM4680p.m2798x())) {
                                    return sg0.f11959d;
                                }
                                ug0 ug0Var3 = rg0.f11501a;
                                rx2 rx2Var2 = rx2.f11715a;
                                fx2 fx2VarM3539b1 = gx2.m3539b0();
                                fx2VarM3539b1.m3527d();
                                gx2.m3540t((gx2) fx2VarM3539b1.f4710b, er2VarM4680p);
                                return new ug0((gx2) fx2VarM3539b1.m3525b());
                            case -368353224:
                                if (!strM3557R.equals("microsecond")) {
                                    return sg0.f11959d;
                                }
                                er2VarM4680p = k61.m4681q(er2VarM3558S, jLongValue / 1000000, (jLongValue % 1000000) * 1000);
                                if (!k61.m4676l(er2VarM4680p.m2797w(), er2VarM4680p.m2798x())) {
                                    return sg0.f11959d;
                                }
                                ug0 ug0Var4 = rg0.f11501a;
                                rx2 rx2Var3 = rx2.f11715a;
                                fx2 fx2VarM3539b2 = gx2.m3539b0();
                                fx2VarM3539b2.m3527d();
                                gx2.m3540t((gx2) fx2VarM3539b2.f4710b, er2VarM4680p);
                                return new ug0((gx2) fx2VarM3539b2.m3525b());
                            case 99228:
                                if (!strM3557R.equals("day")) {
                                    return sg0.f11959d;
                                }
                                er2VarM4680p = k61.m4680p(er2VarM3558S, Math.multiplyExact(jLongValue, 86400L));
                                if (!k61.m4676l(er2VarM4680p.m2797w(), er2VarM4680p.m2798x())) {
                                    return sg0.f11959d;
                                }
                                ug0 ug0Var5 = rg0.f11501a;
                                rx2 rx2Var4 = rx2.f11715a;
                                fx2 fx2VarM3539b3 = gx2.m3539b0();
                                fx2VarM3539b3.m3527d();
                                gx2.m3540t((gx2) fx2VarM3539b3.f4710b, er2VarM4680p);
                                return new ug0((gx2) fx2VarM3539b3.m3525b());
                            case 3208676:
                                if (!strM3557R.equals("hour")) {
                                    return sg0.f11959d;
                                }
                                er2VarM4680p = k61.m4680p(er2VarM3558S, Math.multiplyExact(jLongValue, 3600L));
                                if (!k61.m4676l(er2VarM4680p.m2797w(), er2VarM4680p.m2798x())) {
                                    return sg0.f11959d;
                                }
                                ug0 ug0Var6 = rg0.f11501a;
                                rx2 rx2Var5 = rx2.f11715a;
                                fx2 fx2VarM3539b4 = gx2.m3539b0();
                                fx2VarM3539b4.m3527d();
                                gx2.m3540t((gx2) fx2VarM3539b4.f4710b, er2VarM4680p);
                                return new ug0((gx2) fx2VarM3539b4.m3525b());
                            case 1942410881:
                                if (!strM3557R.equals("millisecond")) {
                                    return sg0.f11959d;
                                }
                                er2VarM4680p = k61.m4681q(er2VarM3558S, jLongValue / 1000, (jLongValue % 1000) * 1000000);
                                if (!k61.m4676l(er2VarM4680p.m2797w(), er2VarM4680p.m2798x())) {
                                    return sg0.f11959d;
                                }
                                ug0 ug0Var7 = rg0.f11501a;
                                rx2 rx2Var6 = rx2.f11715a;
                                fx2 fx2VarM3539b5 = gx2.m3539b0();
                                fx2VarM3539b5.m3527d();
                                gx2.m3540t((gx2) fx2VarM3539b5.f4710b, er2VarM4680p);
                                return new ug0((gx2) fx2VarM3539b5.m3525b());
                            default:
                                return sg0.f11959d;
                        }
                    }
                    return rg0.f11503c;
                } catch (Exception unused2) {
                    return sg0.f11959d;
                }
            default:
                kp1 kp1Var3 = (kp1) obj;
                kp1Var3.getClass();
                try {
                    if (((rg0) vt0Var3.invoke(kp1Var3)).mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a5 = ((rg0) vt0Var3.invoke(kp1Var3)).mo6996a();
                    if (((rg0) vt0Var2.invoke(kp1Var3)).mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a6 = ((rg0) vt0Var2.invoke(kp1Var3)).mo6996a();
                    if (((rg0) vt0Var.invoke(kp1Var3)).mo6997b()) {
                        return sg0.f11959d;
                    }
                    gx2 gx2VarMo6996a7 = ((rg0) vt0Var.invoke(kp1Var3)).mo6996a();
                    int iM3559T4 = gx2VarMo6996a5 != null ? gx2VarMo6996a5.m3559T() : 0;
                    int i5 = iM3559T4 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T4)];
                    if (i5 == -1 || i5 == 1) {
                        er2VarM3558S2 = null;
                    } else {
                        if (i5 != 3) {
                            return sg0.f11959d;
                        }
                        er2VarM3558S2 = gx2VarMo6996a5.m3558S();
                    }
                    int iM3559T5 = gx2VarMo6996a6 != null ? gx2VarMo6996a6.m3559T() : 0;
                    if ((iM3559T5 == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T5)]) != 4) {
                        return sg0.f11959d;
                    }
                    String strM3557R2 = gx2VarMo6996a6.m3557R();
                    strM3557R2.getClass();
                    iM3559T = gx2VarMo6996a7 != null ? gx2VarMo6996a7.m3559T() : 0;
                    int i6 = iM3559T == 0 ? -1 : qw2.f11257a[li2.m5079t(iM3559T)];
                    if (i6 != -1 && i6 != 1) {
                        if (i6 != 5) {
                            return sg0.f11959d;
                        }
                        lValueOf = Long.valueOf(gx2VarMo6996a7.m3554O());
                    }
                    if (er2VarM3558S2 != null && lValueOf != null) {
                        long jLongValue2 = lValueOf.longValue();
                        if (Build.VERSION.SDK_INT >= 26) {
                            Instant instantMinus = Instant.ofEpochSecond(er2VarM3558S2.m2798x(), er2VarM3558S2.m2797w()).minus(jLongValue2, gr2.m3468g(k61.m4669c(strM3557R2)));
                            if (!k61.m4676l(instantMinus.getNano(), instantMinus.getEpochSecond())) {
                                return sg0.f11959d;
                            }
                            ug0 ug0Var8 = rg0.f11501a;
                            return w11.m8122D(instantMinus.getNano(), instantMinus.getEpochSecond());
                        }
                        switch (strM3557R2.hashCode()) {
                            case -1074026988:
                                if (strM3557R2.equals("minute")) {
                                    er2VarM4677m = k61.m4677m(er2VarM3558S2, Math.multiplyExact(jLongValue2, 60L));
                                    if (!k61.m4676l(er2VarM4677m.m2797w(), er2VarM4677m.m2798x())) {
                                        return sg0.f11959d;
                                    }
                                    ug0 ug0Var9 = rg0.f11501a;
                                    rx2 rx2Var7 = rx2.f11715a;
                                    fx2 fx2VarM3539b6 = gx2.m3539b0();
                                    fx2VarM3539b6.m3527d();
                                    gx2.m3540t((gx2) fx2VarM3539b6.f4710b, er2VarM4677m);
                                    return new ug0((gx2) fx2VarM3539b6.m3525b());
                                }
                                return sg0.f11959d;
                            case -906279820:
                                if (!strM3557R2.equals("second")) {
                                    return sg0.f11959d;
                                }
                                er2VarM4677m = k61.m4677m(er2VarM3558S2, jLongValue2);
                                if (!k61.m4676l(er2VarM4677m.m2797w(), er2VarM4677m.m2798x())) {
                                    return sg0.f11959d;
                                }
                                ug0 ug0Var10 = rg0.f11501a;
                                rx2 rx2Var8 = rx2.f11715a;
                                fx2 fx2VarM3539b7 = gx2.m3539b0();
                                fx2VarM3539b7.m3527d();
                                gx2.m3540t((gx2) fx2VarM3539b7.f4710b, er2VarM4677m);
                                return new ug0((gx2) fx2VarM3539b7.m3525b());
                            case -368353224:
                                if (!strM3557R2.equals("microsecond")) {
                                    return sg0.f11959d;
                                }
                                er2VarM4677m = k61.m4678n(er2VarM3558S2, jLongValue2 / 1000000, (jLongValue2 % 1000000) * 1000);
                                if (!k61.m4676l(er2VarM4677m.m2797w(), er2VarM4677m.m2798x())) {
                                    return sg0.f11959d;
                                }
                                ug0 ug0Var11 = rg0.f11501a;
                                rx2 rx2Var9 = rx2.f11715a;
                                fx2 fx2VarM3539b8 = gx2.m3539b0();
                                fx2VarM3539b8.m3527d();
                                gx2.m3540t((gx2) fx2VarM3539b8.f4710b, er2VarM4677m);
                                return new ug0((gx2) fx2VarM3539b8.m3525b());
                            case 99228:
                                if (!strM3557R2.equals("day")) {
                                    return sg0.f11959d;
                                }
                                er2VarM4677m = k61.m4677m(er2VarM3558S2, Math.multiplyExact(jLongValue2, 86400L));
                                if (!k61.m4676l(er2VarM4677m.m2797w(), er2VarM4677m.m2798x())) {
                                    return sg0.f11959d;
                                }
                                ug0 ug0Var12 = rg0.f11501a;
                                rx2 rx2Var10 = rx2.f11715a;
                                fx2 fx2VarM3539b9 = gx2.m3539b0();
                                fx2VarM3539b9.m3527d();
                                gx2.m3540t((gx2) fx2VarM3539b9.f4710b, er2VarM4677m);
                                return new ug0((gx2) fx2VarM3539b9.m3525b());
                            case 3208676:
                                if (!strM3557R2.equals("hour")) {
                                    return sg0.f11959d;
                                }
                                er2VarM4677m = k61.m4677m(er2VarM3558S2, Math.multiplyExact(jLongValue2, 3600L));
                                if (!k61.m4676l(er2VarM4677m.m2797w(), er2VarM4677m.m2798x())) {
                                    return sg0.f11959d;
                                }
                                ug0 ug0Var13 = rg0.f11501a;
                                rx2 rx2Var11 = rx2.f11715a;
                                fx2 fx2VarM3539b10 = gx2.m3539b0();
                                fx2VarM3539b10.m3527d();
                                gx2.m3540t((gx2) fx2VarM3539b10.f4710b, er2VarM4677m);
                                return new ug0((gx2) fx2VarM3539b10.m3525b());
                            case 1942410881:
                                if (!strM3557R2.equals("millisecond")) {
                                    return sg0.f11959d;
                                }
                                er2VarM4677m = k61.m4678n(er2VarM3558S2, jLongValue2 / 1000, (jLongValue2 % 1000) * 1000000);
                                if (!k61.m4676l(er2VarM4677m.m2797w(), er2VarM4677m.m2798x())) {
                                    return sg0.f11959d;
                                }
                                ug0 ug0Var14 = rg0.f11501a;
                                rx2 rx2Var12 = rx2.f11715a;
                                fx2 fx2VarM3539b11 = gx2.m3539b0();
                                fx2VarM3539b11.m3527d();
                                gx2.m3540t((gx2) fx2VarM3539b11.f4710b, er2VarM4677m);
                                return new ug0((gx2) fx2VarM3539b11.m3525b());
                            default:
                                return sg0.f11959d;
                        }
                    }
                    return rg0.f11503c;
                } catch (Exception unused3) {
                    return sg0.f11959d;
                }
        }
    }
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public final class fa3 extends qd3 {
    private static final fa3 zza;
    private int zzd;

    static {
        fa3 fa3Var = new fa3();
        zza = fa3Var;
        qd3.m6731k(fa3.class, fa3Var);
    }

    /* JADX INFO: renamed from: v */
    public static fa3 m3020v() {
        return zza;
    }

    /* JADX INFO: renamed from: w */
    public static fa3 m3021w(hd3 hd3Var, md3 md3Var) {
        return (fa3) qd3.m6735t(zza, hd3Var, md3Var);
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new fa3();
        }
        if (i2 == 4) {
            return new y83(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m3022u() {
        return this.zzd;
    }
}

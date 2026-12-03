package p000;

/* JADX INFO: loaded from: classes.dex */
public final class qr3 extends qd3 {
    private static final qr3 zza;
    private int zzd;
    private int zze;

    static {
        qr3 qr3Var = new qr3();
        zza = qr3Var;
        qd3.m6731k(qr3.class, qr3Var);
    }

    /* JADX INFO: renamed from: w */
    public static pr3 m6834w() {
        return (pr3) zza.m6739q();
    }

    /* JADX INFO: renamed from: x */
    public static qr3 m6835x(hd3 hd3Var, md3 md3Var) {
        return (qr3) qd3.m6735t(zza, hd3Var, md3Var);
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new qr3();
        }
        if (i2 == 4) {
            return new pr3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m6837u() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: v */
    public final int m6838v() {
        return this.zze;
    }
}

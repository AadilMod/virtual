package p000;

/* JADX INFO: loaded from: classes.dex */
public final class lq3 extends qd3 {
    private static final lq3 zza;
    private int zzd;

    static {
        lq3 lq3Var = new lq3();
        zza = lq3Var;
        qd3.m6731k(lq3.class, lq3Var);
    }

    /* JADX INFO: renamed from: v */
    public static kq3 m5136v() {
        return (kq3) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static lq3 m5137w() {
        return zza;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new lq3();
        }
        if (i2 == 4) {
            return new kq3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m5139u() {
        return this.zzd;
    }
}

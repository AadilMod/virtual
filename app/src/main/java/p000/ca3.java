package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ca3 extends qd3 {
    private static final ca3 zza;
    private int zzd;

    static {
        ca3 ca3Var = new ca3();
        zza = ca3Var;
        qd3.m6731k(ca3.class, ca3Var);
    }

    /* JADX INFO: renamed from: v */
    public static ba3 m1368v() {
        return (ba3) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static ca3 m1369w() {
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
            return new ca3();
        }
        if (i2 == 4) {
            return new ba3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m1371u() {
        return this.zzd;
    }
}

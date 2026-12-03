package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ie3 extends qd3 {
    private static final ie3 zza;
    private long zzd;
    private int zze;

    static {
        ie3 ie3Var = new ie3();
        zza = ie3Var;
        qd3.m6731k(ie3.class, ie3Var);
    }

    /* JADX INFO: renamed from: w */
    public static he3 m4013w() {
        return (he3) zza.m6739q();
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new ie3();
        }
        if (i2 == 4) {
            return new he3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m4016u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final long m4017v() {
        return this.zzd;
    }
}

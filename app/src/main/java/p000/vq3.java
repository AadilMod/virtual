package p000;

/* JADX INFO: loaded from: classes.dex */
public final class vq3 extends qd3 {
    private static final vq3 zza;
    private int zzd;

    static {
        vq3 vq3Var = new vq3();
        zza = vq3Var;
        qd3.m6731k(vq3.class, vq3Var);
    }

    /* JADX INFO: renamed from: v */
    public static uq3 m8030v() {
        return (uq3) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static vq3 m8031w() {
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
            return new vq3();
        }
        if (i2 == 4) {
            return new uq3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m8033u() {
        return this.zzd;
    }
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public final class br3 extends qd3 {
    private static final br3 zza;
    private int zzd;

    static {
        br3 br3Var = new br3();
        zza = br3Var;
        qd3.m6731k(br3.class, br3Var);
    }

    /* JADX INFO: renamed from: v */
    public static ar3 m1159v() {
        return (ar3) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static br3 m1160w() {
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
            return new br3();
        }
        if (i2 == 4) {
            return new ar3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m1162u() {
        return this.zzd;
    }
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ir3 extends qd3 {
    private static final ir3 zza;
    private int zzd;
    private int zze;

    static {
        ir3 ir3Var = new ir3();
        zza = ir3Var;
        qd3.m6731k(ir3.class, ir3Var);
    }

    /* JADX INFO: renamed from: w */
    public static hr3 m4196w() {
        return (hr3) zza.m6739q();
    }

    /* JADX INFO: renamed from: x */
    public static ir3 m4197x(hd3 hd3Var, md3 md3Var) {
        return (ir3) qd3.m6735t(zza, hd3Var, md3Var);
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new ir3();
        }
        if (i2 == 4) {
            return new hr3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m4199u() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: v */
    public final int m4200v() {
        return this.zze;
    }
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public final class i83 extends qd3 {
    private static final i83 zza;
    private int zzd;
    private int zze;

    static {
        i83 i83Var = new i83();
        zza = i83Var;
        qd3.m6731k(i83.class, i83Var);
    }

    /* JADX INFO: renamed from: w */
    public static ps3 m3987w() {
        return (ps3) zza.m6739q();
    }

    /* JADX INFO: renamed from: x */
    public static i83 m3988x() {
        return zza;
    }

    /* JADX INFO: renamed from: y */
    public static void m3989y(i83 i83Var, ks3 ks3Var) {
        if (ks3Var != ks3.UNRECOGNIZED) {
            i83Var.zzd = ks3Var.f6930a;
        } else {
            td3.m7498b();
            throw null;
        }
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new i83();
        }
        if (i2 == 4) {
            return new ps3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m3991u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final ks3 m3992v() {
        ks3 ks3VarM4865a = ks3.m4865a(this.zzd);
        return ks3VarM4865a == null ? ks3.UNRECOGNIZED : ks3VarM4865a;
    }
}

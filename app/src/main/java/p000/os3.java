package p000;

/* JADX INFO: loaded from: classes.dex */
public final class os3 extends qd3 {
    private static final os3 zza;
    private int zzd;
    private i83 zze;
    private int zzf;
    private int zzg;

    static {
        os3 os3Var = new os3();
        zza = os3Var;
        qd3.m6731k(os3.class, os3Var);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m6334B(os3 os3Var, i83 i83Var) {
        os3Var.zze = i83Var;
        os3Var.zzd |= 1;
    }

    /* JADX INFO: renamed from: w */
    public static ns3 m6335w() {
        return (ns3) zza.m6739q();
    }

    /* JADX INFO: renamed from: x */
    public static os3 m6336x() {
        return zza;
    }

    /* JADX INFO: renamed from: y */
    public static os3 m6337y(hd3 hd3Var, md3 md3Var) {
        return (os3) qd3.m6735t(zza, hd3Var, md3Var);
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new os3();
        }
        if (i2 == 4) {
            return new ns3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m6338u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: v */
    public final int m6339v() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: z */
    public final i83 m6340z() {
        i83 i83Var = this.zze;
        return i83Var == null ? i83.m3988x() : i83Var;
    }
}

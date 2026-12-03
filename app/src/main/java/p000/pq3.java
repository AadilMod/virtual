package p000;

/* JADX INFO: loaded from: classes.dex */
public final class pq3 extends qd3 {
    private static final pq3 zza;
    private int zzd;
    private tq3 zze;
    private os3 zzf;

    static {
        pq3 pq3Var = new pq3();
        zza = pq3Var;
        qd3.m6731k(pq3.class, pq3Var);
    }

    /* JADX INFO: renamed from: u */
    public static oq3 m6563u() {
        return (oq3) zza.m6739q();
    }

    /* JADX INFO: renamed from: v */
    public static pq3 m6564v(hd3 hd3Var, md3 md3Var) {
        return (pq3) qd3.m6735t(zza, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m6565y(pq3 pq3Var, tq3 tq3Var) {
        pq3Var.zze = tq3Var;
        pq3Var.zzd |= 1;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m6566z(pq3 pq3Var, os3 os3Var) {
        pq3Var.zzf = os3Var;
        pq3Var.zzd |= 2;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new pq3();
        }
        if (i2 == 4) {
            return new oq3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: w */
    public final tq3 m6567w() {
        tq3 tq3Var = this.zze;
        return tq3Var == null ? tq3.m7581w() : tq3Var;
    }

    /* JADX INFO: renamed from: x */
    public final os3 m6568x() {
        os3 os3Var = this.zzf;
        return os3Var == null ? os3.m6336x() : os3Var;
    }
}

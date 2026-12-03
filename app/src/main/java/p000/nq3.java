package p000;

/* JADX INFO: loaded from: classes.dex */
public final class nq3 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final nq3 zzd;
    private int zze;
    private int zzf;
    private rq3 zzg;
    private ms3 zzh;

    static {
        nq3 nq3Var = new nq3();
        zzd = nq3Var;
        qd3.m6731k(nq3.class, nq3Var);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m5674A(nq3 nq3Var, ms3 ms3Var) {
        nq3Var.zzh = ms3Var;
        nq3Var.zze |= 2;
    }

    /* JADX INFO: renamed from: v */
    public static mq3 m5675v() {
        return (mq3) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static nq3 m5676w(hd3 hd3Var, md3 md3Var) {
        return (nq3) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m5677z(nq3 nq3Var, rq3 rq3Var) {
        nq3Var.zzg = rq3Var;
        nq3Var.zze |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new nq3();
        }
        if (i2 == 4) {
            return new mq3(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m5678u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final rq3 m5679x() {
        rq3 rq3Var = this.zzg;
        return rq3Var == null ? rq3.m7077w() : rq3Var;
    }

    /* JADX INFO: renamed from: y */
    public final ms3 m5680y() {
        ms3 ms3Var = this.zzh;
        return ms3Var == null ? ms3.m5453w() : ms3Var;
    }
}

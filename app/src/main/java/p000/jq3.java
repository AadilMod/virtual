package p000;

/* JADX INFO: loaded from: classes.dex */
public final class jq3 extends qd3 {
    private static final jq3 zza;
    private int zzd;
    private int zze;
    private lq3 zzf;

    static {
        jq3 jq3Var = new jq3();
        zza = jq3Var;
        qd3.m6731k(jq3.class, jq3Var);
    }

    /* JADX INFO: renamed from: v */
    public static iq3 m4568v() {
        return (iq3) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static jq3 m4569w(hd3 hd3Var, md3 md3Var) {
        return (jq3) qd3.m6735t(zza, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m4571z(jq3 jq3Var, lq3 lq3Var) {
        jq3Var.zzf = lq3Var;
        jq3Var.zzd |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new jq3();
        }
        if (i2 == 4) {
            return new iq3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m4572u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: x */
    public final lq3 m4573x() {
        lq3 lq3Var = this.zzf;
        return lq3Var == null ? lq3.m5137w() : lq3Var;
    }
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public final class aa3 extends qd3 {
    private static final aa3 zza;
    private int zzd;
    private int zze;
    private ca3 zzf;

    static {
        aa3 aa3Var = new aa3();
        zza = aa3Var;
        qd3.m6731k(aa3.class, aa3Var);
    }

    /* JADX INFO: renamed from: v */
    public static z93 m133v() {
        return (z93) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static aa3 m134w(hd3 hd3Var, md3 md3Var) {
        return (aa3) qd3.m6735t(zza, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m135y(aa3 aa3Var, ca3 ca3Var) {
        aa3Var.zzf = ca3Var;
        aa3Var.zzd |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003ဉ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new aa3();
        }
        if (i2 == 4) {
            return new z93(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m137u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: x */
    public final ca3 m138x() {
        ca3 ca3Var = this.zzf;
        return ca3Var == null ? ca3.m1369w() : ca3Var;
    }
}

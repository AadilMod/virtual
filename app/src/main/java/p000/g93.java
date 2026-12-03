package p000;

/* JADX INFO: loaded from: classes.dex */
public final class g93 extends qd3 {
    private static final g93 zza;
    private int zzd;
    private v83 zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        g93 g93Var = new g93();
        zza = g93Var;
        qd3.m6731k(g93.class, g93Var);
    }

    /* JADX INFO: renamed from: C */
    public static void m3294C(g93 g93Var, int i) {
        if (i != 1) {
            g93Var.zzf = i - 2;
        } else {
            td3.m7498b();
            throw null;
        }
    }

    /* JADX INFO: renamed from: w */
    public static f93 m3295w() {
        return (f93) zza.m6739q();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m3296x(g93 g93Var, v83 v83Var) {
        g93Var.zze = v83Var;
        g93Var.zzd |= 1;
    }

    /* JADX INFO: renamed from: A */
    public final int m3298A() {
        int iM3814r = ho3.m3814r(this.zzh);
        if (iM3814r == 0) {
            return 1;
        }
        return iM3814r;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new g93();
        }
        if (i2 == 4) {
            return new f93(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m3299u() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: v */
    public final v83 m3300v() {
        v83 v83Var = this.zze;
        return v83Var == null ? v83.m7945v() : v83Var;
    }

    /* JADX INFO: renamed from: z */
    public final int m3301z() {
        int i = this.zzf;
        int i2 = 2;
        if (i != 0) {
            if (i == 1) {
                i2 = 3;
            } else if (i != 2) {
                i2 = i != 3 ? 0 : 5;
            } else {
                i2 = 4;
            }
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }
}

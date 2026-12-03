package p000;

/* JADX INFO: loaded from: classes.dex */
public final class n93 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final n93 zzd;
    private int zze;
    private int zzf;
    private p93 zzg;

    static {
        n93 n93Var = new n93();
        zzd = n93Var;
        qd3.m6731k(n93.class, n93Var);
    }

    /* JADX INFO: renamed from: v */
    public static m93 m5578v() {
        return (m93) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static n93 m5579w(hd3 hd3Var, md3 md3Var) {
        return (n93) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m5580y(n93 n93Var, p93 p93Var) {
        n93Var.zzg = p93Var;
        n93Var.zze |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new n93();
        }
        if (i2 == 4) {
            return new m93(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m5581u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final p93 m5582x() {
        p93 p93Var = this.zzg;
        return p93Var == null ? p93.m6435v() : p93Var;
    }
}

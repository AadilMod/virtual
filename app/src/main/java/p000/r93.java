package p000;

/* JADX INFO: loaded from: classes.dex */
public final class r93 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final r93 zzd;
    private int zze;
    private int zzf;
    private t93 zzg;

    static {
        r93 r93Var = new r93();
        zzd = r93Var;
        qd3.m6731k(r93.class, r93Var);
    }

    /* JADX INFO: renamed from: v */
    public static q93 m6929v() {
        return (q93) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static r93 m6930w(hd3 hd3Var, md3 md3Var) {
        return (r93) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m6931y(r93 r93Var, t93 t93Var) {
        r93Var.zzg = t93Var;
        r93Var.zze |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new r93();
        }
        if (i2 == 4) {
            return new q93(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m6932u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final t93 m6933x() {
        t93 t93Var = this.zzg;
        return t93Var == null ? t93.m7467w() : t93Var;
    }
}

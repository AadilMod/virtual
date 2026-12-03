package p000;

/* JADX INFO: loaded from: classes.dex */
public final class yr3 extends qd3 {
    private static final yr3 zza;
    private int zzd;
    private as3 zze;

    static {
        yr3 yr3Var = new yr3();
        zza = yr3Var;
        qd3.m6731k(yr3.class, yr3Var);
    }

    /* JADX INFO: renamed from: u */
    public static xr3 m8936u() {
        return (xr3) zza.m6739q();
    }

    /* JADX INFO: renamed from: v */
    public static yr3 m8937v(hd3 hd3Var, md3 md3Var) {
        return (yr3) qd3.m6735t(zza, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m8938x(yr3 yr3Var, as3 as3Var) {
        yr3Var.zze = as3Var;
        yr3Var.zzd |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new yr3();
        }
        if (i2 == 4) {
            return new xr3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: w */
    public final as3 m8939w() {
        as3 as3Var = this.zze;
        return as3Var == null ? as3.m661x() : as3Var;
    }
}

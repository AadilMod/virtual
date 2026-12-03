package p000;

/* JADX INFO: loaded from: classes.dex */
public final class n83 extends qd3 {
    private static final n83 zza;
    private int zzd;
    private p83 zze;

    static {
        n83 n83Var = new n83();
        zza = n83Var;
        qd3.m6731k(n83.class, n83Var);
    }

    /* JADX INFO: renamed from: u */
    public static m83 m5571u() {
        return (m83) zza.m6739q();
    }

    /* JADX INFO: renamed from: v */
    public static n83 m5572v(hd3 hd3Var, md3 md3Var) {
        return (n83) qd3.m6735t(zza, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m5573x(n83 n83Var, p83 p83Var) {
        n83Var.zze = p83Var;
        n83Var.zzd |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new n83();
        }
        if (i2 == 4) {
            return new m83(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: w */
    public final p83 m5574w() {
        p83 p83Var = this.zze;
        return p83Var == null ? p83.m6429y() : p83Var;
    }
}

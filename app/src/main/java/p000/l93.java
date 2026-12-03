package p000;

/* JADX INFO: loaded from: classes.dex */
public final class l93 extends qd3 {
    private static final l93 zza;
    private int zzd;
    private sd3 zze = ce3.f1673e;

    static {
        l93 l93Var = new l93();
        zza = l93Var;
        qd3.m6731k(l93.class, l93Var);
    }

    /* JADX INFO: renamed from: u */
    public static i93 m4999u() {
        return (i93) zza.m6739q();
    }

    /* JADX INFO: renamed from: v */
    public static void m5000v(l93 l93Var, k93 k93Var) {
        sd3 sd3Var = l93Var.zze;
        if (!((cd3) sd3Var).f1661a) {
            ce3 ce3Var = (ce3) sd3Var;
            int i = ce3Var.f1675c;
            l93Var.zze = ce3Var.m1381d(i + i);
        }
        ((ce3) l93Var.zze).add(k93Var);
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzd", "zze", k93.class});
        }
        if (i2 == 3) {
            return new l93();
        }
        if (i2 == 4) {
            return new i93(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}

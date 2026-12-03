package p000;

/* JADX INFO: loaded from: classes.dex */
public final class d93 extends qd3 {
    private static final d93 zza;
    private int zzf;
    private boolean zzg;
    private String zzd = "";
    private String zze = "";
    private String zzh = "";

    static {
        d93 d93Var = new d93();
        zza = d93Var;
        qd3.m6731k(d93.class, d93Var);
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new d93();
        }
        if (i2 == 4) {
            return new y83(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}

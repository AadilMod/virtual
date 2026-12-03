package p000;

/* JADX INFO: loaded from: classes.dex */
public final class as3 extends qd3 {
    private static final as3 zza;
    private int zzd;
    private gs3 zze;
    private wr3 zzf;
    private int zzg;

    static {
        as3 as3Var = new as3();
        zza = as3Var;
        qd3.m6731k(as3.class, as3Var);
    }

    /* JADX INFO: renamed from: A */
    public static void m658A(as3 as3Var, ur3 ur3Var) {
        if (ur3Var != ur3.UNRECOGNIZED) {
            as3Var.zzg = ur3Var.f12971a;
        } else {
            td3.m7498b();
            throw null;
        }
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m659B(as3 as3Var, gs3 gs3Var) {
        as3Var.zze = gs3Var;
        as3Var.zzd |= 1;
    }

    /* JADX INFO: renamed from: w */
    public static zr3 m660w() {
        return (zr3) zza.m6739q();
    }

    /* JADX INFO: renamed from: x */
    public static as3 m661x() {
        return zza;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m662z(as3 as3Var, wr3 wr3Var) {
        as3Var.zzf = wr3Var;
        as3Var.zzd |= 2;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new as3();
        }
        if (i2 == 4) {
            return new zr3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final ur3 m663u() {
        ur3 ur3Var;
        int i = this.zzg;
        if (i == 0) {
            ur3Var = ur3.UNKNOWN_FORMAT;
        } else if (i == 1) {
            ur3Var = ur3.UNCOMPRESSED;
        } else if (i != 2) {
            ur3Var = i != 3 ? null : ur3.DO_NOT_USE_CRUNCHY_UNCOMPRESSED;
        } else {
            ur3Var = ur3.COMPRESSED;
        }
        return ur3Var == null ? ur3.UNRECOGNIZED : ur3Var;
    }

    /* JADX INFO: renamed from: v */
    public final wr3 m664v() {
        wr3 wr3Var = this.zzf;
        return wr3Var == null ? wr3.m8319v() : wr3Var;
    }

    /* JADX INFO: renamed from: y */
    public final gs3 m665y() {
        gs3 gs3Var = this.zze;
        return gs3Var == null ? gs3.m3509v() : gs3Var;
    }
}

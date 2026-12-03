package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class cs3 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final cs3 zzd;
    private int zze;
    private int zzf;
    private es3 zzg;
    private hd3 zzh = hd3.f4940b;

    static {
        cs3 cs3Var = new cs3();
        zzd = cs3Var;
        qd3.m6731k(cs3.class, cs3Var);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m1883A(cs3 cs3Var, es3 es3Var) {
        cs3Var.zzg = es3Var;
        cs3Var.zze |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static bs3 m1885v() {
        return (bs3) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static cs3 m1886w(hd3 hd3Var, md3 md3Var) {
        return (cs3) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m1887z(cs3 cs3Var, hd3 hd3Var) {
        Objects.requireNonNull(hd3Var);
        cs3Var.zzh = hd3Var;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new cs3();
        }
        if (i2 == 4) {
            return new bs3(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m1888u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final es3 m1889x() {
        es3 es3Var = this.zzg;
        return es3Var == null ? es3.m2809x() : es3Var;
    }

    /* JADX INFO: renamed from: y */
    public final hd3 m1890y() {
        return this.zzh;
    }
}

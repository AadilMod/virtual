package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class xq3 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final xq3 zzd;
    private int zze;
    private int zzf;
    private br3 zzg;
    private hd3 zzh = hd3.f4940b;

    static {
        xq3 xq3Var = new xq3();
        zzd = xq3Var;
        qd3.m6731k(xq3.class, xq3Var);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m8631A(xq3 xq3Var, br3 br3Var) {
        xq3Var.zzg = br3Var;
        xq3Var.zze |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static wq3 m8632v() {
        return (wq3) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static xq3 m8633w(hd3 hd3Var, md3 md3Var) {
        return (xq3) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m8634z(xq3 xq3Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        xq3Var.zzh = gd3Var;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new xq3();
        }
        if (i2 == 4) {
            return new wq3(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m8635u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final br3 m8636x() {
        br3 br3Var = this.zzg;
        return br3Var == null ? br3.m1160w() : br3Var;
    }

    /* JADX INFO: renamed from: y */
    public final hd3 m8637y() {
        return this.zzh;
    }
}

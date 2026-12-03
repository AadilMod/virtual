package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r83 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final r83 zzd;
    private int zze;
    private int zzf;
    private t83 zzg;
    private hd3 zzh = hd3.f4940b;

    static {
        r83 r83Var = new r83();
        zzd = r83Var;
        qd3.m6731k(r83.class, r83Var);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m6920A(r83 r83Var, t83 t83Var) {
        r83Var.zzg = t83Var;
        r83Var.zze |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static q83 m6922v() {
        return (q83) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static r83 m6923w(hd3 hd3Var, md3 md3Var) {
        return (r83) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m6924z(r83 r83Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        r83Var.zzh = gd3Var;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new r83();
        }
        if (i2 == 4) {
            return new q83(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m6925u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final t83 m6926x() {
        t83 t83Var = this.zzg;
        return t83Var == null ? t83.m7459x() : t83Var;
    }

    /* JADX INFO: renamed from: y */
    public final hd3 m6927y() {
        return this.zzh;
    }
}

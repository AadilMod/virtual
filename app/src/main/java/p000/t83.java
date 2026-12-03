package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class t83 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final t83 zzd;
    private int zze;
    private int zzf;
    private p83 zzg;
    private hd3 zzh = hd3.f4940b;

    static {
        t83 t83Var = new t83();
        zzd = t83Var;
        qd3.m6731k(t83.class, t83Var);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m7455A(t83 t83Var, p83 p83Var) {
        t83Var.zzg = p83Var;
        t83Var.zze |= 1;
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m7456B(t83 t83Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        t83Var.zzh = gd3Var;
    }

    /* JADX INFO: renamed from: w */
    public static s83 m7458w() {
        return (s83) zzd.m6739q();
    }

    /* JADX INFO: renamed from: x */
    public static t83 m7459x() {
        return zzd;
    }

    /* JADX INFO: renamed from: y */
    public static t83 m7460y(hd3 hd3Var, md3 md3Var) {
        return (t83) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new t83();
        }
        if (i2 == 4) {
            return new s83(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m7461u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: v */
    public final p83 m7462v() {
        p83 p83Var = this.zzg;
        return p83Var == null ? p83.m6429y() : p83Var;
    }

    /* JADX INFO: renamed from: z */
    public final hd3 m7463z() {
        return this.zzh;
    }
}

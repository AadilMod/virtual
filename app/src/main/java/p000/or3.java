package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class or3 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final or3 zzd;
    private int zze;
    private hd3 zzf = hd3.f4940b;

    static {
        or3 or3Var = new or3();
        zzd = or3Var;
        qd3.m6731k(or3.class, or3Var);
    }

    /* JADX INFO: renamed from: v */
    public static nr3 m6297v() {
        return (nr3) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static or3 m6298w(hd3 hd3Var, md3 md3Var) {
        return (or3) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m6299y(or3 or3Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        or3Var.zzf = gd3Var;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new or3();
        }
        if (i2 == 4) {
            return new nr3(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m6300u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: x */
    public final hd3 m6301x() {
        return this.zzf;
    }
}

package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class kr3 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final kr3 zzd;
    private int zze;
    private hd3 zzf = hd3.f4940b;

    static {
        kr3 kr3Var = new kr3();
        zzd = kr3Var;
        qd3.m6731k(kr3.class, kr3Var);
    }

    /* JADX INFO: renamed from: v */
    public static jr3 m4857v() {
        return (jr3) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static kr3 m4858w(hd3 hd3Var, md3 md3Var) {
        return (kr3) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m4859y(kr3 kr3Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        kr3Var.zzf = gd3Var;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new kr3();
        }
        if (i2 == 4) {
            return new jr3(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m4860u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: x */
    public final hd3 m4861x() {
        return this.zzf;
    }
}

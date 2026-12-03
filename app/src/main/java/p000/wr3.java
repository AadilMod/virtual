package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class wr3 extends qd3 {
    private static final wr3 zza;
    private int zzd;
    private x83 zze;

    static {
        wr3 wr3Var = new wr3();
        zza = wr3Var;
        qd3.m6731k(wr3.class, wr3Var);
    }

    /* JADX INFO: renamed from: u */
    public static vr3 m8318u() {
        return (vr3) zza.m6739q();
    }

    /* JADX INFO: renamed from: v */
    public static wr3 m8319v() {
        return zza;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m8320x(wr3 wr3Var, x83 x83Var) {
        Objects.requireNonNull(x83Var);
        wr3Var.zze = x83Var;
        wr3Var.zzd |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new wr3();
        }
        if (i2 == 4) {
            return new vr3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: w */
    public final x83 m8321w() {
        x83 x83Var = this.zze;
        return x83Var == null ? x83.m8488w() : x83Var;
    }
}

package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ms3 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final ms3 zzd;
    private int zze;
    private int zzf;
    private i83 zzg;
    private hd3 zzh = hd3.f4940b;

    static {
        ms3 ms3Var = new ms3();
        zzd = ms3Var;
        qd3.m6731k(ms3.class, ms3Var);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m5450A(ms3 ms3Var, hd3 hd3Var) {
        Objects.requireNonNull(hd3Var);
        ms3Var.zzh = hd3Var;
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m5451B(ms3 ms3Var, i83 i83Var) {
        ms3Var.zzg = i83Var;
        ms3Var.zze |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static ls3 m5452v() {
        return (ls3) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static ms3 m5453w() {
        return zzd;
    }

    /* JADX INFO: renamed from: x */
    public static ms3 m5454x(hd3 hd3Var, md3 md3Var) {
        return (ms3) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new ms3();
        }
        if (i2 == 4) {
            return new ls3(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m5455u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: y */
    public final i83 m5456y() {
        i83 i83Var = this.zzg;
        return i83Var == null ? i83.m3988x() : i83Var;
    }

    /* JADX INFO: renamed from: z */
    public final hd3 m5457z() {
        return this.zzh;
    }
}

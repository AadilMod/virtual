package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class es3 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final es3 zzd;
    private int zze;
    private int zzf;
    private as3 zzg;
    private hd3 zzh;
    private hd3 zzi;

    static {
        es3 es3Var = new es3();
        zzd = es3Var;
        qd3.m6731k(es3.class, es3Var);
    }

    public es3() {
        gd3 gd3Var = hd3.f4940b;
        this.zzh = gd3Var;
        this.zzi = gd3Var;
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m2804B(es3 es3Var, as3 as3Var) {
        es3Var.zzg = as3Var;
        es3Var.zze |= 1;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m2806D(es3 es3Var, hd3 hd3Var) {
        Objects.requireNonNull(hd3Var);
        es3Var.zzh = hd3Var;
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m2807E(es3 es3Var, hd3 hd3Var) {
        Objects.requireNonNull(hd3Var);
        es3Var.zzi = hd3Var;
    }

    /* JADX INFO: renamed from: w */
    public static ds3 m2808w() {
        return (ds3) zzd.m6739q();
    }

    /* JADX INFO: renamed from: x */
    public static es3 m2809x() {
        return zzd;
    }

    /* JADX INFO: renamed from: y */
    public static es3 m2810y(hd3 hd3Var, md3 md3Var) {
        return (es3) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: A */
    public final hd3 m2811A() {
        return this.zzi;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new es3();
        }
        if (i2 == 4) {
            return new ds3(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m2812u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: v */
    public final as3 m2813v() {
        as3 as3Var = this.zzg;
        return as3Var == null ? as3.m661x() : as3Var;
    }

    /* JADX INFO: renamed from: z */
    public final hd3 m2814z() {
        return this.zzh;
    }
}

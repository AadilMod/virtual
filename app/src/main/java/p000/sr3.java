package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class sr3 extends qd3 {
    public static final /* synthetic */ int zza = 0;
    private static final sr3 zzd;
    private int zze;
    private hd3 zzf = hd3.f4940b;

    static {
        sr3 sr3Var = new sr3();
        zzd = sr3Var;
        qd3.m6731k(sr3.class, sr3Var);
    }

    /* JADX INFO: renamed from: v */
    public static rr3 m7345v() {
        return (rr3) zzd.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static sr3 m7346w(hd3 hd3Var, md3 md3Var) {
        return (sr3) qd3.m6735t(zzd, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m7347y(sr3 sr3Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        sr3Var.zzf = gd3Var;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zzd, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new sr3();
        }
        if (i2 == 4) {
            return new rr3(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }

    /* JADX INFO: renamed from: u */
    public final int m7348u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: x */
    public final hd3 m7349x() {
        return this.zzf;
    }
}

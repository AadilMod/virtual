package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class v83 extends qd3 {
    private static final v83 zza;
    private String zzd = "";
    private hd3 zze = hd3.f4940b;
    private int zzf;

    static {
        v83 v83Var = new v83();
        zza = v83Var;
        qd3.m6731k(v83.class, v83Var);
    }

    /* JADX INFO: renamed from: u */
    public static u83 m7944u() {
        return (u83) zza.m6739q();
    }

    /* JADX INFO: renamed from: v */
    public static v83 m7945v() {
        return zza;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m7946y(v83 v83Var, String str) {
        Objects.requireNonNull(str);
        v83Var.zzd = str;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m7947z(v83 v83Var, hd3 hd3Var) {
        Objects.requireNonNull(hd3Var);
        v83Var.zze = hd3Var;
    }

    /* JADX INFO: renamed from: A */
    public final int m7948A() {
        int i = this.zzf;
        int i2 = 2;
        if (i != 0) {
            if (i == 1) {
                i2 = 3;
            } else if (i == 2) {
                i2 = 4;
            } else if (i != 3) {
                i2 = i != 4 ? 0 : 6;
            } else {
                i2 = 5;
            }
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new v83();
        }
        if (i2 == 4) {
            return new u83(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: w */
    public final hd3 m7949w() {
        return this.zze;
    }

    /* JADX INFO: renamed from: x */
    public final String m7950x() {
        return this.zzd;
    }
}

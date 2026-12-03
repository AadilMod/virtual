package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class k93 extends qd3 {
    private static final k93 zza;
    private String zzd = "";
    private int zze;
    private int zzf;
    private int zzg;

    static {
        k93 k93Var = new k93();
        zza = k93Var;
        qd3.m6731k(k93.class, k93Var);
    }

    /* JADX INFO: renamed from: u */
    public static j93 m4701u() {
        return (j93) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m4703w(k93 k93Var, String str) {
        Objects.requireNonNull(str);
        k93Var.zzd = str;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m4704x(k93 k93Var, int i) {
        if (i != 1) {
            k93Var.zzg = i - 2;
        } else {
            td3.m7498b();
            throw null;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m4705y(k93 k93Var, int i) {
        if (i != 1) {
            k93Var.zze = i - 2;
        } else {
            td3.m7498b();
            throw null;
        }
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new k93();
        }
        if (i2 == 4) {
            return new j93(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}

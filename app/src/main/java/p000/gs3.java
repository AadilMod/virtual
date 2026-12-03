package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class gs3 extends qd3 {
    private static final gs3 zza;
    private int zzd;
    private int zze;
    private hd3 zzf = hd3.f4940b;

    static {
        gs3 gs3Var = new gs3();
        zza = gs3Var;
        qd3.m6731k(gs3.class, gs3Var);
    }

    /* JADX INFO: renamed from: A */
    public static void m3506A(gs3 gs3Var, ks3 ks3Var) {
        if (ks3Var != ks3.UNRECOGNIZED) {
            gs3Var.zze = ks3Var.f6930a;
        } else {
            td3.m7498b();
            throw null;
        }
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m3507B(gs3 gs3Var, hd3 hd3Var) {
        Objects.requireNonNull(hd3Var);
        gs3Var.zzf = hd3Var;
    }

    /* JADX INFO: renamed from: u */
    public static fs3 m3508u() {
        return (fs3) zza.m6739q();
    }

    /* JADX INFO: renamed from: v */
    public static gs3 m3509v() {
        return zza;
    }

    /* JADX INFO: renamed from: z */
    public static void m3510z(gs3 gs3Var, hs3 hs3Var) {
        if (hs3Var != hs3.UNRECOGNIZED) {
            gs3Var.zzd = hs3Var.f5212a;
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
            return new ee3(zza, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new gs3();
        }
        if (i2 == 4) {
            return new fs3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: w */
    public final hs3 m3511w() {
        hs3 hs3Var;
        int i = this.zzd;
        if (i == 0) {
            hs3Var = hs3.UNKNOWN_CURVE;
        } else if (i == 2) {
            hs3Var = hs3.NIST_P256;
        } else if (i == 3) {
            hs3Var = hs3.NIST_P384;
        } else if (i != 4) {
            hs3Var = i != 5 ? null : hs3.CURVE25519;
        } else {
            hs3Var = hs3.NIST_P521;
        }
        return hs3Var == null ? hs3.UNRECOGNIZED : hs3Var;
    }

    /* JADX INFO: renamed from: x */
    public final ks3 m3512x() {
        ks3 ks3VarM4865a = ks3.m4865a(this.zze);
        return ks3VarM4865a == null ? ks3.UNRECOGNIZED : ks3VarM4865a;
    }

    /* JADX INFO: renamed from: y */
    public final hd3 m3513y() {
        return this.zzf;
    }
}

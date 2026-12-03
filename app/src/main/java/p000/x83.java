package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class x83 extends qd3 {
    private static final x83 zza;
    private String zzd = "";
    private hd3 zze = hd3.f4940b;
    private int zzf;

    static {
        x83 x83Var = new x83();
        zza = x83Var;
        qd3.m6731k(x83.class, x83Var);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m8483A(x83 x83Var, String str) {
        Objects.requireNonNull(str);
        x83Var.zzd = str;
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m8484B(x83 x83Var, hd3 hd3Var) {
        Objects.requireNonNull(hd3Var);
        x83Var.zze = hd3Var;
    }

    /* JADX INFO: renamed from: u */
    public static w83 m8486u() {
        return (w83) zza.m6739q();
    }

    /* JADX INFO: renamed from: v */
    public static w83 m8487v(x83 x83Var) {
        od3 od3VarM6739q = zza.m6739q();
        od3VarM6739q.m5852a(x83Var);
        return (w83) od3VarM6739q;
    }

    /* JADX INFO: renamed from: w */
    public static x83 m8488w() {
        return zza;
    }

    /* JADX INFO: renamed from: x */
    public static x83 m8489x(byte[] bArr, md3 md3Var) {
        return (x83) qd3.m6727f(zza, bArr, md3Var);
    }

    /* JADX INFO: renamed from: C */
    public final int m8490C() {
        int iM3814r = ho3.m3814r(this.zzf);
        if (iM3814r == 0) {
            return 1;
        }
        return iM3814r;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new x83();
        }
        if (i2 == 4) {
            return new w83(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: y */
    public final hd3 m8491y() {
        return this.zze;
    }

    /* JADX INFO: renamed from: z */
    public final String m8492z() {
        return this.zzd;
    }
}

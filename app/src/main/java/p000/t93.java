package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class t93 extends qd3 {
    private static final t93 zza;
    private int zzd;
    private String zze = "";
    private x83 zzf;

    static {
        t93 t93Var = new t93();
        zza = t93Var;
        qd3.m6731k(t93.class, t93Var);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m7465A(t93 t93Var, String str) {
        Objects.requireNonNull(str);
        t93Var.zze = str;
    }

    /* JADX INFO: renamed from: v */
    public static s93 m7466v() {
        return (s93) zza.m6739q();
    }

    /* JADX INFO: renamed from: w */
    public static t93 m7467w() {
        return zza;
    }

    /* JADX INFO: renamed from: x */
    public static t93 m7468x(hd3 hd3Var, md3 md3Var) {
        return (t93) qd3.m6735t(zza, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m7469z(t93 t93Var, x83 x83Var) {
        Objects.requireNonNull(x83Var);
        t93Var.zzf = x83Var;
        t93Var.zzd |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new t93();
        }
        if (i2 == 4) {
            return new s93(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final x83 m7470u() {
        x83 x83Var = this.zzf;
        return x83Var == null ? x83.m8488w() : x83Var;
    }

    /* JADX INFO: renamed from: y */
    public final String m7471y() {
        return this.zze;
    }
}

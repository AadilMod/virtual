package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p93 extends qd3 {
    private static final p93 zza;
    private String zzd = "";

    static {
        p93 p93Var = new p93();
        zza = p93Var;
        qd3.m6731k(p93.class, p93Var);
    }

    /* JADX INFO: renamed from: u */
    public static o93 m6434u() {
        return (o93) zza.m6739q();
    }

    /* JADX INFO: renamed from: v */
    public static p93 m6435v() {
        return zza;
    }

    /* JADX INFO: renamed from: w */
    public static p93 m6436w(hd3 hd3Var, md3 md3Var) {
        return (p93) qd3.m6735t(zza, hd3Var, md3Var);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m6437y(p93 p93Var, String str) {
        Objects.requireNonNull(str);
        p93Var.zzd = str;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new p93();
        }
        if (i2 == 4) {
            return new o93(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: x */
    public final String m6438x() {
        return this.zzd;
    }
}

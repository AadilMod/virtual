package p000;

import java.io.ByteArrayInputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class js3 extends qd3 {
    private static final js3 zza;
    private int zzd;
    private hd3 zze = hd3.f4940b;
    private l93 zzf;

    static {
        js3 js3Var = new js3();
        zza = js3Var;
        qd3.m6731k(js3.class, js3Var);
    }

    /* JADX INFO: renamed from: u */
    public static is3 m4578u() {
        return (is3) zza.m6739q();
    }

    /* JADX INFO: renamed from: v */
    public static js3 m4579v(ByteArrayInputStream byteArrayInputStream, md3 md3Var) {
        qd3 qd3VarM6728g = qd3.m6728g(zza, new jd3(byteArrayInputStream), md3Var);
        qd3.m6732n(qd3VarM6728g);
        return (js3) qd3VarM6728g;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m4580x(js3 js3Var, gd3 gd3Var) {
        Objects.requireNonNull(gd3Var);
        js3Var.zze = gd3Var;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m4581y(js3 js3Var, l93 l93Var) {
        js3Var.zzf = l93Var;
        js3Var.zzd |= 1;
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003ဉ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new js3();
        }
        if (i2 == 4) {
            return new is3(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: w */
    public final hd3 m4582w() {
        return this.zze;
    }
}

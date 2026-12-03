package p000;

import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class h93 extends qd3 {
    private static final h93 zza;
    private int zzd;
    private sd3 zze = ce3.f1673e;

    static {
        h93 h93Var = new h93();
        zza = h93Var;
        qd3.m6731k(h93.class, h93Var);
    }

    /* JADX INFO: renamed from: A */
    public static void m3648A(h93 h93Var, g93 g93Var) {
        sd3 sd3Var = h93Var.zze;
        if (!((cd3) sd3Var).f1661a) {
            ce3 ce3Var = (ce3) sd3Var;
            int i = ce3Var.f1675c;
            h93Var.zze = ce3Var.m1381d(i + i);
        }
        ((ce3) h93Var.zze).add(g93Var);
    }

    /* JADX INFO: renamed from: w */
    public static e93 m3650w() {
        return (e93) zza.m6739q();
    }

    /* JADX INFO: renamed from: x */
    public static h93 m3651x(ByteArrayInputStream byteArrayInputStream, md3 md3Var) {
        qd3 qd3VarM6728g = qd3.m6728g(zza, new jd3(byteArrayInputStream), md3Var);
        qd3.m6732n(qd3VarM6728g);
        return (h93) qd3VarM6728g;
    }

    /* JADX INFO: renamed from: y */
    public static h93 m3652y(byte[] bArr, md3 md3Var) {
        return (h93) qd3.m6727f(zza, bArr, md3Var);
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzd", "zze", g93.class});
        }
        if (i2 == 3) {
            return new h93();
        }
        if (i2 == 4) {
            return new e93(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* JADX INFO: renamed from: u */
    public final int m3653u() {
        return ((ce3) this.zze).size();
    }

    /* JADX INFO: renamed from: v */
    public final int m3654v() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: z */
    public final sd3 m3655z() {
        return this.zze;
    }
}

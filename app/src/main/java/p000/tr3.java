package p000;

/* JADX INFO: loaded from: classes.dex */
public final class tr3 extends qd3 {
    private static final tr3 zza;

    static {
        tr3 tr3Var = new tr3();
        zza = tr3Var;
        qd3.m6731k(tr3.class, tr3Var);
    }

    /* JADX INFO: renamed from: u */
    public static tr3 m7589u() {
        return zza;
    }

    /* JADX INFO: renamed from: v */
    public static void m7590v(hd3 hd3Var, md3 md3Var) {
    }

    @Override // p000.qd3
    /* JADX INFO: renamed from: p */
    public final Object mo136p(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ee3(zza, "\u0000\u0000", null);
        }
        if (i2 == 3) {
            return new tr3();
        }
        if (i2 == 4) {
            return new y83(zza);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}

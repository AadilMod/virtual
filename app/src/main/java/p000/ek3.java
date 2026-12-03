package p000;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class ek3 implements Comparable {
    /* JADX INFO: renamed from: d */
    public static int m2748d(byte b) {
        return (b >> 5) & 7;
    }

    /* JADX INFO: renamed from: q */
    public static ek3 m2749q(byte... bArr) {
        bArr.getClass();
        gk3 gk3Var = new gk3(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return dy0.m2444C(gk3Var);
        } finally {
            try {
                gk3Var.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int mo1073a() {
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final ek3 m2750c(Class cls) throws dk3 {
        if (cls.isInstance(this)) {
            return (ek3) cls.cast(this);
        }
        throw new dk3(hl0.m3743h("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public abstract int zza();
}

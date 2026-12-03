package p000;

import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes.dex */
public abstract class ll3 {

    /* JADX INFO: renamed from: a */
    public static final xo3 f7336a = new xo3(jl3.class, bf3.class, new sk3(5));

    /* JADX INFO: renamed from: b */
    public static final do3 f7337b;

    /* JADX INFO: renamed from: c */
    public static final gi3 f7338c;

    /* JADX INFO: renamed from: d */
    public static final eh3 f7339d;

    static {
        int i = or3.zza;
        qd3.m6729h(or3.class);
        f7337b = new do3(3, bf3.class, "type.googleapis.com/google.crypto.tink.AesSivKey");
        f7338c = new gi3();
        f7339d = new eh3(16);
    }

    /* JADX INFO: renamed from: a */
    public static void m5102a(ml3 ml3Var) {
        if (ml3Var.f7903a != 64) {
            throw new InvalidAlgorithmParameterException(li2.m5066g("invalid key size: ", ml3Var.f7903a, ". Valid keys must have 64 bytes."));
        }
    }
}

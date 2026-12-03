package p000;

import java.util.EnumSet;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class nt1 extends rr0 {

    /* JADX INFO: renamed from: H */
    public static final C1000wv f8676H;

    /* JADX INFO: renamed from: I */
    public static final C1000wv f8677I;

    /* JADX INFO: renamed from: J */
    public static final long f8678J;

    /* JADX INFO: renamed from: K */
    public static final wz1 f8679K;

    /* JADX INFO: renamed from: A */
    public final C1000wv f8680A;

    /* JADX INFO: renamed from: B */
    public final int f8681B;

    /* JADX INFO: renamed from: C */
    public long f8682C;

    /* JADX INFO: renamed from: D */
    public final long f8683D;

    /* JADX INFO: renamed from: E */
    public int f8684E;

    /* JADX INFO: renamed from: F */
    public int f8685F;

    /* JADX INFO: renamed from: G */
    public final int f8686G;

    /* JADX INFO: renamed from: v */
    public final rh1 f8687v;

    /* JADX INFO: renamed from: w */
    public final dh1 f8688w = et2.f3672c;

    /* JADX INFO: renamed from: x */
    public final wz1 f8689x = f8679K;

    /* JADX INFO: renamed from: y */
    public final wz1 f8690y = new wz1(x01.f14185q, 6);

    /* JADX INFO: renamed from: z */
    public SSLSocketFactory f8691z;

    static {
        Logger.getLogger(nt1.class.getName());
        C1000wv c1000wv = C1000wv.f14100e;
        C0963vv c0963vv = new C0963vv(c1000wv);
        EnumC0283dp enumC0283dp = EnumC0283dp.TLS_AES_256_GCM_SHA384;
        EnumC0283dp enumC0283dp2 = EnumC0283dp.TLS_CHACHA20_POLY1305_SHA256;
        EnumC0283dp enumC0283dp3 = EnumC0283dp.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256;
        EnumC0283dp enumC0283dp4 = EnumC0283dp.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256;
        EnumC0283dp enumC0283dp5 = EnumC0283dp.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384;
        EnumC0283dp enumC0283dp6 = EnumC0283dp.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384;
        EnumC0283dp enumC0283dp7 = EnumC0283dp.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256;
        EnumC0283dp enumC0283dp8 = EnumC0283dp.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256;
        c0963vv.m8046b(enumC0283dp3, enumC0283dp4, enumC0283dp5, enumC0283dp6, enumC0283dp7, enumC0283dp8, EnumC0283dp.TLS_AES_128_GCM_SHA256, enumC0283dp, enumC0283dp2);
        jr2 jr2Var = jr2.TLS_1_3;
        jr2 jr2Var2 = jr2.TLS_1_2;
        c0963vv.m8048d(jr2Var, jr2Var2);
        c0963vv.m8047c();
        f8676H = new C1000wv(c0963vv);
        C0963vv c0963vv2 = new C0963vv(c1000wv);
        c0963vv2.m8046b(enumC0283dp3, enumC0283dp4, enumC0283dp5, enumC0283dp6, enumC0283dp7, enumC0283dp8);
        c0963vv2.m8048d(jr2Var2);
        c0963vv2.m8047c();
        f8677I = new C1000wv(c0963vv2);
        f8678J = 86400000000000000L;
        f8679K = new wz1(new sg1(3), 6);
        EnumSet.of(ir2.f5743a, ir2.f5744b);
    }

    public nt1(String str) {
        this.f8680A = zt1.f15733c instanceof yt1 ? f8676H : f8677I;
        this.f8681B = 1;
        this.f8682C = Long.MAX_VALUE;
        this.f8683D = x01.f14180l;
        this.f8684E = 65535;
        this.f8685F = 4194304;
        this.f8686G = Integer.MAX_VALUE;
        this.f8687v = new rh1(str, new ja2(this, 28), new w73(this));
    }

    @Override // p000.rr0
    /* JADX INFO: renamed from: I */
    public final v41 mo3611I() {
        return this.f8687v;
    }
}

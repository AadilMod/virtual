package p000;

import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class ra3 implements uf3 {

    /* JADX INFO: renamed from: e */
    public static final byte[] f11422e = {0};

    /* JADX INFO: renamed from: a */
    public final eq3 f11423a;

    /* JADX INFO: renamed from: b */
    public final int f11424b;

    /* JADX INFO: renamed from: c */
    public final byte[] f11425c;

    /* JADX INFO: renamed from: d */
    public final byte[] f11426d;

    public ra3(op3 op3Var) {
        vp3 vp3Var = op3Var.f9908i;
        String strValueOf = String.valueOf(vp3Var.f13498d);
        this.f11423a = new rn1("HMAC".concat(strValueOf), new SecretKeySpec(((sa3) op3Var.f9909j.f15249a).m7231b(), "HMAC"));
        this.f11424b = vp3Var.f13496b;
        this.f11425c = op3Var.f9910k.m7231b();
        if (vp3Var.f13497c != ji3.f6213p) {
            this.f11426d = new byte[0];
        } else {
            this.f11426d = Arrays.copyOf(f11422e, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m6936a(byte[] bArr) {
        byte[] bArr2 = this.f11426d;
        int length = bArr2.length;
        int i = this.f11424b;
        eq3 eq3Var = this.f11423a;
        byte[] bArr3 = this.f11425c;
        return length > 0 ? AbstractC0694on.m6255w(bArr3, eq3Var.mo1149b(AbstractC0694on.m6255w(bArr, bArr2), i)) : AbstractC0694on.m6255w(bArr3, eq3Var.mo1149b(bArr, i));
    }

    public ra3(kp3 kp3Var) {
        mp3 mp3Var = kp3Var.f6897i;
        this.f11423a = do0.m2297K(cq3.m1800O(dq3.m2352b(mp3Var.f7968a), kp3Var.f6898j));
        this.f11424b = mp3Var.f7969b;
        this.f11425c = kp3Var.f6899k.m7231b();
        if (mp3Var.f7970c != ii3.f5600x) {
            this.f11426d = new byte[0];
        } else {
            this.f11426d = Arrays.copyOf(f11422e, 1);
        }
    }

    public ra3(rn1 rn1Var, int i) throws InvalidAlgorithmParameterException {
        this.f11423a = rn1Var;
        this.f11424b = i;
        this.f11425c = new byte[0];
        this.f11426d = new byte[0];
        rn1Var.mo1149b(new byte[0], i);
    }
}

package p000;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class lj3 implements ve3 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f7309d = new byte[0];

    /* JADX INFO: renamed from: e */
    public static final Set f7310e;

    /* JADX INFO: renamed from: a */
    public final String f7311a;

    /* JADX INFO: renamed from: b */
    public final hg3 f7312b;

    /* JADX INFO: renamed from: c */
    public final pn3 f7313c;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f7310e = Collections.unmodifiableSet(hashSet);
    }

    public lj3(x83 x83Var, pn3 pn3Var) {
        if (!f7310e.contains(x83Var.m8492z())) {
            pt1.m6581o(hl0.m3742g("Unsupported DEK key type: ", x83Var.m8492z(), ". Only Tink AEAD key types are supported."));
            throw null;
        }
        this.f7311a = x83Var.m8492z();
        w83 w83VarM8487v = x83.m8487v(x83Var);
        w83VarM8487v.m8196f(5);
        this.f7312b = xx0.m8693w(((x83) w83VarM8487v.m5853b()).m1023e(), do0.f3088n);
        this.f7313c = pn3Var;
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: a */
    public final byte[] mo2779a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i = byteBufferWrap.getInt();
            if (i <= 0 || i > 4096 || i > bArr.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr3 = new byte[i];
            byteBufferWrap.get(bArr3, 0, i);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            byte[] bArrMo2779a = this.f7313c.mo2779a(bArr3, f7309d);
            String str = this.f7311a;
            gd3 gd3Var = hd3.f4940b;
            try {
                return ((ve3) no3.f8608b.m5662a(((ip3) oo3.f9890b.f9891a.get()).mo1790f(ry0.m7144j(str, hd3.m3685y(bArrMo2779a, 0, bArrMo2779a.length), mg3.f7773d, pg3.f10319e, null)), ve3.class)).mo2779a(bArr4, null);
            } catch (NegativeArraySizeException e) {
                e = e;
                throw new GeneralSecurityException("invalid ciphertext", e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new GeneralSecurityException("invalid ciphertext", e);
            }
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e3) {
            e = e3;
        }
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: b */
    public final byte[] mo2780b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ye3 ye3VarM4843a = ko3.f6873b.m4843a(this.f7312b, null);
        byte[] bArrMo2780b = this.f7313c.mo2780b(((hd3) ((ip3) oo3.f9890b.f9891a.get()).mo1791g(ye3VarM4843a).f11743c).m3687B(), f7309d);
        int length = bArrMo2780b.length;
        if (length > 4096) {
            xv2.m8669l("length of encrypted DEK too large");
            return null;
        }
        byte[] bArrMo2780b2 = ((ve3) no3.f8608b.m5662a(ye3VarM4843a, ve3.class)).mo2780b(bArr, null);
        return ByteBuffer.allocate(length + 4 + bArrMo2780b2.length).putInt(length).put(bArrMo2780b).put(bArrMo2780b2).array();
    }
}

package p000;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class ia3 implements ve3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5450a;

    /* JADX INFO: renamed from: b */
    public final Object f5451b;

    /* JADX INFO: renamed from: c */
    public final Object f5452c;

    public ia3(int i, byte[] bArr, byte[] bArr2) {
        this.f5450a = i;
        switch (i) {
            case 2:
                this.f5452c = new bl3(bArr, 1);
                this.f5451b = bArr2;
                break;
            default:
                this.f5452c = new bl3(bArr, 0);
                this.f5451b = bArr2;
                break;
        }
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: a */
    public final byte[] mo2779a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i = this.f5450a;
        Object obj = this.f5452c;
        Object obj2 = this.f5451b;
        byte[] bArrMo2779a = null;
        switch (i) {
            case 0:
                if (bArr == null) {
                    C0933v1.m7865l("ciphertext is null");
                    return null;
                }
                byte[] bArr3 = (byte[]) obj2;
                int length = bArr.length;
                int length2 = bArr3.length;
                if (length < length2 + 28) {
                    xv2.m8669l("ciphertext too short");
                    return null;
                }
                if (!jp3.m4563b(bArr3, bArr)) {
                    xv2.m8669l("Decryption failed (OutputPrefix mismatch).");
                    return null;
                }
                GCMParameterSpec gCMParameterSpecM6779a = qk3.m6779a(bArr, length2, 12);
                Cipher cipher = (Cipher) qk3.f11035a.get();
                cipher.init(2, (SecretKeySpec) obj, gCMParameterSpecM6779a);
                return cipher.doFinal(bArr, length2 + 12, (length - length2) - 12);
            case 1:
                byte[] bArr4 = (byte[]) obj2;
                int length3 = bArr4.length;
                if (length3 == 0) {
                    return m3996c(bArr);
                }
                if (jp3.m4563b(bArr4, bArr)) {
                    return m3996c(Arrays.copyOfRange(bArr, length3, bArr.length));
                }
                xv2.m8669l("Decryption failed (OutputPrefix mismatch).");
                return null;
            case 2:
                byte[] bArr5 = (byte[]) obj2;
                int length4 = bArr5.length;
                if (length4 == 0) {
                    return m3997d(bArr);
                }
                if (jp3.m4563b(bArr5, bArr)) {
                    return m3997d(Arrays.copyOfRange(bArr, length4, bArr.length));
                }
                xv2.m8669l("Decryption failed (OutputPrefix mismatch).");
                return null;
            case 3:
                ve3 ve3Var = (ve3) obj;
                byte[] bArr6 = (byte[]) obj2;
                if (bArr6.length == 0) {
                    return ve3Var.mo2779a(bArr, null);
                }
                if (jp3.m4563b(bArr6, bArr)) {
                    return ve3Var.mo2779a(Arrays.copyOfRange(bArr, 5, bArr.length), null);
                }
                xv2.m8669l("wrong prefix");
                return null;
            default:
                List listM8302a = ((wo3) obj2).m8302a(bArr);
                for (int i2 = 0; i2 < listM8302a.size(); i2++) {
                    try {
                        bArrMo2779a = ((cl3) listM8302a.get(i2)).f1734a.mo2779a(bArr, bArrMo2779a);
                        return bArrMo2779a;
                    } catch (GeneralSecurityException unused) {
                    }
                }
                xv2.m8669l("decryption failed");
                return bArrMo2779a;
        }
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: b */
    public final byte[] mo2780b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i = this.f5450a;
        Object obj = this.f5451b;
        Object obj2 = this.f5452c;
        switch (i) {
            case 0:
                if (bArr == null) {
                    C0933v1.m7865l("plaintext is null");
                    return null;
                }
                byte[] bArrM3459a = gp3.m3459a(12);
                GCMParameterSpec gCMParameterSpecM6779a = qk3.m6779a(bArrM3459a, 0, bArrM3459a.length);
                Cipher cipher = (Cipher) qk3.f11035a.get();
                cipher.init(1, (SecretKeySpec) obj2, gCMParameterSpecM6779a);
                int length = bArr.length;
                int outputSize = cipher.getOutputSize(length);
                byte[] bArr3 = (byte[]) obj;
                int length2 = bArr3.length;
                if (outputSize > 2147483635 - length2) {
                    xv2.m8669l("plaintext too long");
                    return null;
                }
                int i2 = length2 + 12;
                byte[] bArrCopyOf = Arrays.copyOf(bArr3, i2 + outputSize);
                System.arraycopy(bArrM3459a, 0, bArrCopyOf, length2, 12);
                if (cipher.doFinal(bArr, 0, length, bArrCopyOf, i2) == outputSize) {
                    return bArrCopyOf;
                }
                xv2.m8669l("not enough data written");
                return null;
            case 1:
                byte[] bArr4 = (byte[]) obj;
                int length3 = bArr4.length;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 28);
                byte[] bArrM3459a2 = gp3.m3459a(12);
                byteBufferAllocate.put(bArrM3459a2);
                ((bl3) obj2).m6626u(byteBufferAllocate, bArrM3459a2, bArr);
                byte[] bArrArray = byteBufferAllocate.array();
                return length3 == 0 ? bArrArray : AbstractC0694on.m6255w(bArr4, bArrArray);
            case 2:
                byte[] bArr5 = (byte[]) obj;
                int length4 = bArr5.length;
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArr.length + 40);
                byte[] bArrM3459a3 = gp3.m3459a(24);
                byteBufferAllocate2.put(bArrM3459a3);
                ((bl3) obj2).m6626u(byteBufferAllocate2, bArrM3459a3, bArr);
                byte[] bArrArray2 = byteBufferAllocate2.array();
                return length4 == 0 ? bArrArray2 : AbstractC0694on.m6255w(bArr5, bArrArray2);
            case 3:
                byte[] bArr6 = (byte[]) obj;
                ve3 ve3Var = (ve3) obj2;
                return bArr6.length == 0 ? ve3Var.mo2780b(bArr, null) : AbstractC0694on.m6255w(bArr6, ve3Var.mo2780b(bArr, null));
            default:
                byte[] bArrMo2780b = ((cl3) obj2).f1734a.mo2780b(bArr, null);
                int length5 = bArr.length;
                return bArrMo2780b;
        }
    }

    /* JADX INFO: renamed from: c */
    public byte[] m3996c(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        if (length < 28) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        return ((bl3) this.f5452c).m6627v(ByteBuffer.wrap(bArr, 12, length - 12), Arrays.copyOf(bArr, 12), null);
    }

    /* JADX INFO: renamed from: d */
    public byte[] m3997d(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        if (length < 40) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        return ((bl3) this.f5452c).m6627v(ByteBuffer.wrap(bArr, 24, length - 24), Arrays.copyOf(bArr, 24), null);
    }

    public /* synthetic */ ia3(cl3 cl3Var, wo3 wo3Var) {
        this.f5450a = 4;
        this.f5452c = cl3Var;
        this.f5451b = wo3Var;
    }

    public ia3(ve3 ve3Var, byte[] bArr) {
        this.f5450a = 3;
        this.f5452c = ve3Var;
        int length = bArr.length;
        if (length == 0 || length == 5) {
            this.f5451b = bArr;
        } else {
            pt1.m6581o("identifier has an invalid length");
            throw null;
        }
    }

    public ia3(byte[] bArr, sa3 sa3Var) throws GeneralSecurityException {
        this.f5450a = 0;
        if (xk1.m8579O(2)) {
            this.f5452c = qk3.m6780b(bArr);
            this.f5451b = sa3Var.m7231b();
        } else {
            xv2.m8669l("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
    }
}

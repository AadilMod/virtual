package p000;

import android.util.Log;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes.dex */
public final class pn3 implements ve3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10412a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f10413b;

    public pn3(String str) throws GeneralSecurityException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            this.f10413b = new pn3(str, keyStore);
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: a */
    public final byte[] mo2779a(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        int i = this.f10412a;
        Object obj = this.f10413b;
        switch (i) {
            case 0:
                int length = bArr.length;
                if (length < 28) {
                    throw new BadPaddingException("ciphertext too short");
                }
                GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, (SecretKey) obj, gCMParameterSpec);
                cipher.updateAAD(bArr2);
                return cipher.doFinal(bArr, 12, length - 12);
            default:
                pn3 pn3Var = (pn3) obj;
                try {
                    return pn3Var.mo2779a(bArr, bArr2);
                } catch (BadPaddingException e) {
                    throw e;
                } catch (GeneralSecurityException e2) {
                    e = e2;
                    Log.w("pn3", "encountered a potentially transient KeyStore error, will wait and retry", e);
                    try {
                        Thread.sleep((int) (Math.random() * 100.0d));
                        break;
                    } catch (InterruptedException unused) {
                    }
                    return pn3Var.mo2779a(bArr, bArr2);
                } catch (ProviderException e3) {
                    e = e3;
                    Log.w("pn3", "encountered a potentially transient KeyStore error, will wait and retry", e);
                    Thread.sleep((int) (Math.random() * 100.0d));
                    return pn3Var.mo2779a(bArr, bArr2);
                }
        }
    }

    @Override // p000.ve3
    /* JADX INFO: renamed from: b */
    public final byte[] mo2780b(byte[] bArr, byte[] bArr2) {
        int i = this.f10412a;
        Object obj = this.f10413b;
        switch (i) {
            case 0:
                int length = bArr.length;
                if (length > 2147483619) {
                    xv2.m8669l("plaintext too long");
                    return null;
                }
                byte[] bArr3 = new byte[length + 28];
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, (SecretKey) obj);
                cipher.updateAAD(bArr2);
                if (cipher.doFinal(bArr, 0, length, bArr3, 12) != length + 16) {
                    xv2.m8669l("encryption failed: bytesWritten is wrong");
                    return null;
                }
                byte[] iv = cipher.getIV();
                if (iv.length == 12) {
                    System.arraycopy(iv, 0, bArr3, 0, 12);
                    return bArr3;
                }
                xv2.m8669l("IV has unexpected length");
                return null;
            default:
                pn3 pn3Var = (pn3) obj;
                try {
                    return pn3Var.mo2780b(bArr, bArr2);
                } catch (GeneralSecurityException | ProviderException e) {
                    Log.w("pn3", "encountered a potentially transient KeyStore error, will wait and retry", e);
                    try {
                        Thread.sleep((int) (Math.random() * 100.0d));
                        break;
                    } catch (InterruptedException unused) {
                    }
                    return pn3Var.mo2780b(bArr, bArr2);
                }
        }
    }

    public pn3(String str, KeyStore keyStore) throws InvalidKeyException {
        SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
        this.f10413b = secretKey;
        if (secretKey == null) {
            throw new InvalidKeyException("Keystore cannot load the key with ID: ".concat(str));
        }
    }
}

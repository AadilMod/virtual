package p000;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.KeyGenerator;

/* JADX INFO: loaded from: classes.dex */
public abstract class qn3 {

    /* JADX INFO: renamed from: a */
    public static final Object f11068a = new Object();

    /* JADX INFO: renamed from: a */
    public static pn3 m6829a(String str) {
        pn3 pn3Var;
        try {
            synchronized (f11068a) {
                try {
                    if (!str.toLowerCase(Locale.US).startsWith("android-keystore://")) {
                        throw new IllegalArgumentException("key URI must start with android-keystore://");
                    }
                    pn3Var = new pn3(str.substring(19));
                    byte[] bArrM3459a = gp3.m3459a(10);
                    byte[] bArr = new byte[0];
                    if (!Arrays.equals(bArrM3459a, pn3Var.mo2779a(pn3Var.mo2780b(bArrM3459a, bArr), bArr))) {
                        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return pn3Var;
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6830b(String str) {
        synchronized (f11068a) {
            try {
                if (!str.toLowerCase(Locale.US).startsWith("android-keystore://")) {
                    throw new IllegalArgumentException("key URI must start with android-keystore://");
                }
                String strSubstring = str.substring(19);
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    if (keyStore.containsAlias(strSubstring)) {
                        return false;
                    }
                    KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(strSubstring, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build();
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                    keyGenerator.init(keyGenParameterSpecBuild);
                    keyGenerator.generateKey();
                    return true;
                } catch (IOException e) {
                    throw new GeneralSecurityException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

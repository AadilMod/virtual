package p000;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class dv1 implements md0, ym3, sm3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3198a;

    /* JADX INFO: renamed from: b */
    public int f3199b;

    /* JADX WARN: Multi-variable type inference failed */
    public dv1(String str) {
        this.f3198a = 2;
        int i = -1;
        try {
            List listM9068w = z42.m9057t().m9068w(str);
            if (listM9068w.size() == 1) {
                i = Integer.parseInt(str);
                str = str;
            } else {
                str = str;
                if (listM9068w.size() >= 3) {
                    int i2 = (Integer.parseInt((String) listM9068w.get(1)) * 1000) + (Integer.parseInt((String) listM9068w.get(0)) * 1000000);
                    int i3 = Integer.parseInt((String) listM9068w.get(2));
                    i = i2 + i3;
                    str = i3;
                }
            }
        } catch (IllegalArgumentException e) {
            if (Log.isLoggable("LibraryVersionContainer", 3)) {
                String.format("Version code parsing failed for: %s with exception %s.", str, e);
            }
        }
        this.f3199b = i;
    }

    /* JADX INFO: renamed from: b */
    public static dv1 m2399b() throws Throwable {
        InputStream resourceAsStream;
        String str;
        String str2;
        String str3;
        rb1 rb1Var = rb1.f11429c;
        rb1Var.getClass();
        q70 q70Var = rb1.f11428b;
        do0.m2305h("firebase-auth", "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = rb1Var.f11430a;
        if (concurrentHashMap.containsKey("firebase-auth")) {
            str = (String) concurrentHashMap.get("firebase-auth");
        } else {
            Properties properties = new Properties();
            InputStream inputStream = null;
            property = null;
            String property = null;
            InputStream inputStream2 = null;
            try {
                try {
                    resourceAsStream = rb1.class.getResourceAsStream("/firebase-auth.properties");
                    try {
                        if (resourceAsStream != null) {
                            properties.load(resourceAsStream);
                            property = properties.getProperty("version", null);
                            StringBuilder sb = new StringBuilder(25 + String.valueOf(property).length());
                            sb.append("firebase-auth version is ");
                            sb.append(property);
                            String string = sb.toString();
                            if (Log.isLoggable(q70Var.f10789a, 2) && (str3 = q70Var.f10790b) != null) {
                                str3.concat(string);
                            }
                        } else {
                            StringBuilder sb2 = new StringBuilder(56);
                            sb2.append("Failed to get app version for libraryName: firebase-auth");
                            String string2 = sb2.toString();
                            if (Log.isLoggable(q70Var.f10789a, 5)) {
                                String str4 = q70Var.f10790b;
                                if (str4 != null) {
                                    string2 = str4.concat(string2);
                                }
                                Log.w("LibraryVersion", string2);
                            }
                        }
                    } catch (IOException e) {
                        e = e;
                        inputStream = resourceAsStream;
                        StringBuilder sb3 = new StringBuilder(56);
                        sb3.append("Failed to get app version for libraryName: firebase-auth");
                        String string3 = sb3.toString();
                        if (Log.isLoggable(q70Var.f10789a, 6)) {
                            String str5 = q70Var.f10790b;
                            if (str5 != null) {
                                string3 = str5.concat(string3);
                            }
                            Log.e("LibraryVersion", string3, e);
                        }
                        resourceAsStream = inputStream;
                        property = null;
                    } catch (Throwable th) {
                        th = th;
                        inputStream2 = resourceAsStream;
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e2) {
                e = e2;
            }
            if (resourceAsStream != null) {
                try {
                    resourceAsStream.close();
                } catch (IOException unused2) {
                }
            }
            if (property == null) {
                if (Log.isLoggable(q70Var.f10789a, 3) && (str2 = q70Var.f10790b) != null) {
                    str2.concat(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
                }
                str = "UNKNOWN";
            } else {
                str = property;
            }
            concurrentHashMap.put("firebase-auth", str);
        }
        if (TextUtils.isEmpty(str) || str.equals("UNKNOWN")) {
            str = "-1";
        }
        return new dv1(str);
    }

    @Override // p000.sm3
    /* JADX INFO: renamed from: a */
    public byte[] mo2400a(int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr2.length;
        if (length < i) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        if (bArr.length != this.f3199b) {
            xv2.m8669l("invalid key size");
            return null;
        }
        SecretKeySpec secretKeySpecM6780b = qk3.m6780b(bArr);
        if (length < i + 28) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        GCMParameterSpec gCMParameterSpecM6779a = qk3.m6779a(bArr2, i, 12);
        Cipher cipher = (Cipher) qk3.f11035a.get();
        cipher.init(2, secretKeySpecM6780b, gCMParameterSpecM6779a);
        return cipher.doFinal(bArr2, i + 12, (length - i) - 12);
    }

    @Override // p000.md0
    /* JADX INFO: renamed from: d */
    public int mo2401d(Context context) {
        return this.f3199b;
    }

    @Override // p000.ym3
    /* JADX INFO: renamed from: e */
    public byte[] mo2402e(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4) throws GeneralSecurityException {
        int length = bArr.length;
        if (length != this.f3199b) {
            throw new InvalidAlgorithmParameterException(hl0.m3740e(length, "Unexpected key length: "));
        }
        if (xk1.m8579O(2)) {
            return k61.m4686y(bArr2, bArr3, i, qk3.m6780b(bArr));
        }
        xv2.m8669l("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        return null;
    }

    @Override // p000.md0
    /* JADX INFO: renamed from: f */
    public int mo2403f(Context context, boolean z) {
        return 0;
    }

    @Override // p000.ym3, p000.sm3
    public int zza() {
        switch (this.f3198a) {
            case 4:
                break;
        }
        return this.f3199b;
    }

    @Override // p000.ym3
    public byte[] zzb() throws GeneralSecurityException {
        int i = this.f3199b;
        if (i == 16) {
            return dn3.f3074i;
        }
        if (i == 32) {
            return dn3.f3075j;
        }
        xv2.m8669l("Could not determine HPKE AEAD ID");
        return null;
    }

    public dv1(int i, int i2, byte b) throws InvalidAlgorithmParameterException {
        this.f3198a = i2;
        switch (i2) {
            case 4:
                if (i != 16 && i != 32) {
                    throw new InvalidAlgorithmParameterException(hl0.m3740e(i, "Unsupported key length: "));
                }
                this.f3199b = i;
                return;
            default:
                this.f3199b = i;
                return;
        }
    }

    public /* synthetic */ dv1() {
        this.f3198a = 0;
    }

    public dv1(si3 si3Var) throws GeneralSecurityException {
        this.f3198a = 5;
        if (si3Var.f11979b == mg3.f7779p) {
            this.f3199b = si3Var.f11978a;
        } else {
            xv2.m8669l("invalid variant");
            throw null;
        }
    }

    public dv1(int i, int i2) {
        this.f3198a = 1;
        iw2.m4271v((i & 1) == i, "Generator ID %d contains more than %d reserved bits", Integer.valueOf(i), 1);
        iw2.m4271v((i2 & 1) == i, "Cannot supply target ID from different generator ID", new Object[0]);
        this.f3199b = i2;
    }
}

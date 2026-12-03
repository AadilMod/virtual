package p000;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ig3 {

    /* JADX INFO: renamed from: c */
    public static ig3 f5526c;

    /* JADX INFO: renamed from: d */
    public static ig3 f5527d;

    /* JADX INFO: renamed from: a */
    public final String f5528a;

    /* JADX INFO: renamed from: b */
    public final my0 f5529b;

    public ig3(Context context, String str) {
        my0 my0VarM4145b;
        this.f5528a = str;
        try {
            lm3.m5103a();
            C0463il c0463il = new C0463il();
            String strConcat = "com.google.firebase.auth.api.crypto.".concat(str);
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            c0463il.f5643a = context;
            c0463il.f5644b = "GenericIdpKeyset";
            c0463il.f5645c = strConcat;
            c0463il.f5649g = mm3.f7926a;
            String strConcat2 = "android-keystore://firebear_master_key_id.".concat(str);
            if (!strConcat2.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            c0463il.f5646d = strConcat2;
            my0VarM4145b = c0463il.m4145b();
            this.f5529b = my0VarM4145b;
        } catch (IOException e) {
            e = e;
            Log.e("FirebearCryptoHelper", "Exception encountered during crypto setup:\n".concat(String.valueOf(e.getMessage())));
            my0VarM4145b = null;
        } catch (GeneralSecurityException e2) {
            e = e2;
            Log.e("FirebearCryptoHelper", "Exception encountered during crypto setup:\n".concat(String.valueOf(e.getMessage())));
            my0VarM4145b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ig3 m4094a(Context context, String str) {
        my0 my0VarM4096e;
        ig3 ig3Var = f5526c;
        if (ig3Var == null || !Objects.equals(ig3Var.f5528a, str)) {
            try {
                ai3.m230a();
                my0VarM4096e = m4096e(context, str);
            } catch (IOException | GeneralSecurityException e) {
                Log.e("FirebearStorageCryptoHelper", "Exception encountered during crypto setup:\n".concat(String.valueOf(e.getMessage())));
                if (e instanceof GeneralSecurityException) {
                    context.getSharedPreferences("com.google.firebase.auth.api.crypto." + str, 0).edit().remove("StorageCryptoKeyset").apply();
                    try {
                        my0VarM4096e = m4096e(context, str);
                    } catch (IOException | GeneralSecurityException e2) {
                        Log.e("FirebearStorageCryptoHelper", "Exception encountered during second attempt to crypto setup:\n".concat(String.valueOf(e2.getMessage())));
                        my0VarM4096e = null;
                    }
                } else {
                    my0VarM4096e = null;
                }
            }
            f5526c = new ig3(str, my0VarM4096e);
        }
        return f5526c;
    }

    /* JADX INFO: renamed from: b */
    public static ig3 m4095b(Context context, String str) {
        ig3 ig3Var = f5527d;
        if (ig3Var == null || !ig3Var.f5528a.equals(str)) {
            f5527d = new ig3(context, str);
        }
        return f5527d;
    }

    /* JADX INFO: renamed from: e */
    public static my0 m4096e(Context context, String str) {
        C0463il c0463il = new C0463il();
        String strM5067h = li2.m5067h("com.google.firebase.auth.api.crypto.", str);
        if (context == null) {
            pt1.m6581o("need an Android context");
            return null;
        }
        c0463il.f5643a = context;
        c0463il.f5644b = "StorageCryptoKeyset";
        c0463il.f5645c = strM5067h;
        c0463il.f5649g = ci3.f1711b;
        String strM5067h2 = li2.m5067h("android-keystore://firebear_main_key_id_for_storage_crypto.", str);
        if (strM5067h2.startsWith("android-keystore://")) {
            c0463il.f5646d = strM5067h2;
            return c0463il.m4145b();
        }
        pt1.m6581o("key URI must start with android-keystore://");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public String m4097c(String str) {
        String str2;
        my0 my0Var = this.f5529b;
        if (my0Var == null) {
            Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to decrypt payload");
            return null;
        }
        try {
            synchronized (my0Var) {
                sy2 sy2VarM5493O = my0Var.m5493O();
                za3 za3Var = km3.f6860a;
                str2 = new String(((cf3) sy2VarM5493O.m7381I(il3.m4154a() ? km3.f6861b : km3.f6860a, cf3.class)).mo1386a(Base64.decode(str, 8), null), StandardCharsets.UTF_8);
            }
            return str2;
        } catch (GeneralSecurityException e) {
            Log.e("FirebearCryptoHelper", "Exception encountered while decrypting bytes:\n".concat(String.valueOf(e.getMessage())));
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public String m4098d() {
        my0 my0Var = this.f5529b;
        if (my0Var == null) {
            Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to get Public key");
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        wz1 wz1Var = new wz1(byteArrayOutputStream, 16);
        try {
            synchronized (my0Var) {
                wx0.m8377P(my0Var.m5493O().m7379G(), wz1Var);
            }
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 8);
        } catch (IOException | GeneralSecurityException e) {
            Log.e("FirebearCryptoHelper", "Exception encountered when attempting to get Public Key:\n".concat(String.valueOf(e.getMessage())));
            return null;
        }
    }

    public ig3(String str, my0 my0Var) {
        this.f5528a = str;
        this.f5529b = my0Var;
    }
}

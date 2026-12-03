package p000;

import java.nio.charset.Charset;
import java.util.Objects;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public abstract class qk3 {

    /* JADX INFO: renamed from: a */
    public static final gj0 f11035a = new gj0(9);

    /* JADX INFO: renamed from: a */
    public static GCMParameterSpec m6779a(byte[] bArr, int i, int i2) {
        Charset charset = jp3.f6313a;
        Objects.equals(System.getProperty("java.vendor"), "The Android Project");
        return new GCMParameterSpec(128, bArr, i, i2);
    }

    /* JADX INFO: renamed from: b */
    public static SecretKeySpec m6780b(byte[] bArr) {
        wx0.m8376O(bArr.length);
        return new SecretKeySpec(bArr, "AES");
    }
}

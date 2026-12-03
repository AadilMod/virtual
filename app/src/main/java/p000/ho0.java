package p000;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class ho0 extends AbstractC0607mi {

    /* JADX INFO: renamed from: b */
    public static final byte[] f5100b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(na1.f8329a);

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        messageDigest.update(f5100b);
    }

    @Override // p000.AbstractC0607mi
    /* JADX INFO: renamed from: c */
    public final Bitmap mo2786c(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap, int i, int i2) {
        return js2.m4575b(interfaceC0533ki, bitmap, i, i2);
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        return obj instanceof ho0;
    }

    @Override // p000.na1
    public final int hashCode() {
        return 1572326941;
    }
}

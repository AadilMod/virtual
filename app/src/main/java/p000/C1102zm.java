package p000;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* JADX INFO: renamed from: zm */
/* JADX INFO: loaded from: classes.dex */
public final class C1102zm extends AbstractC0607mi {

    /* JADX INFO: renamed from: b */
    public static final byte[] f15606b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(na1.f8329a);

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        messageDigest.update(f15606b);
    }

    @Override // p000.AbstractC0607mi
    /* JADX INFO: renamed from: c */
    public final Bitmap mo2786c(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap, int i, int i2) {
        Paint paint = js2.f6397a;
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            Log.isLoggable("TransformationUtils", 2);
            return js2.m4575b(interfaceC0533ki, bitmap, i, i2);
        }
        Log.isLoggable("TransformationUtils", 2);
        return bitmap;
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        return obj instanceof C1102zm;
    }

    @Override // p000.na1
    public final int hashCode() {
        return -670243078;
    }
}

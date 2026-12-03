package p000;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* JADX INFO: renamed from: ym */
/* JADX INFO: loaded from: classes.dex */
public final class C1065ym extends AbstractC0607mi {

    /* JADX INFO: renamed from: b */
    public static final byte[] f15026b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(na1.f8329a);

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        messageDigest.update(f15026b);
    }

    @Override // p000.AbstractC0607mi
    /* JADX INFO: renamed from: c */
    public final Bitmap mo2786c(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        Paint paint = js2.f6397a;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            width = i2 / bitmap.getHeight();
            width2 = (i - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i / bitmap.getWidth();
            height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapMo4791j = interfaceC0533ki.mo4791j(i, i2, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapMo4791j.setHasAlpha(bitmap.hasAlpha());
        js2.m4574a(bitmap, bitmapMo4791j, matrix);
        if (!bitmapMo4791j.equals(bitmap) && ((bitmapMo4791j.getWidth() != bitmap.getWidth() || bitmapMo4791j.getHeight() != bitmap.getHeight()) && Log.isLoggable("GlideMemoryTracking", 3))) {
            iw2.m4231C(null, bitmapMo4791j, bitmap.getWidth(), bitmap.getHeight());
        }
        return bitmapMo4791j;
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        return obj instanceof C1065ym;
    }

    @Override // p000.na1
    public final int hashCode() {
        return -599754482;
    }
}

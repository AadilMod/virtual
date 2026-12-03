package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: renamed from: ep */
/* JADX INFO: loaded from: classes.dex */
public final class C0320ep extends AbstractC0607mi {

    /* JADX INFO: renamed from: b */
    public static final byte[] f3600b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(na1.f8329a);

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        messageDigest.update(f3600b);
    }

    @Override // p000.AbstractC0607mi
    /* JADX INFO: renamed from: c */
    public final Bitmap mo2786c(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap, int i, int i2) {
        Paint paint = js2.f6397a;
        int iMin = Math.min(i, i2);
        float f = iMin;
        float f2 = f / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f / width, f / height);
        float f3 = width * fMax;
        float f4 = fMax * height;
        float f5 = (f - f3) / 2.0f;
        float f6 = (f - f4) / 2.0f;
        RectF rectF = new RectF(f5, f6, f3 + f5, f4 + f6);
        Bitmap bitmapM4576c = js2.m4576c(interfaceC0533ki, bitmap);
        Bitmap bitmapMo4791j = interfaceC0533ki.mo4791j(iMin, iMin, js2.m4577d(bitmap));
        bitmapMo4791j.setHasAlpha(true);
        Lock lock = js2.f6400d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo4791j);
            canvas.drawCircle(f2, f2, f2, js2.f6398b);
            canvas.drawBitmap(bitmapM4576c, (Rect) null, rectF, js2.f6399c);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapM4576c.equals(bitmap)) {
                interfaceC0533ki.mo4707k(bitmapM4576c);
            }
            return bitmapMo4791j;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        return obj instanceof C0320ep;
    }

    @Override // p000.na1
    public final int hashCode() {
        return 1101716364;
    }
}

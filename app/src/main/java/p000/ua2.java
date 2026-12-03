package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class ua2 extends AbstractC0607mi {

    /* JADX INFO: renamed from: c */
    public static final byte[] f12717c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(na1.f8329a);

    /* JADX INFO: renamed from: b */
    public final int f12718b;

    public ua2(int i) {
        f40.m2925d("roundingRadius must be greater than 0.", i > 0);
        this.f12718b = i;
    }

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        messageDigest.update(f12717c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f12718b).array());
    }

    @Override // p000.AbstractC0607mi
    /* JADX INFO: renamed from: c */
    public final Bitmap mo2786c(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap, int i, int i2) {
        Paint paint = js2.f6397a;
        int i3 = this.f12718b;
        f40.m2925d("roundingRadius must be greater than 0.", i3 > 0);
        Bitmap.Config configM4577d = js2.m4577d(bitmap);
        Bitmap bitmapM4576c = js2.m4576c(interfaceC0533ki, bitmap);
        Bitmap bitmapMo4791j = interfaceC0533ki.mo4791j(bitmapM4576c.getWidth(), bitmapM4576c.getHeight(), configM4577d);
        bitmapMo4791j.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapM4576c, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapMo4791j.getWidth(), bitmapMo4791j.getHeight());
        Lock lock = js2.f6400d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo4791j);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f = i3;
            canvas.drawRoundRect(rectF, f, f, paint2);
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
        return (obj instanceof ua2) && this.f12718b == ((ua2) obj).f12718b;
    }

    @Override // p000.na1
    public final int hashCode() {
        return iw2.m4273x(-569625254, iw2.m4273x(this.f12718b, 17));
    }
}

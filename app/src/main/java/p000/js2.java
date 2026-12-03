package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class js2 {

    /* JADX INFO: renamed from: a */
    public static final Paint f6397a = new Paint(6);

    /* JADX INFO: renamed from: b */
    public static final Paint f6398b = new Paint(7);

    /* JADX INFO: renamed from: c */
    public static final Paint f6399c;

    /* JADX INFO: renamed from: d */
    public static final Lock f6400d;

    static {
        f6400d = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079")).contains(Build.MODEL) ? new ReentrantLock() : new is2();
        Paint paint = new Paint(7);
        f6399c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* JADX INFO: renamed from: a */
    public static void m4574a(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        Lock lock = f6400d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f6397a);
            canvas.setBitmap(null);
        } finally {
            lock.unlock();
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m4575b(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        float fMin = Math.min(i / bitmap.getWidth(), i2 / bitmap.getHeight());
        int iRound = Math.round(bitmap.getWidth() * fMin);
        int iRound2 = Math.round(bitmap.getHeight() * fMin);
        if (bitmap.getWidth() == iRound && bitmap.getHeight() == iRound2) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        Bitmap bitmapMo4791j = interfaceC0533ki.mo4791j((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapMo4791j.setHasAlpha(bitmap.hasAlpha());
        if (Log.isLoggable("TransformationUtils", 2)) {
            bitmap.getWidth();
            bitmap.getHeight();
            bitmapMo4791j.getWidth();
            bitmapMo4791j.getHeight();
        }
        Matrix matrix = new Matrix();
        matrix.setScale(fMin, fMin);
        m4574a(bitmap, bitmapMo4791j, matrix);
        if (!bitmapMo4791j.equals(bitmap) && ((bitmapMo4791j.getWidth() != bitmap.getWidth() || bitmapMo4791j.getHeight() != bitmap.getHeight()) && Log.isLoggable("GlideMemoryTracking", 3))) {
            iw2.m4231C(null, bitmapMo4791j, bitmap.getWidth(), bitmap.getHeight());
        }
        return bitmapMo4791j;
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m4576c(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap) {
        Bitmap.Config configM4577d = m4577d(bitmap);
        if (configM4577d.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap bitmapMo4791j = interfaceC0533ki.mo4791j(bitmap.getWidth(), bitmap.getHeight(), configM4577d);
        new Canvas(bitmapMo4791j).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapMo4791j;
    }

    /* JADX INFO: renamed from: d */
    public static Bitmap.Config m4577d(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGBA_F16;
    }
}

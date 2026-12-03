package p000;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: renamed from: hi */
/* JADX INFO: loaded from: classes.dex */
public final class C0424hi implements p82 {

    /* JADX INFO: renamed from: b */
    public static final uu1 f4990b = uu1.m7813a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* JADX INFO: renamed from: c */
    public static final uu1 f4991c = new uu1("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, uu1.f13001e);

    /* JADX INFO: renamed from: a */
    public final cw1 f4992a;

    public C0424hi(cw1 cw1Var) {
        this.f4992a = cw1Var;
    }

    @Override // p000.qf0
    /* JADX INFO: renamed from: g */
    public final boolean mo1331g(Object obj, File file, xu1 xu1Var) throws Throwable {
        boolean z;
        Bitmap bitmap = (Bitmap) ((j82) obj).get();
        uu1 uu1Var = f4991c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) xu1Var.m8648c(uu1Var);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i = sf1.f11944a;
        SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) xu1Var.m8648c(f4990b)).intValue();
        OutputStream c1025xj = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    cw1 cw1Var = this.f4992a;
                    if (cw1Var != null) {
                        try {
                            c1025xj = new C1025xj(fileOutputStream, cw1Var);
                        } catch (IOException unused) {
                            c1025xj = fileOutputStream;
                            Log.isLoggable("BitmapEncoder", 3);
                            if (c1025xj != null) {
                                try {
                                    c1025xj.close();
                                } catch (IOException unused2) {
                                }
                            }
                            z = false;
                        } catch (Throwable th) {
                            th = th;
                            c1025xj = fileOutputStream;
                            if (c1025xj != null) {
                                try {
                                    c1025xj.close();
                                } catch (IOException unused3) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        c1025xj = fileOutputStream;
                    }
                    bitmap.compress(compressFormat, iIntValue, c1025xj);
                    c1025xj.close();
                    try {
                        c1025xj.close();
                    } catch (IOException unused4) {
                    }
                    z = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (IOException unused5) {
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Objects.toString(compressFormat);
                iw2.m4264n(bitmap);
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(xu1Var.m8648c(uu1Var));
                bitmap.hasAlpha();
            }
            return z;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // p000.p82
    /* JADX INFO: renamed from: j */
    public final int mo1333j(xu1 xu1Var) {
        return 2;
    }
}

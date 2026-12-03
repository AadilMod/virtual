package p000;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ng1 implements InterfaceC0533ki {

    /* JADX INFO: renamed from: f */
    public static final Bitmap.Config f8459f = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a */
    public final uh2 f8460a;

    /* JADX INFO: renamed from: b */
    public final Set f8461b;

    /* JADX INFO: renamed from: c */
    public final vg3 f8462c;

    /* JADX INFO: renamed from: d */
    public final long f8463d;

    /* JADX INFO: renamed from: e */
    public long f8464e;

    public ng1(long j) {
        uh2 uh2Var = new uh2();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        if (Build.VERSION.SDK_INT >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f8463d = j;
        this.f8460a = uh2Var;
        this.f8461b = setUnmodifiableSet;
        this.f8462c = new vg3(29);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Bitmap m5622a(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapM7715b;
        try {
            if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapM7715b = this.f8460a.m7715b(i, i2, config != null ? config : f8459f);
            if (bitmapM7715b != null) {
                long j = this.f8464e;
                this.f8460a.getClass();
                this.f8464e = j - ((long) iw2.m4264n(bitmapM7715b));
                this.f8462c.getClass();
                bitmapM7715b.setHasAlpha(true);
                bitmapM7715b.setPremultiplied(true);
            } else if (Log.isLoggable("LruBitmapPool", 3)) {
                this.f8460a.getClass();
                uh2.m7713c(iw2.m4265o(config) * i * i2, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f8460a.getClass();
                uh2.m7713c(iw2.m4265o(config) * i * i2, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.f8460a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapM7715b;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m5623b(long j) {
        while (this.f8464e > j) {
            try {
                uh2 uh2Var = this.f8460a;
                Bitmap bitmap = (Bitmap) uh2Var.f12810b.m7514O();
                if (bitmap != null) {
                    uh2Var.m7714a(Integer.valueOf(iw2.m4264n(bitmap)), bitmap);
                }
                if (bitmap == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        Objects.toString(this.f8460a);
                    }
                    this.f8464e = 0L;
                    return;
                }
                this.f8462c.getClass();
                long j2 = this.f8464e;
                this.f8460a.getClass();
                this.f8464e = j2 - ((long) iw2.m4264n(bitmap));
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f8460a.getClass();
                    uh2.m7713c(iw2.m4264n(bitmap), bitmap.getConfig());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Objects.toString(this.f8460a);
                }
                bitmap.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC0533ki
    /* JADX INFO: renamed from: i */
    public final Bitmap mo4790i(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapM5622a = m5622a(i, i2, config);
        if (bitmapM5622a != null) {
            return bitmapM5622a;
        }
        if (config == null) {
            config = f8459f;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // p000.InterfaceC0533ki
    /* JADX INFO: renamed from: j */
    public final Bitmap mo4791j(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapM5622a = m5622a(i, i2, config);
        if (bitmapM5622a != null) {
            bitmapM5622a.eraseColor(0);
            return bitmapM5622a;
        }
        if (config == null) {
            config = f8459f;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // p000.InterfaceC0533ki
    /* JADX INFO: renamed from: k */
    public final synchronized void mo4707k(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.f8460a.getClass();
                if (iw2.m4264n(bitmap) <= this.f8463d && this.f8461b.contains(bitmap.getConfig())) {
                    this.f8460a.getClass();
                    int iM4264n = iw2.m4264n(bitmap);
                    this.f8460a.m7717e(bitmap);
                    this.f8462c.getClass();
                    this.f8464e += (long) iM4264n;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        this.f8460a.getClass();
                        uh2.m7713c(iw2.m4264n(bitmap), bitmap.getConfig());
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Objects.toString(this.f8460a);
                    }
                    m5623b(this.f8463d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f8460a.getClass();
                uh2.m7713c(iw2.m4264n(bitmap), bitmap.getConfig());
                bitmap.isMutable();
                this.f8461b.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p000.InterfaceC0533ki
    /* JADX INFO: renamed from: m */
    public final void mo4792m(int i) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i >= 40 || i >= 20) {
            mo4793o();
        } else if (i >= 20 || i == 15) {
            m5623b(this.f8463d / 2);
        }
    }

    @Override // p000.InterfaceC0533ki
    /* JADX INFO: renamed from: o */
    public final void mo4793o() {
        Log.isLoggable("LruBitmapPool", 3);
        m5623b(0L);
    }
}

package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class ic0 {

    /* JADX INFO: renamed from: f */
    public static final uu1 f5462f = uu1.m7813a(h40.f4826c, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* JADX INFO: renamed from: g */
    public static final uu1 f5463g = new uu1("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, uu1.f13001e);

    /* JADX INFO: renamed from: h */
    public static final uu1 f5464h;

    /* JADX INFO: renamed from: i */
    public static final uu1 f5465i;

    /* JADX INFO: renamed from: j */
    public static final w11 f5466j;

    /* JADX INFO: renamed from: k */
    public static final ArrayDeque f5467k;

    /* JADX INFO: renamed from: a */
    public final InterfaceC0533ki f5468a;

    /* JADX INFO: renamed from: b */
    public final DisplayMetrics f5469b;

    /* JADX INFO: renamed from: c */
    public final cw1 f5470c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f5471d;

    /* JADX INFO: renamed from: e */
    public final l11 f5472e = l11.m4913a();

    static {
        gc0 gc0Var = gc0.f4434b;
        Boolean bool = Boolean.FALSE;
        f5464h = uu1.m7813a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f5465i = uu1.m7813a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f5466j = new w11(17);
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        f5467k = new ArrayDeque(0);
    }

    public ic0(ArrayList arrayList, DisplayMetrics displayMetrics, InterfaceC0533ki interfaceC0533ki, cw1 cw1Var) {
        this.f5471d = arrayList;
        f40.m2929f(displayMetrics, "Argument must not be null");
        this.f5469b = displayMetrics;
        f40.m2929f(interfaceC0533ki, "Argument must not be null");
        this.f5468a = interfaceC0533ki;
        f40.m2929f(cw1Var, "Argument must not be null");
        this.f5470c = cw1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        throw r0;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m4000c(t31 t31Var, BitmapFactory.Options options, hc0 hc0Var, InterfaceC0533ki interfaceC0533ki) {
        if (!options.inJustDecodeBounds) {
            hc0Var.mo2852y();
            t31Var.mo5788g();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        Lock lock = js2.f6400d;
        lock.lock();
        try {
            try {
                Bitmap bitmapMo5786a = t31Var.mo5786a(options);
                lock.unlock();
                return bitmapMo5786a;
            } catch (IllegalArgumentException e) {
                IOException iOExceptionM4002e = m4002e(e, i, i2, str, options);
                Log.isLoggable("Downsampler", 3);
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw iOExceptionM4002e;
                }
                try {
                    interfaceC0533ki.mo4707k(bitmap);
                    options.inBitmap = null;
                    Bitmap bitmapM4000c = m4000c(t31Var, options, hc0Var, interfaceC0533ki);
                    js2.f6400d.unlock();
                    return bitmapM4000c;
                } catch (IOException unused) {
                    throw iOExceptionM4002e;
                }
            }
        } catch (Throwable th) {
            js2.f6400d.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m4001d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* JADX INFO: renamed from: e */
    public static IOException m4002e(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m4001d(options.inBitmap), illegalArgumentException);
    }

    /* JADX INFO: renamed from: f */
    public static void m4003f(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* JADX INFO: renamed from: a */
    public final C0570li m4004a(t31 t31Var, int i, int i2, xu1 xu1Var, hc0 hc0Var) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.f5470c.m2040g(65536, byte[].class);
        synchronized (ic0.class) {
            arrayDeque = f5467k;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                m4003f(options);
            }
        }
        options.inTempStorage = bArr;
        h40 h40Var = (h40) xu1Var.m8648c(f5462f);
        jz1 jz1Var = (jz1) xu1Var.m8648c(f5463g);
        gc0 gc0Var = (gc0) xu1Var.m8648c(gc0.f4439g);
        boolean zBooleanValue = ((Boolean) xu1Var.m8648c(f5464h)).booleanValue();
        uu1 uu1Var = f5465i;
        try {
            C0570li c0570liM5055d = C0570li.m5055d(this.f5468a, m4005b(t31Var, options, gc0Var, h40Var, jz1Var, xu1Var.m8648c(uu1Var) != null && ((Boolean) xu1Var.m8648c(uu1Var)).booleanValue(), i, i2, zBooleanValue, hc0Var));
            m4003f(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            return c0570liM5055d;
        } finally {
            m4003f(options);
            ArrayDeque arrayDeque2 = f5467k;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.f5470c.m2053y(bArr);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final Bitmap m4005b(t31 t31Var, BitmapFactory.Options options, gc0 gc0Var, h40 h40Var, jz1 jz1Var, boolean z, int i, int i2, boolean z2, hc0 hc0Var) {
        char c;
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        Bitmap bitmapCreateBitmap;
        Bitmap.Config config;
        boolean zHasAlpha;
        int i5;
        int i6;
        int iFloor;
        int iFloor2;
        int i7 = sf1.f11944a;
        SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        InterfaceC0533ki interfaceC0533ki = this.f5468a;
        m4000c(t31Var, options, hc0Var, interfaceC0533ki);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i8 = iArr[0];
        int i9 = iArr[1];
        boolean z5 = (i8 == -1 || i9 == -1) ? false : z;
        int iMo5789h = t31Var.mo5789h();
        switch (iMo5789h) {
            case 3:
            case 4:
                c = 180;
                break;
            case 5:
            case 6:
                c = 'Z';
                break;
            case 7:
            case 8:
                c = 270;
                break;
            default:
                c = 0;
                break;
        }
        switch (iMo5789h) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z3 = true;
                break;
            default:
                z3 = false;
                break;
        }
        int i10 = i;
        if (i10 == Integer.MIN_VALUE) {
            i10 = (c == 'Z' || c == 270) ? i9 : i8;
        }
        if (i2 == -2147483648) {
            i2 = (c == 'Z' || c == 270) ? i8 : i9;
        }
        ImageHeaderParser$ImageType imageHeaderParser$ImageTypeMo5792n = t31Var.mo5792n();
        if (i8 <= 0 || i9 <= 0) {
            i3 = i8;
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(imageHeaderParser$ImageTypeMo5792n);
            }
        } else {
            if (c == 'Z' || c == 270) {
                i5 = i9;
                i6 = i8;
            } else {
                i6 = i9;
                i5 = i8;
            }
            float fM3332b = gc0Var.m3332b(i5, i6, i10, i2);
            if (fM3332b <= 0.0f) {
                throw new IllegalArgumentException("Cannot scale with factor: " + fM3332b + " from: " + gc0Var + ", source: [" + i8 + "x" + i9 + "], target: [" + i10 + "x" + i2 + "]");
            }
            int iM3331a = gc0Var.m3331a(i5, i6, i10, i2);
            if (iM3331a == 0) {
                pt1.m6581o("Cannot round with null rounding");
                return null;
            }
            float f = i5;
            float f2 = i6;
            int i11 = i5 / ((int) (((double) (fM3332b * f)) + 0.5d));
            int i12 = i6 / ((int) (((double) (fM3332b * f2)) + 0.5d));
            int iMax = Math.max(1, Integer.highestOneBit(iM3331a == 1 ? Math.max(i11, i12) : Math.min(i11, i12)));
            if (iM3331a == 1 && iMax < 1.0f / fM3332b) {
                iMax <<= 1;
            }
            options.inSampleSize = iMax;
            if (imageHeaderParser$ImageTypeMo5792n == ImageHeaderParser$ImageType.JPEG) {
                float fMin = Math.min(iMax, 8);
                iFloor = (int) Math.ceil(f / fMin);
                iFloor2 = (int) Math.ceil(f2 / fMin);
                int i13 = iMax / 8;
                if (i13 > 0) {
                    iFloor /= i13;
                    iFloor2 /= i13;
                }
            } else if (imageHeaderParser$ImageTypeMo5792n == ImageHeaderParser$ImageType.PNG || imageHeaderParser$ImageTypeMo5792n == ImageHeaderParser$ImageType.PNG_A) {
                float f3 = iMax;
                iFloor = (int) Math.floor(f / f3);
                iFloor2 = (int) Math.floor(f2 / f3);
            } else if (imageHeaderParser$ImageTypeMo5792n.isWebp()) {
                float f4 = iMax;
                iFloor = Math.round(f / f4);
                iFloor2 = Math.round(f2 / f4);
            } else if (i5 % iMax == 0 && i6 % iMax == 0) {
                iFloor = i5 / iMax;
                iFloor2 = i6 / iMax;
            } else {
                options.inJustDecodeBounds = true;
                m4000c(t31Var, options, hc0Var, interfaceC0533ki);
                options.inJustDecodeBounds = false;
                int[] iArr2 = {options.outWidth, options.outHeight};
                iFloor = iArr2[0];
                iFloor2 = iArr2[1];
            }
            double dM3332b = gc0Var.m3332b(iFloor, iFloor2, i10, i2);
            int iRound = (int) Math.round((dM3332b <= 1.0d ? dM3332b : 1.0d / dM3332b) * 2.147483647E9d);
            int i14 = (int) ((((double) iRound) * dM3332b) + 0.5d);
            options.inTargetDensity = (int) (((dM3332b / ((double) (i14 / iRound))) * ((double) i14)) + 0.5d);
            int iRound2 = (int) Math.round((dM3332b <= 1.0d ? dM3332b : 1.0d / dM3332b) * 2.147483647E9d);
            options.inDensity = iRound2;
            int i15 = options.inTargetDensity;
            if (i15 <= 0 || iRound2 <= 0 || i15 == iRound2) {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            } else {
                options.inScaled = true;
            }
            Log.isLoggable("Downsampler", 2);
            i3 = i8;
            i9 = i9;
        }
        boolean zM4915c = this.f5472e.m4915c(i10, i2, z5, z3);
        if (zM4915c) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            z4 = false;
            options.inMutable = false;
        } else {
            z4 = false;
        }
        if (!zM4915c) {
            if (h40Var != h40.f4824a) {
                try {
                    zHasAlpha = t31Var.mo5792n().hasAlpha();
                } catch (IOException unused) {
                    if (Log.isLoggable("Downsampler", 3)) {
                        Objects.toString(h40Var);
                    }
                    zHasAlpha = z4;
                }
                Bitmap.Config config2 = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                options.inPreferredConfig = config2;
                if (config2 == Bitmap.Config.RGB_565) {
                    options.inDither = true;
                }
            } else {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
        }
        if (i3 < 0 || i9 < 0 || !z2) {
            int i16 = options.inTargetDensity;
            float f5 = (i16 <= 0 || (i4 = options.inDensity) <= 0 || i16 == i4) ? 1.0f : i16 / i4;
            float f6 = options.inSampleSize;
            int iCeil = (int) Math.ceil(i3 / f6);
            int iCeil2 = (int) Math.ceil(i9 / f6);
            int iRound3 = Math.round(iCeil * f5);
            i2 = Math.round(iCeil2 * f5);
            Log.isLoggable("Downsampler", 2);
            i10 = iRound3;
        }
        if (i10 > 0 && i2 > 0) {
            if (Build.VERSION.SDK_INT < 26) {
                config = null;
            } else if (options.inPreferredConfig != Bitmap.Config.HARDWARE) {
                config = options.outConfig;
            }
            if (config == null) {
                config = options.inPreferredConfig;
            }
            options.inBitmap = interfaceC0533ki.mo4790i(i10, i2, config);
        }
        if (jz1Var != null) {
            int i17 = Build.VERSION.SDK_INT;
            if (i17 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((jz1Var == jz1.f6460a && options.outColorSpace != null && options.outColorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i17 >= 26) {
                ColorSpace.Named unused2 = ColorSpace.Named.SRGB;
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapM4000c = m4000c(t31Var, options, hc0Var, interfaceC0533ki);
        hc0Var.mo2836i(interfaceC0533ki, bitmapM4000c);
        if (bitmapM4000c != null && i3 > 0 && i9 > 0 && Log.isLoggable("GlideMemoryTracking", 3)) {
            iw2.m4231C(gc0Var.getClass().getSimpleName(), bitmapM4000c, i3, i9);
        }
        if (Log.isLoggable("Downsampler", 2)) {
            m4001d(bitmapM4000c);
            m4001d(options.inBitmap);
            Thread.currentThread().getName();
            SystemClock.elapsedRealtimeNanos();
        }
        if (bitmapM4000c == null) {
            return null;
        }
        bitmapM4000c.setDensity(this.f5469b.densityDpi);
        switch (iMo5789h) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                Matrix matrix = new Matrix();
                switch (iMo5789h) {
                    case 2:
                        matrix.setScale(-1.0f, 1.0f);
                        break;
                    case 3:
                        matrix.setRotate(180.0f);
                        break;
                    case 4:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 5:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 6:
                        matrix.setRotate(90.0f);
                        break;
                    case 7:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 8:
                        matrix.setRotate(-90.0f);
                        break;
                }
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapM4000c, 0, 0, bitmapM4000c.getWidth(), bitmapM4000c.getHeight(), matrix, true);
                break;
            default:
                bitmapCreateBitmap = bitmapM4000c;
                break;
        }
        if (!bitmapM4000c.equals(bitmapCreateBitmap)) {
            interfaceC0533ki.mo4707k(bitmapM4000c);
        }
        return bitmapCreateBitmap;
    }
}

package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ot2 extends gf2 {

    /* JADX INFO: renamed from: q */
    public static final Class f9958q;

    /* JADX INFO: renamed from: r */
    public static final Constructor f9959r;

    /* JADX INFO: renamed from: s */
    public static final Method f9960s;

    /* JADX INFO: renamed from: t */
    public static final Method f9961t;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        f9959r = constructor;
        f9958q = cls;
        f9960s = method2;
        f9961t = method;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m6341S(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f9960s.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: T */
    public static Typeface m6342T(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f9958q, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f9961t.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: h */
    public final Typeface mo3370h(Context context, mr0 mr0Var, Resources resources, int i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f9959r.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (nr0 nr0Var : mr0Var.f7995a) {
                int i2 = nr0Var.f8650f;
                File fileM5180y = lt2.m5180y(context);
                if (fileM5180y != null) {
                    try {
                        if (lt2.m5166k(fileM5180y, resources, i2)) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(fileM5180y);
                                try {
                                    FileChannel channel = fileInputStream.getChannel();
                                    map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                    fileInputStream.close();
                                    fileM5180y.delete();
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException unused2) {
                                map = null;
                            }
                        } else {
                            fileM5180y.delete();
                        }
                        if (map != null && m6341S(objNewInstance, map, nr0Var.f8649e, nr0Var.f8646b, nr0Var.f8647c)) {
                        }
                    } catch (Throwable th3) {
                        fileM5180y.delete();
                        throw th3;
                    }
                }
                map = null;
                if (map != null) {
                }
            }
            return m6342T(objNewInstance);
        }
        return null;
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: i */
    public final Typeface mo3371i(Context context, pr0[] pr0VarArr, int i) {
        Object objNewInstance;
        try {
            objNewInstance = f9959r.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            ah2 ah2Var = new ah2(0);
            for (pr0 pr0Var : pr0VarArr) {
                Uri uri = pr0Var.f10452a;
                ByteBuffer byteBufferM5150F = (ByteBuffer) ah2Var.get(uri);
                if (byteBufferM5150F == null) {
                    byteBufferM5150F = lt2.m5150F(context, uri);
                    ah2Var.put(uri, byteBufferM5150F);
                }
                if (byteBufferM5150F != null && m6341S(objNewInstance, byteBufferM5150F, pr0Var.f10453b, pr0Var.f10454c, pr0Var.f10455d)) {
                }
            }
            Typeface typefaceM6342T = m6342T(objNewInstance);
            if (typefaceM6342T != null) {
                return Typeface.create(typefaceM6342T, i);
            }
        }
        return null;
    }
}

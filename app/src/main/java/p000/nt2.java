package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class nt2 extends gf2 {

    /* JADX INFO: renamed from: q */
    public static Class f8692q = null;

    /* JADX INFO: renamed from: r */
    public static Constructor f8693r = null;

    /* JADX INFO: renamed from: s */
    public static Method f8694s = null;

    /* JADX INFO: renamed from: t */
    public static Method f8695t = null;

    /* JADX INFO: renamed from: u */
    public static boolean f8696u = false;

    /* JADX INFO: renamed from: S */
    public static boolean m5685S(Object obj, String str, int i, boolean z) throws NoSuchMethodException {
        m5686T();
        try {
            return ((Boolean) f8694s.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            qm0.m6797h(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: T */
    public static void m5686T() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f8696u) {
            return;
        }
        f8696u = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        f8693r = constructor;
        f8692q = cls;
        f8694s = method2;
        f8695t = method;
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: h */
    public Typeface mo3370h(Context context, mr0 mr0Var, Resources resources, int i) throws NoSuchMethodException {
        m5686T();
        try {
            Object objNewInstance = f8693r.newInstance(null);
            for (nr0 nr0Var : mr0Var.f7995a) {
                File fileM5180y = lt2.m5180y(context);
                if (fileM5180y == null) {
                    return null;
                }
                try {
                    if (!lt2.m5166k(fileM5180y, resources, nr0Var.f8650f)) {
                        return null;
                    }
                    if (!m5685S(objNewInstance, fileM5180y.getPath(), nr0Var.f8646b, nr0Var.f8647c)) {
                        return null;
                    }
                    fileM5180y.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileM5180y.delete();
                }
            }
            m5686T();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f8692q, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f8695t.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                qm0.m6797h(e);
                return null;
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            qm0.m6797h(e2);
            return null;
        }
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: i */
    public Typeface mo3371i(Context context, pr0[] pr0VarArr, int i) {
        File file;
        Typeface typefaceCreateFromFile;
        if (pr0VarArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(gf2.m3361o(pr0VarArr, i).f10452a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                            file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (ErrnoException unused) {
                    }
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile2;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        File fileM5180y = lt2.m5180y(context);
                        if (fileM5180y == null) {
                            typefaceCreateFromFile = null;
                        } else {
                            try {
                                if (lt2.m5167l(fileM5180y, fileInputStream)) {
                                    typefaceCreateFromFile = Typeface.createFromFile(fileM5180y.getPath());
                                    fileM5180y.delete();
                                } else {
                                    fileM5180y.delete();
                                    typefaceCreateFromFile = null;
                                }
                            } catch (RuntimeException unused2) {
                            } catch (Throwable th3) {
                                fileM5180y.delete();
                                throw th3;
                            }
                        }
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile;
                    } catch (Throwable th4) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused3) {
            }
        }
        return null;
    }
}

package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class pt2 extends nt2 {

    /* JADX INFO: renamed from: A */
    public final Method f10502A;

    /* JADX INFO: renamed from: B */
    public final Method f10503B;

    /* JADX INFO: renamed from: v */
    public final Class f10504v;

    /* JADX INFO: renamed from: w */
    public final Constructor f10505w;

    /* JADX INFO: renamed from: x */
    public final Method f10506x;

    /* JADX INFO: renamed from: y */
    public final Method f10507y;

    /* JADX INFO: renamed from: z */
    public final Method f10508z;

    public pt2() throws NoSuchMethodException {
        Method methodMo6588Y;
        Constructor<?> constructor;
        Method methodM6584X;
        Method method;
        Method method2;
        Method method3;
        super(15);
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodM6584X = m6584X(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodMo6588Y = mo6588Y(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodMo6588Y = null;
            constructor = null;
            methodM6584X = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f10504v = cls;
        this.f10505w = constructor;
        this.f10506x = methodM6584X;
        this.f10507y = method;
        this.f10508z = method2;
        this.f10502A = method3;
        this.f10503B = methodMo6588Y;
    }

    /* JADX INFO: renamed from: X */
    public static Method m6584X(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: U */
    public final boolean m6585U(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f10506x.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: V */
    public Typeface mo6586V(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f10504v, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f10503B.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: W */
    public final boolean m6587W(Object obj) {
        try {
            return ((Boolean) this.f10508z.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Y */
    public Method mo6588Y(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // p000.nt2, p000.gf2
    /* JADX INFO: renamed from: h */
    public final Typeface mo3370h(Context context, mr0 mr0Var, Resources resources, int i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f10506x;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.mo3370h(context, mr0Var, resources, i);
        }
        try {
            objNewInstance = this.f10505w.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            nr0[] nr0VarArr = mr0Var.f7995a;
            int length = nr0VarArr.length;
            int i2 = 0;
            while (i2 < length) {
                nr0 nr0Var = nr0VarArr[i2];
                String str = nr0Var.f8645a;
                int i3 = nr0Var.f8649e;
                int i4 = nr0Var.f8646b;
                boolean z = nr0Var.f8647c;
                FontVariationAxis[] fontVariationAxisArrFromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(nr0Var.f8648d);
                pt2 pt2Var = this;
                Context context2 = context;
                if (pt2Var.m6585U(context2, objNewInstance, str, i3, i4, z ? 1 : 0, fontVariationAxisArrFromFontVariationSettings)) {
                    i2++;
                    this = pt2Var;
                    context = context2;
                } else {
                    try {
                        pt2Var.f10502A.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            pt2 pt2Var2 = this;
            if (pt2Var2.m6587W(objNewInstance)) {
                return pt2Var2.mo6586V(objNewInstance);
            }
        }
        return null;
    }

    @Override // p000.nt2, p000.gf2
    /* JADX INFO: renamed from: i */
    public final Typeface mo3371i(Context context, pr0[] pr0VarArr, int i) throws IOException {
        Object objNewInstance;
        Typeface typefaceMo6586V;
        boolean zBooleanValue;
        if (pr0VarArr.length >= 1) {
            Method method = this.f10506x;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap map = new HashMap();
                    for (pr0 pr0Var : pr0VarArr) {
                        if (pr0Var.f10457f == 0) {
                            Uri uri = pr0Var.f10452a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, lt2.m5150F(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.f10505w.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = pr0VarArr.length;
                        int i2 = 0;
                        boolean z = false;
                        while (true) {
                            Method method2 = this.f10502A;
                            if (i2 >= length) {
                                if (!z) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                if (!m6587W(objNewInstance) || (typefaceMo6586V = mo6586V(objNewInstance)) == null) {
                                    break;
                                    break;
                                }
                                return Typeface.create(typefaceMo6586V, i);
                            }
                            pr0 pr0Var2 = pr0VarArr[i2];
                            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(pr0Var2.f10452a);
                            if (byteBuffer != null) {
                                try {
                                    zBooleanValue = ((Boolean) this.f10507y.invoke(objNewInstance, byteBuffer, Integer.valueOf(pr0Var2.f10453b), null, Integer.valueOf(pr0Var2.f10454c), Integer.valueOf(pr0Var2.f10455d ? 1 : 0))).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zBooleanValue = false;
                                }
                                if (!zBooleanValue) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                z = true;
                            }
                            i2++;
                            z = z;
                        }
                    }
                } else {
                    pr0 pr0VarM3361o = gf2.m3361o(pr0VarArr, i);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(pr0VarM3361o.f10452a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(pr0VarM3361o.f10454c).setItalic(pr0VarM3361o.f10455d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: k */
    public final Typeface mo3373k(Context context, Resources resources, int i, String str, int i2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f10506x;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.mo3373k(context, resources, i, str, i2);
        }
        try {
            objNewInstance = this.f10505w.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!m6585U(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.f10502A.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (m6587W(objNewInstance)) {
                return mo6586V(objNewInstance);
            }
        }
        return null;
    }
}

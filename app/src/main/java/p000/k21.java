package p000;

import android.os.Build;
import android.util.Log;
import dalvik.system.VMRuntime;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class k21 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f6486a;

    /* JADX INFO: renamed from: b */
    public static final long f6487b;

    /* JADX INFO: renamed from: c */
    public static final long f6488c;

    /* JADX INFO: renamed from: d */
    public static final long f6489d;

    /* JADX INFO: renamed from: e */
    public static final long f6490e;

    /* JADX INFO: renamed from: f */
    public static final long f6491f;

    static {
        new HashMap();
        try {
            f6486a = (Unsafe) Unsafe.class.getDeclaredMethod("getUnsafe", null).invoke(null, null);
            long[] jArrM4626d = i21.f5337b;
            if (jArrM4626d == null) {
                jArrM4626d = m4626d();
                if (i21.f5337b != null) {
                    throw new IllegalArgumentException();
                }
                i21.f5337b = jArrM4626d;
            }
            f6487b = jArrM4626d[0];
            long j = jArrM4626d[1];
            long j2 = jArrM4626d[2];
            f6488c = j2;
            long j3 = jArrM4626d[3];
            f6489d = j3;
            long j4 = jArrM4626d[4];
            long j5 = jArrM4626d[5];
            long[] jArrM4627e = m4627e(j2, j3, j4);
            f6490e = jArrM4627e[0];
            f6491f = jArrM4627e[1];
            int i = Build.VERSION.SDK_INT;
            if (i < 37) {
                m4624b("i", "j");
            }
            if (i < 37) {
                m4624b("s", "t");
            }
        } catch (ReflectiveOperationException e) {
            Log.e("HiddenApiBypass", "Initialize error", e);
            throw new ExceptionInInitializerError(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m4623a(Class cls, Object obj, String str, Object... objArr) throws NoSuchMethodException {
        if (obj != null && !cls.isInstance(obj)) {
            pt1.m6581o("this object is not an instance of the given class");
            return null;
        }
        Method declaredMethod = f21.class.getDeclaredMethod("invoke", Object[].class);
        declaredMethod.setAccessible(true);
        Unsafe unsafe = f6486a;
        long j = unsafe.getLong(cls, f6489d);
        if (j == 0) {
            throw new NoSuchMethodException("Cannot find matching method");
        }
        int i = unsafe.getInt(j);
        for (int i2 = 0; i2 < i; i2++) {
            f6486a.putLong(declaredMethod, f6487b, f6491f + (((long) i2) * f6490e) + j);
            if (str.equals(declaredMethod.getName())) {
                Class<?>[] parameterTypes = declaredMethod.getParameterTypes();
                HashSet hashSet = i21.f5336a;
                if (parameterTypes.length == objArr.length) {
                    for (int i3 = 0; i3 < parameterTypes.length; i3++) {
                        if (parameterTypes[i3].isPrimitive()) {
                            Class<?> cls2 = parameterTypes[i3];
                            if ((cls2 != Integer.TYPE || (objArr[i3] instanceof Integer)) && ((cls2 != Byte.TYPE || (objArr[i3] instanceof Byte)) && ((cls2 != Character.TYPE || (objArr[i3] instanceof Character)) && ((cls2 != Boolean.TYPE || (objArr[i3] instanceof Boolean)) && ((cls2 != Double.TYPE || (objArr[i3] instanceof Double)) && ((cls2 != Float.TYPE || (objArr[i3] instanceof Float)) && ((cls2 != Long.TYPE || (objArr[i3] instanceof Long)) && (cls2 != Short.TYPE || (objArr[i3] instanceof Short))))))))) {
                            }
                        } else {
                            Object obj2 = objArr[i3];
                            if (obj2 == null || parameterTypes[i3].isInstance(obj2)) {
                            }
                        }
                    }
                    return declaredMethod.invoke(obj, objArr);
                }
                continue;
            }
        }
        throw new NoSuchMethodException("Cannot find matching method");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004d  */
    /* JADX INFO: renamed from: b */
    public static boolean m4624b(String str, String str2) {
        Throwable th;
        boolean z;
        try {
            Field declaredField = h21.class.getDeclaredField(str);
            Field declaredField2 = h21.class.getDeclaredField(str2);
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            MethodHandle methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(declaredField);
            MethodHandle methodHandleUnreflectGetter2 = MethodHandles.lookup().unreflectGetter(declaredField2);
            Unsafe unsafe = f6486a;
            long j = f6488c;
            long j2 = unsafe.getLong(methodHandleUnreflectGetter, j);
            try {
                unsafe.putLong(methodHandleUnreflectGetter, j, unsafe.getLong(methodHandleUnreflectGetter2, j));
                Field field = (Field) MethodHandles.reflectAs(Field.class, methodHandleUnreflectGetter);
                if (field.getDeclaringClass() == h21.class) {
                    try {
                        z = str2.equals(field.getName());
                    } catch (Throwable th2) {
                        th = th2;
                        f6486a.putLong(methodHandleUnreflectGetter, f6488c, j2);
                        throw th;
                    }
                }
                unsafe.putLong(methodHandleUnreflectGetter, j, j2);
                return z;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (LinkageError | ReflectiveOperationException | RuntimeException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4625c(long j) {
        Unsafe unsafe = f6486a;
        long j2 = unsafe.getLong(h21.class, j);
        return j2 != 0 && unsafe.getInt(j2) == 4;
    }

    /* JADX INFO: renamed from: d */
    public static long[] m4626d() {
        long jObjectFieldOffset;
        long jObjectFieldOffset2;
        Unsafe unsafe = f6486a;
        long jObjectFieldOffset3 = unsafe.objectFieldOffset(e21.class.getDeclaredField("artMethod"));
        long jObjectFieldOffset4 = unsafe.objectFieldOffset(e21.class.getDeclaredField("declaringClass"));
        long jObjectFieldOffset5 = unsafe.objectFieldOffset(g21.class.getDeclaredField("artFieldOrMethod"));
        long jObjectFieldOffset6 = unsafe.objectFieldOffset(d21.class.getDeclaredField("methods"));
        try {
            jObjectFieldOffset2 = unsafe.objectFieldOffset(d21.class.getDeclaredField("fields"));
            jObjectFieldOffset = jObjectFieldOffset2;
        } catch (NoSuchFieldException unused) {
            Unsafe unsafe2 = f6486a;
            jObjectFieldOffset = unsafe2.objectFieldOffset(d21.class.getDeclaredField("iFields"));
            long jObjectFieldOffset7 = unsafe2.objectFieldOffset(d21.class.getDeclaredField("sFields"));
            if (m4625c(jObjectFieldOffset)) {
                jObjectFieldOffset2 = jObjectFieldOffset;
            } else {
                jObjectFieldOffset = jObjectFieldOffset7;
                jObjectFieldOffset2 = jObjectFieldOffset;
            }
        }
        return new long[]{jObjectFieldOffset3, jObjectFieldOffset4, jObjectFieldOffset5, jObjectFieldOffset6, jObjectFieldOffset2, jObjectFieldOffset};
    }

    /* JADX INFO: renamed from: e */
    public static long[] m4627e(long j, long j2, long j3) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException {
        Method declaredMethod = h21.class.getDeclaredMethod("a", null);
        Method declaredMethod2 = h21.class.getDeclaredMethod("b", null);
        declaredMethod.setAccessible(true);
        declaredMethod2.setAccessible(true);
        MethodHandle methodHandleUnreflect = MethodHandles.lookup().unreflect(declaredMethod);
        MethodHandle methodHandleUnreflect2 = MethodHandles.lookup().unreflect(declaredMethod2);
        Unsafe unsafe = f6486a;
        long j4 = unsafe.getLong(methodHandleUnreflect, j);
        long j5 = unsafe.getLong(methodHandleUnreflect2, j) - j4;
        long j6 = (j4 - unsafe.getLong(h21.class, j2)) - j5;
        Field declaredField = h21.class.getDeclaredField("i");
        Field declaredField2 = h21.class.getDeclaredField("j");
        declaredField.setAccessible(true);
        declaredField2.setAccessible(true);
        MethodHandle methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(declaredField);
        MethodHandle methodHandleUnreflectGetter2 = MethodHandles.lookup().unreflectGetter(declaredField2);
        long j7 = unsafe.getLong(methodHandleUnreflectGetter, j);
        return new long[]{j5, j6, unsafe.getLong(methodHandleUnreflectGetter2, j) - j7, j7 - unsafe.getLong(h21.class, j3)};
    }

    /* JADX INFO: renamed from: f */
    public static boolean m4628f(String... strArr) {
        try {
            m4623a(VMRuntime.class, m4623a(VMRuntime.class, null, "getRuntime", new Object[0]), "setHiddenApiExemptions", strArr);
            return true;
        } catch (ReflectiveOperationException e) {
            Log.w("HiddenApiBypass", "setHiddenApiExemptions", e);
            return false;
        }
    }
}

package p000;

import android.util.Log;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c10 {

    /* JADX INFO: renamed from: a */
    public final Class f1522a;

    /* JADX INFO: renamed from: b */
    public final Constructor f1523b;

    /* JADX INFO: renamed from: c */
    public final boolean f1524c;

    /* JADX INFO: renamed from: d */
    public final boolean f1525d;

    /* JADX INFO: renamed from: e */
    public final HashMap f1526e = new HashMap();

    /* JADX INFO: renamed from: g */
    public final HashMap f1528g = new HashMap();

    /* JADX INFO: renamed from: f */
    public final HashMap f1527f = new HashMap();

    /* JADX INFO: renamed from: h */
    public final HashMap f1529h = new HashMap();

    public c10(Class cls) throws Throwable {
        Constructor declaredConstructor;
        Method[] methods;
        int length;
        int i;
        Throwable th;
        this.f1522a = cls;
        this.f1524c = cls.isAnnotationPresent(qq2.class);
        this.f1525d = !cls.isAnnotationPresent(k31.class);
        Throwable th2 = null;
        try {
            declaredConstructor = cls.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            while (true) {
                Class cls2 = Void.TYPE;
                if (i < length) {
                    Method method = methods[i];
                    if ((method.getName().startsWith("get") || method.getName().startsWith("is")) && !method.getDeclaringClass().equals(Object.class) && Modifier.isPublic(method.getModifiers()) && !Modifier.isStatic(method.getModifiers()) && !method.getReturnType().equals(cls2) && method.getParameterTypes().length == 0 && !method.isBridge() && !method.isAnnotationPresent(nh0.class)) {
                        String strM1279e = m1279e(method);
                        m1281a(strM1279e);
                        method.setAccessible(true);
                        if (this.f1527f.containsKey(strM1279e)) {
                            C0933v1.m7859f(method.getName(), "Found conflicting getters for name: ");
                            throw null;
                        }
                        this.f1527f.put(strM1279e, method);
                    }
                    i++;
                } else {
                    for (Field field : cls.getFields()) {
                        if (!field.getDeclaringClass().equals(Object.class) && Modifier.isPublic(field.getModifiers()) && !Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers()) && !field.isAnnotationPresent(nh0.class)) {
                            String strM1277b = m1277b(field);
                            m1281a(strM1277b == null ? field.getName() : strM1277b);
                        }
                    }
                    HashMap map = new HashMap();
                    Class superclass = cls;
                    while (true) {
                        Method[] declaredMethods = superclass.getDeclaredMethods();
                        int length2 = declaredMethods.length;
                        int i2 = 0;
                        while (i2 < length2) {
                            Method method2 = declaredMethods[i2];
                            if (method2.getName().startsWith("set") && !method2.getDeclaringClass().equals(Object.class) && !Modifier.isStatic(method2.getModifiers()) && method2.getReturnType().equals(cls2) && method2.getParameterTypes().length == 1 && !method2.isAnnotationPresent(nh0.class)) {
                                String strM1279e2 = m1279e(method2);
                                th = th2;
                                String str = (String) this.f1526e.get(strM1279e2.toLowerCase(Locale.US));
                                if (str == null) {
                                    continue;
                                } else {
                                    if (!str.equals(strM1279e2)) {
                                        C0933v1.m7859f(method2.getName(), "Found setter with invalid case-sensitive name: ");
                                        throw th;
                                    }
                                    if (method2.isBridge()) {
                                        map.put(strM1279e2, method2);
                                    } else {
                                        Method method3 = (Method) this.f1528g.get(strM1279e2);
                                        Method method4 = (Method) map.get(strM1279e2);
                                        if (method3 == null) {
                                            method2.setAccessible(true);
                                            this.f1528g.put(strM1279e2, method2);
                                        } else if (!m1278d(method2, method3) && (method4 == null || !m1278d(method2, method4))) {
                                            throw new v30("Found a conflicting setters with name: " + method2.getName() + " (conflicts with " + method3.getName() + " defined on " + method3.getDeclaringClass().getName() + ")");
                                        }
                                    }
                                }
                            } else {
                                th = th2;
                            }
                            i2++;
                            th2 = th;
                        }
                        Throwable th3 = th2;
                        for (Field field2 : superclass.getDeclaredFields()) {
                            String strM1277b2 = m1277b(field2);
                            strM1277b2 = strM1277b2 == null ? field2.getName() : strM1277b2;
                            if (this.f1526e.containsKey(strM1277b2.toLowerCase(Locale.US)) && !this.f1529h.containsKey(strM1277b2)) {
                                field2.setAccessible(true);
                                this.f1529h.put(strM1277b2, field2);
                            }
                        }
                        superclass = superclass.getSuperclass();
                        if (superclass == null || superclass.equals(Object.class)) {
                            if (this.f1526e.isEmpty()) {
                                throw new v30("No properties to serialize found on class ".concat(cls.getName()));
                            }
                            return;
                        }
                        th2 = th3;
                    }
                }
            }
        } catch (NoSuchMethodException unused) {
            declaredConstructor = null;
        }
        this.f1523b = declaredConstructor;
        methods = cls.getMethods();
        length = methods.length;
        i = 0;
    }

    /* JADX INFO: renamed from: b */
    public static String m1277b(AccessibleObject accessibleObject) {
        if (accessibleObject.isAnnotationPresent(e02.class)) {
            return ((e02) accessibleObject.getAnnotation(e02.class)).value();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m1278d(Method method, Method method2) {
        mb1.m5310r("Expected override from a base class", method.getDeclaringClass().isAssignableFrom(method2.getDeclaringClass()));
        Class<?> returnType = method.getReturnType();
        Class cls = Void.TYPE;
        mb1.m5310r("Expected void return type", returnType.equals(cls));
        mb1.m5310r("Expected void return type", method2.getReturnType().equals(cls));
        Class<?>[] parameterTypes = method.getParameterTypes();
        Class<?>[] parameterTypes2 = method2.getParameterTypes();
        mb1.m5310r("Expected exactly one parameter", parameterTypes.length == 1);
        mb1.m5310r("Expected exactly one parameter", parameterTypes2.length == 1);
        return method.getName().equals(method2.getName()) && parameterTypes[0].equals(parameterTypes2[0]);
    }

    /* JADX INFO: renamed from: e */
    public static String m1279e(Method method) {
        String strM1277b = m1277b(method);
        if (strM1277b != null) {
            return strM1277b;
        }
        String name = method.getName();
        String[] strArr = {"get", "set", "is"};
        String str = null;
        for (int i = 0; i < 3; i++) {
            String str2 = strArr[i];
            if (name.startsWith(str2)) {
                str = str2;
            }
        }
        if (str == null) {
            pt1.m6581o(li2.m5067h("Unknown Bean prefix for method: ", name));
            return null;
        }
        char[] charArray = name.substring(str.length()).toCharArray();
        for (int i2 = 0; i2 < charArray.length && Character.isUpperCase(charArray[i2]); i2++) {
            charArray[i2] = Character.toLowerCase(charArray[i2]);
        }
        return new String(charArray);
    }

    /* JADX INFO: renamed from: f */
    public static Type m1280f(Type type, Map map) {
        if (!(type instanceof TypeVariable)) {
            return type;
        }
        Type type2 = (Type) map.get(type);
        if (type2 != null) {
            return type2;
        }
        qm0.m6794d(type, "Could not resolve type ");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m1281a(String str) {
        Locale locale = Locale.US;
        String str2 = (String) this.f1526e.put(str.toLowerCase(locale), str);
        if (str2 == null || str.equals(str2)) {
            return;
        }
        C0933v1.m7859f(str.toLowerCase(locale), "Found two getters or fields with conflicting case sensitivity for property: ");
    }

    /* JADX INFO: renamed from: c */
    public final Object m1282c(Map map, Map map2) {
        Class cls = this.f1522a;
        Constructor constructor = this.f1523b;
        if (constructor == null) {
            C0933v1.m7858e(cls.getName(), " does not define a no-argument constructor. If you are using ProGuard, make sure these constructors are not stripped.", "Class ");
            return null;
        }
        try {
            Object objNewInstance = constructor.newInstance(null);
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                HashMap map3 = this.f1528g;
                if (map3.containsKey(str)) {
                    Method method = (Method) map3.get(str);
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    if (genericParameterTypes.length != 1) {
                        C0933v1.m7860g("Setter does not have exactly one parameter");
                        return null;
                    }
                    try {
                        method.invoke(objNewInstance, f10.m2877c(entry.getValue(), m1280f(genericParameterTypes[0], map2)));
                    } catch (IllegalAccessException e) {
                        qm0.m6797h(e);
                        return null;
                    } catch (InvocationTargetException e2) {
                        qm0.m6797h(e2);
                        return null;
                    }
                } else {
                    HashMap map4 = this.f1529h;
                    if (map4.containsKey(str)) {
                        Field field = (Field) map4.get(str);
                        try {
                            field.set(objNewInstance, f10.m2877c(entry.getValue(), m1280f(field.getGenericType(), map2)));
                        } catch (IllegalAccessException e3) {
                            qm0.m6797h(e3);
                            return null;
                        }
                    } else {
                        StringBuilder sbM5073n = li2.m5073n("No setter/field for ", str, " found on class ");
                        sbM5073n.append(cls.getName());
                        String string = sbM5073n.toString();
                        if (this.f1526e.containsKey(str.toLowerCase(Locale.US))) {
                            string = string.concat(" (fields/setters are case sensitive!)");
                        }
                        if (this.f1524c) {
                            throw new v30(string);
                        }
                        if (this.f1525d) {
                            Log.w("ClassMapper", string);
                        }
                    }
                }
            }
            return objNewInstance;
        } catch (IllegalAccessException e4) {
            qm0.m6797h(e4);
            return null;
        } catch (InstantiationException e5) {
            qm0.m6797h(e5);
            return null;
        } catch (InvocationTargetException e6) {
            qm0.m6797h(e6);
            return null;
        }
    }
}

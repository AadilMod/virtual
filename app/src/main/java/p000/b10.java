package p000;

import android.os.Build;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b10 {

    /* JADX INFO: renamed from: a */
    public final Class f1087a;

    /* JADX INFO: renamed from: b */
    public final Constructor f1088b;

    /* JADX INFO: renamed from: c */
    public final boolean f1089c;

    /* JADX INFO: renamed from: d */
    public final boolean f1090d;

    /* JADX INFO: renamed from: e */
    public final HashMap f1091e = new HashMap();

    /* JADX INFO: renamed from: g */
    public final HashMap f1093g = new HashMap();

    /* JADX INFO: renamed from: f */
    public final HashMap f1092f = new HashMap();

    /* JADX INFO: renamed from: h */
    public final HashMap f1094h = new HashMap();

    /* JADX INFO: renamed from: i */
    public final HashSet f1095i = new HashSet();

    /* JADX INFO: renamed from: j */
    public final HashSet f1096j = new HashSet();

    public b10(Class cls) throws Throwable {
        Constructor declaredConstructor;
        Method[] methods;
        int length;
        int i;
        HashMap map;
        int i2;
        Class cls2 = cls;
        this.f1087a = cls2;
        this.f1089c = cls2.isAnnotationPresent(pq2.class);
        this.f1090d = !cls2.isAnnotationPresent(j31.class);
        Throwable th = null;
        try {
            declaredConstructor = cls2.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            while (true) {
                Class cls3 = Void.TYPE;
                if (i >= length) {
                    Throwable th2 = th;
                    for (Field field : cls2.getFields()) {
                        if (!field.getDeclaringClass().equals(Object.class) && Modifier.isPublic(field.getModifiers()) && !Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers()) && !field.isAnnotationPresent(mh0.class)) {
                            String strM836b = m836b(field);
                            m841a(strM836b == null ? field.getName() : strM836b);
                            m842c(field);
                        }
                    }
                    HashMap map2 = new HashMap();
                    Class superclass = cls2;
                    while (true) {
                        Method[] declaredMethods = superclass.getDeclaredMethods();
                        int length2 = declaredMethods.length;
                        int i3 = 0;
                        while (i3 < length2) {
                            Method method = declaredMethods[i3];
                            Method[] methodArr = declaredMethods;
                            if (method.getName().startsWith("set") && !method.getDeclaringClass().equals(Object.class) && !Modifier.isStatic(method.getModifiers()) && method.getReturnType().equals(cls3) && method.getParameterTypes().length == 1 && !method.isAnnotationPresent(mh0.class)) {
                                String strM839g = m839g(method);
                                i2 = length2;
                                String str = (String) this.f1091e.get(strM839g.toLowerCase(Locale.US));
                                if (str == null) {
                                    map = map2;
                                } else {
                                    if (!str.equals(strM839g)) {
                                        C0933v1.m7866m("Found setter on ", superclass.getName(), " with invalid case-sensitive name: ", method.getName());
                                        throw th2;
                                    }
                                    if (method.isBridge()) {
                                        map2.put(strM839g, method);
                                        map = map2;
                                    } else {
                                        Method method2 = (Method) this.f1093g.get(strM839g);
                                        Method method3 = (Method) map2.get(strM839g);
                                        if (method2 == null) {
                                            map = map2;
                                            method.setAccessible(true);
                                            this.f1093g.put(strM839g, method);
                                            if (method.isAnnotationPresent(af2.class)) {
                                                throw new IllegalArgumentException("Method " + method.getName() + " is annotated with @ServerTimestamp but should not be. @ServerTimestamp can only be applied to fields and getters, not setters.");
                                            }
                                            if (method.isAnnotationPresent(hb0.class)) {
                                                m837e("Method", "accepts", method.getParameterTypes()[0]);
                                                this.f1096j.add(m839g(method));
                                            }
                                        } else {
                                            map = map2;
                                            if (!m838f(method, method2) && (method3 == null || !m838f(method, method3))) {
                                                if (superclass == cls2) {
                                                    C0933v1.m7866m("Class ", cls2.getName(), " has multiple setter overloads with name ", method.getName());
                                                    throw th2;
                                                }
                                                throw new RuntimeException("Found conflicting setters with name: " + method.getName() + " (conflicts with " + method2.getName() + " defined on " + method2.getDeclaringClass().getName() + ")");
                                            }
                                        }
                                    }
                                }
                            } else {
                                map = map2;
                                i2 = length2;
                            }
                            i3++;
                            declaredMethods = methodArr;
                            length2 = i2;
                            map2 = map;
                        }
                        HashMap map3 = map2;
                        for (Field field2 : superclass.getDeclaredFields()) {
                            String strM836b2 = m836b(field2);
                            strM836b2 = strM836b2 == null ? field2.getName() : strM836b2;
                            if (this.f1091e.containsKey(strM836b2.toLowerCase(Locale.US)) && !this.f1094h.containsKey(strM836b2)) {
                                field2.setAccessible(true);
                                this.f1094h.put(strM836b2, field2);
                                m842c(field2);
                            }
                        }
                        superclass = superclass.getSuperclass();
                        if (superclass == null || superclass.equals(Object.class)) {
                            break;
                        }
                        map2 = map3;
                        cls2 = cls;
                    }
                    if (this.f1091e.isEmpty()) {
                        pt1.m6575i("No properties to serialize found on class ".concat(cls.getName()));
                        throw th2;
                    }
                    for (String str2 : this.f1096j) {
                        if (!this.f1093g.containsKey(str2) && !this.f1094h.containsKey(str2)) {
                            StringBuilder sbM5073n = li2.m5073n("@DocumentId is annotated on property ", str2, " of class ");
                            sbM5073n.append(cls.getName());
                            sbM5073n.append(" but no field or public setter was found");
                            throw new RuntimeException(sbM5073n.toString());
                        }
                    }
                    return;
                }
                Method method4 = methods[i];
                Throwable th3 = th;
                if ((method4.getName().startsWith("get") || method4.getName().startsWith("is")) && !method4.getDeclaringClass().equals(Object.class) && Modifier.isPublic(method4.getModifiers()) && !Modifier.isStatic(method4.getModifiers()) && !method4.getReturnType().equals(cls3) && method4.getParameterTypes().length == 0 && !method4.isBridge() && !method4.isAnnotationPresent(mh0.class)) {
                    String strM839g2 = m839g(method4);
                    m841a(strM839g2);
                    method4.setAccessible(true);
                    if (this.f1092f.containsKey(strM839g2)) {
                        C0933v1.m7866m("Found conflicting getters for name ", method4.getName(), " on class ", cls2.getName());
                        throw th3;
                    }
                    this.f1092f.put(strM839g2, method4);
                    if (method4.isAnnotationPresent(af2.class)) {
                        Class<?> returnType = method4.getReturnType();
                        if (returnType != Date.class && returnType != fr2.class && (Build.VERSION.SDK_INT < 26 || returnType != AbstractC1081z1.m9008m())) {
                            C0933v1.m7862i("Method ", method4.getName(), " is annotated with @ServerTimestamp but returns ", returnType, " instead of Date, Timestamp, or Instant.");
                            throw th3;
                        }
                        this.f1095i.add(m839g(method4));
                    }
                    if (method4.isAnnotationPresent(hb0.class)) {
                        m837e("Method", "returns", method4.getReturnType());
                        this.f1096j.add(m839g(method4));
                    }
                }
                i++;
                th = th3;
            }
        } catch (NoSuchMethodException unused) {
            declaredConstructor = null;
        }
        this.f1088b = declaredConstructor;
        methods = cls2.getMethods();
        length = methods.length;
        i = 0;
    }

    /* JADX INFO: renamed from: b */
    public static String m836b(AccessibleObject accessibleObject) {
        if (accessibleObject.isAnnotationPresent(d02.class)) {
            return ((d02) accessibleObject.getAnnotation(d02.class)).value();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static void m837e(String str, String str2, Class cls) {
        if (cls == String.class || cls == nb0.class) {
            return;
        }
        throw new IllegalArgumentException(str + " is annotated with @DocumentId but " + str2 + " " + cls + " instead of String or DocumentReference.");
    }

    /* JADX INFO: renamed from: f */
    public static boolean m838f(Method method, Method method2) {
        e10.m2503f("Expected override from a base class", method.getDeclaringClass().isAssignableFrom(method2.getDeclaringClass()));
        Class<?> returnType = method.getReturnType();
        Class cls = Void.TYPE;
        e10.m2503f("Expected void return type", returnType.equals(cls));
        e10.m2503f("Expected void return type", method2.getReturnType().equals(cls));
        Class<?>[] parameterTypes = method.getParameterTypes();
        Class<?>[] parameterTypes2 = method2.getParameterTypes();
        e10.m2503f("Expected exactly one parameter", parameterTypes.length == 1);
        e10.m2503f("Expected exactly one parameter", parameterTypes2.length == 1);
        return method.getName().equals(method2.getName()) && parameterTypes[0].equals(parameterTypes2[0]);
    }

    /* JADX INFO: renamed from: g */
    public static String m839g(Method method) {
        String strM836b = m836b(method);
        if (strM836b != null) {
            return strM836b;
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

    /* JADX INFO: renamed from: h */
    public static Type m840h(Type type, Map map) {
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
    public final void m841a(String str) {
        Locale locale = Locale.US;
        String str2 = (String) this.f1091e.put(str.toLowerCase(locale), str);
        if (str2 == null || str.equals(str2)) {
            return;
        }
        throw new RuntimeException("Found two getters or fields with conflicting case sensitivity for property: " + str.toLowerCase(locale));
    }

    /* JADX INFO: renamed from: c */
    public final void m842c(Field field) {
        if (field.isAnnotationPresent(af2.class)) {
            Class<?> type = field.getType();
            if (type != Date.class && type != fr2.class && (Build.VERSION.SDK_INT < 26 || type != AbstractC1081z1.m9008m())) {
                C0933v1.m7862i("Field ", field.getName(), " is annotated with @ServerTimestamp but is ", type, " instead of Date, Timestamp, or Instant.");
                return;
            }
            String strM836b = m836b(field);
            if (strM836b == null) {
                strM836b = field.getName();
            }
            this.f1095i.add(strM836b);
        }
        if (field.isAnnotationPresent(hb0.class)) {
            m837e("Field", "is", field.getType());
            String strM836b2 = m836b(field);
            if (strM836b2 == null) {
                strM836b2 = field.getName();
            }
            this.f1096j.add(strM836b2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final Object m843d(Map map, Map map2, C0097c8 c0097c8) {
        Iterator it;
        d10 d10Var = (d10) c0097c8.f1599b;
        nb0 nb0Var = (nb0) c0097c8.f1600c;
        Class cls = this.f1087a;
        Constructor constructor = this.f1088b;
        if (constructor == null) {
            throw e10.m2499b(d10Var, "Class " + cls.getName() + " does not define a no-argument constructor. If you are using ProGuard, make sure these constructors are not stripped");
        }
        Object obj = null;
        try {
            Object objNewInstance = constructor.newInstance(null);
            HashSet hashSet = new HashSet();
            Iterator it2 = map.entrySet().iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                HashMap map3 = this.f1094h;
                HashMap map4 = this.f1093g;
                if (!zHasNext) {
                    Object obj2 = obj;
                    Iterator it3 = this.f1096j.iterator();
                    while (it3.hasNext()) {
                        String str = (String) it3.next();
                        if (hashSet.contains(str)) {
                            StringBuilder sbM5073n = li2.m5073n("'", str, "' was found from document ");
                            sbM5073n.append(nb0Var.f8349a.f6106a.mo5642q());
                            sbM5073n.append(", cannot apply @DocumentId on this property for class ");
                            sbM5073n.append(cls.getName());
                            throw new RuntimeException(sbM5073n.toString());
                        }
                        jb0 jb0Var = nb0Var.f8349a;
                        d10 d10VarM2146b = d10Var.m2146b(str);
                        if (map4.containsKey(str)) {
                            Method method = (Method) map4.get(str);
                            Type[] genericParameterTypes = method.getGenericParameterTypes();
                            it = it3;
                            if (genericParameterTypes.length != 1) {
                                throw e10.m2499b(d10VarM2146b, "Setter does not have exactly one parameter");
                            }
                            if (m840h(genericParameterTypes[0], map2) == String.class) {
                                k61.m4675j(method, objNewInstance, jb0Var.f6106a.m7281u());
                            } else {
                                k61.m4675j(method, objNewInstance, nb0Var);
                            }
                        } else {
                            it = it3;
                            Field field = (Field) map3.get(str);
                            try {
                                if (field.getType() == String.class) {
                                    field.set(objNewInstance, jb0Var.f6106a.m7281u());
                                } else {
                                    field.set(objNewInstance, nb0Var);
                                }
                            } catch (IllegalAccessException e) {
                                qm0.m6797h(e);
                                return obj2;
                            }
                        }
                        it3 = it;
                    }
                    return objNewInstance;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                String str2 = (String) entry.getKey();
                Object obj3 = obj;
                d10 d10VarM2146b2 = d10Var.m2146b(str2);
                if (map4.containsKey(str2)) {
                    Method method2 = (Method) map4.get(str2);
                    Type[] genericParameterTypes2 = method2.getGenericParameterTypes();
                    if (genericParameterTypes2.length != 1) {
                        throw e10.m2499b(d10VarM2146b2, "Setter does not have exactly one parameter");
                    }
                    k61.m4675j(method2, objNewInstance, e10.m2501d(entry.getValue(), m840h(genericParameterTypes2[0], map2), new C0097c8(25, d10VarM2146b2, nb0Var)));
                    hashSet.add(str2);
                } else if (map3.containsKey(str2)) {
                    Field field2 = (Field) map3.get(str2);
                    try {
                        field2.set(objNewInstance, e10.m2501d(entry.getValue(), m840h(field2.getGenericType(), map2), new C0097c8(25, d10VarM2146b2, nb0Var)));
                        hashSet.add(str2);
                    } catch (IllegalAccessException e2) {
                        qm0.m6797h(e2);
                        return obj3;
                    }
                } else {
                    StringBuilder sbM5073n2 = li2.m5073n("No setter/field for ", str2, " found on class ");
                    sbM5073n2.append(cls.getName());
                    String string = sbM5073n2.toString();
                    if (this.f1091e.containsKey(str2.toLowerCase(Locale.US))) {
                        string = string.concat(" (fields/setters are case sensitive!)");
                    }
                    if (this.f1089c) {
                        pt1.m6575i(string);
                        return obj3;
                    }
                    if (this.f1090d) {
                        xx0.m8677e(2, e10.class.getSimpleName(), "%s", string);
                    }
                }
                obj = obj3;
            }
        } catch (IllegalAccessException e3) {
            qm0.m6797h(e3);
            return null;
        } catch (InstantiationException e4) {
            qm0.m6797h(e4);
            return null;
        } catch (InvocationTargetException e5) {
            qm0.m6797h(e5);
            return null;
        }
    }
}

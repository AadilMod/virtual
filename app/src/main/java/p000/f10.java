package p000;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class f10 {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f3739a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static Double m2875a(Object obj) {
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (!(obj instanceof Long)) {
            if (obj instanceof Double) {
                return (Double) obj;
            }
            C0933v1.m7858e(obj.getClass().getName(), " to double", "Failed to convert a value of type ");
            return null;
        }
        Long l = (Long) obj;
        Double dValueOf = Double.valueOf(l.doubleValue());
        if (dValueOf.longValue() == l.longValue()) {
            return dValueOf;
        }
        throw new v30("Loss of precision while converting number to double: " + obj + ". Did you mean to use a 64-bit long instead?");
    }

    /* JADX INFO: renamed from: b */
    public static Object m2876b(Object obj, Class cls) {
        if (obj == null) {
            return null;
        }
        if (!cls.isPrimitive() && !Number.class.isAssignableFrom(cls) && !Boolean.class.isAssignableFrom(cls) && !Character.class.isAssignableFrom(cls)) {
            if (String.class.isAssignableFrom(cls)) {
                if (obj instanceof String) {
                    return (String) obj;
                }
                C0933v1.m7858e(obj.getClass().getName(), " to String", "Failed to convert value of type ");
                return null;
            }
            if (cls.isArray()) {
                throw new v30("Converting to Arrays is not supported, please use Listsinstead");
            }
            if (cls.getTypeParameters().length > 0) {
                C0933v1.m7858e(cls.getName(), " has generic type parameters, please use GenericTypeIndicator instead", "Class ");
                return null;
            }
            if (cls.equals(Object.class)) {
                return obj;
            }
            if (!cls.isEnum()) {
                c10 c10VarM2879e = m2879e(cls);
                if (obj instanceof Map) {
                    return c10VarM2879e.m1282c(m2878d(obj), Collections.EMPTY_MAP);
                }
                throw new v30("Can't convert object of type " + obj.getClass().getName() + " to type " + cls.getName());
            }
            if (!(obj instanceof String)) {
                StringBuilder sb = new StringBuilder("Expected a String while deserializing to enum ");
                sb.append(cls);
                Class<?> cls2 = obj.getClass();
                sb.append(" but got a ");
                sb.append(cls2);
                throw new v30(sb.toString());
            }
            String str = (String) obj;
            try {
                return Enum.valueOf(cls, str);
            } catch (IllegalArgumentException unused) {
                throw new v30("Could not find enum value of " + cls.getName() + " for value \"" + str + "\"");
            }
        }
        if (Integer.class.isAssignableFrom(cls) || Integer.TYPE.isAssignableFrom(cls)) {
            if (obj instanceof Integer) {
                return (Integer) obj;
            }
            if (!(obj instanceof Long) && !(obj instanceof Double)) {
                C0933v1.m7858e(obj.getClass().getName(), " to int", "Failed to convert a value of type ");
                return null;
            }
            Number number = (Number) obj;
            double dDoubleValue = number.doubleValue();
            if (dDoubleValue >= -2.147483648E9d && dDoubleValue <= 2.147483647E9d) {
                return Integer.valueOf(number.intValue());
            }
            throw new v30("Numeric value out of 32-bit integer range: " + dDoubleValue + ". Did you mean to use a long or double instead of an int?");
        }
        if (Boolean.class.isAssignableFrom(cls) || Boolean.TYPE.isAssignableFrom(cls)) {
            if (obj instanceof Boolean) {
                return (Boolean) obj;
            }
            C0933v1.m7858e(obj.getClass().getName(), " to boolean", "Failed to convert value of type ");
            return null;
        }
        if (Double.class.isAssignableFrom(cls) || Double.TYPE.isAssignableFrom(cls)) {
            return m2875a(obj);
        }
        if (!Long.class.isAssignableFrom(cls) && !Long.TYPE.isAssignableFrom(cls)) {
            if (Float.class.isAssignableFrom(cls) || Float.TYPE.isAssignableFrom(cls)) {
                return Float.valueOf(m2875a(obj).floatValue());
            }
            throw new v30(hl0.m3742g("Deserializing values to ", cls.getSimpleName(), " is not supported"));
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).longValue());
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (!(obj instanceof Double)) {
            C0933v1.m7858e(obj.getClass().getName(), " to long", "Failed to convert a value of type ");
            return null;
        }
        Double d = (Double) obj;
        if (d.doubleValue() >= -9.223372036854776E18d && d.doubleValue() <= 9.223372036854776E18d) {
            return Long.valueOf(d.longValue());
        }
        throw new v30("Numeric value out of 64-bit long range: " + d + ". Did you mean to use a double instead of a long?");
    }

    /* JADX INFO: renamed from: c */
    public static Object m2877c(Object obj, Type type) {
        if (obj == null) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof Class) {
                return m2876b(obj, (Class) type);
            }
            if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                if (wildcardType.getLowerBounds().length > 0) {
                    throw new v30("Generic lower-bounded wildcard types are not supported");
                }
                Type[] upperBounds = wildcardType.getUpperBounds();
                mb1.m5310r("Wildcard type " + type + " is not upper bounded.", upperBounds.length > 0);
                return m2877c(obj, upperBounds[0]);
            }
            if (!(type instanceof TypeVariable)) {
                if (type instanceof GenericArrayType) {
                    throw new v30("Generic Arrays are not supported, please use Lists instead");
                }
                qm0.m6794d(type, "Unknown type encountered: ");
                return null;
            }
            Type[] bounds = ((TypeVariable) type).getBounds();
            mb1.m5310r("Wildcard type " + type + " is not upper bounded.", bounds.length > 0);
            return m2877c(obj, bounds[0]);
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Class cls = (Class) parameterizedType.getRawType();
        if (List.class.isAssignableFrom(cls)) {
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            if (!(obj instanceof List)) {
                C0933v1.m7859f(obj.getClass(), "Expected a List while deserializing, but got a ");
                return null;
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m2877c(it.next(), type2));
            }
            return arrayList;
        }
        if (Map.class.isAssignableFrom(cls)) {
            Type type3 = parameterizedType.getActualTypeArguments()[0];
            Type type4 = parameterizedType.getActualTypeArguments()[1];
            if (!type3.equals(String.class)) {
                throw new v30("Only Maps with string keys are supported, but found Map with key type " + type3);
            }
            Map mapM2878d = m2878d(obj);
            HashMap map = new HashMap();
            for (Map.Entry entry : mapM2878d.entrySet()) {
                map.put((String) entry.getKey(), m2877c(entry.getValue(), type4));
            }
            return map;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            throw new v30("Collections are not supported, please use Lists instead");
        }
        Map mapM2878d2 = m2878d(obj);
        c10 c10VarM2879e = m2879e(cls);
        HashMap map2 = new HashMap();
        TypeVariable[] typeParameters = c10VarM2879e.f1522a.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (actualTypeArguments.length != typeParameters.length) {
            C0933v1.m7860g("Mismatched lengths for type variables and actual types");
            return null;
        }
        for (int i = 0; i < typeParameters.length; i++) {
            map2.put(typeParameters[i], actualTypeArguments[i]);
        }
        return c10VarM2879e.m1282c(mapM2878d2, map2);
    }

    /* JADX INFO: renamed from: d */
    public static Map m2878d(Object obj) {
        if (obj instanceof Map) {
            return (Map) obj;
        }
        C0933v1.m7859f(obj.getClass(), "Expected a Map while deserializing, but got a ");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static c10 m2879e(Class cls) {
        ConcurrentHashMap concurrentHashMap = f3739a;
        c10 c10Var = (c10) concurrentHashMap.get(cls);
        if (c10Var != null) {
            return c10Var;
        }
        c10 c10Var2 = new c10(cls);
        concurrentHashMap.put(cls, c10Var2);
        return c10Var2;
    }

    /* JADX INFO: renamed from: f */
    public static Object m2880f(Object obj) {
        Object objInvoke;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            if ((obj instanceof Float) || (obj instanceof Double)) {
                Number number = (Number) obj;
                double dDoubleValue = number.doubleValue();
                return (dDoubleValue > 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d || Math.floor(dDoubleValue) != dDoubleValue) ? Double.valueOf(dDoubleValue) : Long.valueOf(number.longValue());
            }
            if ((obj instanceof Long) || (obj instanceof Integer)) {
                return obj;
            }
            throw new v30(hl0.m3742g("Numbers of type ", obj.getClass().getSimpleName(), " are not supported, please use an int, long, float or double"));
        }
        if ((obj instanceof String) || (obj instanceof Boolean)) {
            return obj;
        }
        if (obj instanceof Character) {
            throw new v30("Characters are not supported, please use Strings");
        }
        if (obj instanceof Map) {
            HashMap map = new HashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    throw new v30("Maps with non-string keys are not supported");
                }
                map.put((String) key, m2880f(entry.getValue()));
            }
            return map;
        }
        if (obj instanceof Collection) {
            if (!(obj instanceof List)) {
                throw new v30("Serializing Collections is not supported, please use Lists instead");
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m2880f(it.next()));
            }
            return arrayList;
        }
        if (obj.getClass().isArray()) {
            throw new v30("Serializing Arrays is not supported, please use Lists instead");
        }
        if (obj instanceof Enum) {
            return ((Enum) obj).name();
        }
        c10 c10VarM2879e = m2879e(obj.getClass());
        HashMap map2 = c10VarM2879e.f1527f;
        Class cls = c10VarM2879e.f1522a;
        if (!cls.isAssignableFrom(obj.getClass())) {
            C0933v1.m7861h("Can't serialize object of class ", obj.getClass(), " with BeanMapper for class ", cls);
            return null;
        }
        HashMap map3 = new HashMap();
        for (String str : c10VarM2879e.f1526e.values()) {
            if (map2.containsKey(str)) {
                try {
                    objInvoke = ((Method) map2.get(str)).invoke(obj, null);
                } catch (IllegalAccessException e) {
                    qm0.m6797h(e);
                    return null;
                } catch (InvocationTargetException e2) {
                    qm0.m6797h(e2);
                    return null;
                }
            } else {
                Field field = (Field) c10VarM2879e.f1529h.get(str);
                if (field == null) {
                    C0933v1.m7860g(li2.m5067h("Bean property without field or getter:", str));
                    return null;
                }
                try {
                    objInvoke = field.get(obj);
                } catch (IllegalAccessException e3) {
                    qm0.m6797h(e3);
                    return null;
                }
            }
            map3.put(str, m2880f(objInvoke));
        }
        return map3;
    }
}

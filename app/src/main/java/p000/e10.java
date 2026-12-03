package p000;

import android.net.Uri;
import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.net.URL;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class e10 {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f3276a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static Double m2498a(Object obj, C0097c8 c0097c8) {
        d10 d10Var = (d10) c0097c8.f1599b;
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (!(obj instanceof Long)) {
            if (obj instanceof Double) {
                return (Double) obj;
            }
            throw m2499b(d10Var, "Failed to convert a value of type " + obj.getClass().getName() + " to double");
        }
        Long l = (Long) obj;
        Double dValueOf = Double.valueOf(l.doubleValue());
        if (dValueOf.longValue() == l.longValue()) {
            return dValueOf;
        }
        throw m2499b(d10Var, "Loss of precision while converting number to double: " + obj + ". Did you mean to use a 64-bit long instead?");
    }

    /* JADX INFO: renamed from: b */
    public static RuntimeException m2499b(d10 d10Var, String str) {
        String strConcat = "Could not deserialize object. ".concat(str);
        if (d10Var.f2809b > 0) {
            strConcat = strConcat + " (found in field '" + d10Var.toString() + "')";
        }
        return new RuntimeException(strConcat);
    }

    /* JADX INFO: renamed from: c */
    public static Object m2500c(Object obj, Class cls, C0097c8 c0097c8) {
        d10 d10Var = (d10) c0097c8.f1599b;
        if (cls.isPrimitive() || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls) || Character.class.isAssignableFrom(cls)) {
            if (Integer.class.isAssignableFrom(cls) || Integer.TYPE.isAssignableFrom(cls)) {
                if (obj instanceof Integer) {
                    return (Integer) obj;
                }
                if (!(obj instanceof Long) && !(obj instanceof Double)) {
                    throw m2499b(d10Var, "Failed to convert a value of type " + obj.getClass().getName() + " to int");
                }
                Number number = (Number) obj;
                double dDoubleValue = number.doubleValue();
                if (dDoubleValue >= -2.147483648E9d && dDoubleValue <= 2.147483647E9d) {
                    return Integer.valueOf(number.intValue());
                }
                throw m2499b(d10Var, "Numeric value out of 32-bit integer range: " + dDoubleValue + ". Did you mean to use a long or double instead of an int?");
            }
            if (Boolean.class.isAssignableFrom(cls) || Boolean.TYPE.isAssignableFrom(cls)) {
                if (obj instanceof Boolean) {
                    return (Boolean) obj;
                }
                throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to boolean");
            }
            if (Double.class.isAssignableFrom(cls) || Double.TYPE.isAssignableFrom(cls)) {
                return m2498a(obj, c0097c8);
            }
            if (!Long.class.isAssignableFrom(cls) && !Long.TYPE.isAssignableFrom(cls)) {
                if (Float.class.isAssignableFrom(cls) || Float.TYPE.isAssignableFrom(cls)) {
                    return Float.valueOf(m2498a(obj, c0097c8).floatValue());
                }
                throw m2499b(d10Var, "Deserializing values to " + cls.getSimpleName() + " is not supported");
            }
            if (obj instanceof Integer) {
                return Long.valueOf(((Integer) obj).longValue());
            }
            if (obj instanceof Long) {
                return (Long) obj;
            }
            if (!(obj instanceof Double)) {
                throw m2499b(d10Var, "Failed to convert a value of type " + obj.getClass().getName() + " to long");
            }
            Double d = (Double) obj;
            if (d.doubleValue() >= -9.223372036854776E18d && d.doubleValue() <= 9.223372036854776E18d) {
                return Long.valueOf(d.longValue());
            }
            throw m2499b(d10Var, "Numeric value out of 64-bit long range: " + d + ". Did you mean to use a double instead of a long?");
        }
        if (String.class.isAssignableFrom(cls)) {
            if (obj instanceof String) {
                return (String) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to String");
        }
        if (Date.class.isAssignableFrom(cls)) {
            if (obj instanceof Date) {
                return (Date) obj;
            }
            if (obj instanceof fr2) {
                return ((fr2) obj).m3138c();
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to Date");
        }
        if (fr2.class.isAssignableFrom(cls)) {
            if (obj instanceof fr2) {
                return (fr2) obj;
            }
            if (obj instanceof Date) {
                return new fr2((Date) obj);
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to Timestamp");
        }
        if (Build.VERSION.SDK_INT >= 26 && AbstractC1081z1.m9008m().isAssignableFrom(cls)) {
            if (obj instanceof fr2) {
                fr2 fr2Var = (fr2) obj;
                return Instant.ofEpochSecond(fr2Var.f4184a, fr2Var.f4185b);
            }
            if (obj instanceof Date) {
                return Instant.ofEpochMilli(((Date) obj).getTime());
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to Instant");
        }
        if (C0644ni.class.isAssignableFrom(cls)) {
            if (obj instanceof C0644ni) {
                return (C0644ni) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to Blob");
        }
        if (ow0.class.isAssignableFrom(cls)) {
            if (obj instanceof ow0) {
                return (ow0) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to GeoPoint");
        }
        if (nb0.class.isAssignableFrom(cls)) {
            if (obj instanceof nb0) {
                return (nb0) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to DocumentReference");
        }
        if (cy2.class.isAssignableFrom(cls)) {
            if (obj instanceof cy2) {
                return (cy2) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to VectorValue");
        }
        if (n61.class.isAssignableFrom(cls)) {
            if (obj instanceof n61) {
                return (n61) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to Int32Value");
        }
        if (g40.class.isAssignableFrom(cls)) {
            if (obj instanceof g40) {
                return (g40) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to Decimal128Value");
        }
        if (C0727pj.class.isAssignableFrom(cls)) {
            if (obj instanceof C0727pj) {
                return (C0727pj) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to BsonTimestamp");
        }
        if (C0682oj.class.isAssignableFrom(cls)) {
            if (obj instanceof C0682oj) {
                return (C0682oj) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to BsonObjectId");
        }
        if (wn1.class.isAssignableFrom(cls)) {
            if (obj instanceof wn1) {
                return (wn1) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to MinKey");
        }
        if (wj1.class.isAssignableFrom(cls)) {
            if (obj instanceof wj1) {
                return (wj1) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to MaxKey");
        }
        if (d62.class.isAssignableFrom(cls)) {
            if (obj instanceof d62) {
                return (d62) obj;
            }
            throw m2499b(d10Var, "Failed to convert value of type " + obj.getClass().getName() + " to RegexValue");
        }
        if (cls.isArray()) {
            throw m2499b(d10Var, "Converting to Arrays is not supported, please use Lists instead");
        }
        if (cls.getTypeParameters().length > 0) {
            throw m2499b(d10Var, "Class " + cls.getName() + " has generic type parameters");
        }
        if (cls.equals(Object.class)) {
            return obj;
        }
        if (!cls.isEnum()) {
            b10 b10VarM2504g = m2504g(cls);
            if (obj instanceof Map) {
                return b10VarM2504g.m843d(m2502e(obj, c0097c8), Collections.EMPTY_MAP, c0097c8);
            }
            throw m2499b(d10Var, "Can't convert object of type " + obj.getClass().getName() + " to type " + cls.getName());
        }
        if (!(obj instanceof String)) {
            throw m2499b(d10Var, "Expected a String while deserializing to enum " + cls + " but got a " + obj.getClass());
        }
        String name = (String) obj;
        for (Field field : cls.getFields()) {
            if (field.isEnumConstant()) {
                String strM836b = b10.m836b(field);
                if (strM836b == null) {
                    strM836b = field.getName();
                }
                if (name.equals(strM836b)) {
                    name = field.getName();
                    break;
                }
            }
        }
        try {
            return Enum.valueOf(cls, name);
        } catch (IllegalArgumentException unused) {
            throw m2499b(d10Var, "Could not find enum value of " + cls.getName() + " for value \"" + name + "\"");
        }
    }

    /* JADX INFO: renamed from: d */
    public static Object m2501d(Object obj, Type type, C0097c8 c0097c8) {
        nb0 nb0Var = (nb0) c0097c8.f1600c;
        d10 d10Var = (d10) c0097c8.f1599b;
        if (obj == null) {
            return null;
        }
        int i = 0;
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof Class) {
                return m2500c(obj, (Class) type, c0097c8);
            }
            if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                if (wildcardType.getLowerBounds().length > 0) {
                    throw m2499b(d10Var, "Generic lower-bounded wildcard types are not supported");
                }
                Type[] upperBounds = wildcardType.getUpperBounds();
                m2503f("Unexpected type bounds on wildcard " + type, upperBounds.length > 0);
                return m2501d(obj, upperBounds[0], c0097c8);
            }
            if (!(type instanceof TypeVariable)) {
                if (type instanceof GenericArrayType) {
                    throw m2499b(d10Var, "Generic Arrays are not supported, please use Lists instead");
                }
                throw m2499b(d10Var, "Unknown type encountered: " + type);
            }
            Type[] bounds = ((TypeVariable) type).getBounds();
            m2503f("Unexpected type bounds on type variable " + type, bounds.length > 0);
            return m2501d(obj, bounds[0], c0097c8);
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Class cls = (Class) parameterizedType.getRawType();
        int i2 = 25;
        if (List.class.isAssignableFrom(cls)) {
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            if (!(obj instanceof List)) {
                throw m2499b(d10Var, "Expected a List, but got a " + obj.getClass());
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            while (i < list.size()) {
                arrayList.add(m2501d(list.get(i), type2, new C0097c8(i2, d10Var.m2146b("[" + i + "]"), nb0Var)));
                i++;
            }
            return arrayList;
        }
        if (Map.class.isAssignableFrom(cls)) {
            Type type3 = parameterizedType.getActualTypeArguments()[0];
            Type type4 = parameterizedType.getActualTypeArguments()[1];
            if (!type3.equals(String.class)) {
                throw m2499b(d10Var, "Only Maps with string keys are supported, but found Map with key type " + type3);
            }
            Map mapM2502e = m2502e(obj, c0097c8);
            HashMap map = new HashMap();
            for (Map.Entry entry : mapM2502e.entrySet()) {
                map.put((String) entry.getKey(), m2501d(entry.getValue(), type4, new C0097c8(i2, d10Var.m2146b((String) entry.getKey()), nb0Var)));
            }
            return map;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            throw m2499b(d10Var, "Collections are not supported, please use Lists instead");
        }
        Map mapM2502e2 = m2502e(obj, c0097c8);
        b10 b10VarM2504g = m2504g(cls);
        HashMap map2 = new HashMap();
        TypeVariable[] typeParameters = b10VarM2504g.f1087a.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (actualTypeArguments.length != typeParameters.length) {
            C0933v1.m7860g("Mismatched lengths for type variables and actual types");
            return null;
        }
        while (i < typeParameters.length) {
            map2.put(typeParameters[i], actualTypeArguments[i]);
            i++;
        }
        return b10VarM2504g.m843d(mapM2502e2, map2, c0097c8);
    }

    /* JADX INFO: renamed from: e */
    public static Map m2502e(Object obj, C0097c8 c0097c8) {
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw m2499b((d10) c0097c8.f1599b, "Expected a Map while deserializing, but got a " + obj.getClass());
    }

    /* JADX INFO: renamed from: f */
    public static void m2503f(String str, boolean z) {
        if (z) {
            return;
        }
        pt1.m6575i("Hard assert failed: ".concat(str));
    }

    /* JADX INFO: renamed from: g */
    public static b10 m2504g(Class cls) {
        ConcurrentHashMap concurrentHashMap = f3276a;
        b10 b10Var = (b10) concurrentHashMap.get(cls);
        if (b10Var != null) {
            return b10Var;
        }
        b10 b10Var2 = new b10(cls);
        concurrentHashMap.put(cls, b10Var2);
        return b10Var2;
    }

    /* JADX INFO: renamed from: h */
    public static Object m2505h(Object obj, d10 d10Var) {
        Object objM4675j;
        if (d10Var.f2809b > 500) {
            throw m2506i(d10Var, "Exceeded maximum depth of 500, which likely indicates there's an object cycle");
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            if ((obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Double) || (obj instanceof Float)) {
                return obj;
            }
            throw m2506i(d10Var, "Numbers of type " + obj.getClass().getSimpleName() + " are not supported, please use an int, long, float or double");
        }
        if ((obj instanceof String) || (obj instanceof Boolean)) {
            return obj;
        }
        if (obj instanceof Character) {
            throw m2506i(d10Var, "Characters are not supported, please use Strings");
        }
        if (obj instanceof Map) {
            HashMap map = new HashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    throw m2506i(d10Var, "Maps with non-string keys are not supported");
                }
                String str = (String) key;
                map.put(str, m2505h(entry.getValue(), d10Var.m2146b(str)));
            }
            return map;
        }
        if (obj instanceof Collection) {
            if (!(obj instanceof List)) {
                throw m2506i(d10Var, "Serializing Collections is not supported, please use Lists instead");
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(m2505h(list.get(i), d10Var.m2146b("[" + i + "]")));
            }
            return arrayList;
        }
        if (obj.getClass().isArray()) {
            throw m2506i(d10Var, "Serializing Arrays is not supported, please use Lists instead");
        }
        if (obj instanceof Enum) {
            String strName = ((Enum) obj).name();
            try {
                Field field = obj.getClass().getField(strName);
                String strM836b = b10.m836b(field);
                return strM836b != null ? strM836b : field.getName();
            } catch (NoSuchFieldException unused) {
                return strName;
            }
        }
        if ((obj instanceof Date) || (obj instanceof fr2) || (obj instanceof ow0) || (obj instanceof C0644ni) || (obj instanceof nb0) || (obj instanceof xk0) || (obj instanceof cy2) || (obj instanceof wn1) || (obj instanceof wj1) || (obj instanceof d62) || (obj instanceof n61) || (obj instanceof g40) || (obj instanceof C0727pj) || (obj instanceof C0682oj)) {
            return obj;
        }
        if (Build.VERSION.SDK_INT >= 26 && AbstractC1081z1.m9021z(obj)) {
            Instant instantM9010o = AbstractC1081z1.m9010o(obj);
            return new fr2(instantM9010o.getNano(), instantM9010o.getEpochSecond());
        }
        if ((obj instanceof Uri) || (obj instanceof URI) || (obj instanceof URL)) {
            return obj.toString();
        }
        b10 b10VarM2504g = m2504g(obj.getClass());
        HashMap map2 = b10VarM2504g.f1092f;
        Class cls = b10VarM2504g.f1087a;
        if (!cls.isAssignableFrom(obj.getClass())) {
            C0933v1.m7861h("Can't serialize object of class ", obj.getClass(), " with BeanMapper for class ", cls);
            return null;
        }
        HashMap map3 = new HashMap();
        for (String str2 : b10VarM2504g.f1091e.values()) {
            if (!b10VarM2504g.f1096j.contains(str2)) {
                if (map2.containsKey(str2)) {
                    objM4675j = k61.m4675j((Method) map2.get(str2), obj, new Object[0]);
                } else {
                    Field field2 = (Field) b10VarM2504g.f1094h.get(str2);
                    if (field2 == null) {
                        C0933v1.m7860g(li2.m5067h("Bean property without field or getter: ", str2));
                        return null;
                    }
                    try {
                        objM4675j = field2.get(obj);
                    } catch (IllegalAccessException e) {
                        qm0.m6797h(e);
                        return null;
                    }
                }
                map3.put(str2, (b10VarM2504g.f1095i.contains(str2) && objM4675j == null) ? xk0.f14464a : m2505h(objM4675j, d10Var.m2146b(str2)));
            }
        }
        return map3;
    }

    /* JADX INFO: renamed from: i */
    public static IllegalArgumentException m2506i(d10 d10Var, String str) {
        String strConcat = "Could not serialize object. ".concat(str);
        if (d10Var.f2809b > 0) {
            strConcat = strConcat + " (found in field '" + d10Var.toString() + "')";
        }
        return new IllegalArgumentException(strConcat);
    }
}

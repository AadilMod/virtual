package p000;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: vp */
/* JADX INFO: loaded from: classes.dex */
public final class C0957vp {

    /* JADX INFO: renamed from: c */
    public static final C0957vp f13487c = new C0957vp();

    /* JADX INFO: renamed from: a */
    public final HashMap f13488a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f13489b = new HashMap();

    /* JADX INFO: renamed from: b */
    public static void m8022b(HashMap map, C0920up c0920up, vb1 vb1Var, Class cls) {
        vb1 vb1Var2 = (vb1) map.get(c0920up);
        if (vb1Var2 == null || vb1Var == vb1Var2) {
            if (vb1Var2 == null) {
                map.put(c0920up, vb1Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0920up.f12908b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + vb1Var2 + ", new value " + vb1Var);
    }

    /* JADX INFO: renamed from: a */
    public final C0883tp m8023a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f13488a;
        if (superclass != null) {
            C0883tp c0883tpM8023a = (C0883tp) map2.get(superclass);
            if (c0883tpM8023a == null) {
                c0883tpM8023a = m8023a(superclass, null);
            }
            map.putAll(c0883tpM8023a.f12473b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0883tp c0883tpM8023a2 = (C0883tp) map2.get(cls2);
            if (c0883tpM8023a2 == null) {
                c0883tpM8023a2 = m8023a(cls2, null);
            }
            for (Map.Entry entry : c0883tpM8023a2.f12473b.entrySet()) {
                m8022b(map, (C0920up) entry.getKey(), (vb1) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            pu1 pu1Var = (pu1) method.getAnnotation(pu1.class);
            if (pu1Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!hc1.class.isAssignableFrom(parameterTypes[0])) {
                        pt1.m6581o("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                vb1 vb1VarValue = pu1Var.value();
                if (parameterTypes.length > 1) {
                    if (!vb1.class.isAssignableFrom(parameterTypes[1])) {
                        pt1.m6581o("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (vb1VarValue != vb1.ON_ANY) {
                        pt1.m6581o("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    pt1.m6581o("cannot have more than 2 params");
                    return null;
                }
                m8022b(map, new C0920up(i, method), vb1VarValue, cls);
                z = true;
            }
        }
        C0883tp c0883tp = new C0883tp(map);
        map2.put(cls, c0883tp);
        this.f13489b.put(cls, Boolean.valueOf(z));
        return c0883tp;
    }
}

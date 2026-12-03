package p000;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class vs0 {

    /* JADX INFO: renamed from: b */
    public static final ah2 f13536b = new ah2(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ at0 f13537a;

    public vs0(at0 at0Var) {
        this.f13537a = at0Var;
    }

    /* JADX INFO: renamed from: b */
    public static Class m8037b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        ah2 ah2Var = f13536b;
        ah2 ah2Var2 = (ah2) ah2Var.get(classLoader);
        if (ah2Var2 == null) {
            ah2Var2 = new ah2(0);
            ah2Var.put(classLoader, ah2Var2);
        }
        Class cls = (Class) ah2Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        ah2Var2.put(str, cls2);
        return cls2;
    }

    /* JADX INFO: renamed from: c */
    public static Class m8038c(ClassLoader classLoader, String str) {
        try {
            return m8037b(classLoader, str);
        } catch (ClassCastException e) {
            throw new C0961vt(3, hl0.m3742g("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new C0961vt(3, hl0.m3742g("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final hs0 m8039a(String str) {
        try {
            return (hs0) m8038c(this.f13537a.f998t.f6390n.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new C0961vt(3, hl0.m3742g("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new C0961vt(3, hl0.m3742g("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new C0961vt(3, hl0.m3742g("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new C0961vt(3, hl0.m3742g("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}

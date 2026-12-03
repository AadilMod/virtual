package p000;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class tc2 {

    /* JADX INFO: renamed from: a */
    public static final List f12341a = AbstractC0654ns.m5682E(Application.class, jc2.class);

    /* JADX INFO: renamed from: b */
    public static final List f12342b = AbstractC0694on.m6243i(jc2.class);

    /* JADX INFO: renamed from: a */
    public static final Constructor m7495a(Class cls, List list) {
        list.getClass();
        Constructor<?>[] constructors = cls.getConstructors();
        constructors.getClass();
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List listM3323g0 = AbstractC0380gb.m3323g0(parameterTypes);
            if (list.equals(listM3323g0)) {
                return constructor;
            }
            if (list.size() == listM3323g0.size() && listM3323g0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final oz2 m7496b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (oz2) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            pt1.m6577k("Failed to access ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            C0933v1.m7863j("An exception happened in constructor of " + cls, e3.getCause());
            return null;
        }
    }
}

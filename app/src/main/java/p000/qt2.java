package p000;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class qt2 extends pt2 {
    @Override // p000.pt2
    /* JADX INFO: renamed from: V */
    public final Typeface mo6586V(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f10504v, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f10503B.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            qm0.m6797h(e);
            return null;
        }
    }

    @Override // p000.pt2
    /* JADX INFO: renamed from: Y */
    public final Method mo6588Y(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}

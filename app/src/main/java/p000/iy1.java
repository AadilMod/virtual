package p000;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class iy1 {

    /* JADX INFO: renamed from: a */
    public static final Method f5872a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        methods.getClass();
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                break;
            }
            Method method2 = methods[i];
            if (mb1.m5298b(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                parameterTypes.getClass();
                if (mb1.m5298b(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i++;
        }
        f5872a = method;
        int length2 = methods.length;
        for (int i2 = 0; i2 < length2 && !mb1.m5298b(methods[i2].getName(), "getSuppressed"); i2++) {
        }
    }
}

package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class a62 implements cg1 {

    /* JADX INFO: renamed from: b */
    public static final Logger f80b = Logger.getLogger(a62.class.getName());

    /* JADX INFO: renamed from: c */
    public static final Constructor f81c;

    /* JADX INFO: renamed from: d */
    public static final Method f82d;

    /* JADX INFO: renamed from: e */
    public static final RuntimeException f83e;

    /* JADX INFO: renamed from: f */
    public static final Object[] f84f;

    /* JADX INFO: renamed from: a */
    public final Object f85a;

    static {
        Method method;
        Constructor<?> constructor;
        try {
            Class<?> cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method = cls.getMethod("add", Long.TYPE);
            try {
                cls.getMethod("sum", null);
                Constructor<?>[] constructors = cls.getConstructors();
                int length = constructors.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        constructor = null;
                        break;
                    }
                    constructor = constructors[i];
                    if (constructor.getParameterTypes().length == 0) {
                        break;
                    } else {
                        i++;
                    }
                }
                th = null;
            } catch (Throwable th) {
                th = th;
                f80b.log(Level.FINE, "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
                constructor = null;
            }
        } catch (Throwable th2) {
            th = th2;
            method = null;
        }
        if (th != null || constructor == null) {
            f81c = null;
            f82d = null;
            f83e = new RuntimeException(th);
        } else {
            f81c = constructor;
            f82d = method;
            f83e = null;
        }
        f84f = new Object[]{1L};
    }

    public a62() {
        RuntimeException runtimeException = f83e;
        if (runtimeException != null) {
            throw runtimeException;
        }
        try {
            this.f85a = f81c.newInstance(null);
        } catch (IllegalAccessException e) {
            qm0.m6797h(e);
            throw null;
        } catch (InstantiationException e2) {
            qm0.m6797h(e2);
            throw null;
        } catch (InvocationTargetException e3) {
            qm0.m6797h(e3);
            throw null;
        }
    }

    @Override // p000.cg1
    /* JADX INFO: renamed from: l */
    public final void mo99l() {
        try {
            f82d.invoke(this.f85a, f84f);
        } catch (IllegalAccessException e) {
            qm0.m6797h(e);
        } catch (InvocationTargetException e2) {
            qm0.m6797h(e2);
        }
    }
}

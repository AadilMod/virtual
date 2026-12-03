package p000;

import java.lang.reflect.Method;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: renamed from: nv */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0657nv {

    /* JADX INFO: renamed from: a */
    public static final Method f8698a;

    static {
        Method method;
        try {
            method = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        } catch (Throwable unused) {
            method = null;
        }
        f8698a = method;
    }
}

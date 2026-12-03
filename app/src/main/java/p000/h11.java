package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class h11 {
    private static volatile Choreographer choreographer;

    static {
        Object e92Var;
        try {
            e92Var = new g11(m3590a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            e92Var = new e92(th);
        }
        if (e92Var instanceof e92) {
            e92Var = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Handler m3590a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        objInvoke.getClass();
        return (Handler) objInvoke;
    }
}

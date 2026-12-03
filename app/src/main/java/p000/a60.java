package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class a60 extends AbstractC0694on {

    /* JADX INFO: renamed from: q */
    public final Object f72q = new Object();

    /* JADX INFO: renamed from: r */
    public final ExecutorService f73r = Executors.newFixedThreadPool(4, new p50());

    /* JADX INFO: renamed from: s */
    public volatile Handler f74s;

    /* JADX INFO: renamed from: D */
    public static Handler m93D(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC0940v8.m7922b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}

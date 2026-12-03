package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: i7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0450i7 {

    /* JADX INFO: renamed from: a */
    public static final ExecutorC0376g7 f5398a = new ExecutorC0376g7(new ExecutorC0413h7(0));

    /* JADX INFO: renamed from: b */
    public static int f5399b = -100;

    /* JADX INFO: renamed from: c */
    public static ef1 f5400c = null;

    /* JADX INFO: renamed from: d */
    public static ef1 f5401d = null;

    /* JADX INFO: renamed from: e */
    public static Boolean f5402e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f5403f = false;

    /* JADX INFO: renamed from: m */
    public static final C1016xa f5404m = new C1016xa(0);

    /* JADX INFO: renamed from: n */
    public static final Object f5405n = new Object();

    /* JADX INFO: renamed from: o */
    public static final Object f5406o = new Object();

    /* JADX INFO: renamed from: a */
    public static boolean m3977a(Context context) {
        if (f5402e == null) {
            try {
                int i = AbstractServiceC0904u9.f12705a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AbstractServiceC0904u9.class), 640).metaData;
                if (bundle != null) {
                    f5402e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f5402e = Boolean.FALSE;
            }
        }
        return f5402e.booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static void m3978d(LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7) {
        synchronized (f5405n) {
            try {
                C1016xa c1016xa = f5404m;
                c1016xa.getClass();
                C0793ra c0793ra = new C0793ra(c1016xa);
                while (c0793ra.hasNext()) {
                    AbstractC0450i7 abstractC0450i7 = (AbstractC0450i7) ((WeakReference) c0793ra.next()).get();
                    if (abstractC0450i7 == layoutInflaterFactory2C0752q7 || abstractC0450i7 == null) {
                        c0793ra.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo3979b();

    /* JADX INFO: renamed from: c */
    public abstract void mo3980c();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo3981e(int i);

    /* JADX INFO: renamed from: f */
    public abstract void mo3982f(int i);

    /* JADX INFO: renamed from: g */
    public abstract void mo3983g(View view);

    /* JADX INFO: renamed from: i */
    public abstract void mo3984i(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: j */
    public abstract void mo3985j(CharSequence charSequence);
}

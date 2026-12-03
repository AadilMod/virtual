package p000;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class kz1 {
    public static final kz1 INSTANCE = new kz1();

    /* JADX INFO: renamed from: a */
    public static void m4906a(Context context) {
        int i;
        String strM4908c = m4908c(context);
        if (strM4908c.equals("light")) {
            i = 1;
        } else {
            i = strM4908c.equals("dark") ? 2 : -1;
        }
        ExecutorC0376g7 executorC0376g7 = AbstractC0450i7.f5398a;
        if ((i == -1 || i == 0 || i == 1 || i == 2) && AbstractC0450i7.f5399b != i) {
            AbstractC0450i7.f5399b = i;
            synchronized (AbstractC0450i7.f5405n) {
                try {
                    C1016xa c1016xa = AbstractC0450i7.f5404m;
                    c1016xa.getClass();
                    C0793ra c0793ra = new C0793ra(c1016xa);
                    while (c0793ra.hasNext()) {
                        AbstractC0450i7 abstractC0450i7 = (AbstractC0450i7) ((WeakReference) c0793ra.next()).get();
                        if (abstractC0450i7 != null) {
                            ((LayoutInflaterFactory2C0752q7) abstractC0450i7).m6669l(true, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4907b(Context context) {
        context.getClass();
        return context.getApplicationContext().getSharedPreferences("app_prefs", 0).getBoolean("developer_mode", false);
    }

    /* JADX INFO: renamed from: c */
    public static String m4908c(Context context) {
        String string = context.getApplicationContext().getSharedPreferences("app_prefs", 0).getString("theme", "system");
        return string == null ? "system" : string;
    }
}

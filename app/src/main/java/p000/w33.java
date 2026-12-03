package p000;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class w33 {

    /* JADX INFO: renamed from: b */
    public static final w33 f13706b;

    /* JADX INFO: renamed from: a */
    public n90 f13707a;

    static {
        w33 w33Var = new w33();
        w33Var.f13707a = null;
        f13706b = w33Var;
    }

    /* JADX INFO: renamed from: a */
    public static n90 m8130a(Context context) {
        n90 n90Var;
        w33 w33Var = f13706b;
        synchronized (w33Var) {
            try {
                if (w33Var.f13707a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    w33Var.f13707a = new n90(context, 2);
                }
                n90Var = w33Var.f13707a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n90Var;
    }
}

package p000;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import java.io.File;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ro0 {

    /* JADX INFO: renamed from: a */
    public static final WeakHashMap f11617a = new WeakHashMap();

    /* JADX INFO: renamed from: b */
    public static int f11618b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c */
    public static int f11619c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    public static final io2 f11620d = new io2(new C0294e(8));

    /* JADX INFO: renamed from: e */
    public static final io2 f11621e = new io2(new C0294e(9));

    /* JADX INFO: renamed from: f */
    public static final io2 f11622f = new io2(new C0294e(10));

    /* JADX INFO: renamed from: g */
    public static final io2 f11623g = new io2(new C0294e(11));

    /* JADX INFO: renamed from: h */
    public static final io2 f11624h = new io2(new C0294e(12));

    /* JADX INFO: renamed from: a */
    public static void m7070a(Activity activity, File file) {
        View decorView;
        file.getClass();
        try {
            File file2 = C0661nz.f8742a;
            if (!C0661nz.m5735l(file)) {
                m7071b(activity);
                return;
            }
            WeakHashMap weakHashMap = f11617a;
            qo0 qo0Var = (qo0) weakHashMap.get(activity);
            if (qo0Var != null && qo0Var.isAttachedToWindow()) {
                qo0Var.invalidate();
                return;
            }
            Window window = activity.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                if (decorView.getWindowToken() == null) {
                    decorView.post(new RunnableC0563lb(activity, decorView, file, 13));
                    return;
                }
                qo0 qo0Var2 = new qo0(activity, file);
                activity.getWindowManager().addView(qo0Var2, qo0Var2.m6832b());
                weakHashMap.put(activity, qo0Var2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m7071b(Activity activity) {
        activity.getClass();
        try {
            qo0 qo0Var = (qo0) f11617a.remove(activity);
            if (qo0Var != null) {
                activity.getWindowManager().removeViewImmediate(qo0Var);
            }
        } catch (Throwable unused) {
        }
    }
}

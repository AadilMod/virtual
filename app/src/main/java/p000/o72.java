package p000;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class o72 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m5815a(Activity activity, vb1 vb1Var) {
        jc1 jc1VarMo3682i;
        vb1Var.getClass();
        if (!(activity instanceof hc1) || (jc1VarMo3682i = ((hc1) activity).mo3682i()) == null) {
            return;
        }
        jc1VarMo3682i.m4448d(vb1Var);
    }

    /* JADX INFO: renamed from: b */
    public static void m5816b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            q72.C0753a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new q72.C0753a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new q72(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}

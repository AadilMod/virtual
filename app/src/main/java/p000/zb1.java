package p000;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class zb1 {
    protected final dc1 mLifecycleFragment;

    public zb1(dc1 dc1Var) {
        this.mLifecycleFragment = dc1Var;
    }

    public static dc1 getFragment(yb1 yb1Var) {
        d83 d83Var;
        qh3 qh3Var;
        Activity activity = yb1Var.f14824a;
        if (!(activity instanceof ks0)) {
            if (activity == null) {
                pt1.m6581o("Can't get fragment for unexpected activity.");
                return null;
            }
            WeakHashMap weakHashMap = d83.f2890b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (d83Var = (d83) weakReference.get()) != null) {
                return d83Var;
            }
            try {
                d83 d83Var2 = (d83) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (d83Var2 == null || d83Var2.isRemoving()) {
                    d83Var2 = new d83();
                    activity.getFragmentManager().beginTransaction().add(d83Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(d83Var2));
                return d83Var2;
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
            }
        }
        ks0 ks0Var = (ks0) activity;
        WeakHashMap weakHashMap2 = qh3.f10986f0;
        at0 at0VarM4864n = ks0Var.m4864n();
        WeakHashMap weakHashMap3 = qh3.f10986f0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(ks0Var);
        if (weakReference2 != null && (qh3Var = (qh3) weakReference2.get()) != null) {
            return qh3Var;
        }
        try {
            qh3 qh3Var2 = (qh3) at0VarM4864n.m673B("SLifecycleFragmentImpl");
            if (qh3Var2 == null || qh3Var2.f5196s) {
                qh3Var2 = new qh3();
                C0641nf c0641nf = new C0641nf(at0VarM4864n);
                c0641nf.m5617e(0, qh3Var2, "SLifecycleFragmentImpl");
                c0641nf.m5616d(true);
            }
            weakHashMap3.put(ks0Var, new WeakReference(qh3Var2));
            return qh3Var2;
        } catch (ClassCastException e2) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
        }
    }

    public Activity getActivity() {
        Activity activityMo2200h = this.mLifecycleFragment.mo2200h();
        do0.m2306i(activityMo2200h);
        return activityMo2200h;
    }

    public abstract void onStop();

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public static dc1 getFragment(Activity activity) {
        return getFragment(new yb1(activity));
    }

    public static dc1 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}

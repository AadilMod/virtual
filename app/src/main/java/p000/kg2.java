package p000;

import android.content.SharedPreferences;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kg2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6776a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6777b;

    public /* synthetic */ kg2(Object obj, int i) {
        this.f6776a = i;
        this.f6777b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6776a;
        Object obj = this.f6777b;
        switch (i) {
            case 0:
                ry0 ry0Var = (ry0) obj;
                synchronized (((ArrayDeque) ry0Var.f11745e)) {
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) ry0Var.f11742b).edit();
                    String str = (String) ry0Var.f11743c;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) ry0Var.f11745e).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append((String) ry0Var.f11744d);
                    }
                    editorEdit.putString(str, sb.toString()).apply();
                    break;
                }
                return;
            case 1:
                C0497jj c0497jj = (C0497jj) obj;
                c0497jj.f6219c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) c0497jj.f6221e;
                iz2 iz2Var = sideSheetBehavior.f2140i;
                if (iz2Var != null && iz2Var.m4305f()) {
                    c0497jj.m4488c(c0497jj.f6218b);
                    return;
                } else {
                    if (sideSheetBehavior.f2139h == 2) {
                        sideSheetBehavior.m1608w(c0497jj.f6218b);
                        return;
                    }
                    return;
                }
            case 2:
                int[] iArr = SwipeRefreshLayout.f823Q;
                ((SwipeRefreshLayout) obj).m581l();
                return;
            case 3:
                jo2 jo2Var = ((lo2) obj).f7374a;
                ViewParent parent = jo2Var.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(jo2Var);
                    return;
                }
                return;
            case 4:
                ((TextInputLayout) obj).f2218e.requestLayout();
                return;
            case 5:
                s33 s33Var = (s33) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + s33Var.f11806a.getAction() + " finishing.");
                s33Var.f11807b.trySetResult(null);
                return;
            default:
                if2 if2Var = (if2) obj;
                ((fb2) if2Var.f5509e).m3030z(new ij1(if2Var, 19));
                return;
        }
    }
}

package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.aadil.virtual.R;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: loaded from: classes.dex */
public final class ci2 extends AbstractC0459ih {

    /* JADX INFO: renamed from: B */
    public static final int[] f1708B = {R.attr.snackbarButtonStyle, R.attr.snackbarTextViewStyle};

    /* JADX INFO: renamed from: A */
    public final AccessibilityManager f1709A;

    public ci2(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        super(context, viewGroup, snackbarContentLayout, snackbarContentLayout2);
        this.f1709A = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:31:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x002a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[LOOP:0: B:3:0x0002->B:35:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static ci2 m1398f(View view, String str, int i) {
        ViewGroup viewGroup;
        Object parent;
        ViewGroup viewGroup2 = null;
        while (true) {
            if (view instanceof CoordinatorLayout) {
                viewGroup = (ViewGroup) view;
                break;
            }
            if (!(view instanceof FrameLayout)) {
                if (view != null) {
                    parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        view = null;
                    }
                }
                if (view == null) {
                    viewGroup = viewGroup2;
                    break;
                }
            } else {
                if (view.getId() == 16908290) {
                    viewGroup = (ViewGroup) view;
                    break;
                }
                viewGroup2 = (ViewGroup) view;
                if (view != null) {
                    parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        view = null;
                    }
                }
                if (view == null) {
                    viewGroup = viewGroup2;
                    break;
                }
            }
        }
        if (viewGroup == null) {
            pt1.m6581o("No suitable parent found from the given view. Please provide a valid view.");
            return null;
        }
        Context context = viewGroup.getContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f1708B);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) layoutInflaterFrom.inflate((resourceId == -1 || resourceId2 == -1) ? R.layout.design_layout_snackbar_include : R.layout.mtrl_layout_snackbar_include, viewGroup, false);
        ci2 ci2Var = new ci2(context, viewGroup, snackbarContentLayout, snackbarContentLayout);
        ((SnackbarContentLayout) ci2Var.f5544i.getChildAt(0)).getMessageView().setText(str);
        ci2Var.f5546k = i;
        return ci2Var;
    }

    /* JADX INFO: renamed from: g */
    public final void m1399g() {
        if2 if2VarM4024P = if2.m4024P();
        int recommendedTimeoutMillis = this.f5546k;
        if (recommendedTimeoutMillis == -2) {
            recommendedTimeoutMillis = -2;
        } else if (Build.VERSION.SDK_INT >= 29) {
            recommendedTimeoutMillis = this.f1709A.getRecommendedTimeoutMillis(recommendedTimeoutMillis, 3);
        }
        C0349fh c0349fh = this.f5555t;
        synchronized (if2VarM4024P.f5506b) {
            try {
                if (if2VarM4024P.m4046V(c0349fh)) {
                    di2 di2Var = (di2) if2VarM4024P.f5508d;
                    di2Var.f3013b = recommendedTimeoutMillis;
                    ((Handler) if2VarM4024P.f5507c).removeCallbacksAndMessages(di2Var);
                    if2VarM4024P.m4069k0((di2) if2VarM4024P.f5508d);
                    return;
                }
                di2 di2Var2 = (di2) if2VarM4024P.f5509e;
                if (di2Var2 != null && di2Var2.f3012a.get() == c0349fh) {
                    ((di2) if2VarM4024P.f5509e).f3013b = recommendedTimeoutMillis;
                } else {
                    if2VarM4024P.f5509e = new di2(recommendedTimeoutMillis, c0349fh);
                }
                di2 di2Var3 = (di2) if2VarM4024P.f5508d;
                if (di2Var3 == null || !if2VarM4024P.m4079r(di2Var3, 4)) {
                    if2VarM4024P.f5508d = null;
                    if2VarM4024P.m4075n0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

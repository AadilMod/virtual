package p000;

import android.content.Context;
import android.os.Build;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class ql1 extends yd1 implements gl1 {

    /* JADX INFO: renamed from: J */
    public static final Method f11040J;

    /* JADX INFO: renamed from: I */
    public w73 f11041I;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f11040J = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    @Override // p000.gl1
    /* JADX INFO: renamed from: e */
    public final void mo3418e(el1 el1Var, MenuItem menuItem) {
        w73 w73Var = this.f11041I;
        if (w73Var != null) {
            w73Var.mo3418e(el1Var, menuItem);
        }
    }

    @Override // p000.gl1
    /* JADX INFO: renamed from: i */
    public final void mo3419i(el1 el1Var, hl1 hl1Var) {
        w73 w73Var = this.f11041I;
        if (w73Var != null) {
            w73Var.mo3419i(el1Var, hl1Var);
        }
    }

    @Override // p000.yd1
    /* JADX INFO: renamed from: q */
    public final yc0 mo6791q(Context context, boolean z) {
        pl1 pl1Var = new pl1(context, z);
        pl1Var.setHoverListener(this);
        return pl1Var;
    }
}

package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: renamed from: u7 */
/* JADX INFO: loaded from: classes.dex */
public final class C0902u7 {

    /* JADX INFO: renamed from: b */
    public static final PorterDuff.Mode f12681b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    public static C0902u7 f12682c;

    /* JADX INFO: renamed from: a */
    public u82 f12683a;

    /* JADX INFO: renamed from: a */
    public static synchronized C0902u7 m7646a() {
        try {
            if (f12682c == null) {
                m7648d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f12682c;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized PorterDuffColorFilter m7647c(int i, PorterDuff.Mode mode) {
        return u82.m7658f(i, mode);
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m7648d() {
        if (f12682c == null) {
            C0902u7 c0902u7 = new C0902u7();
            f12682c = c0902u7;
            c0902u7.f12683a = u82.m7657c();
            u82 u82Var = f12682c.f12683a;
            C0865t7 c0865t7 = new C0865t7(0);
            synchronized (u82Var) {
                u82Var.f12704e = c0865t7;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m7649e(Drawable drawable, C0963vv c0963vv, int[] iArr) {
        PorterDuff.Mode mode = u82.f12697f;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = c0963vv.f13554b;
            if (!z && !c0963vv.f13553a) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilterM7658f = null;
            ColorStateList colorStateList = z ? (ColorStateList) c0963vv.f13555c : null;
            PorterDuff.Mode mode2 = c0963vv.f13553a ? (PorterDuff.Mode) c0963vv.f13556d : u82.f12697f;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilterM7658f = u82.m7658f(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilterM7658f);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Drawable m7650b(Context context, int i) {
        return this.f12683a.m7661d(context, i);
    }
}

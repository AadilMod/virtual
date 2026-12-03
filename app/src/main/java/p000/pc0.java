package p000;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.aadil.virtual.helper.NativeBridge;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class pc0 {

    /* JADX INFO: renamed from: a */
    public static final int[] f10267a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b */
    public static final int[] f10268b = new int[0];

    /* JADX INFO: renamed from: c */
    public static final Rect f10269c = new Rect();

    /* JADX INFO: renamed from: a */
    public static void m6443a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || i >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f10267a);
        } else {
            drawable.setState(f10268b);
        }
        drawable.setState(state);
    }

    /* JADX INFO: renamed from: b */
    public static Rect m6444b(Drawable drawable) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            Insets insetsM8199c = AbstractC0978w9.m8199c(drawable);
            return new Rect(insetsM8199c.left, insetsM8199c.top, insetsM8199c.right, insetsM8199c.bottom);
        }
        if (i >= 29) {
            boolean z = mc0.f7715a;
        } else if (mc0.f7715a) {
            try {
                Object objInvoke = mc0.f7716b.invoke(drawable, null);
                if (objInvoke != null) {
                    return new Rect(mc0.f7717c.getInt(objInvoke), mc0.f7718d.getInt(objInvoke), mc0.f7719e.getInt(objInvoke), mc0.f7720f.getInt(objInvoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f10269c;
    }

    /* JADX INFO: renamed from: c */
    public static PorterDuff.Mode m6445c(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}

package p000;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class r03 extends v41 {

    /* JADX INFO: renamed from: v */
    public static boolean f11315v = true;

    /* JADX INFO: renamed from: w */
    public static boolean f11316w = true;

    /* JADX INFO: renamed from: x */
    public static boolean f11317x = true;

    /* JADX INFO: renamed from: y */
    public static boolean f11318y = true;

    /* JADX INFO: renamed from: I */
    public void mo6881I(View view, int i, int i2, int i3, int i4) {
        if (f11317x) {
            try {
                p03.m6374a(view, i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                f11317x = false;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void mo6882J(View view, int i) {
        if (Build.VERSION.SDK_INT != 28) {
            if (f11318y) {
                try {
                    q03.m6617a(view, i);
                    return;
                } catch (NoSuchMethodError unused) {
                    f11318y = false;
                    return;
                }
            }
            return;
        }
        if (!v41.f13158u) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                v41.f13157t = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
            }
            v41.f13158u = true;
        }
        Field field = v41.f13157t;
        if (field != null) {
            try {
                v41.f13157t.setInt(view, (field.getInt(view) & (-13)) | i);
            } catch (IllegalAccessException unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public void mo6883K(View view, Matrix matrix) {
        if (f11315v) {
            try {
                o03.m5754b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f11315v = false;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public void mo6884L(ViewGroup viewGroup, Matrix matrix) {
        if (f11316w) {
            try {
                o03.m5755c(viewGroup, matrix);
            } catch (NoSuchMethodError unused) {
                f11316w = false;
            }
        }
    }
}

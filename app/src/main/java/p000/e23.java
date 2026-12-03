package p000;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class e23 extends m23 {

    /* JADX INFO: renamed from: g */
    public static Field f3306g = null;

    /* JADX INFO: renamed from: h */
    public static boolean f3307h = false;

    /* JADX INFO: renamed from: i */
    public static Constructor f3308i = null;

    /* JADX INFO: renamed from: j */
    public static boolean f3309j = false;

    /* JADX INFO: renamed from: e */
    public WindowInsets f3310e;

    /* JADX INFO: renamed from: f */
    public a61 f3311f;

    public e23() {
        this.f3310e = m2573j();
    }

    /* JADX INFO: renamed from: j */
    private static WindowInsets m2573j() {
        if (!f3307h) {
            try {
                f3306g = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f3307h = true;
        }
        Field field = f3306g;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!f3309j) {
            try {
                f3308i = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            f3309j = true;
        }
        Constructor constructor = f3308i;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // p000.m23
    /* JADX INFO: renamed from: b */
    public y23 mo2574b() {
        m5212a();
        y23 y23VarM8716g = y23.m8716g(this.f3310e, null);
        a61[] a61VarArr = this.f7597b;
        v23 v23Var = y23VarM8716g.f14701a;
        v23Var.mo5535u(a61VarArr);
        v23Var.mo5765w(this.f3311f);
        v23Var.mo5534t(null);
        v23Var.mo5538y(this.f7598c);
        v23Var.mo5539z(this.f7599d);
        return y23VarM8716g;
    }

    @Override // p000.m23
    /* JADX INFO: renamed from: f */
    public void mo2575f(a61 a61Var) {
        this.f3311f = a61Var;
    }

    @Override // p000.m23
    /* JADX INFO: renamed from: h */
    public void mo2576h(a61 a61Var) {
        WindowInsets windowInsets = this.f3310e;
        if (windowInsets != null) {
            this.f3310e = windowInsets.replaceSystemWindowInsets(a61Var.f76a, a61Var.f77b, a61Var.f78c, a61Var.f79d);
        }
    }

    public e23(y23 y23Var) {
        super(y23Var);
        this.f3310e = y23Var.m8721f();
    }
}

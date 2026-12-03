package p000;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class n23 extends v23 {

    /* JADX INFO: renamed from: m */
    public static boolean f8148m = false;

    /* JADX INFO: renamed from: n */
    public static Method f8149n;

    /* JADX INFO: renamed from: o */
    public static Class f8150o;

    /* JADX INFO: renamed from: p */
    public static Field f8151p;

    /* JADX INFO: renamed from: q */
    public static Field f8152q;

    /* JADX INFO: renamed from: c */
    public final WindowInsets f8153c;

    /* JADX INFO: renamed from: d */
    public a61[] f8154d;

    /* JADX INFO: renamed from: e */
    public a61 f8155e;

    /* JADX INFO: renamed from: f */
    public y23 f8156f;

    /* JADX INFO: renamed from: g */
    public a61 f8157g;

    /* JADX INFO: renamed from: h */
    public int f8158h;

    /* JADX INFO: renamed from: i */
    public int f8159i;

    /* JADX INFO: renamed from: j */
    public int f8160j;

    /* JADX INFO: renamed from: k */
    public Rect[][] f8161k;

    /* JADX INFO: renamed from: l */
    public Rect[][] f8162l;

    public n23(y23 y23Var, WindowInsets windowInsets) {
        super(y23Var);
        this.f8155e = null;
        this.f8161k = new Rect[10][];
        this.f8162l = new Rect[10][];
        this.f8153c = windowInsets;
    }

    /* JADX INFO: renamed from: A */
    private qa0 m5514A(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.f13124a.f14701a.mo5533s()) {
            return qa0.m6719a(point.x, point.y, true, 0, 0, 0, 0);
        }
        sa2 sa2VarM8367C = wx0.m8367C(display, 0);
        sa2 sa2VarM8367C2 = wx0.m8367C(display, 1);
        sa2 sa2VarM8367C3 = wx0.m8367C(display, 2);
        sa2 sa2VarM8367C4 = wx0.m8367C(display, 3);
        return qa0.m6719a(point.x, point.y, false, sa2VarM8367C != null ? sa2VarM8367C.f11884b : 0, sa2VarM8367C2 != null ? sa2VarM8367C2.f11884b : 0, sa2VarM8367C3 != null ? sa2VarM8367C3.f11884b : 0, sa2VarM8367C4 != null ? sa2VarM8367C4.f11884b : 0);
    }

    /* JADX INFO: renamed from: B */
    private static List<Rect> m5515B(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[xk1.m8594l(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    /* JADX INFO: renamed from: C */
    private Rect[] m5516C(a61 a61Var) {
        ArrayList arrayList = new ArrayList();
        int i = a61Var.f76a;
        int i2 = a61Var.f79d;
        int i3 = a61Var.f78c;
        int i4 = a61Var.f77b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, a61Var.f76a, this.f8159i));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.f8160j, i4));
        }
        if (i3 != 0) {
            int i5 = this.f8160j;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.f8159i));
        }
        if (i2 != 0) {
            int i6 = this.f8159i;
            arrayList.add(new Rect(0, i6 - i2, this.f8160j, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    /* JADX INFO: renamed from: D */
    private a61 m5517D(int i, boolean z) {
        a61 a61VarM94a = a61.f75e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                a61VarM94a = a61.m94a(a61VarM94a, m5522E(i2, z));
            }
        }
        return a61VarM94a;
    }

    /* JADX INFO: renamed from: F */
    private a61 m5518F() {
        y23 y23Var = this.f8156f;
        return y23Var != null ? y23Var.f14701a.mo5763k() : a61.f75e;
    }

    /* JADX INFO: renamed from: G */
    private a61 m5519G(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f8148m) {
            m5520H();
        }
        Method method = f8149n;
        if (method != null && f8150o != null && f8151p != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f8151p.get(f8152q.get(objInvoke));
                if (rect != null) {
                    return a61.m96c(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    private static void m5520H() {
        try {
            f8149n = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f8150o = cls;
            f8151p = cls.getDeclaredField("mVisibleInsets");
            f8152q = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f8151p.setAccessible(true);
            f8152q.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        f8148m = true;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m5521J(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    /* JADX INFO: renamed from: E */
    public a61 m5522E(int i, boolean z) {
        a61 a61VarMo5763k;
        int i2;
        a61 a61Var = a61.f75e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    a61[] a61VarArr = this.f8154d;
                    a61VarMo5763k = a61VarArr != null ? a61VarArr[xk1.m8594l(8)] : null;
                    if (a61VarMo5763k != null) {
                        return a61VarMo5763k;
                    }
                    a61 a61VarMo5529m = mo5529m();
                    a61 a61VarM5518F = m5518F();
                    int i3 = a61VarMo5529m.f79d;
                    if (i3 > a61VarM5518F.f79d) {
                        return a61.m96c(0, 0, 0, i3);
                    }
                    a61 a61Var2 = this.f8157g;
                    if (a61Var2 != null && !a61Var2.equals(a61Var) && (i2 = this.f8157g.f79d) > a61VarM5518F.f79d) {
                        return a61.m96c(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return mo6634l();
                    }
                    if (i == 32) {
                        return mo6633j();
                    }
                    if (i == 64) {
                        return mo6635n();
                    }
                    if (i == 128) {
                        y23 y23Var = this.f8156f;
                        oa0 oa0VarMo6397g = y23Var != null ? y23Var.f14701a.mo6397g() : mo6397g();
                        if (oa0VarMo6397g != null) {
                            int i4 = Build.VERSION.SDK_INT;
                            return a61.m96c(i4 >= 28 ? AbstractC0940v8.m7929i(oa0VarMo6397g.f8914a) : 0, i4 >= 28 ? AbstractC0940v8.m7931k(oa0VarMo6397g.f8914a) : 0, i4 >= 28 ? AbstractC0940v8.m7930j(oa0VarMo6397g.f8914a) : 0, i4 >= 28 ? AbstractC0940v8.m7928h(oa0VarMo6397g.f8914a) : 0);
                        }
                    }
                }
            } else {
                if (z) {
                    a61 a61VarM5518F2 = m5518F();
                    a61 a61VarMo5763k2 = mo5763k();
                    return a61.m96c(Math.max(a61VarM5518F2.f76a, a61VarMo5763k2.f76a), 0, Math.max(a61VarM5518F2.f78c, a61VarMo5763k2.f78c), Math.max(a61VarM5518F2.f79d, a61VarMo5763k2.f79d));
                }
                if ((this.f8158h & 2) == 0) {
                    a61 a61VarMo5529m2 = mo5529m();
                    y23 y23Var2 = this.f8156f;
                    a61VarMo5763k = y23Var2 != null ? y23Var2.f14701a.mo5763k() : null;
                    int iMin = a61VarMo5529m2.f79d;
                    if (a61VarMo5763k != null) {
                        iMin = Math.min(iMin, a61VarMo5763k.f79d);
                    }
                    return a61.m96c(a61VarMo5529m2.f76a, 0, a61VarMo5529m2.f78c, iMin);
                }
            }
        } else {
            if (z) {
                return a61.m96c(0, Math.max(m5518F().f77b, mo5529m().f77b), 0, 0);
            }
            if ((this.f8158h & 4) == 0) {
                return a61.m96c(0, mo5529m().f77b, 0, 0);
            }
        }
        return a61Var;
    }

    /* JADX INFO: renamed from: I */
    public void m5523I(a61 a61Var) {
        this.f8157g = a61Var;
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: d */
    public void mo5524d(View view) {
        this.f8160j = view.getWidth();
        this.f8159i = view.getHeight();
        a61 a61VarM5519G = m5519G(view);
        if (a61VarM5519G == null) {
            a61VarM5519G = a61.f75e;
        }
        m5523I(a61VarM5519G);
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: e */
    public List<Rect> mo5525e(int i) {
        return m5515B(this.f8161k, i);
    }

    @Override // p000.v23
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        n23 n23Var = (n23) obj;
        return Objects.equals(this.f8157g, n23Var.f8157g) && m5521J(this.f8158h, n23Var.f8158h);
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: f */
    public List<Rect> mo5526f(int i) {
        return m5515B(this.f8162l, i);
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: h */
    public a61 mo5527h(int i) {
        return m5517D(i, false);
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: i */
    public a61 mo5528i(int i) {
        return m5517D(i, true);
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: m */
    public final a61 mo5529m() {
        if (this.f8155e == null) {
            WindowInsets windowInsets = this.f8153c;
            this.f8155e = a61.m96c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f8155e;
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: o */
    public void mo5530o(View view) {
        m5514A(view);
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: p */
    public void mo5531p() {
        for (int i = 1; i <= 512; i <<= 1) {
            int iM8594l = xk1.m8594l(i);
            this.f8161k[iM8594l] = m5516C(mo5527h(i));
            if (i != 8) {
                this.f8162l[iM8594l] = m5516C(mo5528i(i));
            }
        }
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: q */
    public y23 mo5532q(int i, int i2, int i3, int i4) {
        m23 g23Var;
        y23 y23VarM8716g = y23.m8716g(this.f8153c, null);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            g23Var = new l23(y23VarM8716g);
        } else if (i5 >= 35) {
            g23Var = new k23(y23VarM8716g);
        } else if (i5 >= 34) {
            g23Var = new j23(y23VarM8716g);
        } else if (i5 >= 31) {
            g23Var = new i23(y23VarM8716g);
        } else if (i5 >= 30) {
            g23Var = new h23(y23VarM8716g);
        } else {
            g23Var = i5 >= 29 ? new g23(y23VarM8716g) : new e23(y23VarM8716g);
        }
        g23Var.mo2576h(y23.m8715e(mo5529m(), i, i2, i3, i4));
        g23Var.mo2575f(y23.m8715e(mo5763k(), i, i2, i3, i4));
        return g23Var.mo2574b();
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: s */
    public boolean mo5533s() {
        return this.f8153c.isRound();
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: u */
    public void mo5535u(a61[] a61VarArr) {
        this.f8154d = a61VarArr;
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: v */
    public void mo5536v(y23 y23Var) {
        this.f8156f = y23Var;
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: x */
    public void mo5537x(int i) {
        this.f8158h = i;
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: y */
    public void mo5538y(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.f8161k = (Rect[][]) rectArr.clone();
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: z */
    public void mo5539z(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.f8162l = (Rect[][]) rectArr.clone();
    }

    @Override // p000.v23
    /* JADX INFO: renamed from: t */
    public void mo5534t(qa0 qa0Var) {
    }
}

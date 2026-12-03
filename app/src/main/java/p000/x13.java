package p000;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import com.aadil.virtual.R;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x13 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a */
    public final oe3 f14209a;

    /* JADX INFO: renamed from: b */
    public y23 f14210b;

    public x13(View view, oe3 oe3Var) {
        y23 y23VarMo2574b;
        this.f14209a = oe3Var;
        WeakHashMap weakHashMap = fz2.f4305a;
        y23 y23VarM8986a = yy2.m8986a(view);
        if (y23VarM8986a != null) {
            int i = Build.VERSION.SDK_INT;
            y23VarMo2574b = (i >= 36 ? new l23(y23VarM8986a) : i >= 35 ? new k23(y23VarM8986a) : i >= 34 ? new j23(y23VarM8986a) : i >= 31 ? new i23(y23VarM8986a) : i >= 30 ? new h23(y23VarM8986a) : i >= 29 ? new g23(y23VarM8986a) : new e23(y23VarM8986a)).mo2574b();
        } else {
            y23VarMo2574b = null;
        }
        this.f14210b = y23VarMo2574b;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.f14210b = y23.m8716g(windowInsets, view);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        y23 y23VarM8716g = y23.m8716g(windowInsets, view);
        v23 v23Var = y23VarM8716g.f14701a;
        if (this.f14210b == null) {
            WeakHashMap weakHashMap = fz2.f4305a;
            this.f14210b = yy2.m8986a(view);
        }
        if (this.f14210b == null) {
            this.f14210b = y23VarM8716g;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            oe3 oe3VarM8714j = y13.m8714j(view);
            if (oe3VarM8714j == null || !Objects.equals((y23) oe3VarM8714j.f8967a, y23VarM8716g)) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                y23 y23Var = this.f14210b;
                int i = 1;
                while (i <= 512) {
                    a61 a61VarMo5527h = v23Var.mo5527h(i);
                    a61 a61VarMo5527h2 = y23Var.f14701a.mo5527h(i);
                    int i2 = a61VarMo5527h.f76a;
                    int i3 = a61VarMo5527h.f79d;
                    int i4 = a61VarMo5527h.f78c;
                    int i5 = a61VarMo5527h.f77b;
                    int i6 = a61VarMo5527h2.f76a;
                    int i7 = a61VarMo5527h2.f79d;
                    int[] iArr3 = iArr;
                    int i8 = a61VarMo5527h2.f78c;
                    int i9 = a61VarMo5527h2.f77b;
                    boolean z = i2 > i6 || i5 > i9 || i4 > i8 || i3 > i7;
                    if (z != (i2 < i6 || i5 < i9 || i4 < i8 || i3 < i7)) {
                        if (z) {
                            iArr3[0] = iArr3[0] | i;
                        } else {
                            iArr2[0] = iArr2[0] | i;
                        }
                    }
                    i <<= 1;
                    iArr = iArr3;
                    iArr2 = iArr2;
                }
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.f14210b = y23VarM8716g;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    y23 y23Var2 = this.f14210b;
                    if ((i10 & 8) != 0) {
                        interpolator = y13.f14682e;
                    } else if ((i11 & 8) != 0) {
                        interpolator = y13.f14683f;
                    } else if ((i10 & 519) != 0) {
                        interpolator = y13.f14684g;
                    } else {
                        interpolator = (i11 & 519) != 0 ? y13.f14685h : null;
                    }
                    d23 d23Var = new d23(i12, interpolator, (i12 & 8) != 0 ? 160L : 250L);
                    d23Var.f2835a.mo887e(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(d23Var.f2835a.mo884b());
                    a61 a61VarMo5527h3 = v23Var.mo5527h(i12);
                    a61 a61VarMo5527h4 = y23Var2.f14701a.mo5527h(i12);
                    int iMin = Math.min(a61VarMo5527h3.f76a, a61VarMo5527h4.f76a);
                    int i13 = a61VarMo5527h3.f77b;
                    int i14 = a61VarMo5527h4.f77b;
                    int iMin2 = Math.min(i13, i14);
                    int i15 = a61VarMo5527h3.f78c;
                    int i16 = a61VarMo5527h4.f78c;
                    int iMin3 = Math.min(i15, i16);
                    int i17 = a61VarMo5527h3.f79d;
                    int i18 = a61VarMo5527h4.f79d;
                    a61 a61VarM96c = a61.m96c(iMin, iMin2, iMin3, Math.min(i17, i18));
                    a61 a61VarM96c2 = a61.m96c(Math.max(a61VarMo5527h3.f76a, a61VarMo5527h4.f76a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i18));
                    int i19 = 4;
                    sy2 sy2Var = new sy2(i19, a61VarM96c, a61VarM96c2);
                    y13.m8711g(view, d23Var, y23VarM8716g, false);
                    duration.addUpdateListener(new w13(d23Var, y23VarM8716g, y23Var2, i12, view));
                    duration.addListener(new ak0(i19, d23Var, view));
                    qu1.m6855a(view, new RunnableC0707p(view, d23Var, sy2Var, duration));
                    this.f14210b = y23VarM8716g;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}

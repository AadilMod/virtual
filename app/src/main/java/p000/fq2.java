package p000;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class fq2 extends os2 {
    @Override // p000.os2
    /* JADX INFO: renamed from: d */
    public final void mo2266d(ws2 ws2Var) {
        View view = ws2Var.f14035b;
        if (view instanceof TextView) {
            ws2Var.f14034a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: g */
    public final void mo2267g(ws2 ws2Var) {
        View view = ws2Var.f14035b;
        if (view instanceof TextView) {
            ws2Var.f14034a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: k */
    public final Animator mo2268k(ViewGroup viewGroup, ws2 ws2Var, ws2 ws2Var2) {
        if (ws2Var == null || ws2Var2 == null || !(ws2Var.f14035b instanceof TextView)) {
            return null;
        }
        View view = ws2Var2.f14035b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap map = ws2Var.f14034a;
        HashMap map2 = ws2Var2.f14034a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new C0314ej(textView, 3));
        return valueAnimatorOfFloat;
    }
}

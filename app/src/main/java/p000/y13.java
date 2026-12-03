package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.aadil.virtual.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y13 extends c23 {

    /* JADX INFO: renamed from: e */
    public static final PathInterpolator f14682e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: f */
    public static final jj0 f14683f = new jj0(0);

    /* JADX INFO: renamed from: g */
    public static final DecelerateInterpolator f14684g = new DecelerateInterpolator(1.5f);

    /* JADX INFO: renamed from: h */
    public static final AccelerateInterpolator f14685h = new AccelerateInterpolator(1.5f);

    /* JADX INFO: renamed from: f */
    public static void m8710f(View view, d23 d23Var) {
        oe3 oe3VarM8714j = m8714j(view);
        if (oe3VarM8714j != null) {
            oe3VarM8714j.mo970m(d23Var);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m8710f(viewGroup.getChildAt(i), d23Var);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m8711g(View view, d23 d23Var, y23 y23Var, boolean z) {
        oe3 oe3VarM8714j = m8714j(view);
        if (oe3VarM8714j != null) {
            oe3VarM8714j.f8967a = y23Var;
            if (!z) {
                oe3VarM8714j.mo971n(d23Var);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m8711g(viewGroup.getChildAt(i), d23Var, y23Var, z);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m8712h(View view, y23 y23Var, List list) {
        oe3 oe3VarM8714j = m8714j(view);
        if (oe3VarM8714j != null) {
            oe3VarM8714j.mo972o(y23Var, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m8712h(viewGroup.getChildAt(i), y23Var, list);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m8713i(View view, d23 d23Var, sy2 sy2Var) {
        oe3 oe3VarM8714j = m8714j(view);
        if (oe3VarM8714j != null) {
            oe3VarM8714j.mo973p(d23Var, sy2Var);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m8713i(viewGroup.getChildAt(i), d23Var, sy2Var);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static oe3 m8714j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof x13) {
            return ((x13) tag).f14209a;
        }
        return null;
    }
}

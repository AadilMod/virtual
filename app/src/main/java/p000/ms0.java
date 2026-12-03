package p000;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.aadil.virtual.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ms0 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final ArrayList f7999a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f8000b;

    /* JADX INFO: renamed from: c */
    public View.OnApplyWindowInsetsListener f8001c;

    /* JADX INFO: renamed from: d */
    public boolean f8002d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms0(Context context, AttributeSet attributeSet, at0 at0Var) {
        View view;
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.f7999a = new ArrayList();
        this.f8000b = new ArrayList();
        this.f8002d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f32.f3755b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        hs0 hs0VarM672A = at0Var.m672A(id);
        if (classAttribute != null && hs0VarM672A == null) {
            if (id == -1) {
                C0933v1.m7860g(hl0.m3742g("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            vs0 vs0VarM675D = at0Var.m675D();
            context.getClassLoader();
            hs0 hs0VarM8039a = vs0VarM675D.m8039a(classAttribute);
            hs0VarM8039a.getClass();
            hs0VarM8039a.f5166L = true;
            js0 js0Var = hs0VarM8039a.f5203z;
            if ((js0Var == null ? null : js0Var.f6389m) != null) {
                hs0VarM8039a.f5166L = true;
            }
            C0641nf c0641nf = new C0641nf(at0Var);
            c0641nf.f8428p = true;
            hs0VarM8039a.f5167M = this;
            c0641nf.m5617e(getId(), hs0VarM8039a, string);
            if (c0641nf.f8419g) {
                C0933v1.m7860g("This transaction is already being added to the back stack");
                throw null;
            }
            c0641nf.f8420h = false;
            at0 at0Var2 = c0641nf.f8429q;
            if (at0Var2.f998t != null && !at0Var2.f972G) {
                at0Var2.m719x(true);
                c0641nf.mo5613a(at0Var2.f974I, at0Var2.f975J);
                at0Var2.f980b = true;
                try {
                    at0Var2.m685R(at0Var2.f974I, at0Var2.f975J);
                    at0Var2.m699d();
                    at0Var2.m697b0();
                    at0Var2.m716u();
                    ((HashMap) at0Var2.f981c.f5507c).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    at0Var2.m699d();
                    throw th;
                }
            }
        }
        ArrayList arrayListM4030C = at0Var.f981c.m4030C();
        int size = arrayListM4030C.size();
        while (i < size) {
            Object obj = arrayListM4030C.get(i);
            i++;
            ht0 ht0Var = (ht0) obj;
            hs0 hs0Var = ht0Var.f5218c;
            if (hs0Var.f5158D == getId() && (view = hs0Var.f5168N) != null && view.getParent() == null) {
                hs0Var.f5167M = this;
                ht0Var.m3866b();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5447a(View view) {
        if (this.f8000b.contains(view)) {
            this.f7999a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof hs0 ? (hs0) tag : null) != null) {
            super.addView(view, i, layoutParams);
        } else {
            pt1.m6573e(view, " is not associated with a Fragment.", "Views added to a FragmentContainerView must be associated with a Fragment. View ");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        y23 y23VarM8716g;
        windowInsets.getClass();
        y23 y23VarM8716g2 = y23.m8716g(windowInsets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f8001c;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            windowInsetsOnApplyWindowInsets.getClass();
            y23VarM8716g = y23.m8716g(windowInsetsOnApplyWindowInsets, null);
        } else {
            WeakHashMap weakHashMap = fz2.f4305a;
            WindowInsets windowInsetsM8721f = y23VarM8716g2.m8721f();
            if (windowInsetsM8721f != null && !windowInsetsM8721f.equals(windowInsetsM8721f)) {
                y23VarM8716g2 = y23.m8716g(windowInsetsM8721f, this);
            }
            y23VarM8716g = y23VarM8716g2;
        }
        if (!y23VarM8716g.f14701a.mo5764r()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                fz2.m3202b(getChildAt(i), y23VarM8716g);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.f8002d) {
            ArrayList arrayList = this.f7999a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (this.f8002d) {
            ArrayList arrayList = this.f7999a;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        this.f8000b.remove(view);
        if (this.f7999a.remove(view)) {
            this.f8002d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends hs0> F getFragment() {
        ks0 ks0Var;
        hs0 hs0Var;
        at0 at0VarM4864n;
        View view = this;
        while (true) {
            ks0Var = null;
            if (view == null) {
                hs0Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            hs0Var = tag instanceof hs0 ? (hs0) tag : null;
            if (hs0Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (hs0Var == null) {
            for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof ks0) {
                    ks0Var = (ks0) context;
                    break;
                }
            }
            if (ks0Var == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            at0VarM4864n = ks0Var.m4864n();
        } else {
            if (!hs0Var.m3861v()) {
                throw new IllegalStateException("The Fragment " + hs0Var + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            at0VarM4864n = hs0Var.m3853n();
        }
        return (F) at0VarM4864n.m672A(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                m5447a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        m5447a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        m5447a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        view.getClass();
        m5447a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            m5447a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            m5447a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.f8002d = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        onApplyWindowInsetsListener.getClass();
        this.f8001c = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.f8000b.add(view);
        }
        super.startViewTransition(view);
    }
}

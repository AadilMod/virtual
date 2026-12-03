package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import com.aadil.virtual.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class fz2 {

    /* JADX INFO: renamed from: a */
    public static WeakHashMap f4305a = null;

    /* JADX INFO: renamed from: b */
    public static Field f4306b = null;

    /* JADX INFO: renamed from: c */
    public static boolean f4307c = false;

    /* JADX INFO: renamed from: d */
    public static final int[] f4308d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: e */
    public static final uy2 f4309e = new uy2();

    /* JADX INFO: renamed from: a */
    public static e03 m3201a(View view) {
        if (f4305a == null) {
            f4305a = new WeakHashMap();
        }
        e03 e03Var = (e03) f4305a.get(view);
        if (e03Var != null) {
            return e03Var;
        }
        e03 e03Var2 = new e03(view);
        f4305a.put(view, e03Var2);
        return e03Var2;
    }

    /* JADX INFO: renamed from: b */
    public static void m3202b(View view, y23 y23Var) {
        WindowInsets windowInsetsM8721f = y23Var.m8721f();
        if (windowInsetsM8721f != null) {
            WindowInsets windowInsetsM2108a = Build.VERSION.SDK_INT >= 30 ? cz2.m2108a(view, windowInsetsM8721f) : vy2.m8115a(view, windowInsetsM8721f);
            if (windowInsetsM2108a.equals(windowInsetsM8721f)) {
                return;
            }
            y23.m8716g(windowInsetsM2108a, view);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3203c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = ez2.f3725d;
        ez2 ez2Var = (ez2) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (ez2Var == null) {
            ez2Var = new ez2();
            ez2Var.f3726a = null;
            ez2Var.f3727b = null;
            ez2Var.f3728c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, ez2Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = ez2Var.f3726a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = ez2.f3725d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (ez2Var.f3726a == null) {
                            ez2Var.f3726a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = ez2.f3725d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                ez2Var.f3726a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    ez2Var.f3726a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        View viewM2872a = ez2Var.m2872a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewM2872a != null && !KeyEvent.isModifierKey(keyCode)) {
                if (ez2Var.f3727b == null) {
                    ez2Var.f3727b = new SparseArray();
                }
                ez2Var.f3727b.put(keyCode, new WeakReference(viewM2872a));
            }
        }
        return viewM2872a != null;
    }

    /* JADX INFO: renamed from: d */
    public static View.AccessibilityDelegate m3204d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return bz2.m1269a(view);
        }
        if (f4307c) {
            return null;
        }
        if (f4306b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f4306b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f4307c = true;
                return null;
            }
        }
        try {
            Object obj = f4306b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f4307c = true;
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static CharSequence m3205e(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = az2.m800a(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    /* JADX INFO: renamed from: f */
    public static ArrayList m3206f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: g */
    public static String[] m3207g(C0976w7 c0976w7) {
        return Build.VERSION.SDK_INT >= 31 ? dz2.m2483a(c0976w7) : (String[]) c0976w7.getTag(R.id.tag_on_receive_content_mime_types);
    }

    /* JADX INFO: renamed from: h */
    public static void m3208h(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = m3205e(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add(m3205e(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(m3205e(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static C0365fx m3209i(C0976w7 c0976w7, C0365fx c0365fx) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(c0365fx);
            c0976w7.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return dz2.m2484b(c0976w7, c0365fx);
        }
        if (((hq2) c0976w7.getTag(R.id.tag_on_receive_content_listener)) == null) {
            return c0976w7.m8145b(c0365fx);
        }
        C0365fx c0365fxM3824a = hq2.m3824a(c0976w7, c0365fx);
        if (c0365fxM3824a == null) {
            return null;
        }
        return c0976w7.m8145b(c0365fxM3824a);
    }

    /* JADX INFO: renamed from: j */
    public static void m3210j(View view, int i) {
        ArrayList arrayListM3206f = m3206f(view);
        for (int i2 = 0; i2 < arrayListM3206f.size(); i2++) {
            if (((C0297e2) arrayListM3206f.get(i2)).m2507a() == i) {
                arrayListM3206f.remove(i2);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m3211k(View view, C0297e2 c0297e2, InterfaceC0822s2 interfaceC0822s2) {
        C1044y1 c1044y1;
        C0297e2 c0297e3 = new C0297e2(null, c0297e2.f3291b, null, interfaceC0822s2, c0297e2.f3292c);
        View.AccessibilityDelegate accessibilityDelegateM3204d = m3204d(view);
        if (accessibilityDelegateM3204d == null) {
            c1044y1 = null;
        } else {
            c1044y1 = accessibilityDelegateM3204d instanceof C1007x1 ? ((C1007x1) accessibilityDelegateM3204d).f14191a : new C1044y1(accessibilityDelegateM3204d);
        }
        if (c1044y1 == null) {
            c1044y1 = new C1044y1();
        }
        m3213m(view, c1044y1);
        m3210j(view, c0297e3.m2507a());
        m3206f(view).add(c0297e3);
        m3208h(view, 0);
    }

    /* JADX INFO: renamed from: l */
    public static void m3212l(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            bz2.m1270b(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m3213m(View view, C1044y1 c1044y1) {
        if (c1044y1 == null && (m3204d(view) instanceof C1007x1)) {
            c1044y1 = new C1044y1();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c1044y1 == null ? null : c1044y1.f14658b);
    }

    /* JADX INFO: renamed from: n */
    public static void m3214n(View view, CharSequence charSequence) {
        new ty2(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).m623H(view, charSequence);
        uy2 uy2Var = f4309e;
        if (charSequence == null) {
            uy2Var.f13058a.remove(view);
            view.removeOnAttachStateChangeListener(uy2Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(uy2Var);
        } else {
            uy2Var.f13058a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(uy2Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(uy2Var);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m3215o(View view, oe3 oe3Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(new a23(oe3Var));
            return;
        }
        PathInterpolator pathInterpolator = y13.f14682e;
        View.OnApplyWindowInsetsListener x13Var = new x13(view, oe3Var);
        view.setTag(R.id.tag_window_insets_animation_callback, x13Var);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(x13Var);
        }
    }
}

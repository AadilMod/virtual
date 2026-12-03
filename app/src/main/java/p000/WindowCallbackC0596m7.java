package p000;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.aadil.virtual.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: m7 */
/* JADX INFO: loaded from: classes.dex */
public final class WindowCallbackC0596m7 implements Window.Callback {

    /* JADX INFO: renamed from: a */
    public final Window.Callback f7642a;

    /* JADX INFO: renamed from: b */
    public boolean f7643b;

    /* JADX INFO: renamed from: c */
    public boolean f7644c;

    /* JADX INFO: renamed from: d */
    public boolean f7645d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ LayoutInflaterFactory2C0752q7 f7646e;

    public WindowCallbackC0596m7(LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7, Window.Callback callback) {
        this.f7646e = layoutInflaterFactory2C0752q7;
        if (callback != null) {
            this.f7642a = callback;
        } else {
            pt1.m6581o("Window callback may not be null");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5264a(Window.Callback callback) {
        try {
            this.f7643b = true;
            callback.onContentChanged();
        } finally {
            this.f7643b = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5265b(int i, Menu menu) {
        return this.f7642a.onMenuOpened(i, menu);
    }

    /* JADX INFO: renamed from: c */
    public final void m5266c(int i, Menu menu) {
        this.f7642a.onPanelClosed(i, menu);
    }

    /* JADX INFO: renamed from: d */
    public final void m5267d(List list, Menu menu, int i) {
        this.f7642a.onProvideKeyboardShortcuts(list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f7642a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f7644c;
        Window.Callback callback = this.f7642a;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.f7646e.m6674s(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        C0715p7 c0715p7;
        boolean zM6665D;
        el1 el1Var;
        boolean zPerformShortcut;
        if (!this.f7642a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = this.f7646e;
            layoutInflaterFactory2C0752q7.m6680y();
            v13 v13Var = layoutInflaterFactory2C0752q7.f10782t;
            if (v13Var == null) {
                c0715p7 = layoutInflaterFactory2C0752q7.f10757R;
                if (c0715p7 != null || !layoutInflaterFactory2C0752q7.m6665D(c0715p7, keyEvent.getKeyCode(), keyEvent)) {
                    if (layoutInflaterFactory2C0752q7.f10757R == null) {
                        C0715p7 c0715p7M6679x = layoutInflaterFactory2C0752q7.m6679x(0);
                        layoutInflaterFactory2C0752q7.m6666E(c0715p7M6679x, keyEvent);
                        zM6665D = layoutInflaterFactory2C0752q7.m6665D(c0715p7M6679x, keyEvent.getKeyCode(), keyEvent);
                        c0715p7M6679x.f10190k = false;
                        if (zM6665D) {
                        }
                    }
                    return false;
                }
                C0715p7 c0715p8 = layoutInflaterFactory2C0752q7.f10757R;
                if (c0715p8 != null) {
                    c0715p8.f10191l = true;
                    return true;
                }
            } else {
                u13 u13Var = v13Var.f13096i;
                if (u13Var == null || (el1Var = u13Var.f12610d) == null) {
                    zPerformShortcut = false;
                } else {
                    el1Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = el1Var.performShortcut(keyCode, keyEvent, 0);
                }
                if (!zPerformShortcut) {
                    c0715p7 = layoutInflaterFactory2C0752q7.f10757R;
                    if (c0715p7 != null) {
                        if (layoutInflaterFactory2C0752q7.f10757R == null) {
                            C0715p7 c0715p7M6679x2 = layoutInflaterFactory2C0752q7.m6679x(0);
                            layoutInflaterFactory2C0752q7.m6666E(c0715p7M6679x2, keyEvent);
                            zM6665D = layoutInflaterFactory2C0752q7.m6665D(c0715p7M6679x2, keyEvent.getKeyCode(), keyEvent);
                            c0715p7M6679x2.f10190k = false;
                            if (zM6665D) {
                            }
                        }
                        return false;
                    }
                    if (layoutInflaterFactory2C0752q7.f10757R == null) {
                        C0715p7 c0715p7M6679x3 = layoutInflaterFactory2C0752q7.m6679x(0);
                        layoutInflaterFactory2C0752q7.m6666E(c0715p7M6679x3, keyEvent);
                        zM6665D = layoutInflaterFactory2C0752q7.m6665D(c0715p7M6679x3, keyEvent.getKeyCode(), keyEvent);
                        c0715p7M6679x3.f10190k = false;
                        if (zM6665D) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f7642a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f7642a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f7642a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f7642a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f7642a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f7642a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f7643b) {
            this.f7642a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof el1)) {
            return this.f7642a.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.f7642a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f7642a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.f7642a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        m5265b(i, menu);
        if (i == 108) {
            LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = this.f7646e;
            layoutInflaterFactory2C0752q7.m6680y();
            v13 v13Var = layoutInflaterFactory2C0752q7.f10782t;
            if (v13Var != null) {
                ArrayList arrayList = v13Var.f13100m;
                if (true != v13Var.f13099l) {
                    v13Var.f13099l = true;
                    if (arrayList.size() > 0) {
                        arrayList.get(0).getClass();
                        qm0.m6792b();
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.f7645d) {
            this.f7642a.onPanelClosed(i, menu);
            return;
        }
        m5266c(i, menu);
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = this.f7646e;
        if (i != 108) {
            if (i == 0) {
                C0715p7 c0715p7M6679x = layoutInflaterFactory2C0752q7.m6679x(i);
                if (c0715p7M6679x.f10192m) {
                    layoutInflaterFactory2C0752q7.m6673q(c0715p7M6679x, false);
                    return;
                }
                return;
            }
            return;
        }
        layoutInflaterFactory2C0752q7.m6680y();
        v13 v13Var = layoutInflaterFactory2C0752q7.f10782t;
        if (v13Var != null) {
            ArrayList arrayList = v13Var.f13100m;
            if (v13Var.f13099l) {
                v13Var.f13099l = false;
                if (arrayList.size() <= 0) {
                    return;
                }
                arrayList.get(0).getClass();
                qm0.m6792b();
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        AbstractC0595m6.m5239g(this.f7642a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        el1 el1Var = menu instanceof el1 ? (el1) menu : null;
        if (i == 0 && el1Var == null) {
            return false;
        }
        if (el1Var != null) {
            el1Var.f3548D = true;
        }
        boolean zOnPreparePanel = this.f7642a.onPreparePanel(i, view, menu);
        if (el1Var != null) {
            el1Var.f3548D = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        el1 el1Var = this.f7646e.m6679x(0).f10187h;
        if (el1Var != null) {
            m5267d(list, el1Var, i);
        } else {
            m5267d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.f7642a.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f7642a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.f7642a.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = this.f7646e;
        Context context = layoutInflaterFactory2C0752q7.f10779q;
        if (!layoutInflaterFactory2C0752q7.f10744E || i != 0) {
            return this.f7642a.onWindowStartingActionMode(callback, i);
        }
        if2 if2Var = new if2(context, callback);
        AbstractC0861t3 abstractC0861t3 = layoutInflaterFactory2C0752q7.f10788z;
        if (abstractC0861t3 != null) {
            abstractC0861t3.mo4115a();
        }
        C0097c8 c0097c8 = new C0097c8(layoutInflaterFactory2C0752q7, if2Var);
        layoutInflaterFactory2C0752q7.m6680y();
        v13 v13Var = layoutInflaterFactory2C0752q7.f10782t;
        int i2 = 1;
        if (v13Var != null) {
            u13 u13Var = v13Var.f13096i;
            if (u13Var != null) {
                u13Var.mo4115a();
            }
            v13Var.f13090c.setHideOnContentScrollEnabled(false);
            v13Var.f13093f.m317e();
            u13 u13Var2 = new u13(v13Var, v13Var.f13093f.getContext(), c0097c8);
            el1 el1Var = u13Var2.f12610d;
            el1Var.m2778w();
            try {
                boolean zM4051a0 = ((if2) u13Var2.f12611e.f1599b).m4051a0(u13Var2, el1Var);
                el1Var.m2777v();
                if (zM4051a0) {
                    v13Var.f13096i = u13Var2;
                    u13Var2.mo4121g();
                    v13Var.f13093f.m315c(u13Var2);
                    v13Var.m7867a(true);
                } else {
                    u13Var2 = null;
                }
                layoutInflaterFactory2C0752q7.f10788z = u13Var2;
            } catch (Throwable th) {
                el1Var.m2777v();
                throw th;
            }
        }
        if (layoutInflaterFactory2C0752q7.f10788z == null) {
            e03 e03Var = layoutInflaterFactory2C0752q7.f10743D;
            if (e03Var != null) {
                e03Var.m2489b();
            }
            AbstractC0861t3 abstractC0861t4 = layoutInflaterFactory2C0752q7.f10788z;
            if (abstractC0861t4 != null) {
                abstractC0861t4.mo4115a();
            }
            if (layoutInflaterFactory2C0752q7.f10740A == null) {
                if (layoutInflaterFactory2C0752q7.f10753N) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        C0622mx c0622mx = new C0622mx(context, 0);
                        c0622mx.getTheme().setTo(themeNewTheme);
                        context = c0622mx;
                    }
                    layoutInflaterFactory2C0752q7.f10740A = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    layoutInflaterFactory2C0752q7.f10741B = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    layoutInflaterFactory2C0752q7.f10741B.setContentView(layoutInflaterFactory2C0752q7.f10740A);
                    layoutInflaterFactory2C0752q7.f10741B.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    layoutInflaterFactory2C0752q7.f10740A.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    layoutInflaterFactory2C0752q7.f10741B.setHeight(-2);
                    layoutInflaterFactory2C0752q7.f10742C = new RunnableC0485j7(layoutInflaterFactory2C0752q7, i2);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) layoutInflaterFactory2C0752q7.f10746G.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        layoutInflaterFactory2C0752q7.m6680y();
                        v13 v13Var2 = layoutInflaterFactory2C0752q7.f10782t;
                        Context contextM7868b = v13Var2 != null ? v13Var2.m7868b() : null;
                        if (contextM7868b != null) {
                            context = contextM7868b;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        layoutInflaterFactory2C0752q7.f10740A = (ActionBarContextView) viewStubCompat.m361a();
                    }
                }
            }
            if (layoutInflaterFactory2C0752q7.f10740A != null) {
                e03 e03Var2 = layoutInflaterFactory2C0752q7.f10743D;
                if (e03Var2 != null) {
                    e03Var2.m2489b();
                }
                layoutInflaterFactory2C0752q7.f10740A.m317e();
                Context context2 = layoutInflaterFactory2C0752q7.f10740A.getContext();
                ActionBarContextView actionBarContextView = layoutInflaterFactory2C0752q7.f10740A;
                ij2 ij2Var = new ij2();
                ij2Var.f5622c = context2;
                ij2Var.f5623d = actionBarContextView;
                ij2Var.f5624e = c0097c8;
                el1 el1Var2 = new el1(actionBarContextView.getContext());
                el1Var2.f3560r = 1;
                ij2Var.f5627n = el1Var2;
                el1Var2.f3553e = ij2Var;
                if (((if2) c0097c8.f1599b).m4051a0(ij2Var, el1Var2)) {
                    ij2Var.mo4121g();
                    layoutInflaterFactory2C0752q7.f10740A.m315c(ij2Var);
                    layoutInflaterFactory2C0752q7.f10788z = ij2Var;
                    boolean z = layoutInflaterFactory2C0752q7.f10745F && (viewGroup = layoutInflaterFactory2C0752q7.f10746G) != null && viewGroup.isLaidOut();
                    ActionBarContextView actionBarContextView2 = layoutInflaterFactory2C0752q7.f10740A;
                    if (z) {
                        actionBarContextView2.setAlpha(0.0f);
                        e03 e03VarM3201a = fz2.m3201a(layoutInflaterFactory2C0752q7.f10740A);
                        e03VarM3201a.m2488a(1.0f);
                        layoutInflaterFactory2C0752q7.f10743D = e03VarM3201a;
                        e03VarM3201a.m2491d(new C0522k7(layoutInflaterFactory2C0752q7, i2));
                    } else {
                        actionBarContextView2.setAlpha(1.0f);
                        layoutInflaterFactory2C0752q7.f10740A.setVisibility(0);
                        if (layoutInflaterFactory2C0752q7.f10740A.getParent() instanceof View) {
                            View view = (View) layoutInflaterFactory2C0752q7.f10740A.getParent();
                            WeakHashMap weakHashMap = fz2.f4305a;
                            view.requestApplyInsets();
                        }
                    }
                    if (layoutInflaterFactory2C0752q7.f10741B != null) {
                        layoutInflaterFactory2C0752q7.f10780r.getDecorView().post(layoutInflaterFactory2C0752q7.f10742C);
                    }
                } else {
                    layoutInflaterFactory2C0752q7.f10788z = null;
                }
            }
            layoutInflaterFactory2C0752q7.m6668G();
            layoutInflaterFactory2C0752q7.f10788z = layoutInflaterFactory2C0752q7.f10788z;
        }
        layoutInflaterFactory2C0752q7.m6668G();
        AbstractC0861t3 abstractC0861t5 = layoutInflaterFactory2C0752q7.f10788z;
        if (abstractC0861t5 != null) {
            return if2Var.m4029B(abstractC0861t5);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f7642a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}

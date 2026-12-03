package p000;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: q7 */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutInflaterFactory2C0752q7 extends AbstractC0450i7 implements cl1, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: m0 */
    public static final ah2 f10737m0 = new ah2(0);

    /* JADX INFO: renamed from: n0 */
    public static final int[] f10738n0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: o0 */
    public static final boolean f10739o0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A */
    public ActionBarContextView f10740A;

    /* JADX INFO: renamed from: B */
    public PopupWindow f10741B;

    /* JADX INFO: renamed from: C */
    public RunnableC0485j7 f10742C;

    /* JADX INFO: renamed from: F */
    public boolean f10745F;

    /* JADX INFO: renamed from: G */
    public ViewGroup f10746G;

    /* JADX INFO: renamed from: H */
    public TextView f10747H;

    /* JADX INFO: renamed from: I */
    public boolean f10748I;

    /* JADX INFO: renamed from: J */
    public boolean f10749J;

    /* JADX INFO: renamed from: K */
    public boolean f10750K;

    /* JADX INFO: renamed from: L */
    public boolean f10751L;

    /* JADX INFO: renamed from: M */
    public boolean f10752M;

    /* JADX INFO: renamed from: N */
    public boolean f10753N;

    /* JADX INFO: renamed from: O */
    public boolean f10754O;

    /* JADX INFO: renamed from: P */
    public boolean f10755P;

    /* JADX INFO: renamed from: Q */
    public C0715p7[] f10756Q;

    /* JADX INFO: renamed from: R */
    public C0715p7 f10757R;

    /* JADX INFO: renamed from: S */
    public boolean f10758S;

    /* JADX INFO: renamed from: T */
    public boolean f10759T;

    /* JADX INFO: renamed from: U */
    public boolean f10760U;

    /* JADX INFO: renamed from: V */
    public boolean f10761V;

    /* JADX INFO: renamed from: W */
    public Configuration f10762W;

    /* JADX INFO: renamed from: X */
    public final int f10763X;

    /* JADX INFO: renamed from: Y */
    public int f10764Y;

    /* JADX INFO: renamed from: Z */
    public int f10765Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f10766a0;

    /* JADX INFO: renamed from: b0 */
    public C0633n7 f10767b0;

    /* JADX INFO: renamed from: c0 */
    public C0633n7 f10768c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f10769d0;

    /* JADX INFO: renamed from: e0 */
    public int f10770e0;

    /* JADX INFO: renamed from: g0 */
    public boolean f10772g0;

    /* JADX INFO: renamed from: h0 */
    public Rect f10773h0;

    /* JADX INFO: renamed from: i0 */
    public Rect f10774i0;

    /* JADX INFO: renamed from: j0 */
    public C0452i9 f10775j0;

    /* JADX INFO: renamed from: k0 */
    public OnBackInvokedDispatcher f10776k0;

    /* JADX INFO: renamed from: l0 */
    public C0559l7 f10777l0;

    /* JADX INFO: renamed from: p */
    public final Object f10778p;

    /* JADX INFO: renamed from: q */
    public final Context f10779q;

    /* JADX INFO: renamed from: r */
    public Window f10780r;

    /* JADX INFO: renamed from: s */
    public WindowCallbackC0596m7 f10781s;

    /* JADX INFO: renamed from: t */
    public v13 f10782t;

    /* JADX INFO: renamed from: u */
    public an2 f10783u;

    /* JADX INFO: renamed from: v */
    public CharSequence f10784v;

    /* JADX INFO: renamed from: w */
    public ActionBarOverlayLayout f10785w;

    /* JADX INFO: renamed from: x */
    public w73 f10786x;

    /* JADX INFO: renamed from: y */
    public ja2 f10787y;

    /* JADX INFO: renamed from: z */
    public AbstractC0861t3 f10788z;

    /* JADX INFO: renamed from: D */
    public e03 f10743D = null;

    /* JADX INFO: renamed from: E */
    public final boolean f10744E = true;

    /* JADX INFO: renamed from: f0 */
    public final RunnableC0485j7 f10771f0 = new RunnableC0485j7(this, 0);

    public LayoutInflaterFactory2C0752q7(Context context, Window window, InterfaceC0060b7 interfaceC0060b7, Object obj) {
        AbstractActivityC1012x6 abstractActivityC1012x6 = null;
        this.f10763X = -100;
        this.f10779q = context;
        this.f10778p = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof AbstractActivityC1012x6)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    abstractActivityC1012x6 = (AbstractActivityC1012x6) context;
                    break;
                }
            }
            if (abstractActivityC1012x6 != null) {
                this.f10763X = ((LayoutInflaterFactory2C0752q7) abstractActivityC1012x6.m8477p()).f10763X;
            }
        }
        if (this.f10763X == -100) {
            String name = this.f10778p.getClass().getName();
            ah2 ah2Var = f10737m0;
            Integer num = (Integer) ah2Var.get(name);
            if (num != null) {
                this.f10763X = num.intValue();
                ah2Var.remove(this.f10778p.getClass().getName());
            }
        }
        if (window != null) {
            m6670m(window);
        }
        C0902u7.m7648d();
    }

    /* JADX INFO: renamed from: n */
    public static ef1 m6660n(Context context) {
        ef1 ef1Var;
        ef1 ef1Var2;
        if (Build.VERSION.SDK_INT >= 33 || (ef1Var = AbstractC0450i7.f5400c) == null) {
            return null;
        }
        ff1 ff1Var = ef1Var.f3481a;
        ef1 ef1VarM2696a = ef1.m2696a(context.getApplicationContext().getResources().getConfiguration().getLocales().toLanguageTags());
        if (ff1Var.f3911a.isEmpty()) {
            ef1Var2 = ef1.f3480b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < ef1VarM2696a.f3481a.f3911a.size() + ff1Var.f3911a.size()) {
                Locale locale = i < ff1Var.f3911a.size() ? ff1Var.f3911a.get(i) : ef1VarM2696a.f3481a.f3911a.get(i - ff1Var.f3911a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            ef1Var2 = new ef1(new ff1(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return ef1Var2.f3481a.f3911a.isEmpty() ? ef1VarM2696a : ef1Var2;
    }

    /* JADX INFO: renamed from: r */
    public static Configuration m6661r(Context context, int i, ef1 ef1Var, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (ef1Var != null) {
            configuration2.setLocales(LocaleList.forLanguageTags(ef1Var.f3481a.f3911a.toLanguageTags()));
        }
        return configuration2;
    }

    /* JADX INFO: renamed from: A */
    public final int m6662A(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            C0933v1.m7860g("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        if (this.f10768c0 == null) {
                            this.f10768c0 = new C0633n7(this, context);
                        }
                        return this.f10768c0.mo5564g();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return m6678w(context).mo5564g();
                }
            }
            return i;
        }
        return -1;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m6663B() {
        o40 o40Var;
        mr2 mr2Var;
        boolean z = this.f10758S;
        this.f10758S = false;
        C0715p7 c0715p7M6679x = m6679x(0);
        if (!c0715p7M6679x.f10192m) {
            AbstractC0861t3 abstractC0861t3 = this.f10788z;
            if (abstractC0861t3 != null) {
                abstractC0861t3.mo4115a();
                return true;
            }
            m6680y();
            v13 v13Var = this.f10782t;
            if (v13Var == null || (o40Var = v13Var.f13092e) == null || (mr2Var = ((rr2) o40Var).f11647a.f563R) == null || mr2Var.f7997b == null) {
                return false;
            }
            mr2 mr2Var2 = ((rr2) o40Var).f11647a.f563R;
            hl1 hl1Var = mr2Var2 == null ? null : mr2Var2.f7997b;
            if (hl1Var != null) {
                hl1Var.collapseActionView();
            }
        } else if (!z) {
            m6673q(c0715p7M6679x, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0176, code lost:
    
        if (r2.f12352f.getCount() > 0) goto L88;
     */
    /* JADX INFO: renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6664C(C0715p7 c0715p7, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = c0715p7.f10192m;
        int i2 = c0715p7.f10180a;
        if (z || this.f10761V) {
            return;
        }
        Context context = this.f10779q;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f10780r.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, c0715p7.f10187h)) {
            m6673q(c0715p7, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && m6666E(c0715p7, keyEvent)) {
            C0670o7 c0670o7 = c0715p7.f10184e;
            if (c0670o7 != null && !c0715p7.f10193n) {
                View view = c0715p7.f10186g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                }
                c0715p7.f10191l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = c0715p7.f10182c;
                layoutParams2.windowAnimations = c0715p7.f10183d;
                windowManager.addView(c0715p7.f10184e, layoutParams2);
                c0715p7.f10192m = true;
                if (i2 == 0) {
                    m6668G();
                }
            }
            if (c0670o7 == null) {
                m6680y();
                v13 v13Var = this.f10782t;
                Context contextM7868b = v13Var != null ? v13Var.m7868b() : null;
                if (contextM7868b != null) {
                    context = contextM7868b;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(context.getTheme());
                themeNewTheme.resolveAttribute(com.aadil.virtual.R.attr.actionBarPopupTheme, typedValue, true);
                int i3 = typedValue.resourceId;
                if (i3 != 0) {
                    themeNewTheme.applyStyle(i3, true);
                }
                themeNewTheme.resolveAttribute(com.aadil.virtual.R.attr.panelMenuListTheme, typedValue, true);
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    themeNewTheme.applyStyle(i4, true);
                } else {
                    themeNewTheme.applyStyle(com.aadil.virtual.R.style.Theme_AppCompat_CompactMenu, true);
                }
                C0622mx c0622mx = new C0622mx(context, 0);
                c0622mx.getTheme().setTo(themeNewTheme);
                c0715p7.f10189j = c0622mx;
                TypedArray typedArrayObtainStyledAttributes = c0622mx.obtainStyledAttributes(k32.f6514j);
                c0715p7.f10181b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
                c0715p7.f10183d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                c0715p7.f10184e = new C0670o7(this, c0715p7.f10189j);
                c0715p7.f10182c = 81;
            } else if (c0715p7.f10193n && c0670o7.getChildCount() > 0) {
                c0715p7.f10184e.removeAllViews();
            }
            View view2 = c0715p7.f10186g;
            if (view2 == null) {
                if (c0715p7.f10187h != null) {
                    if (this.f10787y == null) {
                        this.f10787y = new ja2(this, 6);
                    }
                    ja2 ja2Var = this.f10787y;
                    if (c0715p7.f10188i == null) {
                        td1 td1Var = new td1(c0715p7.f10189j);
                        c0715p7.f10188i = td1Var;
                        td1Var.f12351e = ja2Var;
                        el1 el1Var = c0715p7.f10187h;
                        el1Var.m2757b(td1Var, el1Var.f3549a);
                    }
                    td1 td1Var2 = c0715p7.f10188i;
                    C0670o7 c0670o8 = c0715p7.f10184e;
                    if (td1Var2.f12350d == null) {
                        td1Var2.f12350d = (ExpandedMenuView) td1Var2.f12348b.inflate(com.aadil.virtual.R.layout.abc_expanded_menu_layout, (ViewGroup) c0670o8, false);
                        if (td1Var2.f12352f == null) {
                            td1Var2.f12352f = new sd1(td1Var2);
                        }
                        td1Var2.f12350d.setAdapter((ListAdapter) td1Var2.f12352f);
                        td1Var2.f12350d.setOnItemClickListener(td1Var2);
                    }
                    ExpandedMenuView expandedMenuView = td1Var2.f12350d;
                    c0715p7.f10185f = expandedMenuView;
                    if (expandedMenuView != null) {
                    }
                }
                c0715p7.f10193n = true;
                return;
            }
            c0715p7.f10185f = view2;
            if (c0715p7.f10185f != null) {
                if (c0715p7.f10186g == null) {
                    td1 td1Var3 = c0715p7.f10188i;
                    if (td1Var3.f12352f == null) {
                        td1Var3.f12352f = new sd1(td1Var3);
                    }
                }
                ViewGroup.LayoutParams layoutParams3 = c0715p7.f10185f.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                }
                c0715p7.f10184e.setBackgroundResource(c0715p7.f10181b);
                ViewParent parent = c0715p7.f10185f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(c0715p7.f10185f);
                }
                c0715p7.f10184e.addView(c0715p7.f10185f, layoutParams3);
                if (!c0715p7.f10185f.hasFocus()) {
                    c0715p7.f10185f.requestFocus();
                }
            }
            c0715p7.f10193n = true;
            return;
            i = -2;
            c0715p7.f10191l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = c0715p7.f10182c;
            layoutParams4.windowAnimations = c0715p7.f10183d;
            windowManager.addView(c0715p7.f10184e, layoutParams4);
            c0715p7.f10192m = true;
            if (i2 == 0) {
                m6668G();
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final boolean m6665D(C0715p7 c0715p7, int i, KeyEvent keyEvent) {
        el1 el1Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c0715p7.f10190k || m6666E(c0715p7, keyEvent)) && (el1Var = c0715p7.f10187h) != null) {
            return el1Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:79:0x010d  */
    /* JADX INFO: renamed from: E */
    public final boolean m6666E(C0715p7 c0715p7, KeyEvent keyEvent) {
        el1 el1Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        Resources.Theme themeNewTheme;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.f10761V) {
            boolean z = c0715p7.f10190k;
            int i = c0715p7.f10180a;
            if (z) {
                return true;
            }
            C0715p7 c0715p8 = this.f10757R;
            if (c0715p8 != null && c0715p8 != c0715p7) {
                m6673q(c0715p8, false);
            }
            Window.Callback callback = this.f10780r.getCallback();
            if (callback != null) {
                c0715p7.f10186g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.f10785w) != null) {
                actionBarOverlayLayout4.m332j();
                ((rr2) actionBarOverlayLayout4.f505e).f11658l = true;
            }
            if (c0715p7.f10186g == null) {
                el1 el1Var2 = c0715p7.f10187h;
                if (el1Var2 == null || c0715p7.f10194o) {
                    if (el1Var2 == null) {
                        Context context = this.f10779q;
                        if ((i == 0 || i == 108) && this.f10785w != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.aadil.virtual.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.aadil.virtual.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.aadil.virtual.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                C0622mx c0622mx = new C0622mx(context, 0);
                                c0622mx.getTheme().setTo(themeNewTheme);
                                context = c0622mx;
                            }
                        }
                        el1 el1Var3 = new el1(context);
                        el1Var3.f3553e = this;
                        el1 el1Var4 = c0715p7.f10187h;
                        if (el1Var3 != el1Var4) {
                            if (el1Var4 != null) {
                                el1Var4.m2773r(c0715p7.f10188i);
                            }
                            c0715p7.f10187h = el1Var3;
                            td1 td1Var = c0715p7.f10188i;
                            if (td1Var != null) {
                                el1Var3.m2757b(td1Var, el1Var3.f3549a);
                            }
                        }
                        if (c0715p7.f10187h != null) {
                            if (z2 && (actionBarOverlayLayout2 = this.f10785w) != null) {
                                if (this.f10786x == null) {
                                    this.f10786x = new w73(this);
                                }
                                actionBarOverlayLayout2.m333l(c0715p7.f10187h, this.f10786x);
                            }
                            c0715p7.f10187h.m2778w();
                            if (callback.onCreatePanelMenu(i, c0715p7.f10187h)) {
                                c0715p7.f10194o = false;
                            } else {
                                el1Var = c0715p7.f10187h;
                                if (el1Var != null) {
                                    if (el1Var != null) {
                                        el1Var.m2773r(c0715p7.f10188i);
                                    }
                                    c0715p7.f10187h = null;
                                }
                                if (z2 && (actionBarOverlayLayout = this.f10785w) != null) {
                                    actionBarOverlayLayout.m333l(null, this.f10786x);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            if (this.f10786x == null) {
                                this.f10786x = new w73(this);
                            }
                            actionBarOverlayLayout2.m333l(c0715p7.f10187h, this.f10786x);
                        }
                        c0715p7.f10187h.m2778w();
                        if (callback.onCreatePanelMenu(i, c0715p7.f10187h)) {
                            el1Var = c0715p7.f10187h;
                            if (el1Var != null) {
                                if (el1Var != null) {
                                    el1Var.m2773r(c0715p7.f10188i);
                                }
                                c0715p7.f10187h = null;
                            }
                            if (z2) {
                                actionBarOverlayLayout.m333l(null, this.f10786x);
                            }
                        } else {
                            c0715p7.f10194o = false;
                        }
                    }
                }
                c0715p7.f10187h.m2778w();
                Bundle bundle = c0715p7.f10195p;
                if (bundle != null) {
                    c0715p7.f10187h.m2774s(bundle);
                    c0715p7.f10195p = null;
                }
                if (!callback.onPreparePanel(0, c0715p7.f10186g, c0715p7.f10187h)) {
                    if (z2 && (actionBarOverlayLayout3 = this.f10785w) != null) {
                        actionBarOverlayLayout3.m333l(null, this.f10786x);
                    }
                    c0715p7.f10187h.m2777v();
                    return false;
                }
                c0715p7.f10187h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                c0715p7.f10187h.m2777v();
            }
            c0715p7.f10190k = true;
            c0715p7.f10191l = false;
            this.f10757R = c0715p7;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public final void m6667F() {
        if (this.f10745F) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000b  */
    /* JADX INFO: renamed from: G */
    public final void m6668G() {
        boolean z;
        C0559l7 c0559l7;
        if (Build.VERSION.SDK_INT >= 33) {
            if (this.f10776k0 == null) {
                z = false;
            } else {
                z = true;
                if (!m6679x(0).f10192m && this.f10788z == null) {
                    z = false;
                }
            }
            if (z && this.f10777l0 == null) {
                OnBackInvokedDispatcher onBackInvokedDispatcher = this.f10776k0;
                C0559l7 c0559l8 = new C0559l7(this, 0);
                AbstractC0261d2.m2170l(onBackInvokedDispatcher).registerOnBackInvokedCallback(1000000, c0559l8);
                this.f10777l0 = c0559l8;
                return;
            }
            if (z || (c0559l7 = this.f10777l0) == null) {
                return;
            }
            AbstractC0261d2.m2170l(this.f10776k0).unregisterOnBackInvokedCallback(AbstractC0261d2.m2165g(c0559l7));
            this.f10777l0 = null;
        }
    }

    @Override // p000.AbstractC0450i7
    /* JADX INFO: renamed from: b */
    public final void mo3979b() {
        String strM1252q;
        this.f10759T = true;
        m6669l(false, true);
        m6677v();
        Object obj = this.f10778p;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strM1252q = by0.m1252q(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strM1252q = null;
            }
            if (strM1252q != null) {
                v13 v13Var = this.f10782t;
                if (v13Var == null) {
                    this.f10772g0 = true;
                } else {
                    v13Var.m7870d(true);
                }
            }
            synchronized (AbstractC0450i7.f5405n) {
                AbstractC0450i7.m3978d(this);
                AbstractC0450i7.f5404m.add(new WeakReference(this));
            }
        }
        this.f10762W = new Configuration(this.f10779q.getResources().getConfiguration());
        this.f10760U = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // p000.AbstractC0450i7
    /* JADX INFO: renamed from: c */
    public final void mo3980c() {
        if (this.f10778p instanceof Activity) {
            synchronized (AbstractC0450i7.f5405n) {
                AbstractC0450i7.m3978d(this);
            }
        }
        if (this.f10769d0) {
            this.f10780r.getDecorView().removeCallbacks(this.f10771f0);
        }
        this.f10761V = true;
        if (this.f10763X != -100) {
            Object obj = this.f10778p;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f10737m0.put(this.f10778p.getClass().getName(), Integer.valueOf(this.f10763X));
            } else {
                f10737m0.remove(this.f10778p.getClass().getName());
            }
        } else {
            f10737m0.remove(this.f10778p.getClass().getName());
        }
        C0633n7 c0633n7 = this.f10767b0;
        if (c0633n7 != null) {
            c0633n7.m6620d();
        }
        C0633n7 c0633n8 = this.f10768c0;
        if (c0633n8 != null) {
            c0633n8.m6620d();
        }
    }

    @Override // p000.AbstractC0450i7
    /* JADX INFO: renamed from: e */
    public final boolean mo3981e(int i) {
        if (i == 8) {
            i = 108;
        } else if (i == 9) {
            i = 109;
        }
        if (this.f10754O && i == 108) {
            return false;
        }
        if (this.f10750K && i == 1) {
            this.f10750K = false;
        }
        if (i == 1) {
            m6667F();
            this.f10754O = true;
            return true;
        }
        if (i == 2) {
            m6667F();
            this.f10748I = true;
            return true;
        }
        if (i == 5) {
            m6667F();
            this.f10749J = true;
            return true;
        }
        if (i == 10) {
            m6667F();
            this.f10752M = true;
            return true;
        }
        if (i == 108) {
            m6667F();
            this.f10750K = true;
            return true;
        }
        if (i != 109) {
            return this.f10780r.requestFeature(i);
        }
        m6667F();
        this.f10751L = true;
        return true;
    }

    @Override // p000.AbstractC0450i7
    /* JADX INFO: renamed from: f */
    public final void mo3982f(int i) {
        m6676u();
        ViewGroup viewGroup = (ViewGroup) this.f10746G.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f10779q).inflate(i, viewGroup);
        this.f10781s.m5264a(this.f10780r.getCallback());
    }

    @Override // p000.AbstractC0450i7
    /* JADX INFO: renamed from: g */
    public final void mo3983g(View view) {
        m6676u();
        ViewGroup viewGroup = (ViewGroup) this.f10746G.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f10781s.m5264a(this.f10780r.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // p000.cl1
    /* JADX INFO: renamed from: h */
    public final boolean mo1444h(el1 el1Var, MenuItem menuItem) {
        C0715p7 c0715p7;
        Window.Callback callback = this.f10780r.getCallback();
        if (callback != null && !this.f10761V) {
            el1 el1VarMo2766k = el1Var.mo2766k();
            C0715p7[] c0715p7Arr = this.f10756Q;
            int length = c0715p7Arr != null ? c0715p7Arr.length : 0;
            for (int i = 0; i < length; i++) {
                c0715p7 = c0715p7Arr[i];
                if (c0715p7 != null && c0715p7.f10187h == el1VarMo2766k) {
                    if (c0715p7 != null) {
                        return callback.onMenuItemSelected(c0715p7.f10180a, menuItem);
                    }
                }
            }
            c0715p7 = null;
            if (c0715p7 != null) {
                return callback.onMenuItemSelected(c0715p7.f10180a, menuItem);
            }
        }
        return false;
    }

    @Override // p000.AbstractC0450i7
    /* JADX INFO: renamed from: i */
    public final void mo3984i(View view, ViewGroup.LayoutParams layoutParams) {
        m6676u();
        ViewGroup viewGroup = (ViewGroup) this.f10746G.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f10781s.m5264a(this.f10780r.getCallback());
    }

    @Override // p000.AbstractC0450i7
    /* JADX INFO: renamed from: j */
    public final void mo3985j(CharSequence charSequence) {
        this.f10784v = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f10785w;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        v13 v13Var = this.f10782t;
        if (v13Var == null) {
            TextView textView = this.f10747H;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        rr2 rr2Var = (rr2) v13Var.f13092e;
        if (rr2Var.f11653g) {
            return;
        }
        Toolbar toolbar = rr2Var.f11647a;
        rr2Var.f11654h = charSequence;
        if ((rr2Var.f11648b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (rr2Var.f11653g) {
                fz2.m3214n(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.m6400h() != false) goto L20;
     */
    @Override // p000.cl1
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo1445k(el1 el1Var) {
        ActionMenuView actionMenuView;
        C0711p3 c0711p3;
        C0711p3 c0711p4;
        C0711p3 c0711p5;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f10785w;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.m332j();
            Toolbar toolbar = ((rr2) actionBarOverlayLayout.f505e).f11647a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f569a) != null && actionMenuView.f530y) {
                if (ViewConfiguration.get(this.f10779q).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.f10785w;
                    actionBarOverlayLayout2.m332j();
                    ActionMenuView actionMenuView2 = ((rr2) actionBarOverlayLayout2.f505e).f11647a.f569a;
                    if (actionMenuView2 != null) {
                        C0711p3 c0711p6 = actionMenuView2.f531z;
                        if (c0711p6 != null) {
                            if (c0711p6.f10099B == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f10780r.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = this.f10785w;
                actionBarOverlayLayout3.m332j();
                ActionMenuView actionMenuView3 = ((rr2) actionBarOverlayLayout3.f505e).f11647a.f569a;
                if (actionMenuView3 != null && (c0711p4 = actionMenuView3.f531z) != null && c0711p4.m6400h()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.f10785w;
                    actionBarOverlayLayout4.m332j();
                    ActionMenuView actionMenuView4 = ((rr2) actionBarOverlayLayout4.f505e).f11647a.f569a;
                    if (actionMenuView4 != null && (c0711p5 = actionMenuView4.f531z) != null) {
                        c0711p5.m6399c();
                    }
                    if (this.f10761V) {
                        return;
                    }
                    callback.onPanelClosed(108, m6679x(0).f10187h);
                    return;
                }
                if (callback == null || this.f10761V) {
                    return;
                }
                if (this.f10769d0 && (1 & this.f10770e0) != 0) {
                    View decorView = this.f10780r.getDecorView();
                    RunnableC0485j7 runnableC0485j7 = this.f10771f0;
                    decorView.removeCallbacks(runnableC0485j7);
                    runnableC0485j7.run();
                }
                C0715p7 c0715p7M6679x = m6679x(0);
                el1 el1Var2 = c0715p7M6679x.f10187h;
                if (el1Var2 == null || c0715p7M6679x.f10194o || !callback.onPreparePanel(0, c0715p7M6679x.f10186g, el1Var2)) {
                    return;
                }
                callback.onMenuOpened(108, c0715p7M6679x.f10187h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.f10785w;
                actionBarOverlayLayout5.m332j();
                ActionMenuView actionMenuView5 = ((rr2) actionBarOverlayLayout5.f505e).f11647a.f569a;
                if (actionMenuView5 == null || (c0711p3 = actionMenuView5.f531z) == null) {
                    return;
                }
                c0711p3.m6401n();
                return;
            }
        }
        C0715p7 c0715p7M6679x2 = m6679x(0);
        c0715p7M6679x2.f10193n = true;
        m6673q(c0715p7M6679x2, false);
        m6664C(c0715p7M6679x2, null);
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0107  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final boolean m6669l(boolean z, boolean z2) {
        int i;
        boolean z3;
        Object obj;
        Object obj2;
        if (this.f10761V) {
            return false;
        }
        int i2 = this.f10763X;
        if (i2 == -100) {
            i2 = AbstractC0450i7.f5399b;
        }
        Context context = this.f10779q;
        int iM6662A = m6662A(context, i2);
        int i3 = Build.VERSION.SDK_INT;
        LongSparseArray longSparseArray = null;
        ef1 ef1VarM6660n = i3 < 33 ? m6660n(context) : null;
        if (!z2 && ef1VarM6660n != null) {
            ef1VarM6660n = ef1.m2696a(context.getResources().getConfiguration().getLocales().toLanguageTags());
        }
        Configuration configurationM6661r = m6661r(context, iM6662A, ef1VarM6660n, null, false);
        boolean z4 = this.f10766a0;
        boolean z5 = true;
        z5 = true;
        z5 = true;
        z5 = true;
        z5 = true;
        z5 = true;
        z5 = true;
        Object obj3 = this.f10778p;
        if (z4 || !(obj3 instanceof Activity)) {
            this.f10766a0 = true;
            i = this.f10765Z;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj3.getClass()), i3 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.f10765Z = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    this.f10765Z = 0;
                }
                this.f10766a0 = true;
                i = this.f10765Z;
            }
        }
        Configuration configuration = this.f10762W;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i4 = configuration.uiMode & 48;
        int i5 = configurationM6661r.uiMode & 48;
        ef1 ef1VarM2696a = ef1.m2696a(configuration.getLocales().toLanguageTags());
        ef1 ef1VarM2696a2 = ef1VarM6660n == null ? null : ef1.m2696a(configurationM6661r.getLocales().toLanguageTags());
        int i6 = i4 != i5 ? 512 : 0;
        if (ef1VarM2696a2 != null && !ef1VarM2696a.equals(ef1VarM2696a2)) {
            i6 |= 8196;
        }
        if (((~i) & i6) != 0 && z && this.f10759T && ((f10739o0 || this.f10760U) && (obj3 instanceof Activity))) {
            Activity activity = (Activity) obj3;
            if (activity.isChild()) {
                z3 = false;
            } else {
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 31 && (i6 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationM6661r.getLayoutDirection());
                }
                if (i7 >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new RunnableC0590m1(activity, z5 ? 1 : 0));
                }
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i6 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i6 & i) == i6;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i5;
            if (ef1VarM2696a2 != null) {
                configuration2.setLocales(LocaleList.forLanguageTags(ef1VarM2696a2.f3481a.f3911a.toLanguageTags()));
            }
            resources.updateConfiguration(configuration2, null);
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 26 && i8 < 28) {
                if (!ho3.f5115n) {
                    try {
                        Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                        ho3.f5114m = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException e) {
                        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                    }
                    ho3.f5115n = true;
                }
                Field field = ho3.f5114m;
                if (field != null) {
                    try {
                        obj = field.get(resources);
                    } catch (IllegalAccessException e2) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                        obj = null;
                    }
                    if (obj != null) {
                        if (!ho3.f5109h) {
                            try {
                                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                ho3.f5108g = declaredField2;
                                declaredField2.setAccessible(true);
                            } catch (NoSuchFieldException e3) {
                                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                            }
                            ho3.f5109h = true;
                        }
                        Field field2 = ho3.f5108g;
                        if (field2 != null) {
                            try {
                                obj2 = field2.get(obj);
                            } catch (IllegalAccessException e4) {
                                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                obj2 = null;
                            }
                        } else {
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!ho3.f5111j) {
                                try {
                                    ho3.f5110i = Class.forName("android.content.res.ThemedResourceCache");
                                } catch (ClassNotFoundException e5) {
                                    Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e5);
                                }
                                ho3.f5111j = true;
                            }
                            Class cls = ho3.f5110i;
                            if (cls != null) {
                                if (!ho3.f5113l) {
                                    try {
                                        Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                                        ho3.f5112k = declaredField3;
                                        declaredField3.setAccessible(true);
                                    } catch (NoSuchFieldException e6) {
                                        Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e6);
                                    }
                                    ho3.f5113l = true;
                                }
                                Field field3 = ho3.f5112k;
                                if (field3 != null) {
                                    try {
                                        longSparseArray = (LongSparseArray) field3.get(obj2);
                                    } catch (IllegalAccessException e7) {
                                        Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e7);
                                    }
                                    if (longSparseArray != null) {
                                        longSparseArray.clear();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int i9 = this.f10764Y;
            if (i9 != 0) {
                context.setTheme(i9);
                context.getTheme().applyStyle(this.f10764Y, true);
            }
            if (z6 && (obj3 instanceof Activity)) {
                Activity activity2 = (Activity) obj3;
                if (activity2 instanceof hc1) {
                    if (((hc1) activity2).mo3682i().f6123c.compareTo(wb1.f13810c) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                        this.f10780r.getDecorView().dispatchConfigurationChanged(configuration2);
                    }
                } else if (this.f10760U && !this.f10761V) {
                    activity2.onConfigurationChanged(configuration2);
                    this.f10780r.getDecorView().dispatchConfigurationChanged(configuration2);
                }
            }
        }
        if (ef1VarM2696a2 != null) {
            LocaleList.setDefault(LocaleList.forLanguageTags(ef1.m2696a(context.getResources().getConfiguration().getLocales().toLanguageTags()).f3481a.f3911a.toLanguageTags()));
        }
        if (i2 == 0) {
            m6678w(context).m6624o();
        } else {
            C0633n7 c0633n7 = this.f10767b0;
            if (c0633n7 != null) {
                c0633n7.m6620d();
            }
        }
        C0633n7 c0633n8 = this.f10768c0;
        if (i2 == 3) {
            if (c0633n8 == null) {
                this.f10768c0 = new C0633n7(this, context);
            }
            this.f10768c0.m6624o();
        } else if (c0633n8 != null) {
            c0633n8.m6620d();
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX INFO: renamed from: m */
    public final void m6670m(Window window) {
        Drawable drawableM7662e;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        C0559l7 c0559l7;
        int resourceId;
        if (this.f10780r != null) {
            C0933v1.m7860g("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof WindowCallbackC0596m7) {
            C0933v1.m7860g("AppCompat has already installed itself into the Window");
            return;
        }
        WindowCallbackC0596m7 windowCallbackC0596m7 = new WindowCallbackC0596m7(this, callback);
        this.f10781s = windowCallbackC0596m7;
        window.setCallback(windowCallbackC0596m7);
        Context context = this.f10779q;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, f10738n0);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableM7662e = null;
        } else {
            C0902u7 c0902u7M7646a = C0902u7.m7646a();
            synchronized (c0902u7M7646a) {
                drawableM7662e = c0902u7M7646a.f12683a.m7662e(context, resourceId, true);
            }
        }
        if (drawableM7662e != null) {
            window.setBackgroundDrawable(drawableM7662e);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f10780r = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f10776k0) != null) {
            return;
        }
        Object obj = this.f10778p;
        if (onBackInvokedDispatcher != null && (c0559l7 = this.f10777l0) != null) {
            AbstractC0261d2.m2170l(onBackInvokedDispatcher).unregisterOnBackInvokedCallback(AbstractC0261d2.m2165g(c0559l7));
            this.f10777l0 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f10776k0 = activity.getOnBackInvokedDispatcher();
            } else {
                this.f10776k0 = null;
            }
        } else {
            this.f10776k0 = null;
        }
        m6668G();
    }

    /* JADX INFO: renamed from: o */
    public final void m6671o(int i, C0715p7 c0715p7, el1 el1Var) {
        if (el1Var == null) {
            if (c0715p7 == null && i >= 0) {
                C0715p7[] c0715p7Arr = this.f10756Q;
                if (i < c0715p7Arr.length) {
                    c0715p7 = c0715p7Arr[i];
                }
            }
            if (c0715p7 != null) {
                el1Var = c0715p7.f10187h;
            }
        }
        if ((c0715p7 == null || c0715p7.f10192m) && !this.f10761V) {
            WindowCallbackC0596m7 windowCallbackC0596m7 = this.f10781s;
            Window.Callback callback = this.f10780r.getCallback();
            windowCallbackC0596m7.getClass();
            try {
                windowCallbackC0596m7.f7645d = true;
                callback.onPanelClosed(i, el1Var);
            } finally {
                windowCallbackC0596m7.f7645d = false;
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View c0303e8;
        View view2 = null;
        if (this.f10775j0 == null) {
            int[] iArr = k32.f6514j;
            Context context2 = this.f10779q;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f10775j0 = new C0452i9();
            } else {
                try {
                    this.f10775j0 = (C0452i9) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.f10775j0 = new C0452i9();
                }
            }
        }
        C0452i9 c0452i9 = this.f10775j0;
        c0452i9.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, k32.f6529y, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        typedArrayObtainStyledAttributes2.recycle();
        Context c0622mx = (resourceId == 0 || ((context instanceof C0622mx) && ((C0622mx) context).f8081a == resourceId)) ? context : new C0622mx(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                c0303e8 = new C0303e8(c0622mx, attributeSet);
                break;
            case 1:
                c0303e8 = new C0266d7(c0622mx, attributeSet);
                break;
            case 2:
                c0303e8 = new C0009a8(c0622mx, attributeSet);
                break;
            case 3:
                c0303e8 = c0452i9.mo1646e(c0622mx, attributeSet);
                break;
            case 4:
                c0303e8 = new C1050y7(c0622mx, attributeSet, com.aadil.virtual.R.attr.imageButtonStyle);
                break;
            case 5:
                c0303e8 = new C0340f8(c0622mx, attributeSet);
                break;
            case 6:
                c0303e8 = new C0754q8(c0622mx, attributeSet);
                break;
            case 7:
                c0303e8 = c0452i9.mo1645d(c0622mx, attributeSet);
                break;
            case 8:
                c0303e8 = new C0378g9(c0622mx, attributeSet);
                break;
            case 9:
                c0303e8 = new C1087z7(c0622mx, attributeSet, 0);
                break;
            case 10:
                c0303e8 = c0452i9.mo1642a(c0622mx, attributeSet);
                break;
            case 11:
                c0303e8 = c0452i9.mo1644c(c0622mx, attributeSet);
                break;
            case 12:
                c0303e8 = new C0976w7(c0622mx, attributeSet, com.aadil.virtual.R.attr.editTextStyle);
                break;
            case 13:
                c0303e8 = c0452i9.mo1643b(c0622mx, attributeSet);
                break;
            default:
                c0303e8 = null;
                break;
        }
        if (c0303e8 == null && context != c0622mx) {
            Object[] objArr = c0452i9.f5428a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = c0622mx;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i = 0;
                    while (true) {
                        String[] strArr = C0452i9.f5426g;
                        if (i < 3) {
                            View viewM3993f = c0452i9.m3993f(c0622mx, str, strArr[i]);
                            if (viewM3993f != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewM3993f;
                            } else {
                                i++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewM3993f2 = c0452i9.m3993f(c0622mx, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewM3993f2;
                }
            } catch (Exception unused2) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th) {
                objArr[0] = null;
                objArr[1] = null;
                throw th;
            }
            c0303e8 = view2;
        }
        if (c0303e8 != null) {
            Context context3 = c0303e8.getContext();
            if ((context3 instanceof ContextWrapper) && c0303e8.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, C0452i9.f5422c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    c0303e8.setOnClickListener(new ViewOnClickListenerC0415h9(c0303e8, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = c0622mx.obtainStyledAttributes(attributeSet, C0452i9.f5423d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = fz2.f4305a;
                    new ty2(com.aadil.virtual.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).m623H(c0303e8, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = c0622mx.obtainStyledAttributes(attributeSet, C0452i9.f5424e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    fz2.m3214n(c0303e8, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = c0622mx.obtainStyledAttributes(attributeSet, C0452i9.f5425f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z2 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = fz2.f4305a;
                    new ty2(com.aadil.virtual.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).m623H(c0303e8, Boolean.valueOf(z2));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return c0303e8;
    }

    /* JADX INFO: renamed from: p */
    public final void m6672p(el1 el1Var) {
        C0711p3 c0711p3;
        if (this.f10755P) {
            return;
        }
        this.f10755P = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f10785w;
        actionBarOverlayLayout.m332j();
        ActionMenuView actionMenuView = ((rr2) actionBarOverlayLayout.f505e).f11647a.f569a;
        if (actionMenuView != null && (c0711p3 = actionMenuView.f531z) != null) {
            c0711p3.m6399c();
            C0518k3 c0518k3 = c0711p3.f10098A;
            if (c0518k3 != null && c0518k3.m6215b()) {
                c0518k3.f9844i.dismiss();
            }
        }
        Window.Callback callback = this.f10780r.getCallback();
        if (callback != null && !this.f10761V) {
            callback.onPanelClosed(108, el1Var);
        }
        this.f10755P = false;
    }

    /* JADX INFO: renamed from: q */
    public final void m6673q(C0715p7 c0715p7, boolean z) {
        C0670o7 c0670o7;
        ActionBarOverlayLayout actionBarOverlayLayout;
        C0711p3 c0711p3;
        if (z && c0715p7.f10180a == 0 && (actionBarOverlayLayout = this.f10785w) != null) {
            actionBarOverlayLayout.m332j();
            ActionMenuView actionMenuView = ((rr2) actionBarOverlayLayout.f505e).f11647a.f569a;
            if (actionMenuView != null && (c0711p3 = actionMenuView.f531z) != null && c0711p3.m6400h()) {
                m6672p(c0715p7.f10187h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f10779q.getSystemService("window");
        if (windowManager != null && c0715p7.f10192m && (c0670o7 = c0715p7.f10184e) != null) {
            windowManager.removeView(c0670o7);
            if (z) {
                m6671o(c0715p7.f10180a, c0715p7, null);
            }
        }
        c0715p7.f10190k = false;
        c0715p7.f10191l = false;
        c0715p7.f10192m = false;
        c0715p7.f10185f = null;
        c0715p7.f10193n = true;
        if (this.f10757R == c0715p7) {
            this.f10757R = null;
        }
        if (c0715p7.f10180a == 0) {
            m6668G();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0146 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x0101  */
    /* JADX WARN: Code duplicated, block: B:91:0x011b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0125  */
    /* JADX WARN: Code duplicated, block: B:97:0x0133  */
    /* JADX WARN: Code duplicated, block: B:99:0x0137  */
    /* JADX INFO: renamed from: s */
    public final boolean m6674s(KeyEvent keyEvent) {
        View decorView;
        int keyCode;
        C0715p7 c0715p7M6679x;
        ActionBarOverlayLayout actionBarOverlayLayout;
        Context context;
        boolean z;
        boolean z2;
        boolean zM6666E;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        C0711p3 c0711p3;
        C0711p3 c0711p4;
        C0711p3 c0711p5;
        C0715p7 c0715p7M6679x2;
        Object obj = this.f10778p;
        if ((!(obj instanceof oa1) && !(obj instanceof AbstractDialogC0827s7)) || (decorView = this.f10780r.getDecorView()) == null || !k61.m4672f(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                WindowCallbackC0596m7 windowCallbackC0596m7 = this.f10781s;
                Window.Callback callback = this.f10780r.getCallback();
                windowCallbackC0596m7.getClass();
                try {
                    windowCallbackC0596m7.f7644c = true;
                    boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                    windowCallbackC0596m7.f7644c = false;
                    if (!zDispatchKeyEvent) {
                        keyCode = keyEvent.getKeyCode();
                        if (keyEvent.getAction() == 0) {
                            if (keyCode != 4) {
                                this.f10758S = (keyEvent.getFlags() & 128) != 0;
                                return false;
                            }
                            if (keyCode == 82) {
                                if (keyEvent.getRepeatCount() == 0) {
                                    c0715p7M6679x2 = m6679x(0);
                                    if (!c0715p7M6679x2.f10192m) {
                                        m6666E(c0715p7M6679x2, keyEvent);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (keyCode != 4) {
                            if (keyCode == 82) {
                                if (this.f10788z == null) {
                                    c0715p7M6679x = m6679x(0);
                                    actionBarOverlayLayout = this.f10785w;
                                    context = this.f10779q;
                                    if (actionBarOverlayLayout != null) {
                                        actionBarOverlayLayout.m332j();
                                        toolbar = ((rr2) actionBarOverlayLayout.f505e).f11647a;
                                        if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.f569a) == null || !actionMenuView.f530y || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                            z = c0715p7M6679x.f10192m;
                                            if (!z || c0715p7M6679x.f10191l) {
                                                m6673q(c0715p7M6679x, true);
                                                z2 = z;
                                            } else {
                                                if (c0715p7M6679x.f10190k) {
                                                    if (c0715p7M6679x.f10194o) {
                                                        c0715p7M6679x.f10190k = false;
                                                        zM6666E = m6666E(c0715p7M6679x, keyEvent);
                                                    } else {
                                                        zM6666E = true;
                                                    }
                                                    if (zM6666E) {
                                                        m6664C(c0715p7M6679x, keyEvent);
                                                        z2 = true;
                                                    }
                                                }
                                                z2 = false;
                                            }
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f10785w;
                                            actionBarOverlayLayout2.m332j();
                                            ActionMenuView actionMenuView2 = ((rr2) actionBarOverlayLayout2.f505e).f11647a.f569a;
                                            if (actionMenuView2 == null || (c0711p4 = actionMenuView2.f531z) == null || !c0711p4.m6400h()) {
                                                if (!this.f10761V && m6666E(c0715p7M6679x, keyEvent)) {
                                                    ActionBarOverlayLayout actionBarOverlayLayout3 = this.f10785w;
                                                    actionBarOverlayLayout3.m332j();
                                                    ActionMenuView actionMenuView3 = ((rr2) actionBarOverlayLayout3.f505e).f11647a.f569a;
                                                    if (actionMenuView3 != null && (c0711p3 = actionMenuView3.f531z) != null && c0711p3.m6401n()) {
                                                        z2 = true;
                                                    }
                                                }
                                                z2 = false;
                                            } else {
                                                ActionBarOverlayLayout actionBarOverlayLayout4 = this.f10785w;
                                                actionBarOverlayLayout4.m332j();
                                                ActionMenuView actionMenuView4 = ((rr2) actionBarOverlayLayout4.f505e).f11647a.f569a;
                                                if (actionMenuView4 == null || (c0711p5 = actionMenuView4.f531z) == null || !c0711p5.m6399c()) {
                                                    z2 = false;
                                                } else {
                                                    z2 = true;
                                                }
                                            }
                                        }
                                    } else {
                                        z = c0715p7M6679x.f10192m;
                                        if (z) {
                                        }
                                        m6673q(c0715p7M6679x, true);
                                        z2 = z;
                                    }
                                    if (z2) {
                                        audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                        if (audioManager != null) {
                                            audioManager.playSoundEffect(0);
                                            return true;
                                        }
                                        Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (m6663B()) {
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    windowCallbackC0596m7.f7644c = false;
                    throw th;
                }
            } else {
                keyCode = keyEvent.getKeyCode();
                if (keyEvent.getAction() == 0) {
                    if (keyCode != 4) {
                        this.f10758S = (keyEvent.getFlags() & 128) != 0;
                        return false;
                    }
                    if (keyCode == 82) {
                        if (keyEvent.getRepeatCount() == 0) {
                            c0715p7M6679x2 = m6679x(0);
                            if (!c0715p7M6679x2.f10192m) {
                                m6666E(c0715p7M6679x2, keyEvent);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (keyCode != 4) {
                    if (keyCode == 82) {
                        if (this.f10788z == null) {
                            c0715p7M6679x = m6679x(0);
                            actionBarOverlayLayout = this.f10785w;
                            context = this.f10779q;
                            if (actionBarOverlayLayout != null) {
                                actionBarOverlayLayout.m332j();
                                toolbar = ((rr2) actionBarOverlayLayout.f505e).f11647a;
                                if (toolbar.getVisibility() == 0) {
                                    z = c0715p7M6679x.f10192m;
                                    if (z) {
                                    }
                                    m6673q(c0715p7M6679x, true);
                                    z2 = z;
                                } else {
                                    z = c0715p7M6679x.f10192m;
                                    if (z) {
                                    }
                                    m6673q(c0715p7M6679x, true);
                                    z2 = z;
                                }
                            } else {
                                z = c0715p7M6679x.f10192m;
                                if (z) {
                                }
                                m6673q(c0715p7M6679x, true);
                                z2 = z;
                            }
                            if (z2) {
                                audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                if (audioManager != null) {
                                    audioManager.playSoundEffect(0);
                                    return true;
                                }
                                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (m6663B()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final void m6675t(int i) {
        C0715p7 c0715p7M6679x = m6679x(i);
        if (c0715p7M6679x.f10187h != null) {
            Bundle bundle = new Bundle();
            c0715p7M6679x.f10187h.m2775t(bundle);
            if (bundle.size() > 0) {
                c0715p7M6679x.f10195p = bundle;
            }
            c0715p7M6679x.f10187h.m2778w();
            c0715p7M6679x.f10187h.clear();
        }
        c0715p7M6679x.f10194o = true;
        c0715p7M6679x.f10193n = true;
        if ((i == 108 || i == 0) && this.f10785w != null) {
            C0715p7 c0715p7M6679x2 = m6679x(0);
            c0715p7M6679x2.f10190k = false;
            m6666E(c0715p7M6679x2, null);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m6676u() {
        ViewGroup viewGroup;
        if (this.f10745F) {
            return;
        }
        Context context = this.f10779q;
        int[] iArr = k32.f6514j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            C0933v1.m7860g("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            mo3981e(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            mo3981e(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            mo3981e(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            mo3981e(10);
        }
        this.f10753N = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        m6677v();
        this.f10780r.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = 5;
        if (this.f10754O) {
            viewGroup = this.f10752M ? (ViewGroup) layoutInflaterFrom.inflate(com.aadil.virtual.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.aadil.virtual.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f10753N) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.aadil.virtual.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f10751L = false;
            this.f10750K = false;
        } else if (this.f10750K) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.aadil.virtual.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C0622mx(context, typedValue.resourceId) : context).inflate(com.aadil.virtual.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(com.aadil.virtual.R.id.decor_content_parent);
            this.f10785w = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f10780r.getCallback());
            if (this.f10751L) {
                this.f10785w.m331i(109);
            }
            if (this.f10748I) {
                this.f10785w.m331i(2);
            }
            if (this.f10749J) {
                this.f10785w.m331i(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f10750K + ", windowActionBarOverlay: " + this.f10751L + ", android:windowIsFloating: " + this.f10753N + ", windowActionModeOverlay: " + this.f10752M + ", windowNoTitle: " + this.f10754O + " }");
        }
        C0777qv c0777qv = new C0777qv(this, 6);
        WeakHashMap weakHashMap = fz2.f4305a;
        xy2.m8701c(viewGroup, c0777qv);
        if (this.f10785w == null) {
            this.f10747H = (TextView) viewGroup.findViewById(com.aadil.virtual.R.id.title);
        }
        boolean z = m03.f7574a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.aadil.virtual.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f10780r.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f10780r.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new my0(this, i));
        this.f10746G = viewGroup;
        Object obj = this.f10778p;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f10784v;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f10785w;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                v13 v13Var = this.f10782t;
                if (v13Var != null) {
                    rr2 rr2Var = (rr2) v13Var.f13092e;
                    if (!rr2Var.f11653g) {
                        Toolbar toolbar = rr2Var.f11647a;
                        rr2Var.f11654h = title;
                        if ((rr2Var.f11648b & 8) != 0) {
                            toolbar.setTitle(title);
                            if (rr2Var.f11653g) {
                                fz2.m3214n(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.f10747H;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f10746G.findViewById(R.id.content);
        View decorView = this.f10780r.getDecorView();
        contentFrameLayout2.f541m.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f10745F = true;
        C0715p7 c0715p7M6679x = m6679x(0);
        if (this.f10761V || c0715p7M6679x.f10187h != null) {
            return;
        }
        m6681z(108);
    }

    /* JADX INFO: renamed from: v */
    public final void m6677v() {
        if (this.f10780r == null) {
            Object obj = this.f10778p;
            if (obj instanceof Activity) {
                m6670m(((Activity) obj).getWindow());
            }
        }
        if (this.f10780r != null) {
            return;
        }
        C0933v1.m7860g("We have not been given a Window");
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC0746q1 m6678w(Context context) {
        if (this.f10767b0 == null) {
            if (s31.f11799e == null) {
                Context applicationContext = context.getApplicationContext();
                s31.f11799e = new s31(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f10767b0 = new C0633n7(this, s31.f11799e);
        }
        return this.f10767b0;
    }

    /* JADX INFO: renamed from: x */
    public final C0715p7 m6679x(int i) {
        C0715p7[] c0715p7Arr = this.f10756Q;
        if (c0715p7Arr == null || c0715p7Arr.length <= i) {
            C0715p7[] c0715p7Arr2 = new C0715p7[i + 1];
            if (c0715p7Arr != null) {
                System.arraycopy(c0715p7Arr, 0, c0715p7Arr2, 0, c0715p7Arr.length);
            }
            this.f10756Q = c0715p7Arr2;
            c0715p7Arr = c0715p7Arr2;
        }
        C0715p7 c0715p7 = c0715p7Arr[i];
        if (c0715p7 != null) {
            return c0715p7;
        }
        C0715p7 c0715p8 = new C0715p7();
        c0715p8.f10180a = i;
        c0715p8.f10193n = false;
        c0715p7Arr[i] = c0715p8;
        return c0715p8;
    }

    /* JADX INFO: renamed from: y */
    public final void m6680y() {
        m6676u();
        if (this.f10750K && this.f10782t == null) {
            Object obj = this.f10778p;
            if (obj instanceof Activity) {
                this.f10782t = new v13((Activity) obj, this.f10751L);
            } else if (obj instanceof Dialog) {
                this.f10782t = new v13((Dialog) obj);
            }
            v13 v13Var = this.f10782t;
            if (v13Var != null) {
                v13Var.m7870d(this.f10772g0);
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m6681z(int i) {
        this.f10770e0 = (1 << i) | this.f10770e0;
        if (this.f10769d0) {
            return;
        }
        View decorView = this.f10780r.getDecorView();
        WeakHashMap weakHashMap = fz2.f4305a;
        decorView.postOnAnimation(this.f10771f0);
        this.f10769d0 = true;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

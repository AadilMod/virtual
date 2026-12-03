package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.aadil.virtual.R;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: renamed from: vm */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC0954vm extends ml1 implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: B */
    public boolean f13420B;

    /* JADX INFO: renamed from: C */
    public rl1 f13421C;

    /* JADX INFO: renamed from: D */
    public ViewTreeObserver f13422D;

    /* JADX INFO: renamed from: E */
    public PopupWindow.OnDismissListener f13423E;

    /* JADX INFO: renamed from: F */
    public boolean f13424F;

    /* JADX INFO: renamed from: b */
    public final Context f13425b;

    /* JADX INFO: renamed from: c */
    public final int f13426c;

    /* JADX INFO: renamed from: d */
    public final int f13427d;

    /* JADX INFO: renamed from: e */
    public final boolean f13428e;

    /* JADX INFO: renamed from: f */
    public final Handler f13429f;

    /* JADX INFO: renamed from: t */
    public View f13437t;

    /* JADX INFO: renamed from: u */
    public View f13438u;

    /* JADX INFO: renamed from: v */
    public int f13439v;

    /* JADX INFO: renamed from: w */
    public boolean f13440w;

    /* JADX INFO: renamed from: x */
    public boolean f13441x;

    /* JADX INFO: renamed from: y */
    public int f13442y;

    /* JADX INFO: renamed from: z */
    public int f13443z;

    /* JADX INFO: renamed from: m */
    public final ArrayList f13430m = new ArrayList();

    /* JADX INFO: renamed from: n */
    public final ArrayList f13431n = new ArrayList();

    /* JADX INFO: renamed from: o */
    public final ViewTreeObserverOnGlobalLayoutListenerC0451i8 f13432o = new ViewTreeObserverOnGlobalLayoutListenerC0451i8(this, 3);

    /* JADX INFO: renamed from: p */
    public final ViewOnAttachStateChangeListenerC0880tm f13433p = new ViewOnAttachStateChangeListenerC0880tm(this, 0);

    /* JADX INFO: renamed from: q */
    public final w73 f13434q = new w73(this);

    /* JADX INFO: renamed from: r */
    public int f13435r = 0;

    /* JADX INFO: renamed from: s */
    public int f13436s = 0;

    /* JADX INFO: renamed from: A */
    public boolean f13419A = false;

    public ViewOnKeyListenerC0954vm(Context context, View view, int i, boolean z) {
        this.f13425b = context;
        this.f13437t = view;
        this.f13427d = i;
        this.f13428e = z;
        this.f13439v = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f13426c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f13429f = new Handler();
    }

    @Override // p000.qg2
    /* JADX INFO: renamed from: a */
    public final boolean mo5359a() {
        ArrayList arrayList = this.f13431n;
        return arrayList.size() > 0 && ((C0917um) arrayList.get(0)).f12872a.f14892F.isShowing();
    }

    @Override // p000.qg2
    /* JADX INFO: renamed from: c */
    public final void mo5360c() {
        if (mo5359a()) {
            return;
        }
        ArrayList arrayList = this.f13430m;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m8007w((el1) obj);
        }
        arrayList.clear();
        View view = this.f13437t;
        this.f13438u = view;
        if (view != null) {
            boolean z = this.f13422D == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f13422D = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f13432o);
            }
            this.f13438u.addOnAttachStateChangeListener(this.f13433p);
        }
    }

    @Override // p000.qg2
    public final void dismiss() {
        ArrayList arrayList = this.f13431n;
        int size = arrayList.size();
        if (size > 0) {
            C0917um[] c0917umArr = (C0917um[]) arrayList.toArray(new C0917um[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0917um c0917um = c0917umArr[i];
                if (c0917um.f12872a.f14892F.isShowing()) {
                    c0917um.f12872a.dismiss();
                }
            }
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: e */
    public final void mo5361e(rl1 rl1Var) {
        this.f13421C = rl1Var;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: f */
    public final void mo5128f(el1 el1Var, boolean z) {
        ArrayList arrayList = this.f13431n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (el1Var == ((C0917um) arrayList.get(i)).f12873b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((C0917um) arrayList.get(i2)).f12873b.m2758c(false);
        }
        C0917um c0917um = (C0917um) arrayList.remove(i);
        el1 el1Var2 = c0917um.f12873b;
        ql1 ql1Var = c0917um.f12872a;
        C0061b8 c0061b8 = ql1Var.f14892F;
        el1Var2.m2773r(this);
        if (this.f13424F) {
            c0061b8.setExitTransition(null);
            c0061b8.setAnimationStyle(0);
        }
        ql1Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f13439v = ((C0917um) arrayList.get(size2 - 1)).f12874c;
        } else {
            this.f13439v = this.f13437t.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((C0917um) arrayList.get(0)).f12873b.m2758c(false);
                return;
            }
            return;
        }
        dismiss();
        rl1 rl1Var = this.f13421C;
        if (rl1Var != null) {
            rl1Var.mo3093f(el1Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.f13422D;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f13422D.removeGlobalOnLayoutListener(this.f13432o);
            }
            this.f13422D = null;
        }
        this.f13438u.removeOnAttachStateChangeListener(this.f13433p);
        this.f13423E.onDismiss();
    }

    @Override // p000.qg2
    /* JADX INFO: renamed from: h */
    public final yc0 mo5362h() {
        ArrayList arrayList = this.f13431n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C0917um) arrayList.get(arrayList.size() - 1)).f12872a.f14895c;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: j */
    public final void mo5131j(boolean z) {
        ArrayList arrayList = this.f13431n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((C0917um) obj).f12872a.f14895c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((bl1) adapter).notifyDataSetChanged();
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: k */
    public final boolean mo5132k(im2 im2Var) {
        ArrayList arrayList = this.f13431n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0917um c0917um = (C0917um) obj;
            if (im2Var == c0917um.f12873b) {
                c0917um.f12872a.f14895c.requestFocus();
                return true;
            }
        }
        if (!im2Var.hasVisibleItems()) {
            return false;
        }
        mo5363n(im2Var);
        rl1 rl1Var = this.f13421C;
        if (rl1Var != null) {
            rl1Var.mo3094v(im2Var);
        }
        return true;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: l */
    public final boolean mo5133l() {
        return false;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: m */
    public final Parcelable mo5134m() {
        return null;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: n */
    public final void mo5363n(el1 el1Var) {
        el1Var.m2757b(this, this.f13425b);
        if (mo5359a()) {
            m8007w(el1Var);
        } else {
            this.f13430m.add(el1Var);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C0917um c0917um;
        ArrayList arrayList = this.f13431n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c0917um = null;
                break;
            }
            c0917um = (C0917um) arrayList.get(i);
            if (!c0917um.f12872a.f14892F.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (c0917um != null) {
            c0917um.f12873b.m2758c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: p */
    public final void mo5364p(View view) {
        if (this.f13437t != view) {
            this.f13437t = view;
            this.f13436s = Gravity.getAbsoluteGravity(this.f13435r, view.getLayoutDirection());
        }
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: q */
    public final void mo5365q(boolean z) {
        this.f13419A = z;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: r */
    public final void mo5366r(int i) {
        if (this.f13435r != i) {
            this.f13435r = i;
            this.f13436s = Gravity.getAbsoluteGravity(i, this.f13437t.getLayoutDirection());
        }
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: s */
    public final void mo5367s(int i) {
        this.f13440w = true;
        this.f13442y = i;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: t */
    public final void mo5368t(PopupWindow.OnDismissListener onDismissListener) {
        this.f13423E = onDismissListener;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: u */
    public final void mo5369u(boolean z) {
        this.f13420B = z;
    }

    @Override // p000.ml1
    /* JADX INFO: renamed from: v */
    public final void mo5370v(int i) {
        this.f13441x = true;
        this.f13443z = i;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x015d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0161  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: w */
    public final void m8007w(el1 el1Var) {
        boolean z;
        int i;
        View childAt;
        C0917um c0917um;
        int i2;
        int i3;
        int i4;
        int width;
        MenuItem item;
        bl1 bl1Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f13425b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        bl1 bl1Var2 = new bl1(el1Var, layoutInflaterFrom, this.f13428e, R.layout.abc_cascading_menu_item_layout);
        int i5 = 0;
        if (!mo5359a() && this.f13419A) {
            bl1Var2.f1335c = true;
        } else if (mo5359a()) {
            int size = el1Var.f3554f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = el1Var.getItem(i6);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i6++;
            }
            bl1Var2.f1335c = z;
        }
        int iM5381o = ml1.m5381o(bl1Var2, context, this.f13426c);
        ql1 ql1Var = new ql1(context, null, this.f13427d, 0);
        ql1Var.f11041I = this.f13434q;
        ql1Var.f14908v = this;
        C0061b8 c0061b8 = ql1Var.f14892F;
        c0061b8.setOnDismissListener(this);
        ql1Var.f14907u = this.f13437t;
        ql1Var.f14904r = this.f13436s;
        ql1Var.f14891E = true;
        c0061b8.setFocusable(true);
        c0061b8.setInputMethodMode(2);
        ql1Var.mo4410p(bl1Var2);
        ql1Var.m8817r(iM5381o);
        ql1Var.f14904r = this.f13436s;
        ArrayList arrayList = this.f13431n;
        if (arrayList.size() > 0) {
            c0917um = (C0917um) arrayList.get(arrayList.size() - 1);
            el1 el1Var2 = c0917um.f12873b;
            int size2 = el1Var2.f3554f.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size2) {
                    i = i5;
                    item = null;
                    break;
                }
                item = el1Var2.getItem(i7);
                if (item.hasSubMenu()) {
                    i = i5;
                    if (el1Var == item.getSubMenu()) {
                        break;
                    }
                } else {
                    i = i5;
                }
                i7++;
                i5 = i;
            }
            if (item == null) {
                childAt = null;
            } else {
                yc0 yc0Var = c0917um.f12872a.f14895c;
                ListAdapter adapter = yc0Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    bl1Var = (bl1) headerViewListAdapter.getWrappedAdapter();
                } else {
                    bl1Var = (bl1) adapter;
                    headersCount = i;
                }
                int count = bl1Var.getCount();
                int i8 = i;
                while (true) {
                    if (i8 >= count) {
                        i8 = -1;
                        break;
                    } else if (item == bl1Var.getItem(i8)) {
                        break;
                    } else {
                        i8++;
                    }
                }
                childAt = (i8 != -1 && (firstVisiblePosition = (i8 + headersCount) - yc0Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < yc0Var.getChildCount()) ? yc0Var.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            i = 0;
            childAt = null;
            c0917um = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = ql1.f11040J;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[i] = Boolean.FALSE;
                        method.invoke(c0061b8, objArr);
                    } catch (Exception unused) {
                    }
                }
            } else {
                AbstractC0978w9.m8208l(c0061b8);
            }
            c0061b8.setEnterTransition(null);
            yc0 yc0Var2 = ((C0917um) arrayList.get(arrayList.size() - 1)).f12872a.f14895c;
            int[] iArr = new int[2];
            yc0Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.f13438u.getWindowVisibleDisplayFrame(rect);
            if (this.f13439v == 1) {
                if (yc0Var2.getWidth() + iArr[i] + iM5381o > rect.right) {
                    i2 = i;
                } else {
                    i2 = 1;
                }
            } else if (iArr[i] - iM5381o < 0) {
                i2 = 1;
            } else {
                i2 = i;
            }
            int i9 = i2 == 1 ? 1 : i;
            this.f13439v = i2;
            if (Build.VERSION.SDK_INT >= 26) {
                ql1Var.f14907u = childAt;
                i4 = i;
                i3 = i4;
            } else {
                int[] iArr2 = new int[2];
                this.f13437t.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.f13436s & 7) == 5) {
                    iArr2[i] = this.f13437t.getWidth() + iArr2[i];
                    iArr3[i] = childAt.getWidth() + iArr3[i];
                }
                i3 = iArr3[i] - iArr2[i];
                i4 = iArr3[1] - iArr2[1];
            }
            if ((this.f13436s & 5) == 5) {
                width = i9 != 0 ? i3 + iM5381o : i3 - childAt.getWidth();
            } else {
                width = i9 != 0 ? i3 + childAt.getWidth() : i3 - iM5381o;
            }
            ql1Var.f14898f = width;
            ql1Var.f14903q = true;
            ql1Var.f14902p = true;
            ql1Var.m8814j(i4);
        } else {
            if (this.f13440w) {
                ql1Var.f14898f = this.f13442y;
            }
            if (this.f13441x) {
                ql1Var.m8814j(this.f13443z);
            }
            Rect rect2 = this.f7902a;
            ql1Var.f14890D = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new C0917um(ql1Var, el1Var, this.f13439v));
        ql1Var.mo5360c();
        yc0 yc0Var3 = ql1Var.f14895c;
        yc0Var3.setOnKeyListener(this);
        if (c0917um == null && this.f13420B && el1Var.f3561s != null) {
            boolean z2 = i;
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, yc0Var3, z2);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(z2);
            textView.setText(el1Var.f3561s);
            yc0Var3.addHeaderView(frameLayout, null, z2);
            ql1Var.mo5360c();
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: d */
    public final void mo5127d(Parcelable parcelable) {
    }
}

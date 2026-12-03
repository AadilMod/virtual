package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.aadil.virtual.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: p3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0711p3 implements sl1 {

    /* JADX INFO: renamed from: A */
    public C0518k3 f10098A;

    /* JADX INFO: renamed from: B */
    public RunnableC0592m3 f10099B;

    /* JADX INFO: renamed from: C */
    public C0555l3 f10100C;

    /* JADX INFO: renamed from: E */
    public int f10102E;

    /* JADX INFO: renamed from: a */
    public final Context f10103a;

    /* JADX INFO: renamed from: b */
    public Context f10104b;

    /* JADX INFO: renamed from: c */
    public el1 f10105c;

    /* JADX INFO: renamed from: d */
    public final LayoutInflater f10106d;

    /* JADX INFO: renamed from: e */
    public rl1 f10107e;

    /* JADX INFO: renamed from: n */
    public ul1 f10110n;

    /* JADX INFO: renamed from: o */
    public int f10111o;

    /* JADX INFO: renamed from: p */
    public C0629n3 f10112p;

    /* JADX INFO: renamed from: q */
    public Drawable f10113q;

    /* JADX INFO: renamed from: r */
    public boolean f10114r;

    /* JADX INFO: renamed from: s */
    public boolean f10115s;

    /* JADX INFO: renamed from: t */
    public boolean f10116t;

    /* JADX INFO: renamed from: u */
    public int f10117u;

    /* JADX INFO: renamed from: v */
    public int f10118v;

    /* JADX INFO: renamed from: w */
    public int f10119w;

    /* JADX INFO: renamed from: x */
    public boolean f10120x;

    /* JADX INFO: renamed from: z */
    public C0518k3 f10122z;

    /* JADX INFO: renamed from: f */
    public final int f10108f = R.layout.abc_action_menu_layout;

    /* JADX INFO: renamed from: m */
    public final int f10109m = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: y */
    public final SparseBooleanArray f10121y = new SparseBooleanArray();

    /* JADX INFO: renamed from: D */
    public final my0 f10101D = new my0(this, 3);

    public C0711p3(Context context) {
        this.f10103a = context;
        this.f10106d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final View m6398a(hl1 hl1Var, View view, ViewGroup viewGroup) {
        View actionView = hl1Var.getActionView();
        if (actionView == null || hl1Var.m3753e()) {
            tl1 tl1Var = view instanceof tl1 ? (tl1) view : (tl1) this.f10106d.inflate(this.f10109m, viewGroup, false);
            tl1Var.mo304a(hl1Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) tl1Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f10110n);
            if (this.f10100C == null) {
                this.f10100C = new C0555l3(this);
            }
            actionMenuItemView.setPopupCallback(this.f10100C);
            actionView = (View) tl1Var;
        }
        actionView.setVisibility(hl1Var.f5039I ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C0786r3)) {
            actionView.setLayoutParams(ActionMenuView.m335j(layoutParams));
        }
        return actionView;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: b */
    public final boolean mo5126b(hl1 hl1Var) {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6399c() {
        Object obj;
        RunnableC0592m3 runnableC0592m3 = this.f10099B;
        if (runnableC0592m3 != null && (obj = this.f10110n) != null) {
            ((View) obj).removeCallbacks(runnableC0592m3);
            this.f10099B = null;
            return true;
        }
        C0518k3 c0518k3 = this.f10122z;
        if (c0518k3 == null) {
            return false;
        }
        if (c0518k3.m6215b()) {
            c0518k3.f9844i.dismiss();
        }
        return true;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: d */
    public final void mo5127d(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof C0666o3) && (i = ((C0666o3) parcelable).f8821a) > 0 && (menuItemFindItem = this.f10105c.findItem(i)) != null) {
            mo5132k((im2) menuItemFindItem.getSubMenu());
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: e */
    public final void mo5361e(rl1 rl1Var) {
        throw null;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: f */
    public final void mo5128f(el1 el1Var, boolean z) {
        m6399c();
        C0518k3 c0518k3 = this.f10098A;
        if (c0518k3 != null && c0518k3.m6215b()) {
            c0518k3.f9844i.dismiss();
        }
        rl1 rl1Var = this.f10107e;
        if (rl1Var != null) {
            rl1Var.mo3093f(el1Var, z);
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: g */
    public final boolean mo5129g(hl1 hl1Var) {
        return false;
    }

    @Override // p000.sl1
    public final int getId() {
        return this.f10111o;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m6400h() {
        C0518k3 c0518k3 = this.f10122z;
        return c0518k3 != null && c0518k3.m6215b();
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: i */
    public final void mo5130i(Context context, el1 el1Var) {
        this.f10104b = context;
        LayoutInflater.from(context);
        this.f10105c = el1Var;
        Resources resources = context.getResources();
        if (!this.f10116t) {
            this.f10115s = true;
        }
        int i = 2;
        this.f10117u = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.f10119w = i;
        int measuredWidth = this.f10117u;
        if (this.f10115s) {
            if (this.f10112p == null) {
                C0629n3 c0629n3 = new C0629n3(this, this.f10103a);
                this.f10112p = c0629n3;
                if (this.f10114r) {
                    c0629n3.setImageDrawable(this.f10113q);
                    this.f10113q = null;
                    this.f10114r = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f10112p.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f10112p.getMeasuredWidth();
        } else {
            this.f10112p = null;
        }
        this.f10118v = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.sl1
    /* JADX INFO: renamed from: j */
    public final void mo5131j(boolean z) {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.f10110n;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (viewGroup != null) {
            el1 el1Var = this.f10105c;
            if (el1Var != null) {
                el1Var.m2764i();
                ArrayList arrayListM2767l = this.f10105c.m2767l();
                int size = arrayListM2767l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    hl1 hl1Var = (hl1) arrayListM2767l.get(i2);
                    if ((hl1Var.f5034D & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        hl1 itemData = childAt instanceof tl1 ? ((tl1) childAt).getItemData() : null;
                        View viewM6398a = m6398a(hl1Var, childAt, viewGroup);
                        if (hl1Var != itemData) {
                            viewM6398a.setPressed(false);
                            viewM6398a.jumpDrawablesToCurrentState();
                        }
                        if (viewM6398a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewM6398a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewM6398a);
                            }
                            ((ViewGroup) this.f10110n).addView(viewM6398a, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.f10112p) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.f10110n).requestLayout();
        el1 el1Var2 = this.f10105c;
        if (el1Var2 != null) {
            el1Var2.m2764i();
            ArrayList arrayList2 = el1Var2.f3557o;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                il1 il1Var = ((hl1) arrayList2.get(i3)).f5037G;
            }
        }
        el1 el1Var3 = this.f10105c;
        if (el1Var3 != null) {
            el1Var3.m2764i();
            arrayList = el1Var3.f3558p;
        }
        if (this.f10115s && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((hl1) arrayList.get(0)).f5039I;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        C0629n3 c0629n3 = this.f10112p;
        if (z2) {
            if (c0629n3 == null) {
                this.f10112p = new C0629n3(this, this.f10103a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f10112p.getParent();
            if (viewGroup3 != this.f10110n) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f10112p);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f10110n;
                C0629n3 c0629n4 = this.f10112p;
                actionMenuView.getClass();
                C0786r3 c0786r3M334i = ActionMenuView.m334i();
                c0786r3M334i.f11340a = true;
                actionMenuView.addView(c0629n4, c0786r3M334i);
            }
        } else if (c0629n3 != null) {
            Object parent = c0629n3.getParent();
            Object obj = this.f10110n;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.f10112p);
            }
        }
        ((ActionMenuView) this.f10110n).setOverflowReserved(this.f10115s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.sl1
    /* JADX INFO: renamed from: k */
    public final boolean mo5132k(im2 im2Var) {
        boolean z;
        if (im2Var.hasVisibleItems()) {
            im2 im2Var2 = im2Var;
            while (true) {
                el1 el1Var = im2Var2.f5666F;
                if (el1Var == this.f10105c) {
                    break;
                }
                im2Var2 = (im2) el1Var;
            }
            hl1 hl1Var = im2Var2.f5667G;
            ViewGroup viewGroup = (ViewGroup) this.f10110n;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof tl1) && ((tl1) childAt).getItemData() == hl1Var) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                this.f10102E = im2Var.f5667G.f5040a;
                int size = im2Var.f3554f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = im2Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                C0518k3 c0518k3 = new C0518k3(this, this.f10104b, im2Var, view);
                this.f10098A = c0518k3;
                c0518k3.f9842g = z;
                ml1 ml1Var = c0518k3.f9844i;
                if (ml1Var != null) {
                    ml1Var.mo5365q(z);
                }
                C0518k3 c0518k4 = this.f10098A;
                if (!c0518k4.m6215b()) {
                    if (c0518k4.f9840e == null) {
                        C0933v1.m7860g("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    c0518k4.m6216d(0, 0, false, false);
                }
                rl1 rl1Var = this.f10107e;
                if (rl1Var != null) {
                    rl1Var.mo3094v(im2Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: l */
    public final boolean mo5133l() {
        int size;
        ArrayList arrayListM2767l;
        int i;
        boolean z;
        C0711p3 c0711p3 = this;
        el1 el1Var = c0711p3.f10105c;
        if (el1Var != null) {
            arrayListM2767l = el1Var.m2767l();
            size = arrayListM2767l.size();
        } else {
            size = 0;
            arrayListM2767l = null;
        }
        int i2 = c0711p3.f10119w;
        int i3 = c0711p3.f10118v;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0711p3.f10110n;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            hl1 hl1Var = (hl1) arrayListM2767l.get(i4);
            int i7 = hl1Var.f5035E;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (c0711p3.f10120x && hl1Var.f5039I) {
                i2 = 0;
            }
            i4++;
        }
        if (c0711p3.f10115s && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = c0711p3.f10121y;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            hl1 hl1Var2 = (hl1) arrayListM2767l.get(i9);
            int i11 = hl1Var2.f5035E;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = hl1Var2.f5041b;
            if (z3) {
                View viewM6398a = c0711p3.m6398a(hl1Var2, null, viewGroup);
                viewM6398a.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewM6398a.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                hl1Var2.m3754f(z);
            } else {
                if ((i11 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewM6398a2 = c0711p3.m6398a(hl1Var2, null, viewGroup);
                        viewM6398a2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewM6398a2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            hl1 hl1Var3 = (hl1) arrayListM2767l.get(i13);
                            if (hl1Var3.f5041b == i12) {
                                if ((hl1Var3.f5034D & 32) == 32) {
                                    i8++;
                                }
                                hl1Var3.m3754f(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    hl1Var2.m3754f(z5);
                } else {
                    hl1Var2.m3754f(false);
                }
                i9++;
                i = 2;
                c0711p3 = this;
                z = true;
            }
            i9++;
            i = 2;
            c0711p3 = this;
            z = true;
        }
        return z;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: m */
    public final Parcelable mo5134m() {
        C0666o3 c0666o3 = new C0666o3();
        c0666o3.f8821a = this.f10102E;
        return c0666o3;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m6401n() {
        el1 el1Var;
        int i = 0;
        if (this.f10115s && !m6400h() && (el1Var = this.f10105c) != null && this.f10110n != null && this.f10099B == null) {
            el1Var.m2764i();
            if (!el1Var.f3558p.isEmpty()) {
                RunnableC0592m3 runnableC0592m3 = new RunnableC0592m3(i, this, new C0518k3(this, this.f10104b, this.f10105c, this.f10112p));
                this.f10099B = runnableC0592m3;
                ((View) this.f10110n).post(runnableC0592m3);
                return true;
            }
        }
        return false;
    }
}

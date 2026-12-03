package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class jq1 extends ViewGroup implements ul1 {

    /* JADX INFO: renamed from: f0 */
    public static final int[] f6318f0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: g0 */
    public static final int[] f6319g0 = {-16842910};

    /* JADX INFO: renamed from: A */
    public int f6320A;

    /* JADX INFO: renamed from: B */
    public final SparseArray f6321B;

    /* JADX INFO: renamed from: C */
    public int f6322C;

    /* JADX INFO: renamed from: D */
    public int f6323D;

    /* JADX INFO: renamed from: E */
    public int f6324E;

    /* JADX INFO: renamed from: F */
    public int f6325F;

    /* JADX INFO: renamed from: G */
    public boolean f6326G;

    /* JADX INFO: renamed from: H */
    public int f6327H;

    /* JADX INFO: renamed from: I */
    public int f6328I;

    /* JADX INFO: renamed from: J */
    public int f6329J;

    /* JADX INFO: renamed from: K */
    public int f6330K;

    /* JADX INFO: renamed from: L */
    public int f6331L;

    /* JADX INFO: renamed from: M */
    public int f6332M;

    /* JADX INFO: renamed from: N */
    public int f6333N;

    /* JADX INFO: renamed from: O */
    public sf2 f6334O;

    /* JADX INFO: renamed from: P */
    public boolean f6335P;

    /* JADX INFO: renamed from: Q */
    public ColorStateList f6336Q;

    /* JADX INFO: renamed from: R */
    public lq1 f6337R;

    /* JADX INFO: renamed from: S */
    public hq1 f6338S;

    /* JADX INFO: renamed from: T */
    public boolean f6339T;

    /* JADX INFO: renamed from: U */
    public boolean f6340U;

    /* JADX INFO: renamed from: V */
    public int f6341V;

    /* JADX INFO: renamed from: W */
    public int f6342W;

    /* JADX INFO: renamed from: a */
    public final C0721pd f6343a;

    /* JADX INFO: renamed from: a0 */
    public boolean f6344a0;

    /* JADX INFO: renamed from: b */
    public final ViewOnClickListenerC0004a3 f6345b;

    /* JADX INFO: renamed from: b0 */
    public MenuItem f6346b0;

    /* JADX INFO: renamed from: c */
    public oy1 f6347c;

    /* JADX INFO: renamed from: c0 */
    public int f6348c0;

    /* JADX INFO: renamed from: d */
    public final SparseArray f6349d;

    /* JADX INFO: renamed from: d0 */
    public boolean f6350d0;

    /* JADX INFO: renamed from: e */
    public int f6351e;

    /* JADX INFO: renamed from: e0 */
    public final Rect f6352e0;

    /* JADX INFO: renamed from: f */
    public int f6353f;

    /* JADX INFO: renamed from: m */
    public iq1[] f6354m;

    /* JADX INFO: renamed from: n */
    public int f6355n;

    /* JADX INFO: renamed from: o */
    public int f6356o;

    /* JADX INFO: renamed from: p */
    public ColorStateList f6357p;

    /* JADX INFO: renamed from: q */
    public int f6358q;

    /* JADX INFO: renamed from: r */
    public ColorStateList f6359r;

    /* JADX INFO: renamed from: s */
    public final ColorStateList f6360s;

    /* JADX INFO: renamed from: t */
    public int f6361t;

    /* JADX INFO: renamed from: u */
    public int f6362u;

    /* JADX INFO: renamed from: v */
    public int f6363v;

    /* JADX INFO: renamed from: w */
    public int f6364w;

    /* JADX INFO: renamed from: x */
    public boolean f6365x;

    /* JADX INFO: renamed from: y */
    public Drawable f6366y;

    /* JADX INFO: renamed from: z */
    public ColorStateList f6367z;

    public jq1(Context context) {
        super(context);
        this.f6349d = new SparseArray();
        this.f6355n = -1;
        this.f6356o = -1;
        this.f6321B = new SparseArray();
        this.f6322C = -1;
        this.f6323D = -1;
        this.f6324E = -1;
        this.f6325F = -1;
        this.f6333N = 49;
        this.f6335P = false;
        this.f6341V = 1;
        this.f6342W = 0;
        this.f6346b0 = null;
        this.f6348c0 = 7;
        this.f6350d0 = false;
        this.f6352e0 = new Rect();
        this.f6360s = m4565c();
        if (isInEditMode()) {
            this.f6343a = null;
        } else {
            C0721pd c0721pd = new C0721pd();
            this.f6343a = c0721pd;
            c0721pd.m6452M(0);
            c0721pd.mo6324n();
            c0721pd.mo6307B(zx0.m9303v(getContext(), com.aadil.virtual.R.attr.motionDurationMedium4, getResources().getInteger(com.aadil.virtual.R.integer.material_motion_duration_long_1)));
            c0721pd.mo6309D(zx0.m9304w(getContext(), com.aadil.virtual.R.attr.motionEasingStandard, AbstractC0301e6.f3343b));
            c0721pd.m6449J(new fq2());
        }
        this.f6345b = new ViewOnClickListenerC0004a3((C0072bj) this, 3);
        setImportantForAccessibility(1);
    }

    private int getCollapsedVisibleItemCount() {
        return Math.min(this.f6348c0, this.f6338S.f5148e);
    }

    private fq1 getNewItem() {
        oy1 oy1Var = this.f6347c;
        fq1 fq1Var = oy1Var != null ? (fq1) oy1Var.mo5508f() : null;
        return fq1Var == null ? new C0020aj(getContext()) : fq1Var;
    }

    private void setBadgeIfNeeded(fq1 fq1Var) {
        C1095zf c1095zf;
        int id = fq1Var.getId();
        if (id == -1 || (c1095zf = (C1095zf) this.f6321B.get(id)) == null) {
            return;
        }
        fq1Var.setBadge(c1095zf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m4564a() {
        View viewM4567e;
        removeAllViews();
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null && this.f6347c != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    fq1 fq1Var = (fq1) iq1Var;
                    this.f6347c.mo5507c(fq1Var);
                    fq1Var.m3130j(fq1Var.f4163z);
                    fq1Var.f4120O = null;
                    fq1Var.f4126U = 0.0f;
                    fq1Var.f4129a = false;
                }
            }
        }
        this.f6337R.f7419b = true;
        this.f6338S.m3823b();
        this.f6337R.f7419b = false;
        int i = this.f6338S.f5146c;
        if (i == 0) {
            this.f6355n = 0;
            this.f6356o = 0;
            this.f6354m = null;
            this.f6347c = null;
            return;
        }
        if (this.f6347c == null || this.f6342W != i) {
            this.f6342W = i;
            this.f6347c = new oy1(i);
        }
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < this.f6338S.f5145b.size(); i2++) {
            hashSet.add(Integer.valueOf(this.f6338S.m3822a(i2).getItemId()));
        }
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f6321B;
            if (i3 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i3);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i3++;
        }
        int size = this.f6338S.f5145b.size();
        this.f6354m = new iq1[size];
        int i4 = this.f6351e;
        boolean z = i4 != -1 ? i4 == 0 : getCurrentVisibleContentItemCount() > 3;
        int size2 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem menuItemM3822a = this.f6338S.m3822a(i6);
            boolean z2 = menuItemM3822a instanceof xa0;
            if (z2) {
                Context context = getContext();
                cq1 cq1Var = new cq1(context);
                LayoutInflater.from(context).inflate(com.aadil.virtual.R.layout.m3_navigation_menu_divider, (ViewGroup) cq1Var, true);
                cq1Var.m1797b();
                cq1Var.setOnlyShowWhenExpanded(true);
                cq1Var.setDividersEnabled(this.f6350d0);
                viewM4567e = cq1Var;
            } else if (menuItemM3822a.hasSubMenu()) {
                if (size2 > 0) {
                    pt1.m6581o("Only one layer of submenu is supported; a submenu inside a submenu is not supported by the Navigation Bar.");
                    return;
                }
                mq1 mq1Var = new mq1(getContext());
                int i7 = this.f6364w;
                if (i7 == 0) {
                    i7 = this.f6362u;
                }
                mq1Var.setTextAppearance(i7);
                mq1Var.setTextColor(this.f6359r);
                mq1Var.setOnlyShowWhenExpanded(true);
                mq1Var.mo304a((hl1) menuItemM3822a);
                size2 = menuItemM3822a.getSubMenu().size();
                viewM4567e = mq1Var;
            } else if (size2 > 0) {
                size2--;
                viewM4567e = m4567e(i6, (hl1) menuItemM3822a, z, true);
            } else {
                hl1 hl1Var = (hl1) menuItemM3822a;
                boolean z3 = i5 >= this.f6348c0;
                i5++;
                viewM4567e = m4567e(i6, hl1Var, z, z3);
            }
            if (!z2 && menuItemM3822a.isCheckable() && this.f6356o == -1) {
                this.f6356o = i6;
            }
            this.f6354m[i6] = viewM4567e;
            addView(viewM4567e);
        }
        int iMin = Math.min(size - 1, this.f6356o);
        this.f6356o = iMin;
        setCheckedItem(this.f6354m[iMin].getItemData());
    }

    @Override // p000.ul1
    /* JADX INFO: renamed from: b */
    public final void mo310b(el1 el1Var) {
        this.f6338S = new hq1(el1Var);
    }

    /* JADX INFO: renamed from: c */
    public final ColorStateList m4565c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListM1248m = by0.m1248m(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.aadil.virtual.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i = typedValue.data;
        int defaultColor = colorStateListM1248m.getDefaultColor();
        int[] iArr = f6318f0;
        int[] iArr2 = ViewGroup.EMPTY_STATE_SET;
        int[] iArr3 = f6319g0;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateListM1248m.getColorForState(iArr3, defaultColor), i, defaultColor});
    }

    /* JADX INFO: renamed from: d */
    public final sj1 m4566d() {
        if (this.f6334O == null || this.f6336Q == null) {
            return null;
        }
        sj1 sj1Var = new sj1(this.f6334O);
        sj1Var.m7307n(this.f6336Q);
        return sj1Var;
    }

    /* JADX INFO: renamed from: e */
    public final fq1 m4567e(int i, hl1 hl1Var, boolean z, boolean z2) {
        this.f6337R.f7419b = true;
        hl1Var.setCheckable(true);
        this.f6337R.f7419b = false;
        fq1 newItem = getNewItem();
        newItem.setShifting(z);
        newItem.setLabelMaxLines(this.f6341V);
        newItem.setIconTintList(this.f6357p);
        newItem.setIconSize(this.f6358q);
        newItem.setTextColor(this.f6360s);
        newItem.setTextAppearanceInactive(this.f6361t);
        newItem.setTextAppearanceActive(this.f6362u);
        newItem.setHorizontalTextAppearanceInactive(this.f6363v);
        newItem.setHorizontalTextAppearanceActive(this.f6364w);
        newItem.setTextAppearanceActiveBoldEnabled(this.f6365x);
        newItem.setTextColor(this.f6359r);
        int i2 = this.f6322C;
        if (i2 != -1) {
            newItem.setItemPaddingTop(i2);
        }
        int i3 = this.f6323D;
        if (i3 != -1) {
            newItem.setItemPaddingBottom(i3);
        }
        newItem.setMeasureBottomPaddingFromLabelBaseline(this.f6339T);
        newItem.setLabelFontScalingEnabled(this.f6340U);
        int i4 = this.f6324E;
        if (i4 != -1) {
            newItem.setActiveIndicatorLabelPadding(i4);
        }
        int i5 = this.f6325F;
        if (i5 != -1) {
            newItem.setIconLabelHorizontalSpacing(i5);
        }
        newItem.setActiveIndicatorWidth(this.f6327H);
        newItem.setActiveIndicatorHeight(this.f6328I);
        newItem.setActiveIndicatorExpandedWidth(this.f6329J);
        newItem.setActiveIndicatorExpandedHeight(this.f6330K);
        newItem.setActiveIndicatorMarginHorizontal(this.f6331L);
        newItem.setItemGravity(this.f6333N);
        newItem.setActiveIndicatorExpandedPadding(this.f6352e0);
        newItem.setActiveIndicatorExpandedMarginHorizontal(this.f6332M);
        newItem.setActiveIndicatorDrawable(m4566d());
        newItem.setActiveIndicatorResizeable(this.f6335P);
        newItem.setActiveIndicatorEnabled(this.f6326G);
        Drawable drawable = this.f6366y;
        if (drawable != null) {
            newItem.setItemBackground(drawable);
        } else {
            newItem.setItemBackground(this.f6320A);
        }
        newItem.setItemRippleColor(this.f6367z);
        newItem.setLabelVisibilityMode(this.f6351e);
        newItem.setItemIconGravity(this.f6353f);
        newItem.setOnlyShowWhenExpanded(z2);
        newItem.setExpanded(this.f6344a0);
        newItem.mo304a(hl1Var);
        newItem.setItemPosition(i);
        int i6 = hl1Var.f5040a;
        newItem.setOnTouchListener((View.OnTouchListener) this.f6349d.get(i6));
        newItem.setOnClickListener(this.f6345b);
        int i7 = this.f6355n;
        if (i7 != 0 && i6 == i7) {
            this.f6356o = i;
        }
        setBadgeIfNeeded(newItem);
        return newItem;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f6324E;
    }

    public SparseArray<C1095zf> getBadgeDrawables() {
        return this.f6321B;
    }

    public int getCurrentVisibleContentItemCount() {
        return this.f6344a0 ? this.f6338S.f5147d : getCollapsedVisibleItemCount();
    }

    public int getHorizontalItemTextAppearanceActive() {
        return this.f6364w;
    }

    public int getHorizontalItemTextAppearanceInactive() {
        return this.f6363v;
    }

    public int getIconLabelHorizontalSpacing() {
        return this.f6325F;
    }

    public ColorStateList getIconTintList() {
        return this.f6357p;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f6336Q;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f6326G;
    }

    public int getItemActiveIndicatorExpandedHeight() {
        return this.f6330K;
    }

    public int getItemActiveIndicatorExpandedMarginHorizontal() {
        return this.f6332M;
    }

    public int getItemActiveIndicatorExpandedWidth() {
        return this.f6329J;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f6328I;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f6331L;
    }

    public sf2 getItemActiveIndicatorShapeAppearance() {
        return this.f6334O;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f6327H;
    }

    public Drawable getItemBackground() {
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null && iq1VarArr.length > 0) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    return ((fq1) iq1Var).getBackground();
                }
            }
        }
        return this.f6366y;
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f6320A;
    }

    public int getItemGravity() {
        return this.f6333N;
    }

    public int getItemIconGravity() {
        return this.f6353f;
    }

    public int getItemIconSize() {
        return this.f6358q;
    }

    public int getItemPaddingBottom() {
        return this.f6323D;
    }

    public int getItemPaddingTop() {
        return this.f6322C;
    }

    public ColorStateList getItemRippleColor() {
        return this.f6367z;
    }

    public int getItemTextAppearanceActive() {
        return this.f6362u;
    }

    public int getItemTextAppearanceInactive() {
        return this.f6361t;
    }

    public ColorStateList getItemTextColor() {
        return this.f6359r;
    }

    public int getLabelMaxLines() {
        return this.f6341V;
    }

    public int getLabelVisibilityMode() {
        return this.f6351e;
    }

    public hq1 getMenu() {
        return this.f6338S;
    }

    public boolean getScaleLabelTextWithFont() {
        return this.f6340U;
    }

    public int getSelectedItemId() {
        return this.f6355n;
    }

    public int getSelectedItemPosition() {
        return this.f6356o;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, getCurrentVisibleContentItemCount(), false, 1));
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.f6324E = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setActiveIndicatorLabelPadding(i);
                }
            }
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        if (this.f6346b0 == menuItem || !menuItem.isCheckable()) {
            return;
        }
        MenuItem menuItem2 = this.f6346b0;
        if (menuItem2 != null && menuItem2.isChecked()) {
            this.f6346b0.setChecked(false);
        }
        menuItem.setChecked(true);
        this.f6346b0 = menuItem;
    }

    public void setCollapsedMaxItemCount(int i) {
        this.f6348c0 = i;
    }

    public void setExpanded(boolean z) {
        this.f6344a0 = z;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                iq1Var.setExpanded(z);
            }
        }
    }

    public void setHorizontalItemTextAppearanceActive(int i) {
        this.f6364w = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setHorizontalTextAppearanceActive(i);
                }
            }
        }
    }

    public void setHorizontalItemTextAppearanceInactive(int i) {
        this.f6363v = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setHorizontalTextAppearanceInactive(i);
                }
            }
        }
    }

    public void setIconLabelHorizontalSpacing(int i) {
        this.f6325F = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setIconLabelHorizontalSpacing(i);
                }
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f6357p = colorStateList;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setIconTintList(colorStateList);
                }
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f6336Q = colorStateList;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setActiveIndicatorDrawable(m4566d());
                }
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.f6326G = z;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setActiveIndicatorEnabled(z);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedHeight(int i) {
        this.f6330K = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setActiveIndicatorExpandedHeight(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedMarginHorizontal(int i) {
        this.f6332M = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setActiveIndicatorExpandedMarginHorizontal(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedWidth(int i) {
        this.f6329J = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setActiveIndicatorExpandedWidth(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.f6328I = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setActiveIndicatorHeight(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.f6331L = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setActiveIndicatorMarginHorizontal(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z) {
        this.f6335P = z;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setActiveIndicatorResizeable(z);
                }
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(sf2 sf2Var) {
        this.f6334O = sf2Var;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setActiveIndicatorDrawable(m4566d());
                }
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.f6327H = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setActiveIndicatorWidth(i);
                }
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f6366y = drawable;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setItemBackground(drawable);
                }
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.f6320A = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setItemBackground(i);
                }
            }
        }
    }

    public void setItemGravity(int i) {
        this.f6333N = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setItemGravity(i);
                }
            }
        }
    }

    public void setItemIconGravity(int i) {
        this.f6353f = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setItemIconGravity(i);
                }
            }
        }
    }

    public void setItemIconSize(int i) {
        this.f6358q = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setIconSize(i);
                }
            }
        }
    }

    public void setItemPaddingBottom(int i) {
        this.f6323D = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setItemPaddingBottom(this.f6323D);
                }
            }
        }
    }

    public void setItemPaddingTop(int i) {
        this.f6322C = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setItemPaddingTop(i);
                }
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f6367z = colorStateList;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setItemRippleColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.f6362u = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setTextAppearanceActive(i);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.f6365x = z;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setTextAppearanceActiveBoldEnabled(z);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f6361t = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setTextAppearanceInactive(i);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f6359r = colorStateList;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setTextColor(colorStateList);
                }
            }
        }
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.f6340U = z;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setLabelFontScalingEnabled(z);
                }
            }
        }
    }

    public void setLabelMaxLines(int i) {
        this.f6341V = i;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setLabelMaxLines(i);
                }
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.f6351e = i;
    }

    public void setMeasurePaddingFromLabelBaseline(boolean z) {
        this.f6339T = z;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof fq1) {
                    ((fq1) iq1Var).setMeasureBottomPaddingFromLabelBaseline(z);
                }
            }
        }
    }

    public void setPresenter(lq1 lq1Var) {
        this.f6337R = lq1Var;
    }

    public void setSubmenuDividersEnabled(boolean z) {
        if (this.f6350d0 == z) {
            return;
        }
        this.f6350d0 = z;
        iq1[] iq1VarArr = this.f6354m;
        if (iq1VarArr != null) {
            for (iq1 iq1Var : iq1VarArr) {
                if (iq1Var instanceof cq1) {
                    ((cq1) iq1Var).setDividersEnabled(z);
                }
            }
        }
    }
}

package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aadil.virtual.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class qq1 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final gq1 f11102a;

    /* JADX INFO: renamed from: b */
    public final C0072bj f11103b;

    /* JADX INFO: renamed from: c */
    public final lq1 f11104c;

    /* JADX INFO: renamed from: d */
    public an2 f11105d;

    /* JADX INFO: renamed from: e */
    public oq1 f11106e;

    /* JADX INFO: renamed from: f */
    public nq1 f11107f;

    public qq1(Context context, AttributeSet attributeSet, int i, int i2) {
        super(gf2.m3343J(context, attributeSet, i, i2), attributeSet, i);
        lq1 lq1Var = new lq1();
        lq1Var.f7419b = false;
        this.f11104c = lq1Var;
        Context context2 = getContext();
        s31 s31VarM2465p = dy0.m2465p(context2, attributeSet, j32.f5982v, i, i2, 17, 15);
        gq1 gq1Var = new gq1(context2, getClass(), getMaxItemCount());
        this.f11102a = gq1Var;
        C0072bj c0072bj = new C0072bj(context2);
        this.f11103b = c0072bj;
        c0072bj.setMinimumHeight(getSuggestedMinimumHeight());
        c0072bj.setCollapsedMaxItemCount(getCollapsedMaxItemCount());
        lq1Var.f7418a = c0072bj;
        lq1Var.f7420c = 1;
        c0072bj.setPresenter(lq1Var);
        gq1Var.m2757b(lq1Var, gq1Var.f3549a);
        lq1Var.mo5130i(getContext(), gq1Var);
        TypedArray typedArray = (TypedArray) s31VarM2465p.f11802c;
        if (typedArray.hasValue(11)) {
            c0072bj.setIconTintList(s31VarM2465p.m7211v(11));
        } else {
            c0072bj.setIconTintList(c0072bj.m4565c());
        }
        setItemIconSize(typedArray.getDimensionPixelSize(10, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (typedArray.hasValue(17)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(17, 0));
        }
        if (typedArray.hasValue(15)) {
            setItemTextAppearanceActive(typedArray.getResourceId(15, 0));
        }
        if (typedArray.hasValue(4)) {
            setHorizontalItemTextAppearanceInactive(typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(3)) {
            setHorizontalItemTextAppearanceActive(typedArray.getResourceId(3, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(typedArray.getBoolean(16, true));
        if (typedArray.hasValue(18)) {
            setItemTextColor(s31VarM2465p.m7211v(18));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListM9292h = zx0.m9292h(background);
        if (background == null || colorStateListM9292h != null) {
            sj1 sj1Var = new sj1(sf2.m7272e(context2, attributeSet, i, i2).m8534d());
            if (colorStateListM9292h != null) {
                sj1Var.m7307n(colorStateListM9292h);
            }
            sj1Var.m7303j(context2);
            setBackground(sj1Var);
        }
        if (typedArray.hasValue(13)) {
            setItemPaddingTop(typedArray.getDimensionPixelSize(13, 0));
        }
        if (typedArray.hasValue(12)) {
            setItemPaddingBottom(typedArray.getDimensionPixelSize(12, 0));
        }
        if (typedArray.hasValue(0)) {
            setActiveIndicatorLabelPadding(typedArray.getDimensionPixelSize(0, 0));
        }
        if (typedArray.hasValue(5)) {
            setIconLabelHorizontalSpacing(typedArray.getDimensionPixelSize(5, 0));
        }
        if (typedArray.hasValue(2)) {
            setElevation(typedArray.getDimensionPixelSize(2, 0));
        }
        getBackground().mutate().setTintList(ho3.m3802f(context2, s31VarM2465p, 1));
        setLabelVisibilityMode(typedArray.getInteger(21, -1));
        setItemIconGravity(typedArray.getInteger(9, 0));
        setItemGravity(typedArray.getInteger(8, 49));
        int resourceId = typedArray.getResourceId(7, 0);
        if (resourceId != 0) {
            c0072bj.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(ho3.m3802f(context2, s31VarM2465p, 14));
        }
        setMeasureBottomPaddingFromLabelBaseline(typedArray.getBoolean(22, true));
        setLabelFontScalingEnabled(typedArray.getBoolean(19, false));
        setLabelMaxLines(typedArray.getInteger(20, 1));
        int resourceId2 = typedArray.getResourceId(6, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId2, j32.f5981u);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            setItemActiveIndicatorWidth(dimensionPixelSize);
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(10, 0);
            setItemActiveIndicatorMarginHorizontal(dimensionPixelOffset);
            String string = typedArrayObtainStyledAttributes.getString(9);
            int dimensionPixelSize2 = -2;
            if (string != null) {
                if (String.valueOf(-1).equals(string)) {
                    dimensionPixelSize2 = -1;
                } else if (!String.valueOf(-2).equals(string)) {
                    dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -2);
                }
            }
            setItemActiveIndicatorExpandedWidth(dimensionPixelSize2);
            setItemActiveIndicatorExpandedHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(7, dimensionPixelSize));
            setItemActiveIndicatorExpandedMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(8, dimensionPixelOffset));
            int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.m3_navigation_item_leading_trailing_space);
            int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, dimensionPixelSize3);
            int dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, dimensionPixelSize3);
            int i3 = getLayoutDirection() == 1 ? dimensionPixelOffset3 : dimensionPixelOffset2;
            int dimensionPixelOffset4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0);
            dimensionPixelOffset2 = getLayoutDirection() != 1 ? dimensionPixelOffset3 : dimensionPixelOffset2;
            int dimensionPixelOffset5 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
            Rect rect = c0072bj.f6352e0;
            rect.left = i3;
            rect.top = dimensionPixelOffset4;
            rect.right = dimensionPixelOffset2;
            rect.bottom = dimensionPixelOffset5;
            iq1[] iq1VarArr = c0072bj.f6354m;
            if (iq1VarArr != null) {
                for (iq1 iq1Var : iq1VarArr) {
                    if (iq1Var instanceof fq1) {
                        ((fq1) iq1Var).setActiveIndicatorExpandedPadding(rect);
                    }
                }
            }
            setItemActiveIndicatorColor(ho3.m3803g(context2, typedArrayObtainStyledAttributes, 2));
            setItemActiveIndicatorShapeAppearance(sf2.m7273f(new ContextThemeWrapper(context2, typedArrayObtainStyledAttributes.getResourceId(11, 0)).obtainStyledAttributes(j32.f5984x), new C0625n(0.0f)).m8534d());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (typedArray.hasValue(23)) {
            int resourceId3 = typedArray.getResourceId(23, 0);
            lq1 lq1Var2 = this.f11104c;
            lq1Var2.f7419b = true;
            getMenuInflater().inflate(resourceId3, this.f11102a);
            lq1Var2.f7419b = false;
            lq1Var2.mo5131j(true);
        }
        s31VarM2465p.m7189Q();
        addView(this.f11103b);
        this.f11102a.f3553e = new ja2((BottomNavigationView) this, 27);
    }

    private MenuInflater getMenuInflater() {
        if (this.f11105d == null) {
            this.f11105d = new an2(getContext());
        }
        return this.f11105d;
    }

    private void setMeasureBottomPaddingFromLabelBaseline(boolean z) {
        this.f11103b.setMeasurePaddingFromLabelBaseline(z);
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f11103b.getActiveIndicatorLabelPadding();
    }

    public int getCollapsedMaxItemCount() {
        return getMaxItemCount();
    }

    public int getHorizontalItemTextAppearanceActive() {
        return this.f11103b.getHorizontalItemTextAppearanceActive();
    }

    public int getHorizontalItemTextAppearanceInactive() {
        return this.f11103b.getHorizontalItemTextAppearanceInactive();
    }

    public int getIconLabelHorizontalSpacing() {
        return this.f11103b.getIconLabelHorizontalSpacing();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f11103b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorExpandedHeight() {
        return this.f11103b.getItemActiveIndicatorExpandedHeight();
    }

    public int getItemActiveIndicatorExpandedMarginHorizontal() {
        return this.f11103b.getItemActiveIndicatorExpandedMarginHorizontal();
    }

    public int getItemActiveIndicatorExpandedWidth() {
        return this.f11103b.getItemActiveIndicatorExpandedWidth();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f11103b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f11103b.getItemActiveIndicatorMarginHorizontal();
    }

    public sf2 getItemActiveIndicatorShapeAppearance() {
        return this.f11103b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f11103b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f11103b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f11103b.getItemBackgroundRes();
    }

    public int getItemGravity() {
        return this.f11103b.getItemGravity();
    }

    public int getItemIconGravity() {
        return this.f11103b.getItemIconGravity();
    }

    public int getItemIconSize() {
        return this.f11103b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f11103b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f11103b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f11103b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f11103b.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f11103b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f11103b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f11103b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f11103b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f11102a;
    }

    public ul1 getMenuView() {
        return this.f11103b;
    }

    public ViewGroup getMenuViewGroup() {
        return this.f11103b;
    }

    public lq1 getPresenter() {
        return this.f11104c;
    }

    public boolean getScaleLabelTextWithFont() {
        return this.f11103b.getScaleLabelTextWithFont();
    }

    public int getSelectedItemId() {
        return this.f11103b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof sj1) {
            iw2.m4235G(this, (sj1) background);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof pq1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        pq1 pq1Var = (pq1) parcelable;
        super.onRestoreInstanceState(pq1Var.f7566a);
        Bundle bundle = pq1Var.f10451c;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f11102a.f3545A;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        for (WeakReference weakReference : copyOnWriteArrayList) {
            sl1 sl1Var = (sl1) weakReference.get();
            if (sl1Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = sl1Var.getId();
                if (id > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    sl1Var.mo5127d(parcelable2);
                }
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableMo5134m;
        pq1 pq1Var = new pq1(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        pq1Var.f10451c = bundle;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f11102a.f3545A;
        if (copyOnWriteArrayList.isEmpty()) {
            return pq1Var;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            sl1 sl1Var = (sl1) weakReference.get();
            if (sl1Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = sl1Var.getId();
                if (id > 0 && (parcelableMo5134m = sl1Var.mo5134m()) != null) {
                    sparseArray.put(id, parcelableMo5134m);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        return pq1Var;
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.f11103b.setActiveIndicatorLabelPadding(i);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof sj1) {
            ((sj1) background).m7306m(f);
        }
    }

    public void setHorizontalItemTextAppearanceActive(int i) {
        this.f11103b.setHorizontalItemTextAppearanceActive(i);
    }

    public void setHorizontalItemTextAppearanceInactive(int i) {
        this.f11103b.setHorizontalItemTextAppearanceInactive(i);
    }

    public void setIconLabelHorizontalSpacing(int i) {
        this.f11103b.setIconLabelHorizontalSpacing(i);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f11103b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.f11103b.setItemActiveIndicatorEnabled(z);
    }

    public void setItemActiveIndicatorExpandedHeight(int i) {
        this.f11103b.setItemActiveIndicatorExpandedHeight(i);
    }

    public void setItemActiveIndicatorExpandedMarginHorizontal(int i) {
        this.f11103b.setItemActiveIndicatorExpandedMarginHorizontal(i);
    }

    public void setItemActiveIndicatorExpandedWidth(int i) {
        this.f11103b.setItemActiveIndicatorExpandedWidth(i);
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.f11103b.setItemActiveIndicatorHeight(i);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.f11103b.setItemActiveIndicatorMarginHorizontal(i);
    }

    public void setItemActiveIndicatorShapeAppearance(sf2 sf2Var) {
        this.f11103b.setItemActiveIndicatorShapeAppearance(sf2Var);
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.f11103b.setItemActiveIndicatorWidth(i);
    }

    public void setItemBackground(Drawable drawable) {
        this.f11103b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i) {
        this.f11103b.setItemBackgroundRes(i);
    }

    public void setItemGravity(int i) {
        C0072bj c0072bj = this.f11103b;
        if (c0072bj.getItemGravity() != i) {
            c0072bj.setItemGravity(i);
            this.f11104c.mo5131j(false);
        }
    }

    public void setItemIconGravity(int i) {
        C0072bj c0072bj = this.f11103b;
        if (c0072bj.getItemIconGravity() != i) {
            c0072bj.setItemIconGravity(i);
            this.f11104c.mo5131j(false);
        }
    }

    public void setItemIconSize(int i) {
        this.f11103b.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f11103b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i) {
        this.f11103b.setItemPaddingBottom(i);
    }

    public void setItemPaddingTop(int i) {
        this.f11103b.setItemPaddingTop(i);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f11103b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i) {
        this.f11103b.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.f11103b.setItemTextAppearanceActiveBoldEnabled(z);
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f11103b.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f11103b.setItemTextColor(colorStateList);
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.f11103b.setLabelFontScalingEnabled(z);
    }

    public void setLabelMaxLines(int i) {
        this.f11103b.setLabelMaxLines(i);
    }

    public void setLabelVisibilityMode(int i) {
        C0072bj c0072bj = this.f11103b;
        if (c0072bj.getLabelVisibilityMode() != i) {
            c0072bj.setLabelVisibilityMode(i);
            this.f11104c.mo5131j(false);
        }
    }

    public void setOnItemReselectedListener(nq1 nq1Var) {
        this.f11107f = nq1Var;
    }

    public void setOnItemSelectedListener(oq1 oq1Var) {
        this.f11106e = oq1Var;
    }

    public void setSelectedItemId(int i) {
        gq1 gq1Var = this.f11102a;
        MenuItem menuItemFindItem = gq1Var.findItem(i);
        if (menuItemFindItem != null) {
            boolean zM2772q = gq1Var.m2772q(menuItemFindItem, this.f11104c, 0);
            if (menuItemFindItem.isCheckable()) {
                if (!zM2772q || menuItemFindItem.isChecked()) {
                    this.f11103b.setCheckedItem(menuItemFindItem);
                }
            }
        }
    }
}

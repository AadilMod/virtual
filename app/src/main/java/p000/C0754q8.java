package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import java.util.Objects;

/* JADX INFO: renamed from: q8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0754q8 extends Spinner {

    /* JADX INFO: renamed from: o */
    public static final int[] f10797o = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a */
    public final C0482j4 f10798a;

    /* JADX INFO: renamed from: b */
    public final Context f10799b;

    /* JADX INFO: renamed from: c */
    public final C0414h8 f10800c;

    /* JADX INFO: renamed from: d */
    public SpinnerAdapter f10801d;

    /* JADX INFO: renamed from: e */
    public final boolean f10802e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC0716p8 f10803f;

    /* JADX INFO: renamed from: m */
    public int f10804m;

    /* JADX INFO: renamed from: n */
    public final Rect f10805n;

    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0098  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    public C0754q8(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, com.aadil.virtual.R.attr.spinnerStyle);
        this.f10805n = new Rect();
        iq2.m4192a(this, getContext());
        int[] iArr = k32.f6525u;
        s31 s31VarM7171L = s31.m7171L(context, attributeSet, iArr, com.aadil.virtual.R.attr.spinnerStyle);
        TypedArray typedArray = (TypedArray) s31VarM7171L.f11802c;
        this.f10798a = new C0482j4(this);
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f10799b = new C0622mx(context, resourceId);
        } else {
            this.f10799b = context;
        }
        int i = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f10797o, com.aadil.virtual.R.attr.spinnerStyle, 0);
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    i = typedArrayObtainStyledAttributes.getInt(0, 0);
                }
            } catch (Exception unused) {
                if (typedArrayObtainStyledAttributes != null) {
                }
                if (i != 0) {
                    DialogInterfaceOnClickListenerC0486j8 dialogInterfaceOnClickListenerC0486j8 = new DialogInterfaceOnClickListenerC0486j8(this);
                    this.f10803f = dialogInterfaceOnClickListenerC0486j8;
                    dialogInterfaceOnClickListenerC0486j8.f6059c = typedArray.getString(2);
                } else if (i == 1) {
                    C0634n8 c0634n8 = new C0634n8(this, this.f10799b, attributeSet);
                    s31 s31VarM7171L2 = s31.m7171L(this.f10799b, attributeSet, iArr, com.aadil.virtual.R.attr.spinnerStyle);
                    this.f10804m = ((TypedArray) s31VarM7171L2.f11802c).getLayoutDimension(3, -2);
                    c0634n8.m8813g(s31VarM7171L2.m7212w(1));
                    c0634n8.f8278I = typedArray.getString(2);
                    s31VarM7171L2.m7189Q();
                    this.f10803f = c0634n8;
                    this.f10800c = new C0414h8(this, this, c0634n8);
                }
                textArray = typedArray.getTextArray(0);
                if (textArray != null) {
                    ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                    arrayAdapter.setDropDownViewResource(com.aadil.virtual.R.layout.support_simple_spinner_dropdown_item);
                    setAdapter((SpinnerAdapter) arrayAdapter);
                }
                s31VarM7171L.m7189Q();
                this.f10802e = true;
                spinnerAdapter = this.f10801d;
                if (spinnerAdapter != null) {
                    setAdapter(spinnerAdapter);
                    this.f10801d = null;
                }
                this.f10798a.m4355m(attributeSet, com.aadil.virtual.R.attr.spinnerStyle);
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception unused2) {
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i != 0) {
            DialogInterfaceOnClickListenerC0486j8 dialogInterfaceOnClickListenerC0486j9 = new DialogInterfaceOnClickListenerC0486j8(this);
            this.f10803f = dialogInterfaceOnClickListenerC0486j9;
            dialogInterfaceOnClickListenerC0486j9.f6059c = typedArray.getString(2);
        } else if (i == 1) {
            C0634n8 c0634n9 = new C0634n8(this, this.f10799b, attributeSet);
            s31 s31VarM7171L3 = s31.m7171L(this.f10799b, attributeSet, iArr, com.aadil.virtual.R.attr.spinnerStyle);
            this.f10804m = ((TypedArray) s31VarM7171L3.f11802c).getLayoutDimension(3, -2);
            c0634n9.m8813g(s31VarM7171L3.m7212w(1));
            c0634n9.f8278I = typedArray.getString(2);
            s31VarM7171L3.m7189Q();
            this.f10803f = c0634n9;
            this.f10800c = new C0414h8(this, this, c0634n9);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.aadil.virtual.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        s31VarM7171L.m7189Q();
        this.f10802e = true;
        spinnerAdapter = this.f10801d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f10801d = null;
        }
        this.f10798a.m4355m(attributeSet, com.aadil.virtual.R.attr.spinnerStyle);
    }

    /* JADX INFO: renamed from: a */
    public final int m6683a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.f10805n;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0482j4 c0482j4 = this.f10798a;
        if (c0482j4 != null) {
            c0482j4.m4343a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        return interfaceC0716p8 != null ? interfaceC0716p8.mo4400b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        return interfaceC0716p8 != null ? interfaceC0716p8.mo4408n() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f10803f != null ? this.f10804m : super.getDropDownWidth();
    }

    public final InterfaceC0716p8 getInternalPopup() {
        return this.f10803f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        return interfaceC0716p8 != null ? interfaceC0716p8.mo4401d() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f10799b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        return interfaceC0716p8 != null ? interfaceC0716p8.mo4409o() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0482j4 c0482j4 = this.f10798a;
        if (c0482j4 != null) {
            return c0482j4.m4352j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0482j4 c0482j4 = this.f10798a;
        if (c0482j4 != null) {
            return c0482j4.m4353k();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        if (interfaceC0716p8 == null || !interfaceC0716p8.mo4399a()) {
            return;
        }
        interfaceC0716p8.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f10803f == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m6683a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C0671o8 c0671o8 = (C0671o8) parcelable;
        super.onRestoreInstanceState(c0671o8.getSuperState());
        if (!c0671o8.f8885a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0451i8(this, 0));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        C0671o8 c0671o8 = new C0671o8(super.onSaveInstanceState());
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        c0671o8.f8885a = interfaceC0716p8 != null && interfaceC0716p8.mo4399a();
        return c0671o8;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0414h8 c0414h8 = this.f10800c;
        if (c0414h8 == null || !c0414h8.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        if (interfaceC0716p8 == null) {
            return super.performClick();
        }
        if (interfaceC0716p8.mo4399a()) {
            return true;
        }
        interfaceC0716p8.mo4407m(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f10802e) {
            this.f10801d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        if (interfaceC0716p8 != null) {
            Context context = this.f10799b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            C0523k8 c0523k8 = new C0523k8();
            c0523k8.f6659a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                c0523k8.f6660b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                if (!Objects.equals(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                    themedSpinnerAdapter.setDropDownViewTheme(theme);
                }
            }
            interfaceC0716p8.mo4410p(c0523k8);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0482j4 c0482j4 = this.f10798a;
        if (c0482j4 != null) {
            c0482j4.m4357o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0482j4 c0482j4 = this.f10798a;
        if (c0482j4 != null) {
            c0482j4.m4358p(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        if (interfaceC0716p8 == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            interfaceC0716p8.mo4405k(i);
            interfaceC0716p8.mo4406l(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        if (interfaceC0716p8 != null) {
            interfaceC0716p8.mo4404j(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.f10803f != null) {
            this.f10804m = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        if (interfaceC0716p8 != null) {
            interfaceC0716p8.mo4403g(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(xk1.m8590h(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC0716p8 interfaceC0716p8 = this.f10803f;
        if (interfaceC0716p8 != null) {
            interfaceC0716p8.mo4402f(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0482j4 c0482j4 = this.f10798a;
        if (c0482j4 != null) {
            c0482j4.m4366x(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0482j4 c0482j4 = this.f10798a;
        if (c0482j4 != null) {
            c0482j4.m4367y(mode);
        }
    }
}

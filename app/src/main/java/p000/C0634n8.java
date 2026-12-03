package p000;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: n8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0634n8 extends yd1 implements InterfaceC0716p8 {

    /* JADX INFO: renamed from: I */
    public CharSequence f8278I;

    /* JADX INFO: renamed from: J */
    public C0523k8 f8279J;

    /* JADX INFO: renamed from: K */
    public final Rect f8280K;

    /* JADX INFO: renamed from: L */
    public int f8281L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C0754q8 f8282M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0634n8(C0754q8 c0754q8, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.f8282M = c0754q8;
        this.f8280K = new Rect();
        this.f14907u = c0754q8;
        this.f14891E = true;
        this.f14892F.setFocusable(true);
        this.f14908v = new C0560l8(this, 0);
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: f */
    public final void mo4402f(CharSequence charSequence) {
        this.f8278I = charSequence;
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: k */
    public final void mo4405k(int i) {
        this.f8281L = i;
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: m */
    public final void mo4407m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        C0061b8 c0061b8 = this.f14892F;
        boolean zIsShowing = c0061b8.isShowing();
        m5570s();
        c0061b8.setInputMethodMode(2);
        mo5360c();
        yc0 yc0Var = this.f14895c;
        yc0Var.setChoiceMode(1);
        yc0Var.setTextDirection(i);
        yc0Var.setTextAlignment(i2);
        C0754q8 c0754q8 = this.f8282M;
        int selectedItemPosition = c0754q8.getSelectedItemPosition();
        yc0 yc0Var2 = this.f14895c;
        if (c0061b8.isShowing() && yc0Var2 != null) {
            yc0Var2.setListSelectionHidden(false);
            yc0Var2.setSelection(selectedItemPosition);
            if (yc0Var2.getChoiceMode() != 0) {
                yc0Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = c0754q8.getViewTreeObserver()) == null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC0451i8 viewTreeObserverOnGlobalLayoutListenerC0451i8 = new ViewTreeObserverOnGlobalLayoutListenerC0451i8(this, 1);
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC0451i8);
        c0061b8.setOnDismissListener(new C0597m8(this, viewTreeObserverOnGlobalLayoutListenerC0451i8));
    }

    @Override // p000.InterfaceC0716p8
    /* JADX INFO: renamed from: o */
    public final CharSequence mo4409o() {
        return this.f8278I;
    }

    @Override // p000.yd1, p000.InterfaceC0716p8
    /* JADX INFO: renamed from: p */
    public final void mo4410p(ListAdapter listAdapter) {
        super.mo4410p(listAdapter);
        this.f8279J = (C0523k8) listAdapter;
    }

    /* JADX INFO: renamed from: s */
    public final void m5570s() {
        int i;
        C0061b8 c0061b8 = this.f14892F;
        Drawable background = c0061b8.getBackground();
        C0754q8 c0754q8 = this.f8282M;
        Rect rect = c0754q8.f10805n;
        if (background != null) {
            background.getPadding(rect);
            boolean z = m03.f7574a;
            i = c0754q8.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = c0754q8.getPaddingLeft();
        int paddingRight = c0754q8.getPaddingRight();
        int width = c0754q8.getWidth();
        int i2 = c0754q8.f10804m;
        if (i2 == -2) {
            int iM6683a = c0754q8.m6683a(this.f8279J, c0061b8.getBackground());
            int i3 = (c0754q8.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iM6683a > i3) {
                iM6683a = i3;
            }
            m8817r(Math.max(iM6683a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            m8817r((width - paddingLeft) - paddingRight);
        } else {
            m8817r(i2);
        }
        boolean z2 = m03.f7574a;
        this.f14898f = c0754q8.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f14897e) - this.f8281L) + i : paddingLeft + this.f8281L + i;
    }
}

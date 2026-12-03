package p000;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class mr2 implements sl1 {

    /* JADX INFO: renamed from: a */
    public el1 f7996a;

    /* JADX INFO: renamed from: b */
    public hl1 f7997b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Toolbar f7998c;

    public mr2(Toolbar toolbar) {
        this.f7998c = toolbar;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: b */
    public final boolean mo5126b(hl1 hl1Var) {
        Toolbar toolbar = this.f7998c;
        KeyEvent.Callback callback = toolbar.f577o;
        if (callback instanceof InterfaceC0434hs) {
            ((jl1) ((InterfaceC0434hs) callback)).f6251a.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f577o);
        toolbar.removeView(toolbar.f576n);
        toolbar.f577o = null;
        ArrayList arrayList = toolbar.f556K;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f7997b = null;
        toolbar.requestLayout();
        hl1Var.f5039I = false;
        hl1Var.f5053t.m2771p(false);
        toolbar.m360t();
        return true;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: g */
    public final boolean mo5129g(hl1 hl1Var) {
        Toolbar toolbar = this.f7998c;
        toolbar.m347c();
        ViewParent parent = toolbar.f576n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f576n);
            }
            toolbar.addView(toolbar.f576n);
        }
        View actionView = hl1Var.getActionView();
        toolbar.f577o = actionView;
        this.f7997b = hl1Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f577o);
            }
            nr2 nr2VarM341h = Toolbar.m341h();
            nr2VarM341h.f8651a = (toolbar.f582t & 112) | 8388611;
            nr2VarM341h.f8652b = 2;
            toolbar.f577o.setLayoutParams(nr2VarM341h);
            toolbar.addView(toolbar.f577o);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((nr2) childAt.getLayoutParams()).f8652b != 2 && childAt != toolbar.f569a) {
                toolbar.removeViewAt(childCount);
                toolbar.f556K.add(childAt);
            }
        }
        toolbar.requestLayout();
        hl1Var.f5039I = true;
        hl1Var.f5053t.m2771p(false);
        KeyEvent.Callback callback = toolbar.f577o;
        if (callback instanceof InterfaceC0434hs) {
            ((jl1) ((InterfaceC0434hs) callback)).f6251a.onActionViewExpanded();
        }
        toolbar.m360t();
        return true;
    }

    @Override // p000.sl1
    public final int getId() {
        return 0;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: i */
    public final void mo5130i(Context context, el1 el1Var) {
        hl1 hl1Var;
        el1 el1Var2 = this.f7996a;
        if (el1Var2 != null && (hl1Var = this.f7997b) != null) {
            el1Var2.mo2759d(hl1Var);
        }
        this.f7996a = el1Var;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: j */
    public final void mo5131j(boolean z) {
        if (this.f7997b != null) {
            el1 el1Var = this.f7996a;
            if (el1Var != null) {
                int size = el1Var.f3554f.size();
                for (int i = 0; i < size; i++) {
                    if (this.f7996a.getItem(i) == this.f7997b) {
                        return;
                    }
                }
            }
            mo5126b(this.f7997b);
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: k */
    public final boolean mo5132k(im2 im2Var) {
        return false;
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

    @Override // p000.sl1
    /* JADX INFO: renamed from: d */
    public final void mo5127d(Parcelable parcelable) {
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: f */
    public final void mo5128f(el1 el1Var, boolean z) {
    }
}

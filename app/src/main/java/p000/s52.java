package p000;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class s52 extends C1044y1 {

    /* JADX INFO: renamed from: d */
    public final RecyclerView f11834d;

    /* JADX INFO: renamed from: e */
    public final r52 f11835e;

    public s52(RecyclerView recyclerView) {
        this.f11834d = recyclerView;
        r52 r52Var = this.f11835e;
        if (r52Var != null) {
            this.f11835e = r52Var;
        } else {
            this.f11835e = new r52(this);
        }
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: c */
    public final void mo2701c(View view, AccessibilityEvent accessibilityEvent) {
        super.mo2701c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f11834d.m503I()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo467U(accessibilityEvent);
        }
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: d */
    public final void mo1798d(View view, C0517k2 c0517k2) {
        this.f14657a.onInitializeAccessibilityNodeInfo(view, c0517k2.f6481a);
        RecyclerView recyclerView = this.f11834d;
        if (recyclerView.m503I() || recyclerView.getLayoutManager() == null) {
            return;
        }
        b52 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f1155b;
        layoutManager.mo946V(recyclerView2.f757b, recyclerView2.f774m0, c0517k2);
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: g */
    public final boolean mo2702g(View view, int i, Bundle bundle) {
        if (super.mo2702g(view, i, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f11834d;
        if (recyclerView.m503I() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        b52 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f1155b;
        return layoutManager.mo949i0(recyclerView2.f757b, recyclerView2.f774m0, i, bundle);
    }
}

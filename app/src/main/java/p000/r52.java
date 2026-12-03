package p000;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r52 extends C1044y1 {

    /* JADX INFO: renamed from: d */
    public final s52 f11373d;

    /* JADX INFO: renamed from: e */
    public final WeakHashMap f11374e = new WeakHashMap();

    public r52(s52 s52Var) {
        this.f11373d = s52Var;
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: a */
    public final boolean mo6912a(View view, AccessibilityEvent accessibilityEvent) {
        C1044y1 c1044y1 = (C1044y1) this.f11374e.get(view);
        return c1044y1 != null ? c1044y1.mo6912a(view, accessibilityEvent) : this.f14657a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: b */
    public final C0777qv mo6913b(View view) {
        C1044y1 c1044y1 = (C1044y1) this.f11374e.get(view);
        return c1044y1 != null ? c1044y1.mo6913b(view) : super.mo6913b(view);
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: c */
    public final void mo2701c(View view, AccessibilityEvent accessibilityEvent) {
        C1044y1 c1044y1 = (C1044y1) this.f11374e.get(view);
        if (c1044y1 != null) {
            c1044y1.mo2701c(view, accessibilityEvent);
        } else {
            super.mo2701c(view, accessibilityEvent);
        }
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: d */
    public final void mo1798d(View view, C0517k2 c0517k2) {
        AccessibilityNodeInfo accessibilityNodeInfo = c0517k2.f6481a;
        s52 s52Var = this.f11373d;
        RecyclerView recyclerView = s52Var.f11834d;
        RecyclerView recyclerView2 = s52Var.f11834d;
        boolean zM503I = recyclerView.m503I();
        View.AccessibilityDelegate accessibilityDelegate = this.f14657a;
        if (zM503I || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        recyclerView2.getLayoutManager().m947X(view, c0517k2);
        C1044y1 c1044y1 = (C1044y1) this.f11374e.get(view);
        if (c1044y1 != null) {
            c1044y1.mo1798d(view, c0517k2);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: e */
    public final void mo1799e(View view, AccessibilityEvent accessibilityEvent) {
        C1044y1 c1044y1 = (C1044y1) this.f11374e.get(view);
        if (c1044y1 != null) {
            c1044y1.mo1799e(view, accessibilityEvent);
        } else {
            super.mo1799e(view, accessibilityEvent);
        }
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: f */
    public final boolean mo6914f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C1044y1 c1044y1 = (C1044y1) this.f11374e.get(viewGroup);
        return c1044y1 != null ? c1044y1.mo6914f(viewGroup, view, accessibilityEvent) : this.f14657a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: g */
    public final boolean mo2702g(View view, int i, Bundle bundle) {
        s52 s52Var = this.f11373d;
        RecyclerView recyclerView = s52Var.f11834d;
        RecyclerView recyclerView2 = s52Var.f11834d;
        if (recyclerView.m503I() || recyclerView2.getLayoutManager() == null) {
            return super.mo2702g(view, i, bundle);
        }
        C1044y1 c1044y1 = (C1044y1) this.f11374e.get(view);
        if (c1044y1 != null) {
            if (c1044y1.mo2702g(view, i, bundle)) {
                return true;
            }
        } else if (super.mo2702g(view, i, bundle)) {
            return true;
        }
        h52 h52Var = recyclerView2.getLayoutManager().f1155b.f757b;
        return false;
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: h */
    public final void mo6915h(View view, int i) {
        C1044y1 c1044y1 = (C1044y1) this.f11374e.get(view);
        if (c1044y1 != null) {
            c1044y1.mo6915h(view, i);
        } else {
            super.mo6915h(view, i);
        }
    }

    @Override // p000.C1044y1
    /* JADX INFO: renamed from: i */
    public final void mo6916i(View view, AccessibilityEvent accessibilityEvent) {
        C1044y1 c1044y1 = (C1044y1) this.f11374e.get(view);
        if (c1044y1 != null) {
            c1044y1.mo6916i(view, accessibilityEvent);
        } else {
            super.mo6916i(view, accessibilityEvent);
        }
    }
}

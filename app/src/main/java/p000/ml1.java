package p000;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public abstract class ml1 implements qg2, sl1, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Rect f7902a;

    /* JADX INFO: renamed from: o */
    public static int m5381o(ListAdapter listAdapter, Context context, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i2 = 0;
        int i3 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i4, view, frameLayout);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: b */
    public final boolean mo5126b(hl1 hl1Var) {
        return false;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: g */
    public final boolean mo5129g(hl1 hl1Var) {
        return false;
    }

    @Override // p000.sl1
    public final int getId() {
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo5363n(el1 el1Var);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (bl1) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (bl1) listAdapter).f1333a.m2772q((MenuItem) listAdapter.getItem(i), this, !(this instanceof ViewOnKeyListenerC0954vm) ? 0 : 4);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo5364p(View view);

    /* JADX INFO: renamed from: q */
    public abstract void mo5365q(boolean z);

    /* JADX INFO: renamed from: r */
    public abstract void mo5366r(int i);

    /* JADX INFO: renamed from: s */
    public abstract void mo5367s(int i);

    /* JADX INFO: renamed from: t */
    public abstract void mo5368t(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: u */
    public abstract void mo5369u(boolean z);

    /* JADX INFO: renamed from: v */
    public abstract void mo5370v(int i);

    @Override // p000.sl1
    /* JADX INFO: renamed from: i */
    public final void mo5130i(Context context, el1 el1Var) {
    }
}

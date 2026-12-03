package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: loaded from: classes.dex */
public final class pl1 extends yc0 {

    /* JADX INFO: renamed from: s */
    public final int f10370s;

    /* JADX INFO: renamed from: t */
    public final int f10371t;

    /* JADX INFO: renamed from: u */
    public gl1 f10372u;

    /* JADX INFO: renamed from: v */
    public hl1 f10373v;

    public pl1(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f10370s = 21;
            this.f10371t = 22;
        } else {
            this.f10370s = 22;
            this.f10371t = 21;
        }
    }

    @Override // p000.yc0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        bl1 bl1Var;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.f10372u != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                bl1Var = (bl1) headerViewListAdapter.getWrappedAdapter();
            } else {
                bl1Var = (bl1) adapter;
                headersCount = 0;
            }
            hl1 hl1VarM1097b = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= bl1Var.getCount()) ? null : bl1Var.getItem(i);
            hl1 hl1Var = this.f10373v;
            if (hl1Var != hl1VarM1097b) {
                el1 el1Var = bl1Var.f1333a;
                if (hl1Var != null) {
                    this.f10372u.mo3418e(el1Var, hl1Var);
                }
                this.f10373v = hl1VarM1097b;
                if (hl1VarM1097b != null) {
                    this.f10372u.mo3419i(el1Var, hl1VarM1097b);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.f10370s) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.f10371t) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (bl1) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (bl1) adapter).f1333a.m2758c(false);
        return true;
    }

    public void setHoverListener(gl1 gl1Var) {
        this.f10372u = gl1Var;
    }

    @Override // p000.yc0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}

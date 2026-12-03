package p000;

import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
public final class kl1 implements MenuItem.OnActionExpandListener {

    /* JADX INFO: renamed from: a */
    public final MenuItem.OnActionExpandListener f6838a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ll1 f6839b;

    public kl1(ll1 ll1Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f6839b = ll1Var;
        this.f6838a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f6838a.onMenuItemActionCollapse(this.f6839b.m6622i(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f6838a.onMenuItemActionExpand(this.f6839b.m6622i(menuItem));
    }
}

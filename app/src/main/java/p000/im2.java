package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class im2 extends el1 implements SubMenu {

    /* JADX INFO: renamed from: F */
    public final el1 f5666F;

    /* JADX INFO: renamed from: G */
    public final hl1 f5667G;

    public im2(Context context, el1 el1Var, hl1 hl1Var) {
        super(context);
        this.f5666F = el1Var;
        this.f5667G = hl1Var;
    }

    @Override // p000.el1
    /* JADX INFO: renamed from: d */
    public final boolean mo2759d(hl1 hl1Var) {
        return this.f5666F.mo2759d(hl1Var);
    }

    @Override // p000.el1
    /* JADX INFO: renamed from: e */
    public final boolean mo2760e(el1 el1Var, MenuItem menuItem) {
        return super.mo2760e(el1Var, menuItem) || this.f5666F.mo2760e(el1Var, menuItem);
    }

    @Override // p000.el1
    /* JADX INFO: renamed from: f */
    public final boolean mo2761f(hl1 hl1Var) {
        return this.f5666F.mo2761f(hl1Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f5667G;
    }

    @Override // p000.el1
    /* JADX INFO: renamed from: j */
    public final String mo2765j() {
        hl1 hl1Var = this.f5667G;
        int i = hl1Var != null ? hl1Var.f5040a : 0;
        if (i == 0) {
            return null;
        }
        return hl0.m3740e(i, "android:menu:actionviewstates:");
    }

    @Override // p000.el1
    /* JADX INFO: renamed from: k */
    public final el1 mo2766k() {
        return this.f5666F.mo2766k();
    }

    @Override // p000.el1
    /* JADX INFO: renamed from: m */
    public final boolean mo2768m() {
        return this.f5666F.mo2768m();
    }

    @Override // p000.el1
    /* JADX INFO: renamed from: n */
    public final boolean mo2769n() {
        return this.f5666F.mo2769n();
    }

    @Override // p000.el1
    /* JADX INFO: renamed from: o */
    public final boolean mo2770o() {
        return this.f5666F.mo2770o();
    }

    @Override // p000.el1, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.f5666F.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m2776u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m2776u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m2776u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f5667G.setIcon(drawable);
        return this;
    }

    @Override // p000.el1, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.f5666F.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.f5667G.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        m2776u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        m2776u(i, null, 0, null, null);
        return this;
    }
}

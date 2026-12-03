package p000;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: h3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0409h3 implements bn2 {

    /* JADX INFO: renamed from: a */
    public CharSequence f4793a;

    /* JADX INFO: renamed from: b */
    public CharSequence f4794b;

    /* JADX INFO: renamed from: c */
    public Intent f4795c;

    /* JADX INFO: renamed from: d */
    public char f4796d;

    /* JADX INFO: renamed from: e */
    public int f4797e;

    /* JADX INFO: renamed from: f */
    public char f4798f;

    /* JADX INFO: renamed from: m */
    public int f4799m;

    /* JADX INFO: renamed from: n */
    public Drawable f4800n;

    /* JADX INFO: renamed from: o */
    public Context f4801o;

    /* JADX INFO: renamed from: p */
    public CharSequence f4802p;

    /* JADX INFO: renamed from: q */
    public CharSequence f4803q;

    /* JADX INFO: renamed from: r */
    public ColorStateList f4804r;

    /* JADX INFO: renamed from: s */
    public PorterDuff.Mode f4805s;

    /* JADX INFO: renamed from: t */
    public boolean f4806t;

    /* JADX INFO: renamed from: u */
    public boolean f4807u;

    /* JADX INFO: renamed from: v */
    public int f4808v;

    @Override // p000.bn2
    /* JADX INFO: renamed from: a */
    public final bn2 mo1118a(il1 il1Var) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.bn2
    /* JADX INFO: renamed from: b */
    public final il1 mo1119b() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m3606c() {
        Drawable drawable = this.f4800n;
        if (drawable != null) {
            if (this.f4806t || this.f4807u) {
                this.f4800n = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f4800n = drawableMutate;
                if (this.f4806t) {
                    drawableMutate.setTintList(this.f4804r);
                }
                if (this.f4807u) {
                    this.f4800n.setTintMode(this.f4805s);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f4799m;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f4798f;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f4802p;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f4800n;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f4804r;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f4805s;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f4795c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f4797e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f4796d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f4793a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f4794b;
        return charSequence != null ? charSequence : this.f4793a;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f4803q;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f4808v & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f4808v & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f4808v & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f4808v & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.bn2, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        this.f4798f = Character.toLowerCase(c);
        this.f4799m = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        this.f4808v = (z ? 1 : 0) | (this.f4808v & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        this.f4808v = (z ? 2 : 0) | (this.f4808v & (-3));
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final bn2 setContentDescription(CharSequence charSequence) {
        this.f4802p = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.f4808v = (z ? 16 : 0) | (this.f4808v & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.f4800n = this.f4801o.getDrawable(i);
        m3606c();
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f4804r = colorStateList;
        this.f4806t = true;
        m3606c();
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f4805s = mode;
        this.f4807u = true;
        m3606c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f4795c = intent;
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        this.f4796d = c;
        this.f4797e = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.bn2, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f4796d = c;
        this.f4797e = KeyEvent.normalizeMetaState(i);
        this.f4798f = Character.toLowerCase(c2);
        this.f4799m = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        this.f4793a = this.f4801o.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f4794b = charSequence;
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final bn2 setTooltipText(CharSequence charSequence) {
        this.f4803q = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        this.f4808v = (this.f4808v & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f4802p = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f4803q = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        this.f4796d = c;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f4800n = drawable;
        m3606c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        this.f4798f = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f4793a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.f4796d = c;
        this.f4798f = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        return this;
    }
}

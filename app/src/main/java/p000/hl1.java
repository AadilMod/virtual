package p000;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class hl1 implements bn2 {

    /* JADX INFO: renamed from: E */
    public int f5035E;

    /* JADX INFO: renamed from: F */
    public View f5036F;

    /* JADX INFO: renamed from: G */
    public il1 f5037G;

    /* JADX INFO: renamed from: H */
    public MenuItem.OnActionExpandListener f5038H;

    /* JADX INFO: renamed from: a */
    public final int f5040a;

    /* JADX INFO: renamed from: b */
    public final int f5041b;

    /* JADX INFO: renamed from: c */
    public final int f5042c;

    /* JADX INFO: renamed from: d */
    public final int f5043d;

    /* JADX INFO: renamed from: e */
    public CharSequence f5044e;

    /* JADX INFO: renamed from: f */
    public CharSequence f5045f;

    /* JADX INFO: renamed from: m */
    public Intent f5046m;

    /* JADX INFO: renamed from: n */
    public char f5047n;

    /* JADX INFO: renamed from: p */
    public char f5049p;

    /* JADX INFO: renamed from: r */
    public Drawable f5051r;

    /* JADX INFO: renamed from: t */
    public final el1 f5053t;

    /* JADX INFO: renamed from: u */
    public im2 f5054u;

    /* JADX INFO: renamed from: v */
    public MenuItem.OnMenuItemClickListener f5055v;

    /* JADX INFO: renamed from: w */
    public CharSequence f5056w;

    /* JADX INFO: renamed from: x */
    public CharSequence f5057x;

    /* JADX INFO: renamed from: o */
    public int f5048o = 4096;

    /* JADX INFO: renamed from: q */
    public int f5050q = 4096;

    /* JADX INFO: renamed from: s */
    public int f5052s = 0;

    /* JADX INFO: renamed from: y */
    public ColorStateList f5058y = null;

    /* JADX INFO: renamed from: z */
    public PorterDuff.Mode f5059z = null;

    /* JADX INFO: renamed from: A */
    public boolean f5031A = false;

    /* JADX INFO: renamed from: B */
    public boolean f5032B = false;

    /* JADX INFO: renamed from: C */
    public boolean f5033C = false;

    /* JADX INFO: renamed from: D */
    public int f5034D = 16;

    /* JADX INFO: renamed from: I */
    public boolean f5039I = false;

    public hl1(el1 el1Var, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f5053t = el1Var;
        this.f5040a = i2;
        this.f5041b = i;
        this.f5042c = i3;
        this.f5043d = i4;
        this.f5044e = charSequence;
        this.f5035E = i5;
    }

    /* JADX INFO: renamed from: c */
    public static void m3751c(int i, int i2, String str, StringBuilder sb) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // p000.bn2
    /* JADX INFO: renamed from: a */
    public final bn2 mo1118a(il1 il1Var) {
        this.f5036F = null;
        this.f5037G = il1Var;
        this.f5053t.m2771p(true);
        il1 il1Var2 = this.f5037G;
        if (il1Var2 != null) {
            il1Var2.f5654a = new w73(this);
            il1Var2.f5655b.setVisibilityListener(il1Var2);
        }
        return this;
    }

    @Override // p000.bn2
    /* JADX INFO: renamed from: b */
    public final il1 mo1119b() {
        return this.f5037G;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f5035E & 8) == 0) {
            return false;
        }
        if (this.f5036F == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f5038H;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f5053t.mo2759d(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final Drawable m3752d(Drawable drawable) {
        if (drawable != null && this.f5033C && (this.f5031A || this.f5032B)) {
            drawable = drawable.mutate();
            if (this.f5031A) {
                drawable.setTintList(this.f5058y);
            }
            if (this.f5032B) {
                drawable.setTintMode(this.f5059z);
            }
            this.f5033C = false;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3753e() {
        il1 il1Var;
        if ((this.f5035E & 8) != 0) {
            if (this.f5036F == null && (il1Var = this.f5037G) != null) {
                this.f5036F = il1Var.f5655b.onCreateActionView(this);
            }
            if (this.f5036F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!m3753e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f5038H;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f5053t.mo2761f(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m3754f(boolean z) {
        int i = this.f5034D;
        if (z) {
            this.f5034D = i | 32;
        } else {
            this.f5034D = i & (-33);
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f5036F;
        if (view != null) {
            return view;
        }
        il1 il1Var = this.f5037G;
        if (il1Var == null) {
            return null;
        }
        View viewOnCreateActionView = il1Var.f5655b.onCreateActionView(this);
        this.f5036F = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f5050q;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f5049p;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f5056w;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f5041b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f5051r;
        if (drawable != null) {
            return m3752d(drawable);
        }
        int i = this.f5052s;
        if (i == 0) {
            return null;
        }
        Drawable drawableM8590h = xk1.m8590h(this.f5053t.f3549a, i);
        this.f5052s = 0;
        this.f5051r = drawableM8590h;
        return m3752d(drawableM8590h);
    }

    @Override // p000.bn2, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f5058y;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f5059z;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f5046m;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f5040a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f5048o;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f5047n;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f5042c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f5054u;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f5044e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f5045f;
        return charSequence != null ? charSequence : this.f5044e;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f5057x;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f5054u != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f5039I;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f5034D & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f5034D & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f5034D & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        il1 il1Var = this.f5037G;
        if (il1Var == null || !il1Var.f5655b.overridesItemVisibility()) {
            return (this.f5034D & 8) == 0;
        }
        return (this.f5034D & 8) == 0 && this.f5037G.f5655b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        int i2;
        el1 el1Var = this.f5053t;
        Context context = el1Var.f3549a;
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false);
        this.f5036F = viewInflate;
        this.f5037G = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i2 = this.f5040a) > 0) {
            viewInflate.setId(i2);
        }
        el1Var.f3559q = true;
        el1Var.m2771p(true);
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f5049p == c && this.f5050q == i) {
            return this;
        }
        this.f5049p = Character.toLowerCase(c);
        this.f5050q = KeyEvent.normalizeMetaState(i);
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i = this.f5034D;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.f5034D = i2;
        if (i != i2) {
            this.f5053t.m2771p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        int i = this.f5034D;
        int i2 = i & 4;
        el1 el1Var = this.f5053t;
        if (i2 == 0) {
            int i3 = (i & (-3)) | (z ? 2 : 0);
            this.f5034D = i3;
            if (i != i3) {
                el1Var.m2771p(false);
            }
            return this;
        }
        ArrayList arrayList = el1Var.f3554f;
        int size = arrayList.size();
        el1Var.m2778w();
        for (int i4 = 0; i4 < size; i4++) {
            hl1 hl1Var = (hl1) arrayList.get(i4);
            if (hl1Var.f5041b == this.f5041b && (hl1Var.f5034D & 4) != 0 && hl1Var.isCheckable()) {
                boolean z2 = hl1Var == this;
                int i5 = hl1Var.f5034D;
                int i6 = (z2 ? 2 : 0) | (i5 & (-3));
                hl1Var.f5034D = i6;
                if (i5 != i6) {
                    hl1Var.f5053t.m2771p(false);
                }
            }
        }
        el1Var.m2777v();
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final bn2 setContentDescription(CharSequence charSequence) {
        this.f5056w = charSequence;
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        int i = this.f5034D;
        if (z) {
            this.f5034D = i | 16;
        } else {
            this.f5034D = i & (-17);
        }
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.f5051r = null;
        this.f5052s = i;
        this.f5033C = true;
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f5058y = colorStateList;
        this.f5031A = true;
        this.f5033C = true;
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f5059z = mode;
        this.f5032B = true;
        this.f5033C = true;
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f5046m = intent;
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        if (this.f5047n == c && this.f5048o == i) {
            return this;
        }
        this.f5047n = c;
        this.f5048o = KeyEvent.normalizeMetaState(i);
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f5038H = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f5055v = onMenuItemClickListener;
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f5047n = c;
        this.f5048o = KeyEvent.normalizeMetaState(i);
        this.f5049p = Character.toLowerCase(c2);
        this.f5050q = KeyEvent.normalizeMetaState(i2);
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            pt1.m6581o("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
            return;
        }
        this.f5035E = i;
        el1 el1Var = this.f5053t;
        el1Var.f3559q = true;
        el1Var.m2771p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f5044e = charSequence;
        this.f5053t.m2771p(false);
        im2 im2Var = this.f5054u;
        if (im2Var != null) {
            im2Var.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f5045f = charSequence;
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // p000.bn2, android.view.MenuItem
    public final bn2 setTooltipText(CharSequence charSequence) {
        this.f5057x = charSequence;
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        int i = this.f5034D;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.f5034D = i2;
        if (i != i2) {
            el1 el1Var = this.f5053t;
            el1Var.f3556n = true;
            el1Var.m2771p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f5044e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f5052s = 0;
        this.f5051r = drawable;
        this.f5033C = true;
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        setTitle(this.f5053t.f3549a.getString(i));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.f5047n == c) {
            return this;
        }
        this.f5047n = c;
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.f5047n = c;
        this.f5049p = Character.toLowerCase(c2);
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.f5049p == c) {
            return this;
        }
        this.f5049p = Character.toLowerCase(c);
        this.f5053t.m2771p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i;
        this.f5036F = view;
        this.f5037G = null;
        if (view != null && view.getId() == -1 && (i = this.f5040a) > 0) {
            view.setId(i);
        }
        el1 el1Var = this.f5053t;
        el1Var.f3559q = true;
        el1Var.m2771p(true);
        return this;
    }
}

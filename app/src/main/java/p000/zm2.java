package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public final class zm2 {

    /* JADX INFO: renamed from: A */
    public CharSequence f15611A;

    /* JADX INFO: renamed from: B */
    public CharSequence f15612B;

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ an2 f15615E;

    /* JADX INFO: renamed from: a */
    public final Menu f15616a;

    /* JADX INFO: renamed from: h */
    public boolean f15623h;

    /* JADX INFO: renamed from: i */
    public int f15624i;

    /* JADX INFO: renamed from: j */
    public int f15625j;

    /* JADX INFO: renamed from: k */
    public CharSequence f15626k;

    /* JADX INFO: renamed from: l */
    public CharSequence f15627l;

    /* JADX INFO: renamed from: m */
    public int f15628m;

    /* JADX INFO: renamed from: n */
    public char f15629n;

    /* JADX INFO: renamed from: o */
    public int f15630o;

    /* JADX INFO: renamed from: p */
    public char f15631p;

    /* JADX INFO: renamed from: q */
    public int f15632q;

    /* JADX INFO: renamed from: r */
    public int f15633r;

    /* JADX INFO: renamed from: s */
    public boolean f15634s;

    /* JADX INFO: renamed from: t */
    public boolean f15635t;

    /* JADX INFO: renamed from: u */
    public boolean f15636u;

    /* JADX INFO: renamed from: v */
    public int f15637v;

    /* JADX INFO: renamed from: w */
    public int f15638w;

    /* JADX INFO: renamed from: x */
    public String f15639x;

    /* JADX INFO: renamed from: y */
    public String f15640y;

    /* JADX INFO: renamed from: z */
    public il1 f15641z;

    /* JADX INFO: renamed from: C */
    public ColorStateList f15613C = null;

    /* JADX INFO: renamed from: D */
    public PorterDuff.Mode f15614D = null;

    /* JADX INFO: renamed from: b */
    public int f15617b = 0;

    /* JADX INFO: renamed from: c */
    public int f15618c = 0;

    /* JADX INFO: renamed from: d */
    public int f15619d = 0;

    /* JADX INFO: renamed from: e */
    public int f15620e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f15621f = true;

    /* JADX INFO: renamed from: g */
    public boolean f15622g = true;

    public zm2(an2 an2Var, Menu menu) {
        this.f15615E = an2Var;
        this.f15616a = menu;
    }

    /* JADX INFO: renamed from: a */
    public final Object m9227a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f15615E.f360c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9228b(MenuItem menuItem) {
        an2 an2Var = this.f15615E;
        Context context = an2Var.f360c;
        boolean z = false;
        menuItem.setChecked(this.f15634s).setVisible(this.f15635t).setEnabled(this.f15636u).setCheckable(this.f15633r >= 1).setTitleCondensed(this.f15627l).setIcon(this.f15628m);
        int i = this.f15637v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.f15640y != null) {
            if (context.isRestricted()) {
                C0933v1.m7860g("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            if (an2Var.f361d == null) {
                an2Var.f361d = an2.m300a(context);
            }
            Object obj = an2Var.f361d;
            String str = this.f15640y;
            ym2 ym2Var = new ym2();
            ym2Var.f15043b = obj;
            Class<?> cls = obj.getClass();
            try {
                ym2Var.f15044c = cls.getMethod(str, ym2.f15041d);
                menuItem.setOnMenuItemClickListener(ym2Var);
            } catch (Exception e) {
                StringBuilder sbM5073n = li2.m5073n("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbM5073n.append(cls.getName());
                InflateException inflateException = new InflateException(sbM5073n.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.f15633r >= 2) {
            if (menuItem instanceof hl1) {
                hl1 hl1Var = (hl1) menuItem;
                hl1Var.f5034D = (hl1Var.f5034D & (-5)) | 4;
            } else if (menuItem instanceof ll1) {
                ll1 ll1Var = (ll1) menuItem;
                bn2 bn2Var = ll1Var.f7334c;
                try {
                    if (ll1Var.f7335d == null) {
                        ll1Var.f7335d = bn2Var.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    ll1Var.f7335d.invoke(bn2Var, Boolean.TRUE);
                } catch (Exception e2) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str2 = this.f15639x;
        if (str2 != null) {
            menuItem.setActionView((View) m9227a(str2, an2.f356e, an2Var.f358a));
            z = true;
        }
        int i2 = this.f15638w;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        il1 il1Var = this.f15641z;
        if (il1Var != null) {
            if (menuItem instanceof bn2) {
                ((bn2) menuItem).mo1118a(il1Var);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f15611A;
        boolean z2 = menuItem instanceof bn2;
        if (z2) {
            ((bn2) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0595m6.m5244l(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f15612B;
        if (z2) {
            ((bn2) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0595m6.m5252t(menuItem, charSequence2);
        }
        char c = this.f15629n;
        int i3 = this.f15630o;
        if (z2) {
            ((bn2) menuItem).setAlphabeticShortcut(c, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0595m6.m5242j(menuItem, c, i3);
        }
        char c2 = this.f15631p;
        int i4 = this.f15632q;
        if (z2) {
            ((bn2) menuItem).setNumericShortcut(c2, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0595m6.m5248p(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.f15614D;
        if (mode != null) {
            if (z2) {
                ((bn2) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0595m6.m5247o(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f15613C;
        if (colorStateList != null) {
            if (z2) {
                ((bn2) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0595m6.m5246n(menuItem, colorStateList);
            }
        }
    }
}

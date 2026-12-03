package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public class vl1 extends AbstractC0746q1 implements Menu {

    /* JADX INFO: renamed from: c */
    public final el1 f13412c;

    public vl1(Context context, el1 el1Var) {
        super(context);
        if (el1Var != null) {
            this.f13412c = el1Var;
        } else {
            pt1.m6581o("Wrapped Object can not be null.");
            throw null;
        }
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m6622i(this.f13412c.mo2756a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f13412c.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = m6622i(menuItemArr2[i5]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f13412c.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        ah2 ah2Var = (ah2) this.f10622b;
        if (ah2Var != null) {
            ah2Var.clear();
        }
        this.f13412c.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f13412c.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        return m6622i(this.f13412c.findItem(i));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return m6622i(this.f13412c.getItem(i));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f13412c.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.f13412c.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return this.f13412c.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.f13412c.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        if (((ah2) this.f10622b) != null) {
            int i2 = 0;
            while (true) {
                ah2 ah2Var = (ah2) this.f10622b;
                if (i2 >= ah2Var.f277c) {
                    break;
                }
                if (((bn2) ah2Var.m213g(i2)).getGroupId() == i) {
                    ((ah2) this.f10622b).mo215i(i2);
                    i2--;
                }
                i2++;
            }
        }
        this.f13412c.removeGroup(i);
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        if (((ah2) this.f10622b) != null) {
            int i2 = 0;
            while (true) {
                ah2 ah2Var = (ah2) this.f10622b;
                if (i2 >= ah2Var.f277c) {
                    break;
                }
                if (((bn2) ah2Var.m213g(i2)).getItemId() == i) {
                    ((ah2) this.f10622b).mo215i(i2);
                    break;
                }
                i2++;
            }
        }
        this.f13412c.removeItem(i);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        this.f13412c.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        this.f13412c.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        this.f13412c.setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.f13412c.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f13412c.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return this.f13412c.addSubMenu(i);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return this.f13412c.addSubMenu(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return this.f13412c.addSubMenu(i, i2, i3, i4);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return m6622i(this.f13412c.add(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m6622i(this.f13412c.mo2756a(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return m6622i(this.f13412c.add(i, i2, i3, i4));
    }
}

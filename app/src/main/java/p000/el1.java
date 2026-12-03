package p000;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class el1 implements Menu {

    /* JADX INFO: renamed from: E */
    public static final int[] f3544E = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: B */
    public hl1 f3546B;

    /* JADX INFO: renamed from: D */
    public boolean f3548D;

    /* JADX INFO: renamed from: a */
    public final Context f3549a;

    /* JADX INFO: renamed from: b */
    public final Resources f3550b;

    /* JADX INFO: renamed from: c */
    public boolean f3551c;

    /* JADX INFO: renamed from: d */
    public final boolean f3552d;

    /* JADX INFO: renamed from: e */
    public cl1 f3553e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f3554f;

    /* JADX INFO: renamed from: m */
    public final ArrayList f3555m;

    /* JADX INFO: renamed from: n */
    public boolean f3556n;

    /* JADX INFO: renamed from: o */
    public final ArrayList f3557o;

    /* JADX INFO: renamed from: p */
    public final ArrayList f3558p;

    /* JADX INFO: renamed from: q */
    public boolean f3559q;

    /* JADX INFO: renamed from: s */
    public CharSequence f3561s;

    /* JADX INFO: renamed from: t */
    public Drawable f3562t;

    /* JADX INFO: renamed from: u */
    public View f3563u;

    /* JADX INFO: renamed from: r */
    public int f3560r = 0;

    /* JADX INFO: renamed from: v */
    public boolean f3564v = false;

    /* JADX INFO: renamed from: w */
    public boolean f3565w = false;

    /* JADX INFO: renamed from: x */
    public boolean f3566x = false;

    /* JADX INFO: renamed from: y */
    public boolean f3567y = false;

    /* JADX INFO: renamed from: z */
    public final ArrayList f3568z = new ArrayList();

    /* JADX INFO: renamed from: A */
    public final CopyOnWriteArrayList f3545A = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: C */
    public boolean f3547C = false;

    public el1(Context context) {
        boolean zM7938r;
        boolean z = false;
        this.f3549a = context;
        Resources resources = context.getResources();
        this.f3550b = resources;
        this.f3554f = new ArrayList();
        this.f3555m = new ArrayList();
        this.f3556n = true;
        this.f3557o = new ArrayList();
        this.f3558p = new ArrayList();
        this.f3559q = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = gz2.f4756a;
            if (Build.VERSION.SDK_INT >= 28) {
                zM7938r = AbstractC0940v8.m7938r(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zM7938r = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zM7938r) {
                z = true;
            }
        }
        this.f3552d = z;
    }

    /* JADX INFO: renamed from: a */
    public hl1 mo2756a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            pt1.m6581o("order does not contain a valid category.");
            return null;
        }
        int i6 = (f3544E[i5] << 16) | (65535 & i3);
        hl1 hl1Var = new hl1(this, i, i2, i3, i6, charSequence, this.f3560r);
        ArrayList arrayList = this.f3554f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((hl1) arrayList.get(size)).f5043d <= i6) {
                i4 = size + 1;
                arrayList.add(i4, hl1Var);
                m2771p(true);
                return hl1Var;
            }
        }
        i4 = 0;
        arrayList.add(i4, hl1Var);
        m2771p(true);
        return hl1Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return mo2756a(0, 0, 0, this.f3550b.getString(i));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.f3549a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            hl1 hl1VarMo2756a = mo2756a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            hl1VarMo2756a.setIcon(resolveInfo.loadIcon(packageManager));
            hl1VarMo2756a.f5046m = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = hl1VarMo2756a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        hl1 hl1VarMo2756a = mo2756a(i, i2, i3, charSequence);
        im2 im2Var = new im2(this.f3549a, this, hl1VarMo2756a);
        hl1VarMo2756a.f5054u = im2Var;
        im2Var.setHeaderTitle(hl1VarMo2756a.f5044e);
        return im2Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m2757b(sl1 sl1Var, Context context) {
        this.f3545A.add(new WeakReference(sl1Var));
        sl1Var.mo5130i(context, this);
        this.f3559q = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m2758c(boolean z) {
        if (this.f3567y) {
            return;
        }
        this.f3567y = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f3545A;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            sl1 sl1Var = (sl1) weakReference.get();
            if (sl1Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                sl1Var.mo5128f(this, z);
            }
        }
        this.f3567y = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        hl1 hl1Var = this.f3546B;
        if (hl1Var != null) {
            mo2759d(hl1Var);
        }
        this.f3554f.clear();
        m2771p(true);
    }

    public final void clearHeader() {
        this.f3562t = null;
        this.f3561s = null;
        this.f3563u = null;
        m2771p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m2758c(true);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo2759d(hl1 hl1Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f3545A;
        boolean zMo5126b = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f3546B == hl1Var) {
            m2778w();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                sl1 sl1Var = (sl1) weakReference.get();
                if (sl1Var != null) {
                    zMo5126b = sl1Var.mo5126b(hl1Var);
                    if (zMo5126b) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            m2777v();
            if (zMo5126b) {
                this.f3546B = null;
            }
        }
        return zMo5126b;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo2760e(el1 el1Var, MenuItem menuItem) {
        cl1 cl1Var = this.f3553e;
        return cl1Var != null && cl1Var.mo1444h(el1Var, menuItem);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo2761f(hl1 hl1Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f3545A;
        boolean zMo5129g = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m2778w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            sl1 sl1Var = (sl1) weakReference.get();
            if (sl1Var != null) {
                zMo5129g = sl1Var.mo5129g(hl1Var);
                if (zMo5129g) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        m2777v();
        if (zMo5129g) {
            this.f3546B = hl1Var;
        }
        return zMo5129g;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f3554f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            hl1 hl1Var = (hl1) arrayList.get(i2);
            if (hl1Var.f5040a == i) {
                return hl1Var;
            }
            if (hl1Var.hasSubMenu() && (menuItemFindItem = hl1Var.f5054u.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final hl1 m2762g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.f3568z;
        arrayList.clear();
        m2763h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (hl1) arrayList.get(0);
        }
        boolean zMo2769n = mo2769n();
        for (int i2 = 0; i2 < size; i2++) {
            hl1 hl1Var = (hl1) arrayList.get(i2);
            char c = zMo2769n ? hl1Var.f5049p : hl1Var.f5047n;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zMo2769n && c == '\b' && i == 67))) {
                return hl1Var;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f3554f.get(i);
    }

    /* JADX INFO: renamed from: h */
    public final void m2763h(List list, int i, KeyEvent keyEvent) {
        boolean zMo2769n = mo2769n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList = this.f3554f;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                hl1 hl1Var = (hl1) arrayList.get(i2);
                if (hl1Var.hasSubMenu()) {
                    hl1Var.f5054u.m2763h(list, i, keyEvent);
                }
                char c = zMo2769n ? hl1Var.f5049p : hl1Var.f5047n;
                if ((modifiers & 69647) == ((zMo2769n ? hl1Var.f5050q : hl1Var.f5048o) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zMo2769n && c == '\b' && i == 67)) && hl1Var.isEnabled()) {
                        list.add(hl1Var);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f3548D) {
            return true;
        }
        ArrayList arrayList = this.f3554f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((hl1) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m2764i() {
        ArrayList arrayListM2767l = m2767l();
        if (this.f3559q) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f3545A;
            boolean zMo5133l = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                sl1 sl1Var = (sl1) weakReference.get();
                if (sl1Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zMo5133l |= sl1Var.mo5133l();
                }
            }
            ArrayList arrayList = this.f3557o;
            ArrayList arrayList2 = this.f3558p;
            if (zMo5133l) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM2767l.size();
                for (int i = 0; i < size; i++) {
                    hl1 hl1Var = (hl1) arrayListM2767l.get(i);
                    if ((hl1Var.f5034D & 32) == 32) {
                        arrayList.add(hl1Var);
                    } else {
                        arrayList2.add(hl1Var);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m2767l());
            }
            this.f3559q = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m2762g(i, keyEvent) != null;
    }

    /* JADX INFO: renamed from: j */
    public String mo2765j() {
        return "android:menu:actionviewstates";
    }

    /* JADX INFO: renamed from: l */
    public final ArrayList m2767l() {
        boolean z = this.f3556n;
        ArrayList arrayList = this.f3555m;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f3554f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            hl1 hl1Var = (hl1) arrayList2.get(i);
            if (hl1Var.isVisible()) {
                arrayList.add(hl1Var);
            }
        }
        this.f3556n = false;
        this.f3559q = true;
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo2768m() {
        return this.f3547C;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo2769n() {
        return this.f3551c;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo2770o() {
        return this.f3552d;
    }

    /* JADX INFO: renamed from: p */
    public void m2771p(boolean z) {
        if (this.f3564v) {
            this.f3565w = true;
            if (z) {
                this.f3566x = true;
                return;
            }
            return;
        }
        if (z) {
            this.f3556n = true;
            this.f3559q = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f3545A;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m2778w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            sl1 sl1Var = (sl1) weakReference.get();
            if (sl1Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                sl1Var.mo5131j(z);
            }
        }
        m2777v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return m2772q(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        hl1 hl1VarM2762g = m2762g(i, keyEvent);
        boolean zM2772q = hl1VarM2762g != null ? m2772q(hl1VarM2762g, null, i2) : false;
        if ((i2 & 2) != 0) {
            m2758c(true);
        }
        return zM2772q;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ac A[SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    public final boolean m2772q(MenuItem menuItem, sl1 sl1Var, int i) {
        il1 il1Var;
        boolean zExpandActionView;
        il1 il1Var2;
        boolean z;
        im2 im2Var;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        sl1 sl1Var2;
        hl1 hl1Var = (hl1) menuItem;
        boolean zMo5132k = false;
        if (hl1Var == null || !hl1Var.isEnabled()) {
            return false;
        }
        el1 el1Var = hl1Var.f5053t;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = hl1Var.f5055v;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(hl1Var)) && !el1Var.mo2760e(el1Var, hl1Var)) {
            Intent intent = hl1Var.f5046m;
            if (intent != null) {
                try {
                    el1Var.f3549a.startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                    il1Var = hl1Var.f5037G;
                    if (il1Var == null) {
                    }
                    zExpandActionView = false;
                    il1Var2 = hl1Var.f5037G;
                    if (il1Var2 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (hl1Var.m3753e()) {
                        zExpandActionView |= hl1Var.expandActionView();
                        if (zExpandActionView) {
                            m2758c(true);
                        }
                    } else if (hl1Var.hasSubMenu()) {
                        if ((i & 4) == 0) {
                            m2758c(false);
                        }
                        if (!hl1Var.hasSubMenu()) {
                            im2 im2Var2 = new im2(this.f3549a, this, hl1Var);
                            hl1Var.f5054u = im2Var2;
                            im2Var2.setHeaderTitle(hl1Var.f5044e);
                        }
                        im2Var = hl1Var.f5054u;
                        if (z) {
                            il1Var2.f5655b.onPrepareSubMenu(im2Var);
                        }
                        copyOnWriteArrayList = this.f3545A;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (sl1Var != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                sl1Var2 = (sl1) weakReference.get();
                                if (sl1Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zMo5132k) {
                                    zMo5132k = sl1Var2.mo5132k(im2Var);
                                }
                            }
                        }
                        zExpandActionView |= zMo5132k;
                        if (!zExpandActionView) {
                            m2758c(true);
                        }
                    } else {
                        if ((i & 4) == 0) {
                            m2758c(false);
                        }
                        if (!hl1Var.hasSubMenu()) {
                            im2 im2Var3 = new im2(this.f3549a, this, hl1Var);
                            hl1Var.f5054u = im2Var3;
                            im2Var3.setHeaderTitle(hl1Var.f5044e);
                        }
                        im2Var = hl1Var.f5054u;
                        if (z) {
                            il1Var2.f5655b.onPrepareSubMenu(im2Var);
                        }
                        copyOnWriteArrayList = this.f3545A;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            zMo5132k = sl1Var != null ? sl1Var.mo5132k(im2Var) : false;
                            while (r8.hasNext()) {
                                sl1Var2 = (sl1) weakReference.get();
                                if (sl1Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zMo5132k) {
                                    zMo5132k = sl1Var2.mo5132k(im2Var);
                                }
                            }
                        }
                        zExpandActionView |= zMo5132k;
                        if (!zExpandActionView) {
                            m2758c(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                il1Var = hl1Var.f5037G;
                if (il1Var == null && il1Var.f5655b.onPerformDefaultAction()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        il1Var2 = hl1Var.f5037G;
        if (il1Var2 == null && il1Var2.f5655b.hasSubMenu()) {
            z = true;
        } else {
            z = false;
        }
        if (hl1Var.m3753e()) {
            zExpandActionView |= hl1Var.expandActionView();
            if (zExpandActionView) {
                m2758c(true);
            }
        } else if (hl1Var.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                m2758c(false);
            }
            if (!hl1Var.hasSubMenu()) {
                im2 im2Var4 = new im2(this.f3549a, this, hl1Var);
                hl1Var.f5054u = im2Var4;
                im2Var4.setHeaderTitle(hl1Var.f5044e);
            }
            im2Var = hl1Var.f5054u;
            if (z) {
                il1Var2.f5655b.onPrepareSubMenu(im2Var);
            }
            copyOnWriteArrayList = this.f3545A;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (sl1Var != null) {
                }
                while (r8.hasNext()) {
                    sl1Var2 = (sl1) weakReference.get();
                    if (sl1Var2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zMo5132k) {
                        zMo5132k = sl1Var2.mo5132k(im2Var);
                    }
                }
            }
            zExpandActionView |= zMo5132k;
            if (!zExpandActionView) {
                m2758c(true);
            }
        } else if ((i & 1) == 0) {
            m2758c(true);
        }
        return zExpandActionView;
    }

    /* JADX INFO: renamed from: r */
    public final void m2773r(sl1 sl1Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f3545A;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            sl1 sl1Var2 = (sl1) weakReference.get();
            if (sl1Var2 == null || sl1Var2 == sl1Var) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f3554f;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((hl1) arrayList.get(i3)).f5041b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((hl1) arrayList.get(i3)).f5041b != i) {
                    break;
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    arrayList.remove(i3);
                }
                i2 = i4;
            }
            m2771p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f3554f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((hl1) arrayList.get(i2)).f5040a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i2);
        m2771p(true);
    }

    /* JADX INFO: renamed from: s */
    public final void m2774s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo2765j());
        int size = this.f3554f.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((im2) item.getSubMenu()).m2774s(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.f3554f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            hl1 hl1Var = (hl1) arrayList.get(i2);
            if (hl1Var.f5041b == i) {
                hl1Var.f5034D = (hl1Var.f5034D & (-5)) | (z2 ? 4 : 0);
                hl1Var.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f3547C = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.f3554f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            hl1 hl1Var = (hl1) arrayList.get(i2);
            if (hl1Var.f5041b == i) {
                hl1Var.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.f3554f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            hl1 hl1Var = (hl1) arrayList.get(i2);
            if (hl1Var.f5041b == i) {
                int i3 = hl1Var.f5034D;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                hl1Var.f5034D = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            m2771p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f3551c = z;
        m2771p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f3554f.size();
    }

    /* JADX INFO: renamed from: t */
    public final void m2775t(Bundle bundle) {
        int size = this.f3554f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((im2) item.getSubMenu()).m2775t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo2765j(), sparseArray);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m2776u(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.f3563u = view;
            this.f3561s = null;
            this.f3562t = null;
        } else {
            if (i > 0) {
                this.f3561s = this.f3550b.getText(i);
            } else if (charSequence != null) {
                this.f3561s = charSequence;
            }
            if (i2 > 0) {
                this.f3562t = this.f3549a.getDrawable(i2);
            } else if (drawable != null) {
                this.f3562t = drawable;
            }
            this.f3563u = null;
        }
        m2771p(false);
    }

    /* JADX INFO: renamed from: v */
    public final void m2777v() {
        this.f3564v = false;
        if (this.f3565w) {
            this.f3565w = false;
            m2771p(this.f3566x);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m2778w() {
        if (this.f3564v) {
            return;
        }
        this.f3564v = true;
        this.f3565w = false;
        this.f3566x = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return mo2756a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return mo2756a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return mo2756a(i, i2, i3, this.f3550b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f3550b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f3550b.getString(i4));
    }

    /* JADX INFO: renamed from: k */
    public el1 mo2766k() {
        return this;
    }
}

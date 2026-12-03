package p000;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class ym2 implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: d */
    public static final Class[] f15041d = {MenuItem.class};

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15042a = 0;

    /* JADX INFO: renamed from: b */
    public Object f15043b;

    /* JADX INFO: renamed from: c */
    public Object f15044c;

    public ym2(ll1 ll1Var, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f15044c = ll1Var;
        this.f15043b = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        boolean zBooleanValue;
        switch (this.f15042a) {
            case 0:
                Object obj = this.f15043b;
                Method method = (Method) this.f15044c;
                try {
                    if (method.getReturnType() == Boolean.TYPE) {
                        zBooleanValue = ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                    } else {
                        method.invoke(obj, menuItem);
                        zBooleanValue = true;
                    }
                    return zBooleanValue;
                } catch (Exception e) {
                    qm0.m6797h(e);
                    return false;
                }
            default:
                return ((MenuItem.OnMenuItemClickListener) this.f15043b).onMenuItemClick(((ll1) this.f15044c).m6622i(menuItem));
        }
    }

    public /* synthetic */ ym2() {
    }
}

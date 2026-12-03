package p000;

import android.view.MenuItem;
import android.view.SubMenu;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class hq1 {

    /* JADX INFO: renamed from: a */
    public final el1 f5144a;

    /* JADX INFO: renamed from: c */
    public int f5146c = 0;

    /* JADX INFO: renamed from: d */
    public int f5147d = 0;

    /* JADX INFO: renamed from: e */
    public int f5148e = 0;

    /* JADX INFO: renamed from: b */
    public final ArrayList f5145b = new ArrayList();

    public hq1(el1 el1Var) {
        this.f5144a = el1Var;
        m3823b();
    }

    /* JADX INFO: renamed from: a */
    public final MenuItem m3822a(int i) {
        return (MenuItem) this.f5145b.get(i);
    }

    /* JADX INFO: renamed from: b */
    public final void m3823b() {
        ArrayList arrayList = this.f5145b;
        arrayList.clear();
        this.f5146c = 0;
        this.f5147d = 0;
        this.f5148e = 0;
        int i = 0;
        while (true) {
            el1 el1Var = this.f5144a;
            if (i >= el1Var.f3554f.size()) {
                break;
            }
            MenuItem item = el1Var.getItem(i);
            if (item.hasSubMenu()) {
                if (!arrayList.isEmpty() && !(arrayList.get(arrayList.size() - 1) instanceof xa0) && item.isVisible()) {
                    arrayList.add(new xa0());
                }
                arrayList.add(item);
                SubMenu subMenu = item.getSubMenu();
                for (int i2 = 0; i2 < subMenu.size(); i2++) {
                    MenuItem item2 = subMenu.getItem(i2);
                    if (!item.isVisible()) {
                        item2.setVisible(false);
                    }
                    arrayList.add(item2);
                    this.f5146c++;
                    if (item2.isVisible()) {
                        this.f5147d++;
                    }
                }
                arrayList.add(new xa0());
            } else {
                arrayList.add(item);
                this.f5146c++;
                if (item.isVisible()) {
                    this.f5147d++;
                    this.f5148e++;
                }
            }
            i++;
        }
        if (arrayList.isEmpty() || !(arrayList.get(arrayList.size() - 1) instanceof xa0)) {
            return;
        }
        arrayList.remove(arrayList.size() - 1);
    }
}

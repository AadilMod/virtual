package p000;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class bl1 extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public final el1 f1333a;

    /* JADX INFO: renamed from: b */
    public int f1334b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f1335c;

    /* JADX INFO: renamed from: d */
    public final boolean f1336d;

    /* JADX INFO: renamed from: e */
    public final LayoutInflater f1337e;

    /* JADX INFO: renamed from: f */
    public final int f1338f;

    public bl1(el1 el1Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.f1336d = z;
        this.f1337e = layoutInflater;
        this.f1333a = el1Var;
        this.f1338f = i;
        m1096a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1096a() {
        el1 el1Var = this.f1333a;
        hl1 hl1Var = el1Var.f3546B;
        if (hl1Var != null) {
            el1Var.m2764i();
            ArrayList arrayList = el1Var.f3558p;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((hl1) arrayList.get(i)) == hl1Var) {
                    this.f1334b = i;
                    return;
                }
            }
        }
        this.f1334b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final hl1 getItem(int i) {
        ArrayList arrayListM2767l;
        boolean z = this.f1336d;
        el1 el1Var = this.f1333a;
        if (z) {
            el1Var.m2764i();
            arrayListM2767l = el1Var.f3558p;
        } else {
            arrayListM2767l = el1Var.m2767l();
        }
        int i2 = this.f1334b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (hl1) arrayListM2767l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListM2767l;
        boolean z = this.f1336d;
        el1 el1Var = this.f1333a;
        if (z) {
            el1Var.m2764i();
            arrayListM2767l = el1Var.f3558p;
        } else {
            arrayListM2767l = el1Var.m2767l();
        }
        return this.f1334b < 0 ? arrayListM2767l.size() : arrayListM2767l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.f1337e.inflate(this.f1338f, viewGroup, false);
        }
        int i2 = getItem(i).f5041b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).f5041b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f1333a.mo2768m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        tl1 tl1Var = (tl1) view;
        if (this.f1335c) {
            listMenuItemView.setForceShowIcon(true);
        }
        tl1Var.mo304a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m1096a();
        super.notifyDataSetChanged();
    }
}

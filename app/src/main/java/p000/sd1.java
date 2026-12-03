package p000;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.aadil.virtual.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class sd1 extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public int f11927a = -1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ td1 f11928b;

    public sd1(td1 td1Var) {
        this.f11928b = td1Var;
        m7236a();
    }

    /* JADX INFO: renamed from: a */
    public final void m7236a() {
        el1 el1Var = this.f11928b.f12349c;
        hl1 hl1Var = el1Var.f3546B;
        if (hl1Var != null) {
            el1Var.m2764i();
            ArrayList arrayList = el1Var.f3558p;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((hl1) arrayList.get(i)) == hl1Var) {
                    this.f11927a = i;
                    return;
                }
            }
        }
        this.f11927a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final hl1 getItem(int i) {
        td1 td1Var = this.f11928b;
        el1 el1Var = td1Var.f12349c;
        el1Var.m2764i();
        ArrayList arrayList = el1Var.f3558p;
        td1Var.getClass();
        int i2 = this.f11927a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (hl1) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        td1 td1Var = this.f11928b;
        el1 el1Var = td1Var.f12349c;
        el1Var.m2764i();
        int size = el1Var.f3558p.size();
        td1Var.getClass();
        return this.f11927a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f11928b.f12348b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((tl1) view).mo304a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m7236a();
        super.notifyDataSetChanged();
    }
}

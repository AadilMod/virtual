package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: loaded from: classes.dex */
public final class td1 implements sl1, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Context f12347a;

    /* JADX INFO: renamed from: b */
    public LayoutInflater f12348b;

    /* JADX INFO: renamed from: c */
    public el1 f12349c;

    /* JADX INFO: renamed from: d */
    public ExpandedMenuView f12350d;

    /* JADX INFO: renamed from: e */
    public rl1 f12351e;

    /* JADX INFO: renamed from: f */
    public sd1 f12352f;

    public td1(ContextWrapper contextWrapper) {
        this.f12347a = contextWrapper;
        this.f12348b = LayoutInflater.from(contextWrapper);
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: b */
    public final boolean mo5126b(hl1 hl1Var) {
        return false;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: d */
    public final void mo5127d(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f12350d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: e */
    public final void mo5361e(rl1 rl1Var) {
        throw null;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: f */
    public final void mo5128f(el1 el1Var, boolean z) {
        rl1 rl1Var = this.f12351e;
        if (rl1Var != null) {
            rl1Var.mo3093f(el1Var, z);
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: g */
    public final boolean mo5129g(hl1 hl1Var) {
        return false;
    }

    @Override // p000.sl1
    public final int getId() {
        return 0;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: i */
    public final void mo5130i(Context context, el1 el1Var) {
        if (this.f12347a != null) {
            this.f12347a = context;
            if (this.f12348b == null) {
                this.f12348b = LayoutInflater.from(context);
            }
        }
        this.f12349c = el1Var;
        sd1 sd1Var = this.f12352f;
        if (sd1Var != null) {
            sd1Var.notifyDataSetChanged();
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: j */
    public final void mo5131j(boolean z) {
        sd1 sd1Var = this.f12352f;
        if (sd1Var != null) {
            sd1Var.notifyDataSetChanged();
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: k */
    public final boolean mo5132k(im2 im2Var) {
        boolean zHasVisibleItems = im2Var.hasVisibleItems();
        Context context = im2Var.f3549a;
        if (!zHasVisibleItems) {
            return false;
        }
        fl1 fl1Var = new fl1();
        fl1Var.f4026a = im2Var;
        ug1 ug1Var = new ug1(context);
        C0630n4 c0630n4 = (C0630n4) ug1Var.f12786c;
        td1 td1Var = new td1(c0630n4.f8188a);
        fl1Var.f4028c = td1Var;
        td1Var.f12351e = fl1Var;
        im2Var.m2757b(td1Var, context);
        td1 td1Var2 = fl1Var.f4028c;
        if (td1Var2.f12352f == null) {
            td1Var2.f12352f = new sd1(td1Var2);
        }
        c0630n4.f8195h = td1Var2.f12352f;
        c0630n4.f8196i = fl1Var;
        View view = im2Var.f3563u;
        if (view != null) {
            c0630n4.f8192e = view;
        } else {
            c0630n4.f8190c = im2Var.f3562t;
            c0630n4.f8191d = im2Var.f3561s;
        }
        c0630n4.f8194g = fl1Var;
        DialogInterfaceC0787r4 dialogInterfaceC0787r4Mo232d = ug1Var.mo232d();
        fl1Var.f4027b = dialogInterfaceC0787r4Mo232d;
        dialogInterfaceC0787r4Mo232d.setOnDismissListener(fl1Var);
        WindowManager.LayoutParams attributes = fl1Var.f4027b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        fl1Var.f4027b.show();
        rl1 rl1Var = this.f12351e;
        if (rl1Var == null) {
            return true;
        }
        rl1Var.mo3094v(im2Var);
        return true;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: l */
    public final boolean mo5133l() {
        return false;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: m */
    public final Parcelable mo5134m() {
        if (this.f12350d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f12350d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.f12349c.m2772q(this.f12352f.getItem(i), this, 0);
    }
}

package p000;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
public final class lq1 implements sl1 {

    /* JADX INFO: renamed from: a */
    public C0072bj f7418a;

    /* JADX INFO: renamed from: b */
    public boolean f7419b;

    /* JADX INFO: renamed from: c */
    public int f7420c;

    @Override // p000.sl1
    /* JADX INFO: renamed from: b */
    public final boolean mo5126b(hl1 hl1Var) {
        return false;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: d */
    public final void mo5127d(Parcelable parcelable) {
        if (parcelable instanceof kq1) {
            C0072bj c0072bj = this.f7418a;
            kq1 kq1Var = (kq1) parcelable;
            int i = kq1Var.f6905a;
            int size = c0072bj.f6338S.f5145b.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem menuItemM3822a = c0072bj.f6338S.m3822a(i2);
                if (i == menuItemM3822a.getItemId()) {
                    c0072bj.f6355n = i;
                    c0072bj.f6356o = i2;
                    c0072bj.setCheckedItem(menuItemM3822a);
                    break;
                }
            }
            Context context = this.f7418a.getContext();
            yv1 yv1Var = kq1Var.f6906b;
            SparseArray sparseArray = new SparseArray(yv1Var.size());
            for (int i3 = 0; i3 < yv1Var.size(); i3++) {
                int iKeyAt = yv1Var.keyAt(i3);
                C0017ag c0017ag = (C0017ag) yv1Var.valueAt(i3);
                sparseArray.put(iKeyAt, c0017ag != null ? new C1095zf(context, c0017ag) : null);
            }
            C0072bj c0072bj2 = this.f7418a;
            SparseArray sparseArray2 = c0072bj2.f6321B;
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                int iKeyAt2 = sparseArray.keyAt(i4);
                if (sparseArray2.indexOfKey(iKeyAt2) < 0) {
                    sparseArray2.append(iKeyAt2, (C1095zf) sparseArray.get(iKeyAt2));
                }
            }
            iq1[] iq1VarArr = c0072bj2.f6354m;
            if (iq1VarArr != null) {
                for (iq1 iq1Var : iq1VarArr) {
                    if (iq1Var instanceof fq1) {
                        fq1 fq1Var = (fq1) iq1Var;
                        C1095zf c1095zf = (C1095zf) sparseArray2.get(fq1Var.getId());
                        if (c1095zf != null) {
                            fq1Var.setBadge(c1095zf);
                        }
                    }
                }
            }
        }
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: g */
    public final boolean mo5129g(hl1 hl1Var) {
        return false;
    }

    @Override // p000.sl1
    public final int getId() {
        return this.f7420c;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: i */
    public final void mo5130i(Context context, el1 el1Var) {
        this.f7418a.mo310b(el1Var);
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: j */
    public final void mo5131j(boolean z) {
        hq1 hq1Var;
        C0721pd c0721pd;
        if (this.f7419b) {
            return;
        }
        C0072bj c0072bj = this.f7418a;
        if (z) {
            c0072bj.m4564a();
            return;
        }
        hq1 hq1Var2 = c0072bj.f6338S;
        if (hq1Var2 == null || c0072bj.f6354m == null) {
            return;
        }
        c0072bj.f6337R.f7419b = true;
        hq1Var2.m3823b();
        c0072bj.f6337R.f7419b = false;
        if (c0072bj.f6354m != null && (hq1Var = c0072bj.f6338S) != null && hq1Var.f5145b.size() == c0072bj.f6354m.length) {
            for (int i = 0; i < c0072bj.f6354m.length; i++) {
                if (!(c0072bj.f6338S.m3822a(i) instanceof xa0) || (c0072bj.f6354m[i] instanceof cq1)) {
                    boolean z2 = c0072bj.f6338S.m3822a(i).hasSubMenu() && !(c0072bj.f6354m[i] instanceof mq1);
                    boolean z3 = (c0072bj.f6338S.m3822a(i).hasSubMenu() || (c0072bj.f6354m[i] instanceof fq1)) ? false : true;
                    if ((c0072bj.f6338S.m3822a(i) instanceof xa0) || (!z2 && !z3)) {
                    }
                }
            }
            int i2 = c0072bj.f6355n;
            int size = c0072bj.f6338S.f5145b.size();
            for (int i3 = 0; i3 < size; i3++) {
                MenuItem menuItemM3822a = c0072bj.f6338S.m3822a(i3);
                if (menuItemM3822a.isChecked()) {
                    c0072bj.setCheckedItem(menuItemM3822a);
                    c0072bj.f6355n = menuItemM3822a.getItemId();
                    c0072bj.f6356o = i3;
                }
            }
            if (i2 != c0072bj.f6355n && (c0721pd = c0072bj.f6343a) != null) {
                ss2.m7351a(c0072bj, c0721pd);
            }
            int i4 = c0072bj.f6351e;
            boolean z4 = i4 != -1 ? i4 == 0 : c0072bj.getCurrentVisibleContentItemCount() > 3;
            for (int i5 = 0; i5 < size; i5++) {
                c0072bj.f6337R.f7419b = true;
                c0072bj.f6354m[i5].setExpanded(c0072bj.f6344a0);
                iq1 iq1Var = c0072bj.f6354m[i5];
                if (iq1Var instanceof fq1) {
                    fq1 fq1Var = (fq1) iq1Var;
                    fq1Var.setLabelVisibilityMode(c0072bj.f6351e);
                    fq1Var.setItemIconGravity(c0072bj.f6353f);
                    fq1Var.setItemGravity(c0072bj.f6333N);
                    fq1Var.setShifting(z4);
                }
                if (c0072bj.f6338S.m3822a(i5) instanceof hl1) {
                    c0072bj.f6354m[i5].mo304a((hl1) c0072bj.f6338S.m3822a(i5));
                }
                c0072bj.f6337R.f7419b = false;
            }
            return;
        }
        c0072bj.m4564a();
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: k */
    public final boolean mo5132k(im2 im2Var) {
        return false;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: l */
    public final boolean mo5133l() {
        return false;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: m */
    public final Parcelable mo5134m() {
        kq1 kq1Var = new kq1();
        kq1Var.f6905a = this.f7418a.getSelectedItemId();
        SparseArray<C1095zf> badgeDrawables = this.f7418a.getBadgeDrawables();
        yv1 yv1Var = new yv1();
        for (int i = 0; i < badgeDrawables.size(); i++) {
            int iKeyAt = badgeDrawables.keyAt(i);
            C1095zf c1095zfValueAt = badgeDrawables.valueAt(i);
            yv1Var.put(iKeyAt, c1095zfValueAt != null ? c1095zfValueAt.f15431e.f1265a : null);
        }
        kq1Var.f6906b = yv1Var;
        return kq1Var;
    }

    @Override // p000.sl1
    /* JADX INFO: renamed from: f */
    public final void mo5128f(el1 el1Var, boolean z) {
    }
}

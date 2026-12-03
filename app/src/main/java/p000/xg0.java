package p000;

import com.aadil.virtual.ui.fragments.mods.AppData;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class xg0 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14393a;

    /* JADX INFO: renamed from: b */
    public final Object f14394b;

    public xg0(List list) {
        boolean z;
        this.f14393a = 2;
        Iterator it = list.iterator();
        loop0: while (true) {
            z = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                } else {
                    z = (z || ((yu1) it.next()).f15131b.equals(nk0.f8512b)) ? true : z;
                }
            }
        }
        if (z) {
            this.f14394b = list;
        } else {
            pt1.m6581o("QueryComparator needs to have a key ordering");
            throw null;
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.f14393a;
        boolean z = false;
        Object obj3 = this.f14394b;
        switch (i) {
            case 0:
                C0112cn c0112cn = (C0112cn) obj;
                C0112cn c0112cn2 = (C0112cn) obj2;
                if (c0112cn.f1764d != null && c0112cn2.f1764d != null) {
                    z = true;
                }
                mb1.m5311s(z);
                return ((e51) ((te0) obj3).f12360c).compare(new zp1(c0112cn.f1764d, c0112cn.f1762b.f5391a), new zp1(c0112cn2.f1764d, c0112cn2.f1762b.f5391a));
            case 1:
                int iCompare = ((kj2) obj3).compare(obj, obj2);
                return iCompare != 0 ? iCompare : Long.valueOf(((AppData) obj2).dateMillis()).compareTo(Long.valueOf(((AppData) obj).dateMillis()));
            case 2:
                kp1 kp1Var = (kp1) obj;
                kp1 kp1Var2 = (kp1) obj2;
                for (yu1 yu1Var : (List) obj3) {
                    int i2 = yu1Var.f15130a;
                    nk0 nk0Var = yu1Var.f15131b;
                    int iCompareTo = nk0Var.equals(nk0.f8512b) ? kp1Var.f6890a.compareTo(kp1Var2.f6890a) * hl0.m3737b(i2) : hl0.m3737b(i2) * rx2.m7117c(kp1Var.f6894e.m9255e(nk0Var), kp1Var2.f6894e.m9255e(nk0Var));
                    if (iCompareTo != 0) {
                        return iCompareTo;
                    }
                }
                return 0;
            default:
                hf2 hf2Var = (hf2) obj3;
                int iMo166i = hf2Var.mo166i(obj) - hf2Var.mo166i(obj2);
                return iMo166i != 0 ? iMo166i : obj.getClass().getName().compareTo(obj2.getClass().getName());
        }
    }

    public /* synthetic */ xg0(Object obj, int i) {
        this.f14393a = i;
        this.f14394b = obj;
    }
}

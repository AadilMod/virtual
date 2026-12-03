package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u32 {

    /* JADX INFO: renamed from: a */
    public final iw1 f12631a;

    /* JADX INFO: renamed from: b */
    public final iw1 f12632b;

    /* JADX INFO: renamed from: c */
    public final rr1 f12633c;

    public u32(v32 v32Var) {
        List list = v32Var.f13128a;
        this.f12631a = list != null ? new iw1(list) : null;
        List list2 = v32Var.f13129b;
        this.f12632b = list2 != null ? new iw1(list2) : null;
        this.f12633c = k61.m4667a(v32Var.f13130c, jf0.f6169e);
    }

    /* JADX INFO: renamed from: a */
    public final rr1 m7622a(iw1 iw1Var, rr1 rr1Var, rr1 rr1Var2) {
        boolean z = true;
        iw1 iw1Var2 = this.f12631a;
        int iCompareTo = iw1Var2 == null ? 1 : iw1Var.compareTo(iw1Var2);
        iw1 iw1Var3 = this.f12632b;
        int iCompareTo2 = iw1Var3 == null ? -1 : iw1Var.compareTo(iw1Var3);
        int i = 0;
        boolean z2 = iw1Var2 != null && iw1Var.m4224t(iw1Var2);
        boolean z3 = iw1Var3 != null && iw1Var.m4224t(iw1Var3);
        if (iCompareTo > 0 && iCompareTo2 < 0 && !z3) {
            return rr1Var2;
        }
        if (iCompareTo > 0 && z3 && rr1Var2.mo1773j()) {
            return rr1Var2;
        }
        if (iCompareTo > 0 && iCompareTo2 == 0) {
            mb1.m5311s(z3);
            mb1.m5311s(!rr1Var2.mo1773j());
            return rr1Var.mo1773j() ? jf0.f6169e : rr1Var;
        }
        if (!z2 && !z3) {
            if (iCompareTo2 <= 0 && iCompareTo > 0) {
                z = false;
            }
            mb1.m5311s(z);
            return rr1Var;
        }
        HashSet hashSet = new HashSet();
        Iterator it = rr1Var.iterator();
        while (it.hasNext()) {
            hashSet.add(((zp1) it.next()).f15691a);
        }
        Iterator it2 = rr1Var2.iterator();
        while (it2.hasNext()) {
            hashSet.add(((zp1) it2.next()).f15691a);
        }
        ArrayList arrayList = new ArrayList(hashSet.size() + 1);
        arrayList.addAll(hashSet);
        if (!rr1Var2.mo1769f().isEmpty() || !rr1Var.mo1769f().isEmpty()) {
            arrayList.add(C1067yo.f15062d);
        }
        int size = arrayList.size();
        rr1 rr1VarMo1766b = rr1Var;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C1067yo c1067yo = (C1067yo) obj;
            rr1 rr1VarMo1768e = rr1Var.mo1768e(c1067yo);
            rr1 rr1VarM7622a = m7622a(iw1Var.m4221d(c1067yo), rr1Var.mo1768e(c1067yo), rr1Var2.mo1768e(c1067yo));
            if (rr1VarM7622a != rr1VarMo1768e) {
                rr1VarMo1766b = rr1VarMo1766b.mo1766b(c1067yo, rr1VarM7622a);
            }
        }
        return rr1VarMo1766b;
    }

    public final String toString() {
        return "RangeMerge{optExclusiveStart=" + this.f12631a + ", optInclusiveEnd=" + this.f12632b + ", snap=" + this.f12633c + '}';
    }
}

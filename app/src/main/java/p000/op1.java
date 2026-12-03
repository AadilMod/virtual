package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class op1 {

    /* JADX INFO: renamed from: a */
    public final int f9901a;

    /* JADX INFO: renamed from: b */
    public final fr2 f9902b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f9903c;

    /* JADX INFO: renamed from: d */
    public final List f9904d;

    public op1(int i, fr2 fr2Var, ArrayList arrayList, List list) {
        iw2.m4271v(!list.isEmpty(), "Cannot create an empty mutation batch", new Object[0]);
        this.f9901a = i;
        this.f9902b = fr2Var;
        this.f9903c = arrayList;
        this.f9904d = list;
    }

    /* JADX INFO: renamed from: a */
    public final mk0 m6284a(kp1 kp1Var, mk0 mk0Var) {
        fr2 fr2Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f9903c;
            int size = arrayList.size();
            fr2Var = this.f9902b;
            if (i2 >= size) {
                break;
            }
            np1 np1Var = (np1) arrayList.get(i2);
            if (np1Var.f8636a.equals(kp1Var.f6890a)) {
                mk0Var = np1Var.mo2191a(kp1Var, mk0Var, fr2Var);
            }
            i2++;
        }
        while (true) {
            List list = this.f9904d;
            if (i >= list.size()) {
                return mk0Var;
            }
            np1 np1Var2 = (np1) list.get(i);
            if (np1Var2.f8636a.equals(kp1Var.f6890a)) {
                mk0Var = np1Var2.mo2191a(kp1Var, mk0Var, fr2Var);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final HashSet m6285b() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f9904d.iterator();
        while (it.hasNext()) {
            hashSet.add(((np1) it.next()).f8636a);
        }
        return hashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || op1.class != obj.getClass()) {
            return false;
        }
        op1 op1Var = (op1) obj;
        return this.f9901a == op1Var.f9901a && this.f9902b.equals(op1Var.f9902b) && this.f9903c.equals(op1Var.f9903c) && this.f9904d.equals(op1Var.f9904d);
    }

    public final int hashCode() {
        return this.f9904d.hashCode() + ((this.f9903c.hashCode() + ((this.f9902b.hashCode() + (this.f9901a * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MutationBatch(batchId=" + this.f9901a + ", localWriteTime=" + this.f9902b + ", baseMutations=" + this.f9903c + ", mutations=" + this.f9904d + ')';
    }
}

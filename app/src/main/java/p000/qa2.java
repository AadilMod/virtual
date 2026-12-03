package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class qa2 extends se1 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f10822a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f10823b;

    /* JADX INFO: renamed from: c */
    public final int f10824c;

    public qa2(ArrayList arrayList, AtomicInteger atomicInteger) {
        wx0.m8383g("empty list", !arrayList.isEmpty());
        this.f10822a = arrayList;
        wx0.m8388l(atomicInteger, "index");
        this.f10823b = atomicInteger;
        int size = arrayList.size();
        int iHashCode = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            iHashCode += ((se1) obj).hashCode();
        }
        this.f10824c = iHashCode;
    }

    @Override // p000.se1
    /* JADX INFO: renamed from: a */
    public final qe1 mo5478a(ux1 ux1Var) {
        int andIncrement = this.f10823b.getAndIncrement() & Integer.MAX_VALUE;
        ArrayList arrayList = this.f10822a;
        return ((se1) arrayList.get(andIncrement % arrayList.size())).mo5478a(ux1Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qa2)) {
            return false;
        }
        qa2 qa2Var = (qa2) obj;
        ArrayList arrayList = qa2Var.f10822a;
        if (qa2Var == this) {
            return true;
        }
        if (this.f10824c != qa2Var.f10824c || this.f10823b != qa2Var.f10823b) {
            return false;
        }
        ArrayList arrayList2 = this.f10822a;
        return arrayList2.size() == arrayList.size() && new HashSet(arrayList2).containsAll(arrayList);
    }

    public final int hashCode() {
        return this.f10824c;
    }

    public final String toString() {
        y90 y90Var = new y90(qa2.class.getSimpleName());
        y90Var.m8760d(this.f10822a, "subchannelPickers");
        return y90Var.toString();
    }
}

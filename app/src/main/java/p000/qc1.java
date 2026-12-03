package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class qc1 extends cj2 {

    /* JADX INFO: renamed from: c */
    public final int f10846c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc1(int i, m71 m71Var) {
        super("limit", m71Var);
        m71Var.getClass();
        this.f10846c = i;
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: a */
    public final qe2 mo1409a(z42 z42Var) {
        return AbstractC0380gb.m3305O(new gx2[]{rx2.m7125k(this.f10846c)});
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: b */
    public final String mo1410b() {
        return this.f1721a + '(' + this.f10846c + ')';
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: c */
    public final List mo1411c(po2 po2Var, List list) {
        list.getClass();
        int i = this.f10846c;
        if (i > 0) {
            return AbstractC0617ms.m5438X(list, i);
        }
        if (i < 0) {
            if (i < 0) {
                C0933v1.m7864k(li2.m5066g("Requested element count ", i, " is less than zero."));
                return null;
            }
            if (i != 0) {
                int size = list.size();
                if (i >= size) {
                    return AbstractC0617ms.m5442b0(list);
                }
                if (i == 1) {
                    return AbstractC0694on.m6243i(AbstractC0617ms.m5432R(list));
                }
                ArrayList arrayList = new ArrayList(i);
                if (list instanceof RandomAccess) {
                    for (int i2 = size - i; i2 < size; i2++) {
                        arrayList.add(list.get(i2));
                    }
                } else {
                    ListIterator listIterator = list.listIterator(size - i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        }
        return hf0.f4949a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc1)) {
            return false;
        }
        qc1 qc1Var = (qc1) obj;
        return this.f10846c == qc1Var.f10846c && mb1.m5298b(this.f1722b, qc1Var.f1722b);
    }

    public final int hashCode() {
        int i = this.f10846c * 31;
        this.f1722b.getClass();
        return t62.f12265m.hashCode() + i;
    }
}

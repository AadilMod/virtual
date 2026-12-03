package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class q81 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10806a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f10807b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f10808c;

    public /* synthetic */ q81(ArrayList arrayList, int i, int i2) {
        this.f10806a = i2;
        this.f10807b = arrayList;
        this.f10808c = i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.f10806a;
        int i2 = this.f10808c;
        ArrayList arrayList = this.f10807b;
        switch (i) {
            case 0:
                return arrayList.subList(Math.min(arrayList.size(), i2), arrayList.size()).iterator();
            default:
                Iterator it = arrayList.iterator();
                it.getClass();
                wx0.m8383g("limit is negative", i2 >= 0);
                return new C0840sk(i2, it);
        }
    }

    public final String toString() {
        Iterator it = iterator();
        StringBuilder sb = new StringBuilder("[");
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }
}

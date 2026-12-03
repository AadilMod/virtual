package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: bp */
/* JADX INFO: loaded from: classes.dex */
public final class C0078bp implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1367a;

    /* JADX INFO: renamed from: b */
    public final Object f1368b;

    public /* synthetic */ C0078bp(Object obj, int i) {
        this.f1367a = i;
        this.f1368b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f1367a;
        Object obj = this.f1368b;
        switch (i) {
            case 0:
                return ((Iterator) obj).hasNext();
            case 1:
                return ((Iterator) obj).hasNext();
            default:
                return ((s20) obj).f11775a.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f1367a;
        Object obj = this.f1368b;
        switch (i) {
            case 0:
                Map.Entry entry = (Map.Entry) ((Iterator) obj).next();
                return new zp1((C1067yo) entry.getKey(), (rr1) entry.getValue());
            case 1:
                return ((Map.Entry) ((Iterator) obj).next()).getKey();
            default:
                s20 s20Var = (s20) obj;
                zp1 zp1Var = (zp1) s20Var.f11775a.next();
                return new t20(s20Var.f11776b.f12208b.m8723b(zp1Var.f15691a.f15063a), i51.m3971d(zp1Var.f15692b));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1367a) {
            case 0:
                ((Iterator) this.f1368b).remove();
                return;
            case 1:
                ((Iterator) this.f1368b).remove();
                return;
            default:
                throw new UnsupportedOperationException("remove called on immutable collection");
        }
    }
}

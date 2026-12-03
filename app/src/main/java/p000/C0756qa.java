package p000;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: qa */
/* JADX INFO: loaded from: classes.dex */
public class C0756qa extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10818a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Map f10819b;

    public /* synthetic */ C0756qa(Map map, int i) {
        this.f10818a = i;
        this.f10819b = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.f10818a) {
            case 2:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((wh2) this.f10819b).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f10818a) {
            case 2:
                ((wh2) this.f10819b).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        int i = this.f10818a;
        Map map = this.f10819b;
        switch (i) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                ((bi2) map).get(entry.getKey());
                return entry.getValue() == null;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj2 = ((wh2) map).get(entry2.getKey());
                Object value = entry2.getValue();
                if (obj2 != value) {
                    return obj2 != null && obj2.equals(value);
                }
                return true;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        int i = this.f10818a;
        Map map = this.f10819b;
        switch (i) {
            case 0:
                return new C0868ta((C0942va) map);
            case 1:
                bi2 bi2Var = (bi2) map;
                bi2Var.m1063e();
                return new zh2(bi2Var);
            default:
                return new ai2((wh2) map);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f10818a) {
            case 2:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((wh2) this.f10819b).remove(entry.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.f10818a;
        Map map = this.f10819b;
        switch (i) {
            case 0:
                return ((C0942va) map).f277c;
            case 1:
                bi2 bi2Var = (bi2) map;
                bi2Var.m1063e();
                return bi2Var.f1301b;
            default:
                return ((wh2) map).size();
        }
    }
}

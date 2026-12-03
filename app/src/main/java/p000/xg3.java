package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class xg3 extends qg3 {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ yg3 f14404f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg3(yg3 yg3Var) {
        super(1);
        this.f14404f = yg3Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f14404f.get(entry.getKey());
            if (obj2 != null && obj2.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.qg3, java.util.Collection, java.util.Set
    public final int hashCode() {
        return yx0.m8982w(this.f14404f.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return mo4789x().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f14404f.f14967d.size();
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: u */
    public final AbstractC0878tk mo4104u() {
        return mo4789x().listIterator(0);
    }

    @Override // p000.qg3
    /* JADX INFO: renamed from: y */
    public final lg3 mo4105y() {
        return new ug3(this);
    }
}

package p000;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class q62 extends a41 {

    /* JADX INFO: renamed from: c */
    public final transient t62 f10733c;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f10734d;

    /* JADX INFO: renamed from: e */
    public final transient int f10735e;

    public q62(t62 t62Var, Object[] objArr, int i) {
        this.f10733c = t62Var;
        this.f10734d = objArr;
        this.f10735e = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f10733c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: d */
    public final int mo5808d(Object[] objArr) {
        return mo57a().mo5808d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f10735e;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: u */
    public final boolean mo5812u() {
        return true;
    }

    @Override // p000.a41
    /* JADX INFO: renamed from: y */
    public final y31 mo58y() {
        return new p62(this);
    }

    @Override // p000.a41
    /* JADX INFO: renamed from: z */
    public final AbstractC0878tk iterator() {
        return mo57a().listIterator(0);
    }
}

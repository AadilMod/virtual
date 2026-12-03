package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: va */
/* JADX INFO: loaded from: classes.dex */
public class C0942va extends ah2 implements Map {

    /* JADX INFO: renamed from: d */
    public C0756qa f13225d;

    /* JADX INFO: renamed from: e */
    public C0830sa f13226e;

    /* JADX INFO: renamed from: f */
    public C0905ua f13227f;

    public C0942va(C0942va c0942va) {
        super(0);
        mo214h(c0942va);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C0756qa c0756qa = this.f13225d;
        if (c0756qa != null) {
            return c0756qa;
        }
        C0756qa c0756qa2 = new C0756qa(this, 0);
        this.f13225d = c0756qa2;
        return c0756qa2;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C0830sa c0830sa = this.f13226e;
        if (c0830sa != null) {
            return c0830sa;
        }
        C0830sa c0830sa2 = new C0830sa(this);
        this.f13226e = c0830sa2;
        return c0830sa2;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m7958l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m7959m(Collection collection) {
        int i = this.f277c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.f277c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        m209c(map.size() + this.f277c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C0905ua c0905ua = this.f13227f;
        if (c0905ua != null) {
            return c0905ua;
        }
        C0905ua c0905ua2 = new C0905ua(this);
        this.f13227f = c0905ua2;
        return c0905ua2;
    }
}

package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v92 {

    /* JADX INFO: renamed from: a */
    public final boolean f13217a;

    /* JADX INFO: renamed from: b */
    public final List f13218b;

    /* JADX INFO: renamed from: c */
    public final Collection f13219c;

    /* JADX INFO: renamed from: d */
    public final Collection f13220d;

    /* JADX INFO: renamed from: e */
    public final int f13221e;

    /* JADX INFO: renamed from: f */
    public final x92 f13222f;

    /* JADX INFO: renamed from: g */
    public final boolean f13223g;

    /* JADX INFO: renamed from: h */
    public final boolean f13224h;

    public v92(List list, Collection collection, Collection collection2, x92 x92Var, boolean z, boolean z2, boolean z3, int i) {
        this.f13218b = list;
        wx0.m8388l(collection, "drainedSubstreams");
        this.f13219c = collection;
        this.f13222f = x92Var;
        this.f13220d = collection2;
        this.f13223g = z;
        this.f13217a = z2;
        this.f13224h = z3;
        this.f13221e = i;
        wx0.m8393q("passThrough should imply buffer is null", !z2 || list == null);
        wx0.m8393q("passThrough should imply winningSubstream != null", (z2 && x92Var == null) ? false : true);
        wx0.m8393q("passThrough should imply winningSubstream is drained", !z2 || (collection.size() == 1 && collection.contains(x92Var)) || (collection.size() == 0 && x92Var.f14300b));
        wx0.m8393q("cancelled should imply committed", (z && x92Var == null) ? false : true);
    }

    /* JADX INFO: renamed from: a */
    public final v92 m7953a(x92 x92Var) {
        Collection collectionUnmodifiableCollection;
        wx0.m8393q("hedging frozen", !this.f13224h);
        wx0.m8393q("already committed", this.f13222f == null);
        Collection collection = this.f13220d;
        if (collection == null) {
            collectionUnmodifiableCollection = Collections.singleton(x92Var);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(x92Var);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new v92(this.f13218b, this.f13219c, collectionUnmodifiableCollection, this.f13222f, this.f13223g, this.f13217a, this.f13224h, this.f13221e + 1);
    }

    /* JADX INFO: renamed from: b */
    public final v92 m7954b(x92 x92Var) {
        ArrayList arrayList = new ArrayList(this.f13220d);
        arrayList.remove(x92Var);
        return new v92(this.f13218b, this.f13219c, Collections.unmodifiableCollection(arrayList), this.f13222f, this.f13223g, this.f13217a, this.f13224h, this.f13221e);
    }

    /* JADX INFO: renamed from: c */
    public final v92 m7955c(x92 x92Var, x92 x92Var2) {
        ArrayList arrayList = new ArrayList(this.f13220d);
        arrayList.remove(x92Var);
        arrayList.add(x92Var2);
        return new v92(this.f13218b, this.f13219c, Collections.unmodifiableCollection(arrayList), this.f13222f, this.f13223g, this.f13217a, this.f13224h, this.f13221e);
    }

    /* JADX INFO: renamed from: d */
    public final v92 m7956d(x92 x92Var) {
        x92Var.f14300b = true;
        Collection collection = this.f13219c;
        if (!collection.contains(x92Var)) {
            return this;
        }
        ArrayList arrayList = new ArrayList(collection);
        arrayList.remove(x92Var);
        return new v92(this.f13218b, Collections.unmodifiableCollection(arrayList), this.f13220d, this.f13222f, this.f13223g, this.f13217a, this.f13224h, this.f13221e);
    }

    /* JADX INFO: renamed from: e */
    public final v92 m7957e(x92 x92Var) {
        List list;
        wx0.m8393q("Already passThrough", !this.f13217a);
        boolean z = x92Var.f14300b;
        Collection collectionUnmodifiableCollection = this.f13219c;
        if (!z) {
            if (collectionUnmodifiableCollection.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(x92Var);
            } else {
                ArrayList arrayList = new ArrayList(collectionUnmodifiableCollection);
                arrayList.add(x92Var);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
        }
        Collection collection = collectionUnmodifiableCollection;
        x92 x92Var2 = this.f13222f;
        boolean z2 = x92Var2 != null;
        if (z2) {
            wx0.m8393q("Another RPC attempt has already committed", x92Var2 == x92Var);
            list = null;
        } else {
            list = this.f13218b;
        }
        return new v92(list, collection, this.f13220d, this.f13222f, this.f13223g, z2, this.f13224h, this.f13221e);
    }
}

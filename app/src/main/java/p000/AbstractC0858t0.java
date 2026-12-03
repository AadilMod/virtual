package p000;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: renamed from: t0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0858t0 extends AbstractList implements List, ga1 {
    /* JADX INFO: renamed from: d */
    public abstract int mo3656d();

    /* JADX INFO: renamed from: q */
    public abstract Object mo3657q(int i);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return mo3657q(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo3656d();
    }
}

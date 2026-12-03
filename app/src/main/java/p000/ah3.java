package p000;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class ah3 extends qg3 implements NavigableSet, Iterable {

    /* JADX INFO: renamed from: f */
    public final transient Comparator f278f;

    /* JADX INFO: renamed from: m */
    public transient ah3 f279m;

    public ah3(Comparator comparator) {
        super(1);
        this.f278f = comparator;
    }

    /* JADX INFO: renamed from: B */
    public static kh3 m218B(Comparator comparator) {
        if (dh3.f3000b == comparator) {
            return kh3.f6791o;
        }
        tf3 tf3Var = lg3.f7235d;
        return new kh3(gh3.f4523m, comparator);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final kh3 subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.f278f.compare(obj, obj2) > 0) {
            pt1.m6578l();
            return null;
        }
        kh3 kh3Var = (kh3) this;
        kh3 kh3VarM4788E = kh3Var.m4788E(kh3Var.m4787D(obj, z), kh3Var.f6792n.size());
        return kh3VarM4788E.m4788E(0, kh3VarM4788E.m4786C(obj2, z2));
    }

    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f278f;
    }

    @Override // java.util.SortedSet
    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        kh3 kh3Var = (kh3) this;
        return kh3Var.m4788E(0, kh3Var.m4786C(obj, false));
    }

    @Override // java.util.SortedSet
    public abstract Object last();

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        kh3 kh3Var = (kh3) this;
        return kh3Var.m4788E(kh3Var.m4787D(obj, true), kh3Var.f6792n.size());
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final ah3 descendingSet() {
        ah3 ah3VarM218B = this.f279m;
        if (ah3VarM218B == null) {
            kh3 kh3Var = (kh3) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(kh3Var.f278f);
            ah3VarM218B = kh3Var.isEmpty() ? m218B(comparatorReverseOrder) : new kh3(kh3Var.f6792n.mo4475x(), comparatorReverseOrder);
            this.f279m = ah3VarM218B;
            ah3VarM218B.f279m = this;
        }
        return ah3VarM218B;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        kh3 kh3Var = (kh3) this;
        return kh3Var.m4788E(0, kh3Var.m4786C(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        kh3 kh3Var = (kh3) this;
        return kh3Var.m4788E(kh3Var.m4787D(obj, z), kh3Var.f6792n.size());
    }
}

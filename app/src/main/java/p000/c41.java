package p000;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c41 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final ArrayDeque f1564a = new ArrayDeque();

    /* JADX INFO: renamed from: b */
    public final boolean f1565b;

    public c41(va1 va1Var, Object obj, Comparator comparator, boolean z) {
        this.f1565b = z;
        while (!va1Var.isEmpty()) {
            int iCompare = obj != null ? z ? comparator.compare(obj, va1Var.getKey()) : comparator.compare(va1Var.getKey(), obj) : 1;
            if (iCompare < 0) {
                va1Var = z ? va1Var.mo6543f() : va1Var.mo6547l();
            } else {
                ArrayDeque arrayDeque = this.f1564a;
                if (iCompare == 0) {
                    arrayDeque.push((xa1) va1Var);
                    return;
                } else {
                    arrayDeque.push((xa1) va1Var);
                    va1Var = z ? va1Var.mo6547l() : va1Var.mo6543f();
                }
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1564a.size() > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ArrayDeque arrayDeque = this.f1564a;
        try {
            xa1 xa1Var = (xa1) arrayDeque.pop();
            AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(xa1Var.f14306a, xa1Var.f14307b);
            if (this.f1565b) {
                for (va1 va1VarMo6547l = xa1Var.f14308c; !va1VarMo6547l.isEmpty(); va1VarMo6547l = va1VarMo6547l.mo6547l()) {
                    arrayDeque.push((xa1) va1VarMo6547l);
                }
            } else {
                for (va1 va1VarMo6543f = xa1Var.f14309d; !va1VarMo6543f.isEmpty(); va1VarMo6543f = va1VarMo6543f.mo6543f()) {
                    arrayDeque.push((xa1) va1VarMo6543f);
                }
            }
            return simpleEntry;
        } catch (EmptyStackException unused) {
            p41.m6411k();
            return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove called on immutable collection");
    }
}

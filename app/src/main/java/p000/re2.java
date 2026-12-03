package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class re2 implements Iterator, InterfaceC0659nx, ga1 {

    /* JADX INFO: renamed from: a */
    public int f11489a;

    /* JADX INFO: renamed from: b */
    public Object f11490b;

    /* JADX INFO: renamed from: c */
    public InterfaceC0659nx f11491c;

    /* JADX INFO: renamed from: b */
    public final RuntimeException m6980b() {
        int i = this.f11489a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f11489a);
    }

    /* JADX INFO: renamed from: d */
    public final void m6981d(Object obj, d92 d92Var) {
        this.f11490b = obj;
        this.f11489a = 3;
        this.f11491c = d92Var;
    }

    @Override // p000.InterfaceC0659nx
    public final InterfaceC1113zx getContext() {
        return ef0.f3479a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        while (true) {
            i = this.f11489a;
            if (i != 0) {
                break;
            }
            this.f11489a = 5;
            InterfaceC0659nx interfaceC0659nx = this.f11491c;
            interfaceC0659nx.getClass();
            this.f11491c = null;
            interfaceC0659nx.resumeWith(fu2.f4218a);
        }
        if (i == 1) {
            throw null;
        }
        if (i == 2 || i == 3) {
            return true;
        }
        if (i == 4) {
            return false;
        }
        throw m6980b();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f11489a;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            p41.m6411k();
            return null;
        }
        if (i == 2) {
            this.f11489a = 1;
            throw null;
        }
        if (i != 3) {
            throw m6980b();
        }
        this.f11489a = 0;
        Object obj = this.f11490b;
        this.f11490b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p000.InterfaceC0659nx
    public final void resumeWith(Object obj) {
        iw2.m4236H(obj);
        this.f11489a = 4;
    }
}

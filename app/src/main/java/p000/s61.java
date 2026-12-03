package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class s61 implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public final int f11843a;

    /* JADX INFO: renamed from: b */
    public final int f11844b;

    /* JADX INFO: renamed from: c */
    public boolean f11845c;

    /* JADX INFO: renamed from: d */
    public int f11846d;

    public s61(int i, int i2, int i3) {
        this.f11843a = i3;
        this.f11844b = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.f11845c = z;
        this.f11846d = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11845c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i = this.f11846d;
        if (i != this.f11844b) {
            this.f11846d = this.f11843a + i;
            return i;
        }
        if (this.f11845c) {
            this.f11845c = false;
            return i;
        }
        p41.m6411k();
        return 0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: zn */
/* JADX INFO: loaded from: classes.dex */
public final class C1103zn implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public final int f15649a;

    /* JADX INFO: renamed from: b */
    public final int f15650b;

    /* JADX INFO: renamed from: c */
    public boolean f15651c;

    /* JADX INFO: renamed from: d */
    public int f15652d;

    public C1103zn(char c, char c2, int i) {
        this.f15649a = i;
        this.f15650b = c2;
        boolean z = false;
        if (i <= 0 ? c >= c2 : c <= c2) {
            z = true;
        }
        this.f15651c = z;
        this.f15652d = z ? c : c2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15651c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f15652d;
        if (i != this.f15650b) {
            this.f15652d = this.f15649a + i;
        } else {
            if (!this.f15651c) {
                p41.m6411k();
                return null;
            }
            this.f15651c = false;
        }
        return Character.valueOf((char) i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

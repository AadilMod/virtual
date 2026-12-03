package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class gg1 implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public final long f4501a;

    /* JADX INFO: renamed from: b */
    public final long f4502b;

    /* JADX INFO: renamed from: c */
    public boolean f4503c;

    /* JADX INFO: renamed from: d */
    public long f4504d;

    public gg1(long j, long j2, long j3) {
        this.f4501a = j3;
        this.f4502b = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.f4503c = z;
        this.f4504d = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4503c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.f4504d;
        if (j != this.f4502b) {
            this.f4504d = this.f4501a + j;
        } else {
            if (!this.f4503c) {
                p41.m6411k();
                return null;
            }
            this.f4503c = false;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

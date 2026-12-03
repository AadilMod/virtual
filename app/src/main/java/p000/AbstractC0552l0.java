package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: l0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0552l0 implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public int f7006a;

    /* JADX INFO: renamed from: b */
    public Object f7007b;

    /* JADX INFO: renamed from: b */
    public abstract void mo3303b();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f7006a;
        if (i == 0) {
            this.f7006a = 3;
            mo3303b();
            return this.f7006a == 1;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        pt1.m6581o("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f7006a;
        if (i == 1) {
            this.f7006a = 0;
            return this.f7007b;
        }
        if (i != 2) {
            this.f7006a = 3;
            mo3303b();
            if (this.f7006a == 1) {
                this.f7006a = 0;
                return this.f7007b;
            }
        }
        p41.m6411k();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

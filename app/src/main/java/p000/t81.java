package p000;

/* JADX INFO: loaded from: classes.dex */
public final class t81 extends AbstractC0878tk {

    /* JADX INFO: renamed from: b */
    public final Object f12302b;

    /* JADX INFO: renamed from: c */
    public boolean f12303c;

    public t81(Object obj) {
        super(1);
        this.f12302b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f12303c;
    }

    @Override // p000.AbstractC0878tk, java.util.Iterator
    public final Object next() {
        if (this.f12303c) {
            p41.m6411k();
            return null;
        }
        this.f12303c = true;
        return this.f12302b;
    }
}

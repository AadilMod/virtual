package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bh3 extends AbstractC0878tk {

    /* JADX INFO: renamed from: c */
    public static final Object f1294c = new Object();

    /* JADX INFO: renamed from: b */
    public Object f1295b;

    public bh3(Object obj) {
        super(4);
        this.f1295b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1295b != f1294c;
    }

    @Override // p000.AbstractC0878tk, java.util.Iterator
    public final Object next() {
        Object obj = this.f1295b;
        Object obj2 = f1294c;
        if (obj != obj2) {
            this.f1295b = obj2;
            return obj;
        }
        p41.m6411k();
        return null;
    }
}

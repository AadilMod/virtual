package p000;

import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: renamed from: ps */
/* JADX INFO: loaded from: classes.dex */
public final class C0736ps implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Enumeration f10461a;

    public C0736ps(Enumeration enumeration) {
        this.f10461a = enumeration;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10461a.hasMoreElements();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f10461a.nextElement();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

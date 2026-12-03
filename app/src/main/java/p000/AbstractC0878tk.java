package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: tk */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0878tk implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12423a;

    /* JADX INFO: renamed from: a */
    public abstract byte mo5002a();

    @Override // java.util.Iterator
    public Object next() {
        return Byte.valueOf(mo5002a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f12423a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}

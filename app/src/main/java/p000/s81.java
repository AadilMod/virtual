package p000;

import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class s81 implements Iterator {

    /* JADX INFO: renamed from: a */
    public Iterator f11870a;

    /* JADX INFO: renamed from: b */
    public Iterator f11871b;

    /* JADX INFO: renamed from: c */
    public Iterator f11872c;

    /* JADX INFO: renamed from: d */
    public ArrayDeque f11873d;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        while (true) {
            Iterator it2 = this.f11871b;
            it2.getClass();
            if (it2.hasNext()) {
                return true;
            }
            while (true) {
                Iterator it3 = this.f11872c;
                if (it3 != null && it3.hasNext()) {
                    it = this.f11872c;
                    break;
                }
                ArrayDeque arrayDeque = this.f11873d;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    it = null;
                    break;
                }
                this.f11872c = (Iterator) this.f11873d.removeFirst();
            }
            this.f11872c = it;
            if (it == null) {
                return false;
            }
            Iterator it4 = (Iterator) it.next();
            this.f11871b = it4;
            if (it4 instanceof s81) {
                s81 s81Var = (s81) it4;
                this.f11871b = s81Var.f11871b;
                if (this.f11873d == null) {
                    this.f11873d = new ArrayDeque();
                }
                this.f11873d.addFirst(this.f11872c);
                if (s81Var.f11873d != null) {
                    while (!s81Var.f11873d.isEmpty()) {
                        this.f11873d.addFirst((Iterator) s81Var.f11873d.removeLast());
                    }
                }
                this.f11872c = s81Var.f11872c;
            }
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            p41.m6411k();
            return null;
        }
        Iterator it = this.f11871b;
        this.f11870a = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Iterator it = this.f11870a;
        if (it == null) {
            C0933v1.m7860g("no calls to next() since the last call to remove()");
        } else {
            it.remove();
            this.f11870a = null;
        }
    }
}

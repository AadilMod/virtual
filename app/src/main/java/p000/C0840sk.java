package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: sk */
/* JADX INFO: loaded from: classes.dex */
public final class C0840sk implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12018a;

    /* JADX INFO: renamed from: b */
    public int f12019b;

    /* JADX INFO: renamed from: c */
    public final int f12020c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f12021d;

    public C0840sk(hd3 hd3Var) {
        this.f12018a = 2;
        this.f12021d = hd3Var;
        this.f12019b = 0;
        this.f12020c = hd3Var.mo2674q();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f12018a;
        int i2 = this.f12020c;
        switch (i) {
            case 0:
                return this.f12019b < i2;
            case 1:
                return this.f12019b < i2 && ((Iterator) this.f12021d).hasNext();
            case 2:
                return this.f12019b < i2;
            default:
                return this.f12019b < i2;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f12018a;
        int i2 = this.f12020c;
        Object obj = this.f12021d;
        switch (i) {
            case 0:
                int i3 = this.f12019b;
                if (i3 < i2) {
                    this.f12019b = i3 + 1;
                    return Byte.valueOf(((C0022al) obj).mo248u(i3));
                }
                p41.m6411k();
                return null;
            case 1:
                if (hasNext()) {
                    this.f12019b++;
                    return ((Iterator) obj).next();
                }
                p41.m6411k();
                return null;
            case 2:
                int i4 = this.f12019b;
                if (i4 < i2) {
                    this.f12019b = i4 + 1;
                    return Byte.valueOf(((hd3) obj).mo2672a(i4));
                }
                p41.m6411k();
                return null;
            default:
                int i5 = this.f12019b;
                if (i5 < i2) {
                    this.f12019b = i5 + 1;
                    return Byte.valueOf(((pj3) obj).mo5372d(i5));
                }
                p41.m6411k();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f12018a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                ((Iterator) this.f12021d).remove();
                return;
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C0840sk(pj3 pj3Var) {
        this.f12018a = 3;
        this.f12021d = pj3Var;
        this.f12019b = 0;
        this.f12020c = pj3Var.mo5374s();
    }

    public C0840sk(C0022al c0022al) {
        this.f12018a = 0;
        this.f12021d = c0022al;
        this.f12019b = 0;
        this.f12020c = c0022al.size();
    }

    public C0840sk(int i, Iterator it) {
        this.f12018a = 1;
        this.f12020c = i;
        this.f12021d = it;
    }
}

package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: ra */
/* JADX INFO: loaded from: classes.dex */
public final class C0793ra implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public int f11414a;

    /* JADX INFO: renamed from: b */
    public int f11415b;

    /* JADX INFO: renamed from: c */
    public boolean f11416c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f11417d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f11418e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0793ra(C0942va c0942va, int i) {
        this(c0942va.f277c);
        this.f11417d = i;
        switch (i) {
            case 1:
                this.f11418e = c0942va;
                this(c0942va.f277c);
                break;
            default:
                this.f11418e = c0942va;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11415b < this.f11414a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objM213g;
        if (!hasNext()) {
            p41.m6411k();
            return null;
        }
        int i = this.f11415b;
        int i2 = this.f11417d;
        Object obj = this.f11418e;
        switch (i2) {
            case 0:
                objM213g = ((C0942va) obj).m213g(i);
                break;
            case 1:
                objM213g = ((C0942va) obj).m217k(i);
                break;
            default:
                objM213g = ((C1016xa) obj).f14304b[i];
                break;
        }
        this.f11415b++;
        this.f11416c = true;
        return objM213g;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f11416c) {
            C0933v1.m7860g("Call next() before removing an element.");
            return;
        }
        int i = this.f11415b - 1;
        this.f11415b = i;
        int i2 = this.f11417d;
        Object obj = this.f11418e;
        switch (i2) {
            case 0:
                ((C0942va) obj).mo215i(i);
                break;
            case 1:
                ((C0942va) obj).mo215i(i);
                break;
            default:
                ((C1016xa) obj).m8515d(i);
                break;
        }
        this.f11414a--;
        this.f11416c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0793ra(C1016xa c1016xa) {
        this(c1016xa.f14305c);
        this.f11417d = 2;
        this.f11418e = c1016xa;
    }

    public C0793ra(int i) {
        this.f11414a = i;
    }
}

package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ft1 implements v22 {

    /* JADX INFO: renamed from: a */
    public final jt1 f4206a;

    /* JADX INFO: renamed from: b */
    public final Iterator f4207b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f4208c;

    /* JADX INFO: renamed from: d */
    public boolean f4209d;

    /* JADX INFO: renamed from: e */
    public boolean f4210e;

    public ft1(jt1 jt1Var, Iterator it) {
        this.f4206a = jt1Var;
        this.f4207b = it;
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        this.f4208c = true;
    }

    @Override // p000.dh2
    public final void clear() {
        this.f4209d = true;
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return this.f4209d;
    }

    @Override // p000.dh2
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // p000.dh2
    public final Object poll() {
        if (this.f4209d) {
            return null;
        }
        boolean z = this.f4210e;
        Iterator it = this.f4207b;
        if (!z) {
            this.f4210e = true;
        } else if (!it.hasNext()) {
            this.f4209d = true;
            return null;
        }
        Object next = it.next();
        xk1.m8604v(next, "The iterator returned a null value");
        return next;
    }
}

package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class mw0 implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public Object f8070a;

    /* JADX INFO: renamed from: b */
    public int f8071b = -2;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ f70 f8072c;

    public mw0(f70 f70Var) {
        this.f8072c = f70Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m5475b() {
        Object objInvoke;
        int i = this.f8071b;
        f70 f70Var = this.f8072c;
        if (i == -2) {
            objInvoke = ((tt0) f70Var.f3811b).invoke();
        } else {
            vt0 vt0Var = (vt0) f70Var.f3812c;
            Object obj = this.f8070a;
            obj.getClass();
            objInvoke = vt0Var.invoke(obj);
        }
        this.f8070a = objInvoke;
        this.f8071b = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f8071b < 0) {
            m5475b();
        }
        return this.f8071b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f8071b < 0) {
            m5475b();
        }
        if (this.f8071b == 0) {
            p41.m6411k();
            return null;
        }
        Object obj = this.f8070a;
        obj.getClass();
        this.f8071b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

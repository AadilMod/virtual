package p000;

import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class m32 extends b41 {

    /* JADX INFO: renamed from: a */
    public final va1 f7612a;

    /* JADX INFO: renamed from: b */
    public final Comparator f7613b;

    public m32(va1 va1Var, Comparator comparator) {
        this.f7612a = va1Var;
        this.f7613b = comparator;
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: a */
    public final boolean mo907a(Object obj) {
        return m5213z(obj) != null;
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: d */
    public final Object mo908d(Comparable comparable) {
        va1 va1VarM5213z = m5213z(comparable);
        if (va1VarM5213z != null) {
            return va1VarM5213z.getValue();
        }
        return null;
    }

    @Override // p000.b41
    public final boolean isEmpty() {
        return this.f7612a.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c41(this.f7612a, null, this.f7613b, false);
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: p */
    public final Iterator mo909p() {
        return new c41(this.f7612a, null, this.f7613b, true);
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: q */
    public final Comparator mo910q() {
        return this.f7613b;
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: s */
    public final Object mo911s() {
        return this.f7612a.mo6553z().getKey();
    }

    @Override // p000.b41
    public final int size() {
        return this.f7612a.size();
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: t */
    public final Object mo912t() {
        return this.f7612a.mo6551v().getKey();
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: u */
    public final Object mo913u(Object obj) {
        va1 va1VarMo6543f = this.f7612a;
        va1 va1Var = null;
        while (!va1VarMo6543f.isEmpty()) {
            int iCompare = this.f7613b.compare(obj, va1VarMo6543f.getKey());
            if (iCompare == 0) {
                if (va1VarMo6543f.mo6543f().isEmpty()) {
                    if (va1Var != null) {
                        return va1Var.getKey();
                    }
                    return null;
                }
                va1 va1VarMo6543f2 = va1VarMo6543f.mo6543f();
                while (!va1VarMo6543f2.mo6547l().isEmpty()) {
                    va1VarMo6543f2 = va1VarMo6543f2.mo6547l();
                }
                return va1VarMo6543f2.getKey();
            }
            if (iCompare < 0) {
                va1VarMo6543f = va1VarMo6543f.mo6543f();
            } else {
                va1Var = va1VarMo6543f;
                va1VarMo6543f = va1VarMo6543f.mo6547l();
            }
        }
        p41.m6413m(obj, "Couldn't find predecessor key of non-present key: ");
        return null;
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: v */
    public final void mo914v(xk1 xk1Var) {
        this.f7612a.mo6548n(xk1Var);
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: w */
    public final b41 mo915w(Object obj, Object obj2) {
        va1 va1Var = this.f7612a;
        Comparator comparator = this.f7613b;
        return new m32(((xa1) va1Var.mo6544h(obj, obj2, comparator)).mo6542c(2, null, null), comparator);
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: x */
    public final Iterator mo916x(Object obj) {
        return new c41(this.f7612a, obj, this.f7613b, false);
    }

    @Override // p000.b41
    /* JADX INFO: renamed from: y */
    public final b41 mo917y(Object obj) {
        if (!mo907a(obj)) {
            return this;
        }
        va1 va1Var = this.f7612a;
        Comparator comparator = this.f7613b;
        return new m32(va1Var.mo6550p(obj, comparator).mo6542c(2, null, null), comparator);
    }

    /* JADX INFO: renamed from: z */
    public final va1 m5213z(Object obj) {
        va1 va1VarMo6543f = this.f7612a;
        while (!va1VarMo6543f.isEmpty()) {
            int iCompare = this.f7613b.compare(obj, va1VarMo6543f.getKey());
            if (iCompare < 0) {
                va1VarMo6543f = va1VarMo6543f.mo6543f();
            } else {
                if (iCompare == 0) {
                    return va1VarMo6543f;
                }
                va1VarMo6543f = va1VarMo6543f.mo6547l();
            }
        }
        return null;
    }
}

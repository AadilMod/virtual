package p000;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d41 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final b41 f2849a;

    public d41(List list, Comparator comparator) {
        b41 b41VarM4026o;
        Map map = Collections.EMPTY_MAP;
        if (list.size() < 25) {
            Collections.sort(list, comparator);
            int size = list.size();
            Object[] objArr = new Object[size];
            Object[] objArr2 = new Object[size];
            int i = 0;
            for (Object obj : list) {
                objArr[i] = obj;
                objArr2[i] = map.get(obj);
                i++;
            }
            b41VarM4026o = new C1090za(comparator, objArr, objArr2);
        } else {
            b41VarM4026o = if2.m4026o(list, map, comparator);
        }
        this.f2849a = b41VarM4026o;
    }

    /* JADX INFO: renamed from: a */
    public final d41 m2183a(Object obj) {
        return new d41(this.f2849a.mo915w(obj, null));
    }

    /* JADX INFO: renamed from: d */
    public final C0078bp m2184d(mb0 mb0Var) {
        return new C0078bp(this.f2849a.mo916x(mb0Var), 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d41) {
            return this.f2849a.equals(((d41) obj).f2849a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2849a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0078bp(this.f2849a.iterator(), 1);
    }

    /* JADX INFO: renamed from: q */
    public final d41 m2185q(Object obj) {
        b41 b41Var = this.f2849a;
        b41 b41VarMo917y = b41Var.mo917y(obj);
        return b41VarMo917y == b41Var ? this : new d41(b41VarMo917y);
    }

    public d41(b41 b41Var) {
        this.f2849a = b41Var;
    }
}

package p000;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class qg3 extends u93 implements Set {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f10914e = 0;

    /* JADX INFO: renamed from: d */
    public transient lg3 f10915d;

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof qg3) && (this instanceof ih3) && (((qg3) obj) instanceof ih3) && ((ih3) this).f5571m != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return size() == set.size() && containsAll(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return yx0.m8982w(this);
    }

    /* JADX INFO: renamed from: x */
    public lg3 mo4789x() {
        lg3 lg3Var = this.f10915d;
        if (lg3Var != null) {
            return lg3Var;
        }
        lg3 lg3VarMo4105y = mo4105y();
        this.f10915d = lg3VarMo4105y;
        return lg3VarMo4105y;
    }

    /* JADX INFO: renamed from: y */
    public lg3 mo4105y() {
        Object[] array = toArray(u93.f12711c);
        tf3 tf3Var = lg3.f7235d;
        return lg3.m5042z(array.length, array);
    }
}

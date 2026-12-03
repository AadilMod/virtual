package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class nh3 extends fh3 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final fh3 f8484a;

    public nh3(fh3 fh3Var) {
        this.f8484a = fh3Var;
    }

    @Override // p000.fh3
    /* JADX INFO: renamed from: a */
    public final fh3 mo2246a() {
        return this.f8484a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f8484a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nh3) {
            return this.f8484a.equals(((nh3) obj).f8484a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f8484a.hashCode();
    }

    public final String toString() {
        return this.f8484a.toString().concat(".reverse()");
    }
}

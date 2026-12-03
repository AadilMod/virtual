package p000;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class rf3 extends fh3 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Comparator f11496a;

    public rf3(Comparator comparator) {
        comparator.getClass();
        this.f11496a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f11496a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rf3) {
            return this.f11496a.equals(((rf3) obj).f11496a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11496a.hashCode();
    }

    public final String toString() {
        return this.f11496a.toString();
    }
}

package p000;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class mk0 {

    /* JADX INFO: renamed from: b */
    public static final mk0 f7888b = new mk0(new HashSet());

    /* JADX INFO: renamed from: a */
    public final Set f7889a;

    public mk0(Set set) {
        this.f7889a = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mk0.class != obj.getClass()) {
            return false;
        }
        return this.f7889a.equals(((mk0) obj).f7889a);
    }

    public final int hashCode() {
        return this.f7889a.hashCode();
    }

    public final String toString() {
        return "FieldMask{mask=" + this.f7889a.toString() + "}";
    }
}

package p000;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class of3 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f8990a;

    public of3(Object obj) {
        this.f8990a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof of3) {
            return iw2.m4242N(this.f8990a, ((of3) obj).f8990a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8990a});
    }

    public final String toString() {
        return hl0.m3742g("Suppliers.ofInstance(", this.f8990a.toString(), ")");
    }
}

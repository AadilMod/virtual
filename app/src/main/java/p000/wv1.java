package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class wv1 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f14111a;

    /* JADX INFO: renamed from: b */
    public final Object f14112b;

    public wv1(Object obj, Object obj2) {
        this.f14111a = obj;
        this.f14112b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wv1)) {
            return false;
        }
        wv1 wv1Var = (wv1) obj;
        return mb1.m5298b(this.f14111a, wv1Var.f14111a) && mb1.m5298b(this.f14112b, wv1Var.f14112b);
    }

    public final int hashCode() {
        Object obj = this.f14111a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f14112b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f14111a + ", " + this.f14112b + ')';
    }
}

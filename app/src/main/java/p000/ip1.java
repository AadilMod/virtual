package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class ip1 extends xx0 implements Serializable {

    /* JADX INFO: renamed from: v */
    public final int f5712v;

    static {
        int i = n11.f8130a;
    }

    public ip1(int i) {
        this.f5712v = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ip1) && this.f5712v == ((ip1) obj).f5712v;
    }

    public final int hashCode() {
        return this.f5712v ^ ip1.class.hashCode();
    }

    public final String toString() {
        return li2.m5070k(new StringBuilder("Hashing.murmur3_128("), this.f5712v, ")");
    }
}

package p000;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class y92 {

    /* JADX INFO: renamed from: a */
    public final int f14800a;

    /* JADX INFO: renamed from: b */
    public final int f14801b;

    /* JADX INFO: renamed from: c */
    public final int f14802c;

    /* JADX INFO: renamed from: d */
    public final AtomicInteger f14803d;

    public y92(float f, float f2) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f14803d = atomicInteger;
        this.f14802c = (int) (f2 * 1000.0f);
        int i = (int) (f * 1000.0f);
        this.f14800a = i;
        this.f14801b = i / 2;
        atomicInteger.set(i);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8770a() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        do {
            atomicInteger = this.f14803d;
            i = atomicInteger.get();
            if (i == 0) {
                return false;
            }
            i2 = i - 1000;
        } while (!atomicInteger.compareAndSet(i, Math.max(i2, 0)));
        return i2 > this.f14801b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y92)) {
            return false;
        }
        y92 y92Var = (y92) obj;
        return this.f14800a == y92Var.f14800a && this.f14802c == y92Var.f14802c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f14800a), Integer.valueOf(this.f14802c));
    }
}

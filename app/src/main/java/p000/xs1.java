package p000;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class xs1 implements na1 {

    /* JADX INFO: renamed from: b */
    public final Object f14583b;

    public xs1(Object obj) {
        f40.m2929f(obj, "Argument must not be null");
        this.f14583b = obj;
    }

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        messageDigest.update(this.f14583b.toString().getBytes(na1.f8329a));
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        if (obj instanceof xs1) {
            return this.f14583b.equals(((xs1) obj).f14583b);
        }
        return false;
    }

    @Override // p000.na1
    public final int hashCode() {
        return this.f14583b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f14583b + '}';
    }
}

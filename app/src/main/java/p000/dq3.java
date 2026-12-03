package p000;

import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class dq3 extends hg3 {

    /* JADX INFO: renamed from: a */
    public final int f3154a;

    public dq3(int i) {
        this.f3154a = i;
    }

    /* JADX INFO: renamed from: b */
    public static dq3 m2352b(int i) throws InvalidAlgorithmParameterException {
        if (i == 16 || i == 32) {
            return new dq3(i);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i * 8)));
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return false;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof dq3) && ((dq3) obj).f3154a == this.f3154a;
    }

    public final int hashCode() {
        return Objects.hash(dq3.class, Integer.valueOf(this.f3154a));
    }

    public final String toString() {
        return li2.m5070k(new StringBuilder("AesCmac PRF Parameters ("), this.f3154a, "-byte key)");
    }
}

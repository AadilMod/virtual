package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class cy2 {

    /* JADX INFO: renamed from: a */
    public final double[] f2783a;

    public cy2(double[] dArr) {
        this.f2783a = (double[]) dArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cy2.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f2783a, ((cy2) obj).f2783a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2783a);
    }
}

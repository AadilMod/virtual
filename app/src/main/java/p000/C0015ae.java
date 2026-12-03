package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: ae */
/* JADX INFO: loaded from: classes.dex */
public final class C0015ae extends fi0 {

    /* JADX INFO: renamed from: a */
    public final byte[] f199a;

    /* JADX INFO: renamed from: b */
    public final List f200b;

    public C0015ae(byte[] bArr, ArrayList arrayList) {
        this.f199a = bArr;
        this.f200b = arrayList;
    }

    public final boolean equals(Object obj) {
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof fi0) {
            fi0 fi0Var = (fi0) obj;
            if (Arrays.equals(this.f199a, fi0Var instanceof C0015ae ? ((C0015ae) fi0Var).f199a : ((C0015ae) fi0Var).f199a) && ((list = this.f200b) != null ? list.equals(((C0015ae) fi0Var).f200b) : ((C0015ae) fi0Var).f200b == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f199a) ^ 1000003) * 1000003;
        List list = this.f200b;
        return (list == null ? 0 : list.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f199a) + ", encryptedBlob=" + this.f200b + "}";
    }
}

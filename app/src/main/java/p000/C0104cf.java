package p000;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: renamed from: cf */
/* JADX INFO: loaded from: classes.dex */
public final class C0104cf {

    /* JADX INFO: renamed from: a */
    public final String f1676a;

    /* JADX INFO: renamed from: b */
    public final byte[] f1677b;

    /* JADX INFO: renamed from: c */
    public final nz1 f1678c;

    public C0104cf(String str, byte[] bArr, nz1 nz1Var) {
        this.f1676a = str;
        this.f1677b = bArr;
        this.f1678c = nz1Var;
    }

    /* JADX INFO: renamed from: a */
    public static o51 m1383a() {
        o51 o51Var = new o51(7);
        o51Var.f8861d = nz1.f8776a;
        return o51Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0104cf) {
            C0104cf c0104cf = (C0104cf) obj;
            if (this.f1676a.equals(c0104cf.f1676a) && Arrays.equals(this.f1677b, c0104cf.f1677b) && this.f1678c.equals(c0104cf.f1678c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1678c.hashCode() ^ ((((this.f1676a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f1677b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.f1677b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.f1676a);
        sb.append(", ");
        sb.append(this.f1678c);
        sb.append(", ");
        return li2.m5071l(sb, strEncodeToString, ")");
    }
}

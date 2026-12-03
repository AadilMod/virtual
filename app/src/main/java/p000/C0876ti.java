package p000;

import android.content.res.TypedArray;
import android.util.Base64;
import android.util.SparseArray;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: ti */
/* JADX INFO: loaded from: classes.dex */
public final class C0876ti {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12393a;

    /* JADX INFO: renamed from: b */
    public final int f12394b;

    /* JADX INFO: renamed from: c */
    public final int f12395c;

    /* JADX INFO: renamed from: d */
    public final Object f12396d;

    /* JADX INFO: renamed from: e */
    public final Object f12397e;

    public C0876ti(AbstractC0074bl abstractC0074bl, int i, int i2) {
        this.f12393a = 0;
        if (i < 0 || i >= 8) {
            pt1.m6581o(hl0.m3740e(i, "Invalid padding: "));
            throw null;
        }
        if (i2 < 0) {
            pt1.m6581o(hl0.m3740e(i2, "Invalid hash count: "));
            throw null;
        }
        if (abstractC0074bl.size() > 0 && i2 == 0) {
            pt1.m6581o(hl0.m3740e(i2, "Invalid hash count: "));
            throw null;
        }
        if (abstractC0074bl.size() == 0 && i != 0) {
            pt1.m6581o(hl0.m3740e(i, "Expected padding of 0 when bitmap length is 0, but got "));
            throw null;
        }
        this.f12396d = abstractC0074bl;
        this.f12395c = i2;
        this.f12394b = (abstractC0074bl.size() * 8) - i;
        try {
            this.f12397e = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            C0933v1.m7863j("Missing MD5 MessageDigest provider: ", e);
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0876ti m7543a(AbstractC0074bl abstractC0074bl, int i, int i2) throws C0801ri {
        if (i < 0 || i >= 8) {
            throw new C0801ri(hl0.m3740e(i, "Invalid padding: "));
        }
        if (i2 < 0) {
            throw new C0801ri(hl0.m3740e(i2, "Invalid hash count: "));
        }
        if (abstractC0074bl.size() > 0 && i2 == 0) {
            throw new C0801ri(hl0.m3740e(i2, "Invalid hash count: "));
        }
        if (abstractC0074bl.size() != 0 || i == 0) {
            return new C0876ti(abstractC0074bl, i, i2);
        }
        throw new C0801ri(hl0.m3740e(i, "Expected padding of 0 when bitmap length is 0, but got "));
    }

    /* JADX INFO: renamed from: b */
    public static long m7544b(byte[] bArr, int i) {
        long j = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            j |= (((long) bArr[i + i2]) & 255) << (i2 * 8);
        }
        return j;
    }

    public String toString() {
        switch (this.f12393a) {
            case 0:
                return "BloomFilter{hashCount=" + this.f12395c + ", size=" + this.f12394b + ", bitmap=\"" + Base64.encodeToString(((AbstractC0074bl) this.f12396d).m1087H(), 2) + "\"}";
            default:
                return super.toString();
        }
    }

    public C0876ti(zf0 zf0Var, s31 s31Var) {
        this.f12393a = 1;
        this.f12396d = new SparseArray();
        this.f12397e = zf0Var;
        TypedArray typedArray = (TypedArray) s31Var.f11802c;
        this.f12394b = typedArray.getResourceId(28, 0);
        this.f12395c = typedArray.getResourceId(53, 0);
    }
}

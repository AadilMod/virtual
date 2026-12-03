package p000;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class bd3 {
    protected transient int zzb;

    /* JADX INFO: renamed from: a */
    public abstract void mo1019a(oe3 oe3Var);

    /* JADX INFO: renamed from: b */
    public final String m1020b(String str) {
        return li2.m5069j("Serializing ", getClass().getName(), " to a ", str, " threw an IOException (should never happen).");
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo1021c(fe3 fe3Var);

    /* JADX INFO: renamed from: d */
    public final gd3 m1022d() {
        try {
            int iMo1021c = ((qd3) this).mo1021c(null);
            gd3 gd3Var = hd3.f4940b;
            byte[] bArr = new byte[iMo1021c];
            kd3 kd3Var = new kd3(bArr, iMo1021c);
            mo1019a(kd3Var);
            if (kd3Var.m4736j0() > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (kd3Var.m4736j0() >= 0) {
                return new gd3(bArr);
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e) {
            C0933v1.m7863j(m1020b("ByteString"), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m1023e() {
        try {
            int iMo1021c = ((qd3) this).mo1021c(null);
            if (iMo1021c == 0) {
                return td3.f12354a;
            }
            byte[] bArr = new byte[iMo1021c];
            kd3 kd3Var = new kd3(bArr, iMo1021c);
            mo1019a(kd3Var);
            if (kd3Var.m4736j0() > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (kd3Var.m4736j0() >= 0) {
                return bArr;
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e) {
            C0933v1.m7863j(m1020b("byte array"), e);
            return null;
        }
    }
}

package p000;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: renamed from: bs */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0081bs {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1419a = 0;

    /* JADX INFO: renamed from: b */
    public int f1420b;

    /* JADX INFO: renamed from: c */
    public Object f1421c;

    public AbstractC0081bs(byte[] bArr, int i) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f1421c = zk3.m9222e(bArr);
        this.f1420b = i;
    }

    /* JADX INFO: renamed from: A */
    public abstract int[] mo277A(int[] iArr, int i);

    /* JADX INFO: renamed from: B */
    public ByteBuffer m1163B(byte[] bArr, int i) {
        int[] iArrMo277A = mo277A(zk3.m9222e(bArr), i);
        int[] iArr = (int[]) iArrMo277A.clone();
        zk3.m9219b(iArr);
        for (int i2 = 0; i2 < 16; i2++) {
            iArrMo277A[i2] = iArrMo277A[i2] + iArr[i2];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrMo277A, 0, 16);
        return byteBufferOrder;
    }

    /* JADX INFO: renamed from: C */
    public void m1164C(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (bArr.length != mo278z()) {
            throw new GeneralSecurityException(hl0.m3740e(mo278z(), "The nonce length (in bytes) must be "));
        }
        int iRemaining = byteBuffer2.remaining();
        int i = iRemaining / 64;
        for (int i2 = 0; i2 < i + 1; i2++) {
            ByteBuffer byteBufferM1163B = m1163B(bArr, this.f1420b + i2);
            if (i2 == i) {
                AbstractC0694on.m6252t(byteBuffer, byteBuffer2, byteBufferM1163B, iRemaining % 64);
            } else {
                AbstractC0694on.m6252t(byteBuffer, byteBuffer2, byteBufferM1163B, 64);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo1165a(int i);

    /* JADX INFO: renamed from: b */
    public abstract int mo1166b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1167c();

    /* JADX INFO: renamed from: d */
    public abstract void mo1168d(int i);

    /* JADX INFO: renamed from: e */
    public abstract int mo1169e(int i);

    /* JADX INFO: renamed from: f */
    public abstract boolean mo1170f();

    /* JADX INFO: renamed from: g */
    public abstract C0022al mo1171g();

    /* JADX INFO: renamed from: h */
    public abstract double mo1172h();

    /* JADX INFO: renamed from: i */
    public abstract int mo1173i();

    /* JADX INFO: renamed from: j */
    public abstract int mo1174j();

    /* JADX INFO: renamed from: k */
    public abstract long mo1175k();

    /* JADX INFO: renamed from: l */
    public abstract float mo1176l();

    /* JADX INFO: renamed from: m */
    public abstract int mo1177m();

    /* JADX INFO: renamed from: n */
    public abstract long mo1178n();

    /* JADX INFO: renamed from: o */
    public abstract int mo1179o();

    /* JADX INFO: renamed from: p */
    public abstract long mo1180p();

    /* JADX INFO: renamed from: q */
    public abstract int mo1181q();

    /* JADX INFO: renamed from: r */
    public abstract long mo1182r();

    /* JADX INFO: renamed from: s */
    public abstract String mo1183s();

    /* JADX INFO: renamed from: t */
    public abstract String mo1184t();

    public String toString() {
        switch (this.f1419a) {
            case 2:
                return String.format("%s(0x%04x)", (String) this.f1421c, Integer.valueOf(this.f1420b));
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract int mo1185u();

    /* JADX INFO: renamed from: v */
    public abstract int mo1186v();

    /* JADX INFO: renamed from: w */
    public abstract long mo1187w();

    /* JADX INFO: renamed from: x */
    public abstract boolean mo1188x(int i);

    /* JADX INFO: renamed from: y */
    public void m1189y() throws g81 {
        boolean zMo1188x;
        do {
            int iMo1185u = mo1185u();
            if (iMo1185u == 0) {
                return;
            }
            int i = this.f1420b;
            if (i >= 100) {
                throw new g81("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f1420b = i + 1;
            zMo1188x = mo1188x(iMo1185u);
            this.f1420b--;
        } while (zMo1188x);
    }

    /* JADX INFO: renamed from: z */
    public abstract int mo278z();

    public /* synthetic */ AbstractC0081bs(String str, int i) {
        this.f1421c = str;
        this.f1420b = i;
    }

    public /* synthetic */ AbstractC0081bs() {
    }
}

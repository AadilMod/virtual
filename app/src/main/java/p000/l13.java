package p000;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l13 {

    /* JADX INFO: renamed from: a */
    public DataInputStream f7023a;

    /* JADX INFO: renamed from: b */
    public j13 f7024b;

    /* JADX INFO: renamed from: c */
    public sy2 f7025c;

    /* JADX INFO: renamed from: d */
    public byte[] f7026d;

    /* JADX INFO: renamed from: e */
    public zl1 f7027e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f7028f;

    /* JADX INFO: renamed from: b */
    public static long m4946b(byte[] bArr) {
        return (((long) bArr[2]) << 56) + (((long) (bArr[3] & 255)) << 48) + (((long) (bArr[4] & 255)) << 40) + (((long) (bArr[5] & 255)) << 32) + (((long) (bArr[6] & 255)) << 24) + ((long) ((bArr[7] & 255) << 16)) + ((long) ((bArr[8] & 255) << 8)) + ((long) (bArr[9] & 255));
    }

    /* JADX INFO: renamed from: a */
    public final void m4947a(boolean z, byte b, byte[] bArr) {
        zl1 zl1Var;
        if (b == 9) {
            if (!z) {
                throw new k13("PING must not fragment across frames");
            }
            if (bArr.length > 125) {
                throw new k13("PING frame too long");
            }
            j13 j13Var = this.f7024b;
            synchronized (j13Var) {
                j13Var.m4337e((byte) 10, bArr);
            }
            return;
        }
        zl1 zl1Var2 = this.f7027e;
        if (zl1Var2 != null && b != 0) {
            throw new k13("Failed to continue outstanding frame");
        }
        if (zl1Var2 == null && b == 0) {
            throw new k13("Received continuing frame, but there's nothing to continue");
        }
        if (zl1Var2 == null) {
            if (b == 2) {
                yl1 yl1Var = new yl1();
                yl1Var.f15022b = 0;
                yl1Var.f15021a = new ArrayList();
                zl1Var = yl1Var;
            } else {
                am1 am1Var = new am1();
                am1Var.f332a = new StringBuilder();
                zl1Var = am1Var;
            }
            this.f7027e = zl1Var;
        }
        if (!this.f7027e.mo287a(bArr)) {
            throw new k13("Failed to decode frame");
        }
        if (z) {
            mg3 mg3VarMo288b = this.f7027e.mo288b();
            this.f7027e = null;
            sy2 sy2Var = this.f7025c;
            sy2Var.getClass();
            String str = mg3VarMo288b.f7790b;
            p13 p13Var = (p13) sy2Var.f12165c;
            if (p13Var.f10083j.m7184K()) {
                p13Var.f10083j.m7205p(li2.m5067h("ws message: ", str), null, new Object[0]);
            }
            p13Var.f10082i.execute(new io1(12, sy2Var, str));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4948c() {
        long jM4946b;
        this.f7025c = this.f7024b.f5941c;
        while (!this.f7028f) {
            try {
                this.f7023a.readFully(this.f7026d, 0, 1);
                byte[] bArr = this.f7026d;
                byte b = bArr[0];
                boolean z = (b & 128) != 0;
                if ((b & 112) != 0) {
                    throw new k13("Invalid frame received");
                }
                byte b2 = (byte) (b & 15);
                this.f7023a.readFully(bArr, 1, 1);
                byte[] bArr2 = this.f7026d;
                byte b3 = bArr2[1];
                if (b3 < 126) {
                    jM4946b = b3;
                } else if (b3 == 126) {
                    this.f7023a.readFully(bArr2, 2, 2);
                    byte[] bArr3 = this.f7026d;
                    jM4946b = (((long) (bArr3[2] & 255)) << 8) | ((long) (bArr3[3] & 255));
                } else if (b3 == 127) {
                    this.f7023a.readFully(bArr2, 2, 8);
                    jM4946b = m4946b(this.f7026d);
                } else {
                    jM4946b = 0;
                }
                int i = (int) jM4946b;
                byte[] bArr4 = new byte[i];
                this.f7023a.readFully(bArr4, 0, i);
                if (b2 == 8) {
                    this.f7024b.m4334b();
                } else if (b2 != 10) {
                    if (b2 != 1 && b2 != 2 && b2 != 9 && b2 != 0) {
                        throw new k13("Unsupported opcode: " + ((int) b2));
                    }
                    m4947a(z, b2, bArr4);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException e) {
                k13 k13Var = new k13("IO Error", e);
                this.f7028f = true;
                j13 j13Var = this.f7024b;
                j13Var.f5941c.m7387m(k13Var);
                if (j13Var.f5939a == 3) {
                    j13Var.m4333a();
                }
                j13Var.m4334b();
            } catch (k13 e2) {
                this.f7028f = true;
                j13 j13Var2 = this.f7024b;
                j13Var2.f5941c.m7387m(e2);
                if (j13Var2.f5939a == 3) {
                    j13Var2.m4333a();
                }
                j13Var2.m4334b();
            }
        }
    }
}

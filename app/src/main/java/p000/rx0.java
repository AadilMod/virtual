package p000;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class rx0 {

    /* JADX INFO: renamed from: b */
    public ByteBuffer f11710b;

    /* JADX INFO: renamed from: c */
    public qx0 f11711c;

    /* JADX INFO: renamed from: a */
    public final byte[] f11709a = new byte[256];

    /* JADX INFO: renamed from: d */
    public int f11712d = 0;

    /* JADX INFO: renamed from: a */
    public final boolean m7098a() {
        return this.f11711c.f11259b != 0;
    }

    /* JADX INFO: renamed from: b */
    public final qx0 m7099b() {
        byte[] bArr;
        if (this.f11710b == null) {
            C0933v1.m7860g("You must call setData() before parseHeader()");
            return null;
        }
        if (m7098a()) {
            return this.f11711c;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m7100c());
        }
        boolean zStartsWith = sb.toString().startsWith("GIF");
        qx0 qx0Var = this.f11711c;
        if (zStartsWith) {
            qx0Var.f11263f = this.f11710b.getShort();
            this.f11711c.f11264g = this.f11710b.getShort();
            int iM7100c = m7100c();
            qx0 qx0Var2 = this.f11711c;
            qx0Var2.f11265h = (iM7100c & 128) != 0;
            qx0Var2.f11266i = (int) Math.pow(2.0d, (iM7100c & 7) + 1);
            this.f11711c.f11267j = m7100c();
            qx0 qx0Var3 = this.f11711c;
            m7100c();
            qx0Var3.getClass();
            if (this.f11711c.f11265h && !m7098a()) {
                qx0 qx0Var4 = this.f11711c;
                qx0Var4.f11258a = m7102e(qx0Var4.f11266i);
                qx0 qx0Var5 = this.f11711c;
                qx0Var5.f11268k = qx0Var5.f11258a[qx0Var5.f11267j];
            }
        } else {
            qx0Var.f11259b = 1;
        }
        if (!m7098a()) {
            boolean z = false;
            while (!z && !m7098a() && this.f11711c.f11260c <= Integer.MAX_VALUE) {
                int iM7100c2 = m7100c();
                if (iM7100c2 == 33) {
                    int iM7100c3 = m7100c();
                    if (iM7100c3 == 1) {
                        m7103f();
                    } else if (iM7100c3 == 249) {
                        this.f11711c.f11261d = new mx0();
                        m7100c();
                        int iM7100c4 = m7100c();
                        mx0 mx0Var = this.f11711c.f11261d;
                        int i2 = (iM7100c4 & 28) >> 2;
                        mx0Var.f8092g = i2;
                        if (i2 == 0) {
                            mx0Var.f8092g = 1;
                        }
                        mx0Var.f8091f = (iM7100c4 & 1) != 0;
                        short s = this.f11710b.getShort();
                        if (s < 2) {
                            s = 10;
                        }
                        mx0 mx0Var2 = this.f11711c.f11261d;
                        mx0Var2.f8094i = s * 10;
                        mx0Var2.f8093h = m7100c();
                        m7100c();
                    } else if (iM7100c3 == 254) {
                        m7103f();
                    } else if (iM7100c3 != 255) {
                        m7103f();
                    } else {
                        m7101d();
                        StringBuilder sb2 = new StringBuilder();
                        int i3 = 0;
                        while (true) {
                            bArr = this.f11709a;
                            if (i3 >= 11) {
                                break;
                            }
                            sb2.append((char) bArr[i3]);
                            i3++;
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            do {
                                m7101d();
                                if (bArr[0] == 1) {
                                    byte b = bArr[1];
                                    byte b2 = bArr[2];
                                    this.f11711c.getClass();
                                }
                                if (this.f11712d <= 0) {
                                    break;
                                }
                            } while (!m7098a());
                        } else {
                            m7103f();
                        }
                    }
                } else if (iM7100c2 == 44) {
                    qx0 qx0Var6 = this.f11711c;
                    if (qx0Var6.f11261d == null) {
                        qx0Var6.f11261d = new mx0();
                    }
                    qx0Var6.f11261d.f8086a = this.f11710b.getShort();
                    this.f11711c.f11261d.f8087b = this.f11710b.getShort();
                    this.f11711c.f11261d.f8088c = this.f11710b.getShort();
                    this.f11711c.f11261d.f8089d = this.f11710b.getShort();
                    int iM7100c5 = m7100c();
                    boolean z2 = (iM7100c5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iM7100c5 & 7) + 1);
                    mx0 mx0Var3 = this.f11711c.f11261d;
                    mx0Var3.f8090e = (iM7100c5 & 64) != 0;
                    if (z2) {
                        mx0Var3.f8096k = m7102e(iPow);
                    } else {
                        mx0Var3.f8096k = null;
                    }
                    this.f11711c.f11261d.f8095j = this.f11710b.position();
                    m7100c();
                    m7103f();
                    if (!m7098a()) {
                        qx0 qx0Var7 = this.f11711c;
                        qx0Var7.f11260c++;
                        qx0Var7.f11262e.add(qx0Var7.f11261d);
                    }
                } else if (iM7100c2 != 59) {
                    this.f11711c.f11259b = 1;
                } else {
                    z = true;
                }
            }
            qx0 qx0Var8 = this.f11711c;
            if (qx0Var8.f11260c < 0) {
                qx0Var8.f11259b = 1;
            }
        }
        return this.f11711c;
    }

    /* JADX INFO: renamed from: c */
    public final int m7100c() {
        try {
            return this.f11710b.get() & 255;
        } catch (Exception unused) {
            this.f11711c.f11259b = 1;
            return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7101d() {
        int iM7100c = m7100c();
        this.f11712d = iM7100c;
        if (iM7100c <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            try {
                int i2 = this.f11712d;
                if (i >= i2) {
                    return;
                }
                int i3 = i2 - i;
                this.f11710b.get(this.f11709a, i, i3);
                i += i3;
            } catch (Exception unused) {
                Log.isLoggable("GifHeaderParser", 3);
                this.f11711c.f11259b = 1;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final int[] m7102e(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f11710b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & 255;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & 255;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i6 << 8) | (i4 << 16) | (-16777216) | (bArr[i5] & 255);
                i2 = i7;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            Log.isLoggable("GifHeaderParser", 3);
            this.f11711c.f11259b = 1;
            return iArr;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7103f() {
        int iM7100c;
        do {
            iM7100c = m7100c();
            this.f11710b.position(Math.min(this.f11710b.position() + iM7100c, this.f11710b.limit()));
        } while (iM7100c > 0);
    }
}

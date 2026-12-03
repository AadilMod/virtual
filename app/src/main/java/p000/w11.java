package p000;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class w11 implements InterfaceC0984wf, InterfaceC0813ru, InterfaceC1076yx, en1, fo1, rl1, xb1, InterfaceC0315ek, qf0, InterfaceC1026xk, InterfaceC0959vr, InterfaceC1110zu, jx2, hc0, bj0, el0, InterfaceC1112zw, w82, k71, b82 {

    /* JADX INFO: renamed from: b */
    public static final w11 f13678b = new w11(1);

    /* JADX INFO: renamed from: c */
    public static final w11 f13679c = new w11(2);

    /* JADX INFO: renamed from: d */
    public static final w11 f13680d = new w11(3);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ w11 f13681e = new w11(4);

    /* JADX INFO: renamed from: f */
    public static final byte[] f13682f = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* JADX INFO: renamed from: m */
    public static final w11 f13683m = new w11(6);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13684a;

    public w11(te0 te0Var, at0 at0Var) {
        this.f13684a = 28;
    }

    /* JADX INFO: renamed from: A */
    public static ug0 m8119A(double d) {
        rx2 rx2Var = rx2.f11715a;
        fx2 fx2VarM3539b0 = gx2.m3539b0();
        fx2VarM3539b0.m3191i(d);
        return new ug0((gx2) fx2VarM3539b0.m3525b());
    }

    /* JADX INFO: renamed from: B */
    public static ug0 m8120B(List list) {
        list.getClass();
        return new ug0(rx2.m7129o(list));
    }

    /* JADX INFO: renamed from: C */
    public static ug0 m8121C(long j) {
        rx2 rx2Var = rx2.f11715a;
        fx2 fx2VarM3539b0 = gx2.m3539b0();
        fx2VarM3539b0.m3192j(j);
        return new ug0((gx2) fx2VarM3539b0.m3525b());
    }

    /* JADX INFO: renamed from: D */
    public static rg0 m8122D(int i, long j) {
        try {
            er2 er2VarM7113J = rx2.m7113J(i, j);
            fx2 fx2VarM3539b0 = gx2.m3539b0();
            fx2VarM3539b0.m3527d();
            gx2.m3540t((gx2) fx2VarM3539b0.f4710b, er2VarM7113J);
            return new ug0((gx2) fx2VarM3539b0.m3525b());
        } catch (IllegalArgumentException unused) {
            return sg0.f11959d;
        }
    }

    /* JADX INFO: renamed from: E */
    public static boolean m8123E(int i, C0250cs c0250cs, Object obj) throws vd3 {
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) c0250cs.f2552e;
        int i2 = c0250cs.f2549b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            c0250cs.m1863q0(0);
            ((ke3) obj).m4740c(i3 << 3, Long.valueOf(abstractC0370g1.mo3244u()));
            return true;
        }
        if (i4 == 1) {
            c0250cs.m1863q0(1);
            ((ke3) obj).m4740c((i3 << 3) | 1, Long.valueOf(abstractC0370g1.mo3243s()));
            return true;
        }
        if (i4 == 2) {
            c0250cs.m1863q0(2);
            ((ke3) obj).m4740c((i3 << 3) | 2, abstractC0370g1.mo3248y());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                xv2.m8666i("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i4 != 5) {
                xv2.m8658a();
                return false;
            }
            c0250cs.m1863q0(5);
            ((ke3) obj).m4740c(5 | (i3 << 3), Integer.valueOf(abstractC0370g1.mo3236l()));
            return true;
        }
        ke3 ke3VarM4738b = ke3.m4738b();
        int i5 = i3 << 3;
        int i6 = i + 1;
        if (i6 >= 100) {
            xv2.m8666i("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (c0250cs.m1865r0() != Integer.MAX_VALUE && m8123E(i6, c0250cs, ke3VarM4738b)) {
        }
        if ((i5 | 4) != c0250cs.f2549b) {
            xv2.m8666i("Protocol message end-group tag did not match expected tag.");
            return false;
        }
        if (ke3VarM4738b.f6758e) {
            ke3VarM4738b.f6758e = false;
        }
        ((ke3) obj).m4740c(i5 | 3, ke3VarM4738b);
        return true;
    }

    /* JADX INFO: renamed from: F */
    public static final ke3 m8124F(Object obj) {
        qd3 qd3Var = (qd3) obj;
        ke3 ke3Var = qd3Var.zzc;
        if (ke3Var != ke3.f6753f) {
            return ke3Var;
        }
        ke3 ke3VarM4738b = ke3.m4738b();
        qd3Var.zzc = ke3VarM4738b;
        return ke3VarM4738b;
    }

    /* JADX INFO: renamed from: z */
    public static ug0 m8125z(boolean z) {
        return z ? rg0.f11501a : rg0.f11502b;
    }

    @Override // p000.InterfaceC0315ek
    /* JADX INFO: renamed from: a */
    public Class mo2742a() {
        switch (this.f13684a) {
            case 10:
                return ByteBuffer.class;
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // p000.el0, p000.ng2
    /* JADX INFO: renamed from: b */
    public void mo2754b(Object obj) throws IOException {
        ((ParcelFileDescriptor) obj).close();
    }

    @Override // p000.InterfaceC1026xk
    /* JADX INFO: renamed from: c */
    public byte[] mo164c(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // p000.en1
    /* JADX INFO: renamed from: d */
    public byte[] mo2254d(Object obj) {
        switch (this.f13684a) {
            case 5:
                byte[] bytes = ((String) obj).getBytes(StandardCharsets.UTF_8);
                int i = 0;
                while (i < bytes.length) {
                    byte b = bytes[i];
                    if (b < 32 || b >= 126 || b == 37) {
                        byte[] bArr = new byte[((bytes.length - i) * 3) + i];
                        if (i != 0) {
                            System.arraycopy(bytes, 0, bArr, 0, i);
                        }
                        int i2 = i;
                        while (i < bytes.length) {
                            byte b2 = bytes[i];
                            if (b2 < 32 || b2 >= 126 || b2 == 37) {
                                bArr[i2] = 37;
                                byte[] bArr2 = f13682f;
                                bArr[i2 + 1] = bArr2[(b2 >> 4) & 15];
                                bArr[i2 + 2] = bArr2[b2 & 15];
                                i2 += 3;
                            } else {
                                bArr[i2] = b2;
                                i2++;
                            }
                            i++;
                        }
                        return Arrays.copyOf(bArr, i2);
                    }
                    i++;
                }
                return bytes;
            default:
                return (byte[]) obj;
        }
    }

    @Override // p000.qf0
    /* JADX INFO: renamed from: g */
    public boolean mo1331g(Object obj, File file, xu1 xu1Var) throws Throwable {
        try {
            AbstractC0646nk.m5640e((ByteBuffer) obj, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }

    @Override // p000.InterfaceC0959vr
    /* JADX INFO: renamed from: k */
    public OutputStream mo6546k(dm1 dm1Var) {
        return new GZIPOutputStream(dm1Var);
    }

    @Override // p000.en1
    /* JADX INFO: renamed from: l */
    public Object mo2259l(byte[] bArr) {
        switch (this.f13684a) {
            case 5:
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    if (b < 32 || b >= 126 || (b == 37 && i + 2 < bArr.length)) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
                        int i2 = 0;
                        while (i2 < bArr.length) {
                            if (bArr[i2] == 37 && i2 + 2 < bArr.length) {
                                try {
                                    byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i2 + 1, 2, StandardCharsets.US_ASCII), 16));
                                    i2 += 3;
                                } catch (NumberFormatException unused) {
                                    byteBufferAllocate.put(bArr[i2]);
                                    i2++;
                                }
                            }
                            byteBufferAllocate.put(bArr[i2]);
                            i2++;
                        }
                        return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), StandardCharsets.UTF_8);
                    }
                }
                return new String(bArr, 0);
            default:
                return bArr;
        }
    }

    @Override // p000.w82
    /* JADX INFO: renamed from: m */
    public j82 mo3393m(j82 j82Var, xu1 xu1Var) {
        return new C0937v5(AbstractC0646nk.m5639d(((px0) ((jx0) j82Var.get()).f6438a.f15251b).f10541a.f7292d.asReadOnlyBuffer()));
    }

    @Override // p000.InterfaceC0315ek
    /* JADX INFO: renamed from: n */
    public Object mo2743n(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    @Override // p000.InterfaceC0959vr
    /* JADX INFO: renamed from: o */
    public String mo6549o() {
        return "gzip";
    }

    @Override // p000.xb1
    /* JADX INFO: renamed from: p */
    public void mo2643p(fc1 fc1Var) {
        fc1Var.mo3036j();
    }

    @Override // p000.InterfaceC0813ru
    /* JADX INFO: renamed from: q */
    public Object mo167q(C0865t7 c0865t7) {
        Object objMo5693g = c0865t7.mo5693g(new d22(xt2.class, Executor.class));
        objMo5693g.getClass();
        return ye3.m8841i((Executor) objMo5693g);
    }

    @Override // p000.InterfaceC0047av
    /* JADX INFO: renamed from: r */
    public int mo168r(AbstractC0969w0 abstractC0969w0, int i, Object obj, int i2) {
        abstractC0969w0.mo734z((byte[]) obj, i2, i);
        return i2 + i;
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return gu2.f4695b;
    }

    @Override // p000.el0
    /* JADX INFO: renamed from: t */
    public Object mo2755t(File file) {
        return ParcelFileDescriptor.open(file, 268435456);
    }

    public String toString() {
        switch (this.f13684a) {
            case 23:
                return "EmptyConsumer";
            default:
                return super.toString();
        }
    }

    @Override // p000.jx2
    /* JADX INFO: renamed from: u */
    public void mo4612u(u30 u30Var) {
        u30Var.getClass();
    }

    @Override // p000.rl1
    /* JADX INFO: renamed from: v */
    public boolean mo3094v(el1 el1Var) {
        return false;
    }

    @Override // p000.jx2
    /* JADX INFO: renamed from: w */
    public void mo4613w(t20 t20Var) {
        b40 b40Var = b40.INSTANCE;
        b40.connected = mb1.m5298b(t20Var.m7409c(Boolean.TYPE), Boolean.TRUE);
        b40 b40Var2 = b40.INSTANCE;
        b40Var2.getClass();
        if (b40.m899g()) {
            b40.m895c(b40Var2);
        }
    }

    @Override // p000.InterfaceC0959vr
    /* JADX INFO: renamed from: x */
    public InputStream mo6552x(h42 h42Var) {
        return new GZIPInputStream(h42Var);
    }

    public /* synthetic */ w11(int i) {
        this.f13684a = i;
    }

    @Override // p000.hc0
    /* JADX INFO: renamed from: y */
    public void mo2852y() {
    }

    @Override // p000.InterfaceC1112zw
    public void accept(Object obj) {
    }

    @Override // p000.xb1
    /* JADX INFO: renamed from: e */
    public void mo2642e(fc1 fc1Var) {
    }

    @Override // p000.bj0
    /* JADX INFO: renamed from: h */
    public void mo1066h(Object obj) {
    }

    @Override // p000.rl1
    /* JADX INFO: renamed from: f */
    public void mo3093f(el1 el1Var, boolean z) {
    }

    @Override // p000.hc0
    /* JADX INFO: renamed from: i */
    public void mo2836i(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap) {
    }
}

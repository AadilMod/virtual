package p000;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class fm1 implements ot0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0744q f4036a;

    /* JADX INFO: renamed from: c */
    public du1 f4038c;

    /* JADX INFO: renamed from: d */
    public int f4039d;

    /* JADX INFO: renamed from: h */
    public final eh1 f4043h;

    /* JADX INFO: renamed from: i */
    public final yj2 f4044i;

    /* JADX INFO: renamed from: j */
    public boolean f4045j;

    /* JADX INFO: renamed from: k */
    public int f4046k;

    /* JADX INFO: renamed from: m */
    public long f4048m;

    /* JADX INFO: renamed from: b */
    public int f4037b = -1;

    /* JADX INFO: renamed from: e */
    public InterfaceC0959vr f4040e = po2.f10419b;

    /* JADX INFO: renamed from: f */
    public final em1 f4041f = new em1(this);

    /* JADX INFO: renamed from: g */
    public final ByteBuffer f4042g = ByteBuffer.allocate(5);

    /* JADX INFO: renamed from: l */
    public int f4047l = -1;

    public fm1(AbstractC0744q abstractC0744q, eh1 eh1Var, yj2 yj2Var) {
        this.f4036a = abstractC0744q;
        this.f4043h = eh1Var;
        this.f4044i = yj2Var;
    }

    /* JADX INFO: renamed from: g */
    public static int m3096g(n02 n02Var, OutputStream outputStream) throws IOException {
        kw0 kw0Var = n02Var.f8119a;
        if (kw0Var != null) {
            int iMo4884c = kw0Var.mo4884c(null);
            kw0 kw0Var2 = n02Var.f8119a;
            kw0Var2.getClass();
            int iMo4884c2 = kw0Var2.mo4884c(null);
            if (iMo4884c2 > 4096) {
                iMo4884c2 = 4096;
            }
            C0360fs c0360fs = new C0360fs(outputStream, iMo4884c2);
            kw0Var2.mo4885e(c0360fs);
            if (c0360fs.f4188d > 0) {
                c0360fs.m3144o0();
            }
            n02Var.f8119a = null;
            return iMo4884c;
        }
        ByteArrayInputStream byteArrayInputStream = n02Var.f8121c;
        if (byteArrayInputStream == null) {
            return 0;
        }
        qi0 qi0Var = p02.f10050a;
        wx0.m8388l(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int i = byteArrayInputStream.read(bArr);
            if (i == -1) {
                int i2 = (int) j;
                n02Var.f8121c = null;
                return i2;
            }
            outputStream.write(bArr, 0, i);
            j += (long) i;
        }
    }

    @Override // p000.ot0
    /* JADX INFO: renamed from: a */
    public final ot0 mo3097a(InterfaceC0959vr interfaceC0959vr) {
        this.f4040e = interfaceC0959vr;
        return this;
    }

    @Override // p000.ot0
    /* JADX INFO: renamed from: b */
    public final void mo3098b(n02 n02Var) {
        if (this.f4045j) {
            C0933v1.m7860g("Framer already closed");
            return;
        }
        this.f4046k++;
        int i = this.f4047l + 1;
        this.f4047l = i;
        this.f4048m = 0L;
        yj2 yj2Var = this.f4044i;
        ay0[] ay0VarArr = yj2Var.f15005a;
        ay0[] ay0VarArr2 = yj2Var.f15005a;
        int i2 = 0;
        for (ay0 ay0Var : ay0VarArr) {
            ay0Var.mo765H(i);
        }
        boolean z = this.f4040e != po2.f10419b;
        try {
            int iAvailable = n02Var.available();
            int iM3103h = (iAvailable == 0 || !z) ? m3103h(n02Var, iAvailable) : m3101e(n02Var);
            if (iAvailable != -1 && iM3103h != iAvailable) {
                throw ak2.f308m.m242h(li2.m5065f("Message length inaccurate ", iM3103h, iAvailable, " != ")).m238a();
            }
            long j = iM3103h;
            for (ay0 ay0Var2 : ay0VarArr2) {
                ay0Var2.mo767J(j);
            }
            long j2 = this.f4048m;
            for (ay0 ay0Var3 : ay0VarArr2) {
                ay0Var3.mo768K(j2);
            }
            int i3 = this.f4047l;
            long j3 = this.f4048m;
            ay0[] ay0VarArr3 = yj2Var.f15005a;
            int length = ay0VarArr3.length;
            while (i2 < length) {
                long j4 = j3;
                long j5 = j;
                ay0VarArr3[i2].mo766I(i3, j4, j5);
                i2++;
                j = j5;
                j3 = j4;
            }
        } catch (fk2 e) {
            throw e;
        } catch (IOException e2) {
            throw ak2.f308m.m242h("Failed to frame message").m241g(e2).m238a();
        } catch (RuntimeException e3) {
            throw ak2.f308m.m242h("Failed to frame message").m241g(e3).m238a();
        }
    }

    @Override // p000.ot0
    /* JADX INFO: renamed from: c */
    public final void mo3099c(int i) {
        wx0.m8393q("max size already set", this.f4037b == -1);
        this.f4037b = i;
    }

    @Override // p000.ot0
    public final void close() {
        if (this.f4045j) {
            return;
        }
        this.f4045j = true;
        du1 du1Var = this.f4038c;
        if (du1Var != null && du1Var.f3185c == 0) {
            this.f4038c = null;
        }
        du1 du1Var2 = this.f4038c;
        this.f4038c = null;
        this.f4036a.m6616n(du1Var2, true, true, this.f4046k);
        this.f4046k = 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m3100d(dm1 dm1Var, boolean z) {
        ArrayList arrayList = dm1Var.f3042a;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            i += ((du1) obj).f3185c;
        }
        int i3 = this.f4037b;
        if (i3 >= 0 && i > i3) {
            ak2 ak2Var = ak2.f306k;
            Locale locale = Locale.US;
            throw ak2Var.m242h("message too large " + i + " > " + i3).m238a();
        }
        ByteBuffer byteBuffer = this.f4042g;
        byteBuffer.clear();
        byteBuffer.put(z ? (byte) 1 : (byte) 0).putInt(i);
        this.f4043h.getClass();
        du1 du1VarM2720a = eh1.m2720a(5);
        du1VarM2720a.m2395a(byteBuffer.array(), 0, byteBuffer.position());
        if (i == 0) {
            this.f4038c = du1VarM2720a;
            return;
        }
        int i4 = this.f4046k - 1;
        AbstractC0744q abstractC0744q = this.f4036a;
        abstractC0744q.m6616n(du1VarM2720a, false, false, i4);
        this.f4046k = 1;
        for (int i5 = 0; i5 < arrayList.size() - 1; i5++) {
            abstractC0744q.m6616n((du1) arrayList.get(i5), false, false, 0);
        }
        this.f4038c = (du1) arrayList.get(arrayList.size() - 1);
        this.f4048m = i;
    }

    /* JADX INFO: renamed from: e */
    public final int m3101e(n02 n02Var) throws IOException {
        dm1 dm1Var = new dm1(this);
        OutputStream outputStreamMo6546k = this.f4040e.mo6546k(dm1Var);
        try {
            int iM3096g = m3096g(n02Var, outputStreamMo6546k);
            outputStreamMo6546k.close();
            int i = this.f4037b;
            if (i < 0 || iM3096g <= i) {
                m3100d(dm1Var, true);
                return iM3096g;
            }
            ak2 ak2Var = ak2.f306k;
            Locale locale = Locale.US;
            throw ak2Var.m242h("message too large " + iM3096g + " > " + i).m238a();
        } catch (Throwable th) {
            outputStreamMo6546k.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3102f(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            du1 du1Var = this.f4038c;
            if (du1Var != null && du1Var.f3184b == 0) {
                this.f4038c = null;
                this.f4036a.m6616n(du1Var, false, false, this.f4046k);
                this.f4046k = 0;
            }
            if (this.f4038c == null) {
                wx0.m8393q("knownLengthPendingAllocation reached 0", this.f4039d > 0);
                int i3 = this.f4039d;
                this.f4043h.getClass();
                du1 du1VarM2720a = eh1.m2720a(i3);
                this.f4038c = du1VarM2720a;
                int i4 = this.f4039d;
                this.f4039d = i4 - Math.min(i4, du1VarM2720a.f3184b);
            }
            int iMin = Math.min(i2, this.f4038c.f3184b);
            this.f4038c.m2395a(bArr, i, iMin);
            i += iMin;
            i2 -= iMin;
        }
    }

    @Override // p000.ot0
    public final void flush() {
        du1 du1Var = this.f4038c;
        if (du1Var == null || du1Var.f3185c <= 0) {
            return;
        }
        this.f4038c = null;
        this.f4036a.m6616n(du1Var, false, true, this.f4046k);
        this.f4046k = 0;
    }

    /* JADX INFO: renamed from: h */
    public final int m3103h(n02 n02Var, int i) throws IOException {
        if (i == -1) {
            dm1 dm1Var = new dm1(this);
            int iM3096g = m3096g(n02Var, dm1Var);
            m3100d(dm1Var, false);
            return iM3096g;
        }
        this.f4048m = i;
        int i2 = this.f4037b;
        if (i2 < 0 || i <= i2) {
            ByteBuffer byteBuffer = this.f4042g;
            byteBuffer.clear();
            byteBuffer.put((byte) 0).putInt(i);
            this.f4039d = i + 5;
            m3102f(byteBuffer.array(), 0, byteBuffer.position());
            return m3096g(n02Var, this.f4041f);
        }
        ak2 ak2Var = ak2.f306k;
        Locale locale = Locale.US;
        throw ak2Var.m242h("message too large " + i + " > " + i2).m238a();
    }

    @Override // p000.ot0
    public final boolean isClosed() {
        return this.f4045j;
    }
}

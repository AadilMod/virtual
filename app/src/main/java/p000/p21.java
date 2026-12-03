package p000;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p21 {

    /* JADX INFO: renamed from: b */
    public final m42 f10085b;

    /* JADX INFO: renamed from: a */
    public final ArrayList f10084a = new ArrayList();

    /* JADX INFO: renamed from: e */
    public o11[] f10088e = new o11[8];

    /* JADX INFO: renamed from: f */
    public int f10089f = 7;

    /* JADX INFO: renamed from: g */
    public int f10090g = 0;

    /* JADX INFO: renamed from: h */
    public int f10091h = 0;

    /* JADX INFO: renamed from: c */
    public int f10086c = 4096;

    /* JADX INFO: renamed from: d */
    public int f10087d = 4096;

    public p21(s21 s21Var) {
        this.f10085b = new m42(s21Var);
    }

    /* JADX INFO: renamed from: a */
    public final int m6387a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.f10088e.length;
            while (true) {
                length--;
                i2 = this.f10089f;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = this.f10088e[length].f8815c;
                i -= i4;
                this.f10091h -= i4;
                this.f10090g--;
                i3++;
            }
            o11[] o11VarArr = this.f10088e;
            System.arraycopy(o11VarArr, i2 + 1, o11VarArr, i2 + 1 + i3, this.f10090g);
            this.f10089f += i3;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public final C0110cl m6388b(int i) throws IOException {
        if (i >= 0) {
            o11[] o11VarArr = r21.f11334b;
            if (i <= o11VarArr.length - 1) {
                return o11VarArr[i].f8813a;
            }
        }
        int length = this.f10089f + 1 + (i - r21.f11334b.length);
        if (length >= 0) {
            o11[] o11VarArr2 = this.f10088e;
            if (length < o11VarArr2.length) {
                return o11VarArr2[length].f8813a;
            }
        }
        qm0.m6798i(i + 1, "Header index too large ");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m6389c(o11 o11Var) {
        this.f10084a.add(o11Var);
        int i = o11Var.f8815c;
        int i2 = this.f10087d;
        if (i > i2) {
            Arrays.fill(this.f10088e, (Object) null);
            this.f10089f = this.f10088e.length - 1;
            this.f10090g = 0;
            this.f10091h = 0;
            return;
        }
        m6387a((this.f10091h + i) - i2);
        int i3 = this.f10090g + 1;
        o11[] o11VarArr = this.f10088e;
        if (i3 > o11VarArr.length) {
            o11[] o11VarArr2 = new o11[o11VarArr.length * 2];
            System.arraycopy(o11VarArr, 0, o11VarArr2, o11VarArr.length, o11VarArr.length);
            this.f10089f = this.f10088e.length - 1;
            this.f10088e = o11VarArr2;
        }
        int i4 = this.f10089f;
        this.f10089f = i4 - 1;
        this.f10088e[i4] = o11Var;
        this.f10090g++;
        this.f10091h += i;
    }

    /* JADX INFO: renamed from: d */
    public final C0110cl m6390d() {
        m42 m42Var = this.f10085b;
        byte b = m42Var.readByte();
        int i = b & 255;
        boolean z = (b & 128) == 128;
        int iM6391e = m6391e(i, 127);
        if (!z) {
            return m42Var.mo5217e(iM6391e);
        }
        h31 h31Var = h31.f4817d;
        byte[] bArrMo5223k = m42Var.mo5223k(iM6391e);
        h31Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C0609mk c0609mk = h31Var.f4818a;
        C0609mk c0609mk2 = c0609mk;
        int i2 = 0;
        int i3 = 0;
        for (byte b2 : bArrMo5223k) {
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                c0609mk2 = ((C0609mk[]) c0609mk2.f7887c)[(i2 >>> (i3 - 8)) & 255];
                if (((C0609mk[]) c0609mk2.f7887c) == null) {
                    byteArrayOutputStream.write(c0609mk2.f7885a);
                    i3 -= c0609mk2.f7886b;
                    c0609mk2 = c0609mk;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            C0609mk c0609mk3 = ((C0609mk[]) c0609mk2.f7887c)[(i2 << (8 - i3)) & 255];
            C0609mk[] c0609mkArr = (C0609mk[]) c0609mk3.f7887c;
            int i4 = c0609mk3.f7886b;
            if (c0609mkArr != null || i4 > i3) {
                break;
            }
            byteArrayOutputStream.write(c0609mk3.f7885a);
            i3 -= i4;
            c0609mk2 = c0609mk;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C0110cl c0110cl = C0110cl.f1730d;
        return po2.m6536H(byteArray);
    }

    /* JADX INFO: renamed from: e */
    public final int m6391e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        do {
            byte b = this.f10085b.readByte();
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & 127) << i4;
            i4 += 7;
        } while (i4 < 28);
        qm0.m6795e("Varint overflowed");
        return 0;
    }
}

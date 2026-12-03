package p000;

import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class pn1 implements InterfaceC0642ng, e63 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10392a = 1;

    /* JADX INFO: renamed from: b */
    public boolean f10393b;

    /* JADX INFO: renamed from: c */
    public final Object f10394c;

    /* JADX INFO: renamed from: d */
    public final Object f10395d;

    /* JADX INFO: renamed from: e */
    public Object f10396e;

    /* JADX INFO: renamed from: f */
    public Object f10397f;

    /* JADX INFO: renamed from: m */
    public final Object f10398m;

    public pn1(on1 on1Var, String str, o02 o02Var, o02 o02Var2, boolean z) {
        new AtomicReferenceArray(2);
        wx0.m8388l(on1Var, "type");
        this.f10394c = on1Var;
        wx0.m8388l(str, "fullMethodName");
        this.f10395d = str;
        int iLastIndexOf = str.lastIndexOf(47);
        this.f10396e = iLastIndexOf == -1 ? null : str.substring(0, iLastIndexOf);
        wx0.m8388l(o02Var, "requestMarshaller");
        this.f10397f = o02Var;
        wx0.m8388l(o02Var2, "responseMarshaller");
        this.f10398m = o02Var2;
        this.f10393b = z;
    }

    /* JADX INFO: renamed from: a */
    public static String m6512a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        wx0.m8388l(str, "fullServiceName");
        sb.append(str);
        sb.append("/");
        wx0.m8388l(str2, "methodName");
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public AbstractC0783r0 m6513b(InputStream inputStream) {
        AbstractC0044as abstractC0044asM615m;
        byte[] bArr;
        o02 o02Var = (o02) this.f10398m;
        if (!(inputStream instanceof n02)) {
            o02Var.getClass();
        } else if (((n02) inputStream).f8120b == o02Var.f8804a) {
            try {
                kw0 kw0Var = ((n02) inputStream).f8119a;
                if (kw0Var != null) {
                    return kw0Var;
                }
                throw new IllegalStateException("message not available");
            } catch (IllegalStateException unused) {
            }
        }
        try {
            if (inputStream instanceof sa1) {
                int iAvailable = inputStream.available();
                if (iAvailable <= 0 || iAvailable > 4194304) {
                    if (iAvailable == 0) {
                        return o02Var.f8805b;
                    }
                    abstractC0044asM615m = null;
                } else {
                    ThreadLocal threadLocal = o02.f8803d;
                    Reference reference = (Reference) threadLocal.get();
                    if (reference == null || (bArr = (byte[]) reference.get()) == null || bArr.length < iAvailable) {
                        bArr = new byte[iAvailable];
                        threadLocal.set(new WeakReference(bArr));
                    }
                    int i = iAvailable;
                    while (i > 0) {
                        int i2 = inputStream.read(bArr, iAvailable - i, i);
                        if (i2 == -1) {
                            break;
                        }
                        i -= i2;
                    }
                    if (i != 0) {
                        throw new RuntimeException("size inaccurate: " + iAvailable + " != " + (iAvailable - i));
                    }
                    abstractC0044asM615m = AbstractC0044as.m614l(bArr, 0, iAvailable, false);
                }
            } else {
                abstractC0044asM615m = null;
            }
            if (abstractC0044asM615m == null) {
                abstractC0044asM615m = AbstractC0044as.m615m(inputStream);
            }
            int i3 = o02Var.f8806c;
            if (i3 >= 0) {
                if (i3 < 0) {
                    pt1.m6581o(hl0.m3740e(i3, "Recursion limit cannot be negative: "));
                    return null;
                }
                abstractC0044asM615m.f948c = i3;
            }
            try {
                kw0 kw0VarM4882p = kw0.m4882p(((iw0) o02Var.f8804a).f5842a, abstractC0044asM615m, p02.f10050a);
                iw0.m4218a(kw0VarM4882p);
                abstractC0044asM615m.mo629d(0);
                return kw0VarM4882p;
            } catch (f81 e) {
                throw ak2.f308m.m242h("Invalid protobuf byte sequence").m241g(e).m238a();
            }
        } catch (IOException e2) {
            qm0.m6797h(e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m6514c(C0926uv c0926uv) {
        v53 v53Var = (v53) ((az0) this.f10398m).f1060j.get((C0864t6) this.f10395d);
        if (v53Var != null) {
            v53Var.m7915j(c0926uv);
        }
    }

    @Override // p000.InterfaceC0642ng
    /* JADX INFO: renamed from: l */
    public void mo5621l(C0926uv c0926uv) {
        ((az0) this.f10398m).f1063m.post(new io1(14, this, c0926uv));
    }

    public String toString() {
        switch (this.f10392a) {
            case 0:
                y90 y90VarM8980u = yx0.m8980u(this);
                y90VarM8980u.m8760d((String) this.f10395d, "fullMethodName");
                y90VarM8980u.m8760d((on1) this.f10394c, "type");
                y90VarM8980u.m8762g("idempotent", false);
                y90VarM8980u.m8762g("safe", false);
                y90VarM8980u.m8762g("sampledToLocalTracing", this.f10393b);
                y90VarM8980u.m8760d((o02) this.f10397f, "requestMarshaller");
                y90VarM8980u.m8760d((o02) this.f10398m, "responseMarshaller");
                y90VarM8980u.m8760d(null, "schemaDescriptor");
                y90VarM8980u.f14795b = true;
                return y90VarM8980u.toString();
            default:
                return super.toString();
        }
    }

    public pn1(az0 az0Var, InterfaceC0558l6 interfaceC0558l6, C0864t6 c0864t6) {
        Objects.requireNonNull(az0Var);
        this.f10398m = az0Var;
        this.f10396e = null;
        this.f10397f = null;
        this.f10393b = false;
        this.f10394c = interfaceC0558l6;
        this.f10395d = c0864t6;
    }
}

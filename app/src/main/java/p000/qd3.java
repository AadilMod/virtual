package p000;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class qd3 extends bd3 {
    private static final ConcurrentMap zza = new ConcurrentHashMap();
    protected ke3 zzc;
    private int zzd;

    public qd3() {
        this.zzb = 0;
        this.zzd = -1;
        this.zzc = ke3.f6753f;
    }

    /* JADX INFO: renamed from: f */
    public static qd3 m6727f(qd3 qd3Var, byte[] bArr, md3 md3Var) throws vd3 {
        int length = bArr.length;
        if (length != 0) {
            qd3 qd3VarM6740s = qd3Var.m6740s();
            try {
                fe3 fe3VarM1030a = be3.f1256b.m1030a(qd3VarM6740s.getClass());
                C0379ga c0379ga = new C0379ga();
                md3Var.getClass();
                fe3VarM1030a.mo175a(qd3VarM6740s, bArr, 0, length, c0379ga);
                fe3VarM1030a.zzf(qd3VarM6740s);
                qd3Var = qd3VarM6740s;
            } catch (IndexOutOfBoundsException unused) {
                xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (je3 e) {
                xv2.m8666i(e.getMessage());
                return null;
            } catch (vd3 e2) {
                if (e2.f13326a) {
                    throw new vd3(e2.getMessage(), e2);
                }
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof vd3) {
                    throw ((vd3) e3.getCause());
                }
                throw new vd3(e3.getMessage(), e3);
            }
        }
        m6732n(qd3Var);
        return qd3Var;
    }

    /* JADX INFO: renamed from: g */
    public static qd3 m6728g(qd3 qd3Var, AbstractC0370g1 abstractC0370g1, md3 md3Var) {
        qd3 qd3VarM6740s = qd3Var.m6740s();
        try {
            fe3 fe3VarM1030a = be3.f1256b.m1030a(qd3VarM6740s.getClass());
            C0250cs c0250cs = (C0250cs) abstractC0370g1.f4326c;
            if (c0250cs == null) {
                c0250cs = new C0250cs(abstractC0370g1);
            }
            fe3VarM1030a.mo176b(qd3VarM6740s, c0250cs, md3Var);
            fe3VarM1030a.zzf(qd3VarM6740s);
            return qd3VarM6740s;
        } catch (IOException e) {
            if (e.getCause() instanceof vd3) {
                throw ((vd3) e.getCause());
            }
            throw new vd3(e.getMessage(), e);
        } catch (je3 e2) {
            xv2.m8666i(e2.getMessage());
            return null;
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof vd3) {
                throw ((vd3) e3.getCause());
            }
            throw e3;
        } catch (vd3 e4) {
            if (e4.f13326a) {
                throw new vd3(e4.getMessage(), e4);
            }
            throw e4;
        }
    }

    /* JADX INFO: renamed from: h */
    public static pd3 m6729h(Class cls) {
        ConcurrentMap concurrentMap = zza;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            m6734r(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            C0933v1.m7860g("Default instance cannot be null.");
            return null;
        }
        if (obj instanceof pd3) {
            return (pd3) obj;
        }
        pd3 pd3Var = new pd3((qd3) obj);
        return concurrentMap.replace(cls, obj, pd3Var) ? pd3Var : (pd3) concurrentMap.get(cls);
    }

    /* JADX INFO: renamed from: i */
    public static Object m6730i(Method method, qd3 qd3Var, Object... objArr) {
        try {
            return method.invoke(qd3Var, objArr);
        } catch (IllegalAccessException e) {
            C0933v1.m7863j("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            C0933v1.m7863j("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m6731k(Class cls, qd3 qd3Var) {
        qd3Var.m6736j();
        zza.put(cls, qd3Var);
    }

    /* JADX INFO: renamed from: n */
    public static void m6732n(qd3 qd3Var) {
        if (qd3Var == null || m6733o(qd3Var, true)) {
            return;
        }
        xv2.m8666i(new je3().getMessage());
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m6733o(qd3 qd3Var, boolean z) {
        Object objMo136p = qd3Var.mo136p(1);
        if (objMo136p != null) {
            if (objMo136p instanceof Byte) {
                byte bByteValue = ((Byte) objMo136p).byteValue();
                if (bByteValue != 1) {
                    if (bByteValue == 0) {
                        return false;
                    }
                }
            }
            boolean zZzl = be3.f1256b.m1030a(qd3Var.getClass()).zzl(qd3Var);
            if (z) {
                qd3Var.mo136p(2);
            }
            return zZzl;
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public static qd3 m6734r(Class cls) {
        ConcurrentMap concurrentMap = zza;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                obj = concurrentMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (obj == null) {
            obj = (qd3) ((qd3) pe3.m6458c(cls)).mo136p(6);
            if (obj == null) {
                throw new IllegalStateException();
            }
            concurrentMap.put(cls, obj);
        }
        return obj instanceof qd3 ? (qd3) obj : ((pd3) obj).f10285a;
    }

    /* JADX INFO: renamed from: t */
    public static qd3 m6735t(qd3 qd3Var, hd3 hd3Var, md3 md3Var) {
        id3 id3VarMo2676t = hd3Var.mo2676t();
        qd3 qd3VarM6728g = m6728g(qd3Var, id3VarMo2676t, md3Var);
        id3VarMo2676t.mo3226B();
        m6732n(qd3VarM6728g);
        return qd3VarM6728g;
    }

    @Override // p000.bd3
    /* JADX INFO: renamed from: a */
    public final void mo1019a(oe3 oe3Var) {
        fe3 fe3VarM1030a = be3.f1256b.m1030a(getClass());
        wz1 wz1Var = (wz1) oe3Var.f8967a;
        if (wz1Var == null) {
            wz1Var = new wz1(oe3Var);
        }
        fe3VarM1030a.mo179e(this, wz1Var);
    }

    @Override // p000.bd3
    /* JADX INFO: renamed from: c */
    public final int mo1021c(fe3 fe3Var) {
        int iMo180f;
        int iMo180f2;
        if (m6738m()) {
            if (fe3Var == null) {
                iMo180f2 = be3.f1256b.m1030a(getClass()).mo180f(this);
            } else {
                iMo180f2 = fe3Var.mo180f(this);
            }
            if (iMo180f2 >= 0) {
                return iMo180f2;
            }
            C0933v1.m7860g(hl0.m3740e(iMo180f2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        if (fe3Var == null) {
            iMo180f = be3.f1256b.m1030a(getClass()).mo180f(this);
        } else {
            iMo180f = fe3Var.mo180f(this);
        }
        m6737l(iMo180f);
        return iMo180f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return be3.f1256b.m1030a(getClass()).mo177c(this, (qd3) obj);
    }

    public final int hashCode() {
        if (m6738m()) {
            return be3.f1256b.m1030a(getClass()).mo178d(this);
        }
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int iMo178d = be3.f1256b.m1030a(getClass()).mo178d(this);
        this.zzb = iMo178d;
        return iMo178d;
    }

    /* JADX INFO: renamed from: j */
    public final void m6736j() {
        this.zzd &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: l */
    public final void m6737l(int i) {
        if (i >= 0) {
            this.zzd = i | (this.zzd & Integer.MIN_VALUE);
        } else {
            C0933v1.m7860g(hl0.m3740e(i, "serialized size must be non-negative, was "));
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m6738m() {
        return this.zzd < 0;
    }

    /* JADX INFO: renamed from: p */
    public abstract Object mo136p(int i);

    /* JADX INFO: renamed from: q */
    public final od3 m6739q() {
        return (od3) mo136p(5);
    }

    /* JADX INFO: renamed from: s */
    public final qd3 m6740s() {
        return (qd3) mo136p(4);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = yd3.f14914a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        yd3.m8820c(this, sb, 0);
        return sb.toString();
    }
}

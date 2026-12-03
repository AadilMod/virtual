package p000;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class kw0 extends AbstractC0783r0 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static final Map<Class<?>, kw0> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected ku2 unknownFields;

    public kw0() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ku2.f6956f;
    }

    /* JADX INFO: renamed from: f */
    public static void m4877f(kw0 kw0Var) throws f81 {
        if (kw0Var != null && !m4880k(kw0Var, true)) {
            throw new f81(new du2().getMessage());
        }
    }

    /* JADX INFO: renamed from: i */
    public static kw0 m4878i(Class cls) {
        Map<Class<?>, kw0> map = defaultInstanceMap;
        kw0 kw0Var = map.get(cls);
        if (kw0Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                kw0Var = map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (kw0Var != null) {
            return kw0Var;
        }
        kw0 kw0Var2 = (kw0) ((kw0) yu2.m8950f(cls)).mo5h(6);
        if (kw0Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, kw0Var2);
        return kw0Var2;
    }

    /* JADX INFO: renamed from: j */
    public static Object m4879j(Method method, kw0 kw0Var, Object... objArr) {
        try {
            return method.invoke(kw0Var, objArr);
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
    public static final boolean m4880k(kw0 kw0Var, boolean z) {
        byte bByteValue = ((Byte) kw0Var.mo5h(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        u02 u02Var = u02.f12596c;
        u02Var.getClass();
        boolean zMo4522c = u02Var.m7612a(kw0Var.getClass()).mo4522c(kw0Var);
        if (z) {
            kw0Var.mo5h(2);
        }
        return zMo4522c;
    }

    /* JADX INFO: renamed from: o */
    public static kw0 m4881o(kw0 kw0Var, byte[] bArr) throws f81 {
        int length = bArr.length;
        qi0 qi0VarM6773a = qi0.m6773a();
        if (length != 0) {
            kw0 kw0VarM4889n = kw0Var.m4889n();
            try {
                u02 u02Var = u02.f12596c;
                u02Var.getClass();
                nd2 nd2VarM7612a = u02Var.m7612a(kw0VarM4889n.getClass());
                C0379ga c0379ga = new C0379ga();
                qi0VarM6773a.getClass();
                nd2VarM7612a.mo4527h(kw0VarM4889n, bArr, 0, length, c0379ga);
                nd2VarM7612a.mo4521b(kw0VarM4889n);
                kw0Var = kw0VarM4889n;
            } catch (du2 e) {
                throw new f81(e.getMessage());
            } catch (f81 e2) {
                if (e2.f3823a) {
                    throw new f81(e2.getMessage(), e2);
                }
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof f81) {
                    throw ((f81) e3.getCause());
                }
                throw new f81(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                throw f81.m2998g();
            }
        }
        m4877f(kw0Var);
        return kw0Var;
    }

    /* JADX INFO: renamed from: p */
    public static kw0 m4882p(kw0 kw0Var, AbstractC0044as abstractC0044as, qi0 qi0Var) throws f81 {
        kw0 kw0VarM4889n = kw0Var.m4889n();
        try {
            u02 u02Var = u02.f12596c;
            u02Var.getClass();
            nd2 nd2VarM7612a = u02Var.m7612a(kw0VarM4889n.getClass());
            C0250cs c0250cs = (C0250cs) abstractC0044as.f949d;
            if (c0250cs == null) {
                c0250cs = new C0250cs(abstractC0044as);
            }
            nd2VarM7612a.mo4525f(kw0VarM4889n, c0250cs, qi0Var);
            nd2VarM7612a.mo4521b(kw0VarM4889n);
            return kw0VarM4889n;
        } catch (du2 e) {
            throw new f81(e.getMessage());
        } catch (f81 e2) {
            if (e2.f3823a) {
                throw new f81(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof f81) {
                throw ((f81) e3.getCause());
            }
            throw new f81(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof f81) {
                throw ((f81) e4.getCause());
            }
            throw e4;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m4883q(Class cls, kw0 kw0Var) {
        kw0Var.m4888m();
        defaultInstanceMap.put(cls, kw0Var);
    }

    @Override // p000.AbstractC0783r0
    /* JADX INFO: renamed from: c */
    public final int mo4884c(nd2 nd2Var) {
        int iMo4526g;
        int iMo4526g2;
        if (m4887l()) {
            if (nd2Var == null) {
                u02 u02Var = u02.f12596c;
                u02Var.getClass();
                iMo4526g2 = u02Var.m7612a(getClass()).mo4526g(this);
            } else {
                iMo4526g2 = nd2Var.mo4526g(this);
            }
            if (iMo4526g2 >= 0) {
                return iMo4526g2;
            }
            C0933v1.m7860g(hl0.m3740e(iMo4526g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (nd2Var == null) {
            u02 u02Var2 = u02.f12596c;
            u02Var2.getClass();
            iMo4526g = u02Var2.m7612a(getClass()).mo4526g(this);
        } else {
            iMo4526g = nd2Var.mo4526g(this);
        }
        m4890r(iMo4526g);
        return iMo4526g;
    }

    @Override // p000.AbstractC0783r0
    /* JADX INFO: renamed from: e */
    public final void mo4885e(oe3 oe3Var) {
        u02 u02Var = u02.f12596c;
        u02Var.getClass();
        nd2 nd2VarM7612a = u02Var.m7612a(getClass());
        C0777qv c0777qv = (C0777qv) oe3Var.f8967a;
        if (c0777qv == null) {
            c0777qv = new C0777qv(oe3Var);
        }
        nd2VarM7612a.mo4528i(this, c0777qv);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u02 u02Var = u02.f12596c;
        u02Var.getClass();
        return u02Var.m7612a(getClass()).mo4529j(this, (kw0) obj);
    }

    /* JADX INFO: renamed from: g */
    public final gw0 m4886g() {
        return (gw0) mo5h(5);
    }

    /* JADX INFO: renamed from: h */
    public abstract Object mo5h(int i);

    public final int hashCode() {
        if (m4887l()) {
            u02 u02Var = u02.f12596c;
            u02Var.getClass();
            return u02Var.m7612a(getClass()).mo4524e(this);
        }
        if (this.memoizedHashCode == 0) {
            u02 u02Var2 = u02.f12596c;
            u02Var2.getClass();
            this.memoizedHashCode = u02Var2.m7612a(getClass()).mo4524e(this);
        }
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m4887l() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: m */
    public final void m4888m() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: n */
    public final kw0 m4889n() {
        return (kw0) mo5h(4);
    }

    /* JADX INFO: renamed from: r */
    public final void m4890r(int i) {
        if (i < 0) {
            C0933v1.m7860g(hl0.m3740e(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    /* JADX INFO: renamed from: s */
    public final gw0 m4891s() {
        gw0 gw0Var = (gw0) mo5h(5);
        gw0Var.m3528e(this);
        return gw0Var;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = hm1.f5076a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        hm1.m3769c(this, sb, 0);
        return sb.toString();
    }
}

package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class lw0 extends AbstractC0820s0 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, lw0> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected lu2 unknownFields;

    public lw0() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = lu2.f7461f;
    }

    /* JADX INFO: renamed from: d */
    public static lw0 m5189d(Class cls) {
        lw0 lw0Var = defaultInstanceMap.get(cls);
        if (lw0Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                lw0Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (lw0Var != null) {
            return lw0Var;
        }
        lw0 lw0Var2 = (lw0) ((lw0) zu2.m9263d(cls)).mo2870c(6);
        if (lw0Var2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, lw0Var2);
        return lw0Var2;
    }

    /* JADX INFO: renamed from: e */
    public static Object m5190e(Method method, lw0 lw0Var, Object... objArr) {
        try {
            return method.invoke(lw0Var, objArr);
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

    /* JADX INFO: renamed from: f */
    public static final boolean m5191f(lw0 lw0Var, boolean z) {
        byte bByteValue = ((Byte) lw0Var.mo2870c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        v02 v02Var = v02.f13073c;
        v02Var.getClass();
        boolean zMo4821c = v02Var.m7854a(lw0Var.getClass()).mo4821c(lw0Var);
        if (z) {
            lw0Var.mo2870c(2);
        }
        return zMo4821c;
    }

    /* JADX INFO: renamed from: j */
    public static void m5192j(Class cls, lw0 lw0Var) {
        lw0Var.m5196h();
        defaultInstanceMap.put(cls, lw0Var);
    }

    @Override // p000.AbstractC0820s0
    /* JADX INFO: renamed from: a */
    public final int mo5193a(od2 od2Var) {
        int iMo4825g;
        int iMo4825g2;
        if (m5195g()) {
            if (od2Var == null) {
                v02 v02Var = v02.f13073c;
                v02Var.getClass();
                iMo4825g2 = v02Var.m7854a(getClass()).mo4825g(this);
            } else {
                iMo4825g2 = od2Var.mo4825g(this);
            }
            if (iMo4825g2 >= 0) {
                return iMo4825g2;
            }
            C0933v1.m7860g(hl0.m3740e(iMo4825g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (od2Var == null) {
            v02 v02Var2 = v02.f13073c;
            v02Var2.getClass();
            iMo4825g = v02Var2.m7854a(getClass()).mo4825g(this);
        } else {
            iMo4825g = od2Var.mo4825g(this);
        }
        m5198k(iMo4825g);
        return iMo4825g;
    }

    @Override // p000.AbstractC0820s0
    /* JADX INFO: renamed from: b */
    public final void mo5194b(C0397gs c0397gs) {
        v02 v02Var = v02.f13073c;
        v02Var.getClass();
        od2 od2VarM7854a = v02Var.m7854a(getClass());
        my0 my0Var = c0397gs.f4670a;
        if (my0Var == null) {
            my0Var = new my0(c0397gs);
        }
        od2VarM7854a.mo4827i(this, my0Var);
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo2870c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        v02 v02Var = v02.f13073c;
        v02Var.getClass();
        return v02Var.m7854a(getClass()).mo4826h(this, (lw0) obj);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m5195g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m5196h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (m5195g()) {
            v02 v02Var = v02.f13073c;
            v02Var.getClass();
            return v02Var.m7854a(getClass()).mo4823e(this);
        }
        if (this.memoizedHashCode == 0) {
            v02 v02Var2 = v02.f13073c;
            v02Var2.getClass();
            this.memoizedHashCode = v02Var2.m7854a(getClass()).mo4823e(this);
        }
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final lw0 m5197i() {
        return (lw0) mo2870c(4);
    }

    /* JADX INFO: renamed from: k */
    public final void m5198k(int i) {
        if (i < 0) {
            C0933v1.m7860g(hl0.m3740e(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = im1.f5665a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        im1.m4178c(this, sb, 0);
        return sb.toString();
    }
}

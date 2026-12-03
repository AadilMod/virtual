package p000;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y02 implements ws1 {

    /* JADX INFO: renamed from: f */
    public static final Charset f14641f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g */
    public static final jk0 f14642g = new jk0(li2.m5076q(li2.m5075p(t02.class, new C0381gc(1))), "key");

    /* JADX INFO: renamed from: h */
    public static final jk0 f14643h = new jk0(li2.m5076q(li2.m5075p(t02.class, new C0381gc(2))), "value");

    /* JADX INFO: renamed from: i */
    public static final s91 f14644i = new s91(1);

    /* JADX INFO: renamed from: a */
    public OutputStream f14645a;

    /* JADX INFO: renamed from: b */
    public final HashMap f14646b;

    /* JADX INFO: renamed from: c */
    public final HashMap f14647c;

    /* JADX INFO: renamed from: d */
    public final vs1 f14648d;

    /* JADX INFO: renamed from: e */
    public final z02 f14649e = new z02(this);

    public y02(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, vs1 vs1Var) {
        this.f14645a = byteArrayOutputStream;
        this.f14646b = map;
        this.f14647c = map2;
        this.f14648d = vs1Var;
    }

    /* JADX INFO: renamed from: h */
    public static int m8702h(jk0 jk0Var) {
        t02 t02Var = (t02) ((Annotation) jk0Var.f6236b.get(t02.class));
        if (t02Var != null) {
            return t02Var.tag();
        }
        throw new vf0("Field has no @Protobuf config");
    }

    @Override // p000.ws1
    /* JADX INFO: renamed from: a */
    public final ws1 mo8326a(jk0 jk0Var, Object obj) {
        m8705f(jk0Var, obj, true);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m8703b(jk0 jk0Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        t02 t02Var = (t02) ((Annotation) jk0Var.f6236b.get(t02.class));
        if (t02Var == null) {
            throw new vf0("Field has no @Protobuf config");
        }
        int iOrdinal = t02Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            m8707i(t02Var.tag() << 3);
            m8707i(i);
        } else if (iOrdinal == 1) {
            m8707i(t02Var.tag() << 3);
            m8707i((i << 1) ^ (i >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m8707i((t02Var.tag() << 3) | 5);
            this.f14645a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8704c(jk0 jk0Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        t02 t02Var = (t02) ((Annotation) jk0Var.f6236b.get(t02.class));
        if (t02Var == null) {
            throw new vf0("Field has no @Protobuf config");
        }
        int iOrdinal = t02Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            m8707i(t02Var.tag() << 3);
            m8708j(j);
        } else if (iOrdinal == 1) {
            m8707i(t02Var.tag() << 3);
            m8708j((j >> 63) ^ (j << 1));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m8707i((t02Var.tag() << 3) | 1);
            this.f14645a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    @Override // p000.ws1
    /* JADX INFO: renamed from: d */
    public final ws1 mo8327d(jk0 jk0Var, int i) {
        m8703b(jk0Var, i, true);
        return this;
    }

    @Override // p000.ws1
    /* JADX INFO: renamed from: e */
    public final ws1 mo8328e(jk0 jk0Var, long j) throws IOException {
        m8704c(jk0Var, j, true);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final void m8705f(jk0 jk0Var, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            m8707i((m8702h(jk0Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f14641f);
            m8707i(bytes.length);
            this.f14645a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                m8705f(jk0Var, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m8706g(f14644i, jk0Var, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z && dDoubleValue == 0.0d) {
                return;
            }
            m8707i((m8702h(jk0Var) << 3) | 1);
            this.f14645a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            m8707i((m8702h(jk0Var) << 3) | 5);
            this.f14645a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            m8704c(jk0Var, ((Number) obj).longValue(), z);
            return;
        }
        if (obj instanceof Boolean) {
            m8703b(jk0Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            m8707i((m8702h(jk0Var) << 3) | 2);
            m8707i(bArr.length);
            this.f14645a.write(bArr);
            return;
        }
        vs1 vs1Var = (vs1) this.f14646b.get(obj.getClass());
        if (vs1Var != null) {
            m8706g(vs1Var, jk0Var, obj, z);
            return;
        }
        hx2 hx2Var = (hx2) this.f14647c.get(obj.getClass());
        if (hx2Var != null) {
            z02 z02Var = this.f14649e;
            z02Var.f15193a = false;
            z02Var.f15195c = jk0Var;
            z02Var.f15194b = z;
            hx2Var.mo144a(obj, z02Var);
            return;
        }
        if (obj instanceof m02) {
            m8703b(jk0Var, ((m02) obj).mo5206a(), true);
        } else if (obj instanceof Enum) {
            m8703b(jk0Var, ((Enum) obj).ordinal(), true);
        } else {
            m8706g(this.f14648d, jk0Var, obj, z);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m8706g(vs1 vs1Var, jk0 jk0Var, Object obj, boolean z) throws IOException {
        qb1 qb1Var = new qb1();
        qb1Var.f10830a = 0L;
        try {
            OutputStream outputStream = this.f14645a;
            this.f14645a = qb1Var;
            try {
                vs1Var.mo144a(obj, this);
                this.f14645a = outputStream;
                long j = qb1Var.f10830a;
                qb1Var.close();
                if (z && j == 0) {
                    return;
                }
                m8707i((m8702h(jk0Var) << 3) | 2);
                m8708j(j);
                vs1Var.mo144a(obj, this);
            } catch (Throwable th) {
                this.f14645a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                qb1Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m8707i(int i) throws IOException {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.f14645a;
            if (j == 0) {
                outputStream.write(i & 127);
                return;
            } else {
                outputStream.write((i & 127) | 128);
                i >>>= 7;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m8708j(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.f14645a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    }
}

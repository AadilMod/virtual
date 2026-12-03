package p000;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class z91 implements ws1, ix2 {

    /* JADX INFO: renamed from: a */
    public final boolean f15320a = true;

    /* JADX INFO: renamed from: b */
    public final JsonWriter f15321b;

    /* JADX INFO: renamed from: c */
    public final Map f15322c;

    /* JADX INFO: renamed from: d */
    public final Map f15323d;

    /* JADX INFO: renamed from: e */
    public final vs1 f15324e;

    /* JADX INFO: renamed from: f */
    public final boolean f15325f;

    public z91(BufferedWriter bufferedWriter, HashMap map, HashMap map2, s91 s91Var, boolean z) {
        this.f15321b = new JsonWriter(bufferedWriter);
        this.f15322c = map;
        this.f15323d = map2;
        this.f15324e = s91Var;
        this.f15325f = z;
    }

    @Override // p000.ws1
    /* JADX INFO: renamed from: a */
    public final ws1 mo8326a(jk0 jk0Var, Object obj) throws IOException {
        m9090g(obj, jk0Var.f6235a);
        return this;
    }

    @Override // p000.ix2
    /* JADX INFO: renamed from: b */
    public final ix2 mo4279b(String str) throws IOException {
        m9091h();
        this.f15321b.value(str);
        return this;
    }

    @Override // p000.ix2
    /* JADX INFO: renamed from: c */
    public final ix2 mo4280c(boolean z) throws IOException {
        m9091h();
        this.f15321b.value(z);
        return this;
    }

    @Override // p000.ws1
    /* JADX INFO: renamed from: d */
    public final ws1 mo8327d(jk0 jk0Var, int i) throws IOException {
        String str = jk0Var.f6235a;
        m9091h();
        JsonWriter jsonWriter = this.f15321b;
        jsonWriter.name(str);
        m9091h();
        jsonWriter.value(i);
        return this;
    }

    @Override // p000.ws1
    /* JADX INFO: renamed from: e */
    public final ws1 mo8328e(jk0 jk0Var, long j) throws IOException {
        String str = jk0Var.f6235a;
        m9091h();
        JsonWriter jsonWriter = this.f15321b;
        jsonWriter.name(str);
        m9091h();
        jsonWriter.value(j);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final z91 m9089f(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f15321b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m9089f(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m9090g(entry.getValue(), (String) key);
                    } catch (ClassCastException e) {
                        throw new vf0(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            vs1 vs1Var = (vs1) this.f15322c.get(obj.getClass());
            if (vs1Var != null) {
                jsonWriter.beginObject();
                vs1Var.mo144a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            hx2 hx2Var = (hx2) this.f15323d.get(obj.getClass());
            if (hx2Var != null) {
                hx2Var.mo144a(obj, this);
                return this;
            }
            if (obj instanceof Enum) {
                String strName = ((Enum) obj).name();
                m9091h();
                jsonWriter.value(strName);
                return this;
            }
            jsonWriter.beginObject();
            this.f15324e.mo144a(obj, this);
            jsonWriter.endObject();
            return this;
        }
        if (obj instanceof byte[]) {
            m9091h();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                jsonWriter.value(iArr[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                long j = jArr[i];
                m9091h();
                jsonWriter.value(j);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                jsonWriter.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                jsonWriter.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i < length5) {
                m9089f(numberArr[i]);
                i++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i < length6) {
                m9089f(objArr[i]);
                i++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final z91 m9090g(Object obj, String str) throws IOException {
        boolean z = this.f15325f;
        JsonWriter jsonWriter = this.f15321b;
        if (z) {
            if (obj == null) {
                return this;
            }
            m9091h();
            jsonWriter.name(str);
            m9089f(obj);
            return this;
        }
        m9091h();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        m9089f(obj);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final void m9091h() {
        if (this.f15320a) {
            return;
        }
        C0933v1.m7860g("Parent context used since this context was created. Cannot use this context anymore.");
    }
}

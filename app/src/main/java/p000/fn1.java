package p000;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class fn1 {

    /* JADX INFO: renamed from: c */
    public static final Logger f4068c = Logger.getLogger(fn1.class.getName());

    /* JADX INFO: renamed from: d */
    public static final eh1 f4069d = new eh1(1);

    /* JADX INFO: renamed from: e */
    public static final C0531kg f4070e;

    /* JADX INFO: renamed from: a */
    public Object[] f4071a;

    /* JADX INFO: renamed from: b */
    public int f4072b;

    static {
        C0531kg c0531kg = C0605mg.f7763d;
        if (c0531kg.f7766b != null) {
            c0531kg = new C0531kg(c0531kg.f7765a, (Character) null);
        }
        f4070e = c0531kg;
    }

    /* JADX INFO: renamed from: a */
    public final void m3106a(cn1 cn1Var) {
        if (this.f4072b == 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = this.f4072b;
            if (i >= i3) {
                Arrays.fill(this.f4071a, i2 * 2, i3 * 2, (Object) null);
                this.f4072b = i2;
                return;
            }
            if (!Arrays.equals(cn1Var.f1768b, m3110e(i))) {
                byte[] bArrM3110e = m3110e(i);
                Object[] objArr = this.f4071a;
                int i4 = i2 * 2;
                objArr[i4] = bArrM3110e;
                Object obj = objArr[(i * 2) + 1];
                if (objArr instanceof byte[][]) {
                    m3107b(objArr.length);
                }
                this.f4071a[i4 + 1] = obj;
                i2++;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3107b(int i) {
        Object[] objArr = new Object[i];
        int i2 = this.f4072b;
        if (i2 != 0) {
            System.arraycopy(this.f4071a, 0, objArr, 0, i2 * 2);
        }
        this.f4071a = objArr;
    }

    /* JADX INFO: renamed from: c */
    public final Object m3108c(cn1 cn1Var) {
        for (int i = this.f4072b - 1; i >= 0; i--) {
            if (Arrays.equals(cn1Var.f1768b, m3110e(i))) {
                Object obj = this.f4071a[(i * 2) + 1];
                if (obj instanceof byte[]) {
                    return cn1Var.mo298a((byte[]) obj);
                }
                throw li2.m5064e(obj);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m3109d(fn1 fn1Var) {
        int i = fn1Var.f4072b;
        if (i == 0) {
            return;
        }
        Object[] objArr = this.f4071a;
        int length = objArr != null ? objArr.length : 0;
        int i2 = this.f4072b;
        int i3 = length - (i2 * 2);
        if (i2 == 0 || i3 < i * 2) {
            m3107b((i * 2) + (i2 * 2));
        }
        System.arraycopy(fn1Var.f4071a, 0, this.f4071a, this.f4072b * 2, fn1Var.f4072b * 2);
        this.f4072b += fn1Var.f4072b;
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m3110e(int i) {
        return (byte[]) this.f4071a[i * 2];
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX INFO: renamed from: f */
    public final void m3111f(cn1 cn1Var, Object obj) {
        wx0.m8388l(cn1Var, "key");
        wx0.m8388l(obj, "value");
        int i = this.f4072b;
        int i2 = i * 2;
        if (i2 == 0) {
            m3107b(Math.max(i * 4, 8));
        } else {
            Object[] objArr = this.f4071a;
            if (i2 == (objArr != null ? objArr.length : 0)) {
                m3107b(Math.max(i * 4, 8));
            }
        }
        int i3 = this.f4072b;
        this.f4071a[i3 * 2] = cn1Var.f1768b;
        this.f4071a[(i3 * 2) + 1] = cn1Var.mo299b(obj);
        this.f4072b++;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i = 0; i < this.f4072b; i++) {
            if (i != 0) {
                sb.append(',');
            }
            byte[] bArrM3110e = m3110e(i);
            Charset charset = StandardCharsets.US_ASCII;
            String str = new String(bArrM3110e, charset);
            sb.append(str);
            sb.append('=');
            boolean zEndsWith = str.endsWith("-bin");
            Object[] objArr = this.f4071a;
            if (zEndsWith) {
                Object obj = objArr[(i * 2) + 1];
                if (!(obj instanceof byte[])) {
                    li2.m5077r(obj);
                    throw null;
                }
                sb.append(f4070e.m5334c((byte[]) obj));
            } else {
                Object obj2 = objArr[(i * 2) + 1];
                if (!(obj2 instanceof byte[])) {
                    li2.m5077r(obj2);
                    throw null;
                }
                sb.append(new String((byte[]) obj2, charset));
            }
        }
        sb.append(')');
        return sb.toString();
    }
}

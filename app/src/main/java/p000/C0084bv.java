package p000;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: renamed from: bv */
/* JADX INFO: loaded from: classes.dex */
public final class C0084bv extends AbstractC0969w0 {

    /* JADX INFO: renamed from: f */
    public static final vg3 f1455f = new vg3(13);

    /* JADX INFO: renamed from: m */
    public static final ae0 f1456m = new ae0(14);

    /* JADX INFO: renamed from: n */
    public static final w11 f1457n = new w11(14);

    /* JADX INFO: renamed from: o */
    public static final po2 f1458o = new po2(14);

    /* JADX INFO: renamed from: a */
    public final ArrayDeque f1459a;

    /* JADX INFO: renamed from: b */
    public ArrayDeque f1460b;

    /* JADX INFO: renamed from: c */
    public int f1461c;

    /* JADX INFO: renamed from: d */
    public boolean f1462d;

    /* JADX INFO: renamed from: e */
    public int f1463e;

    public C0084bv() {
        this.f1463e = 0;
        this.f1459a = new ArrayDeque();
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: A */
    public final int mo729A() {
        return m1206I(f1455f, 1, null, 0);
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: B */
    public final int mo730B() {
        return this.f1461c;
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: C */
    public final void mo1201C() {
        if (!this.f1462d) {
            throw new InvalidMarkException();
        }
        ArrayDeque arrayDeque = this.f1459a;
        AbstractC0969w0 abstractC0969w0 = (AbstractC0969w0) arrayDeque.peek();
        if (abstractC0969w0 != null) {
            int iMo730B = abstractC0969w0.mo730B();
            abstractC0969w0.mo1201C();
            this.f1461c = (abstractC0969w0.mo730B() - iMo730B) + this.f1461c;
        }
        while (true) {
            AbstractC0969w0 abstractC0969w1 = (AbstractC0969w0) this.f1460b.pollLast();
            if (abstractC0969w1 == null) {
                return;
            }
            abstractC0969w1.mo1201C();
            arrayDeque.addFirst(abstractC0969w1);
            this.f1461c = abstractC0969w1.mo730B() + this.f1461c;
        }
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: D */
    public final void mo731D(int i) {
        m1206I(f1456m, i, null, 0);
    }

    /* JADX INFO: renamed from: E */
    public final void m1202E(AbstractC0969w0 abstractC0969w0) throws IOException {
        boolean z = this.f1462d;
        ArrayDeque arrayDeque = this.f1459a;
        boolean z2 = z && arrayDeque.isEmpty();
        int iMo730B = abstractC0969w0.mo730B();
        if (iMo730B >= 1024) {
            int i = this.f1463e;
            if (i > 1) {
                m1204G(i);
            }
            this.f1463e = 0;
            arrayDeque.add(abstractC0969w0);
            this.f1461c += iMo730B;
        } else {
            arrayDeque.add(abstractC0969w0);
            this.f1461c += iMo730B;
            int i2 = this.f1463e + 1;
            this.f1463e = i2;
            if (i2 >= 1000) {
                m1204G(i2);
                this.f1463e = 0;
            }
        }
        if (z2) {
            ((AbstractC0969w0) arrayDeque.peek()).mo1207g();
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m1203F() throws IOException {
        boolean z = this.f1462d;
        ArrayDeque arrayDeque = this.f1459a;
        if (z) {
            this.f1460b.add((AbstractC0969w0) arrayDeque.remove());
            AbstractC0969w0 abstractC0969w0 = (AbstractC0969w0) arrayDeque.peek();
            if (abstractC0969w0 != null) {
                abstractC0969w0.mo1207g();
            }
        } else {
            ((AbstractC0969w0) arrayDeque.remove()).close();
        }
        if (this.f1463e > arrayDeque.size()) {
            this.f1463e = arrayDeque.size();
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m1204G(int i) throws IOException {
        ArrayDeque arrayDeque;
        if (this.f1462d) {
            return;
        }
        AbstractC0969w0[] abstractC0969w0Arr = new AbstractC0969w0[i];
        int i2 = i - 1;
        int iMo730B = 0;
        while (true) {
            arrayDeque = this.f1459a;
            if (i2 < 0) {
                break;
            }
            AbstractC0969w0 abstractC0969w0 = (AbstractC0969w0) arrayDeque.pollLast();
            abstractC0969w0Arr[i2] = abstractC0969w0;
            iMo730B += abstractC0969w0.mo730B();
            i2--;
        }
        byte[] bArr = new byte[iMo730B];
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            AbstractC0969w0 abstractC0969w1 = abstractC0969w0Arr[i4];
            int iMo730B2 = abstractC0969w1.mo730B();
            abstractC0969w1.mo734z(bArr, i3, iMo730B2);
            i3 += iMo730B2;
            abstractC0969w1.close();
        }
        i42 i42Var = j42.f5999a;
        arrayDeque.add(new i42(bArr, 0, iMo730B));
    }

    /* JADX INFO: renamed from: H */
    public final int m1205H(InterfaceC0047av interfaceC0047av, int i, Object obj, int i2) throws IOException {
        m8116f(i);
        ArrayDeque arrayDeque = this.f1459a;
        if (!arrayDeque.isEmpty() && ((AbstractC0969w0) arrayDeque.peek()).mo730B() == 0) {
            m1203F();
        }
        while (i > 0 && !arrayDeque.isEmpty()) {
            AbstractC0969w0 abstractC0969w0 = (AbstractC0969w0) arrayDeque.peek();
            int iMin = Math.min(i, abstractC0969w0.mo730B());
            i2 = interfaceC0047av.mo168r(abstractC0969w0, iMin, obj, i2);
            i -= iMin;
            this.f1461c -= iMin;
            if (((AbstractC0969w0) arrayDeque.peek()).mo730B() == 0) {
                m1203F();
            }
        }
        if (i <= 0) {
            return i2;
        }
        C0933v1.m7857d("Failed executing read operation");
        return 0;
    }

    /* JADX INFO: renamed from: I */
    public final int m1206I(InterfaceC1110zu interfaceC1110zu, int i, Object obj, int i2) {
        try {
            return m1205H(interfaceC1110zu, i, obj, i2);
        } catch (IOException e) {
            C0933v1.m7857d(e);
            return 0;
        }
    }

    @Override // p000.AbstractC0969w0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        while (true) {
            ArrayDeque arrayDeque = this.f1459a;
            if (arrayDeque.isEmpty()) {
                break;
            } else {
                ((AbstractC0969w0) arrayDeque.remove()).close();
            }
        }
        if (this.f1460b != null) {
            while (!this.f1460b.isEmpty()) {
                ((AbstractC0969w0) this.f1460b.remove()).close();
            }
        }
        this.f1463e = 0;
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: g */
    public final void mo1207g() throws IOException {
        ArrayDeque arrayDeque = this.f1460b;
        ArrayDeque arrayDeque2 = this.f1459a;
        if (arrayDeque == null) {
            this.f1460b = new ArrayDeque(Math.min(arrayDeque2.size(), 16));
        }
        while (!this.f1460b.isEmpty()) {
            ((AbstractC0969w0) this.f1460b.remove()).close();
        }
        this.f1462d = true;
        AbstractC0969w0 abstractC0969w0 = (AbstractC0969w0) arrayDeque2.peek();
        if (abstractC0969w0 != null) {
            abstractC0969w0.mo1207g();
        }
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: w */
    public final boolean mo1208w() {
        Iterator it = this.f1459a.iterator();
        while (it.hasNext()) {
            if (!((AbstractC0969w0) it.next()).mo1208w()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [w0] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [w0] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [bv] */
    /* JADX WARN: Type inference failed for: r1v3, types: [bv] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: x */
    public final AbstractC0969w0 mo732x(int i) throws IOException {
        AbstractC0969w0 abstractC0969w0Mo732x;
        int i2;
        AbstractC0969w0 abstractC0969w0Mo732x2;
        ?? r1;
        ?? r0;
        if (i <= 0) {
            return j42.f5999a;
        }
        m8116f(i);
        this.f1461c -= i;
        ?? r2 = 0;
        ?? c0084bv = 0;
        while (true) {
            ArrayDeque arrayDeque = this.f1459a;
            AbstractC0969w0 abstractC0969w0 = (AbstractC0969w0) arrayDeque.peek();
            int iMo730B = abstractC0969w0.mo730B();
            if (iMo730B > i) {
                abstractC0969w0Mo732x2 = abstractC0969w0.mo732x(i);
                i2 = 0;
            } else {
                if (this.f1462d) {
                    abstractC0969w0Mo732x = abstractC0969w0.mo732x(iMo730B);
                    m1203F();
                } else {
                    abstractC0969w0Mo732x = (AbstractC0969w0) arrayDeque.poll();
                    if (this.f1463e > arrayDeque.size()) {
                        this.f1463e = arrayDeque.size();
                    }
                }
                AbstractC0969w0 abstractC0969w1 = abstractC0969w0Mo732x;
                i2 = i - iMo730B;
                abstractC0969w0Mo732x2 = abstractC0969w1;
            }
            if (r2 == 0) {
                r0 = abstractC0969w0Mo732x2;
                r1 = c0084bv;
            } else {
                if (c0084bv == 0) {
                    c0084bv = new C0084bv(i2 != 0 ? Math.min(arrayDeque.size() + 2, 16) : 2);
                    c0084bv.m1202E(r2);
                    r2 = c0084bv;
                }
                c0084bv.m1202E(abstractC0969w0Mo732x2);
                r0 = r2;
                r1 = c0084bv;
            }
            if (i2 <= 0) {
                return r0;
            }
            i = i2;
            r2 = r0;
            c0084bv = r1;
        }
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: y */
    public final void mo733y(OutputStream outputStream, int i) throws IOException {
        m1205H(f1458o, i, outputStream, 0);
    }

    @Override // p000.AbstractC0969w0
    /* JADX INFO: renamed from: z */
    public final void mo734z(byte[] bArr, int i, int i2) {
        m1206I(f1457n, i2, bArr, i);
    }

    public C0084bv(int i) {
        this.f1463e = 0;
        this.f1459a = new ArrayDeque(i);
    }
}

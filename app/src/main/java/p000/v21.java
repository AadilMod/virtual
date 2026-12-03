package p000;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class v21 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final l42 f13118a;

    /* JADX INFO: renamed from: b */
    public final C0802rj f13119b;

    /* JADX INFO: renamed from: c */
    public final q21 f13120c;

    /* JADX INFO: renamed from: d */
    public int f13121d;

    /* JADX INFO: renamed from: e */
    public boolean f13122e;

    public v21(l42 l42Var) {
        this.f13118a = l42Var;
        C0802rj c0802rj = new C0802rj();
        this.f13119b = c0802rj;
        this.f13120c = new q21(c0802rj);
        this.f13121d = 16384;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f13122e = true;
        this.f13118a.close();
    }

    /* JADX INFO: renamed from: f */
    public final void m7873f(int i, int i2, byte b, byte b2) {
        Logger logger = w21.f13700a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(t21.m7410a(false, i, i2, b, b2));
        }
        int i3 = this.f13121d;
        if (i2 > i3) {
            Locale locale = Locale.US;
            pt1.m6581o(li2.m5065f("FRAME_SIZE_ERROR length > ", i3, i2, ": "));
            return;
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            Locale locale2 = Locale.US;
            pt1.m6581o(hl0.m3740e(i, "reserved bit set: "));
            return;
        }
        l42 l42Var = this.f13118a;
        l42Var.writeByte((i2 >>> 16) & 255);
        l42Var.writeByte((i2 >>> 8) & 255);
        l42Var.writeByte(i2 & 255);
        l42Var.writeByte(b & 255);
        l42Var.writeByte(b2 & 255);
        l42Var.writeInt(i & Integer.MAX_VALUE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX INFO: renamed from: g */
    public final void m7874g(int i, List list, boolean z) throws IOException {
        int length;
        int length2;
        if (this.f13122e) {
            qm0.m6795e("closed");
            return;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            o11 o11Var = (o11) list.get(i2);
            C0110cl c0110clMo1430E = o11Var.f8813a.mo1430E();
            C0110cl c0110cl = o11Var.f8814b;
            Integer num = (Integer) r21.f11335c.get(c0110clMo1430E);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (length2 < 2 || length2 > 7) {
                    length = length2;
                    length2 = -1;
                } else {
                    o11[] o11VarArr = r21.f11334b;
                    if (o11VarArr[iIntValue].f8814b.equals(c0110cl)) {
                        length = length2;
                    } else if (o11VarArr[length2].f8814b.equals(c0110cl)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            q21 q21Var = this.f13120c;
            if (length2 == -1) {
                int i3 = q21Var.f10637d + 1;
                while (true) {
                    o11[] o11VarArr2 = q21Var.f10635b;
                    if (i3 >= o11VarArr2.length) {
                        break;
                    }
                    if (o11VarArr2[i3].f8813a.equals(c0110clMo1430E)) {
                        if (q21Var.f10635b[i3].f8814b.equals(c0110cl)) {
                            length2 = (i3 - q21Var.f10637d) + r21.f11334b.length;
                            break;
                        } else if (length == -1) {
                            length = (i3 - q21Var.f10637d) + r21.f11334b.length;
                        }
                    }
                    i3++;
                }
            }
            if (length2 != -1) {
                q21Var.m6632c(length2, 127, 128);
            } else if (length == -1) {
                q21Var.f10634a.m7021J(64);
                q21Var.m6631b(c0110clMo1430E);
                q21Var.m6631b(c0110cl);
                q21Var.m6630a(o11Var);
            } else {
                C0110cl c0110cl2 = r21.f11333a;
                c0110clMo1430E.getClass();
                c0110cl2.getClass();
                if (!c0110clMo1430E.mo1443z(0, c0110cl2, c0110cl2.mo1437q()) || o11.f8812h.equals(c0110clMo1430E)) {
                    q21Var.m6632c(length, 63, 64);
                    q21Var.m6631b(c0110cl);
                    q21Var.m6630a(o11Var);
                } else {
                    q21Var.m6632c(length, 15, 0);
                    q21Var.m6631b(c0110cl);
                }
            }
        }
        C0802rj c0802rj = this.f13119b;
        long j = c0802rj.f11564b;
        int iMin = (int) Math.min(this.f13121d, j);
        long j2 = iMin;
        byte b = j == j2 ? (byte) 4 : (byte) 0;
        if (z) {
            b = (byte) (b | 1);
        }
        m7873f(i, iMin, (byte) 1, b);
        l42 l42Var = this.f13118a;
        l42Var.mo142m(j2, c0802rj);
        if (j > j2) {
            long j3 = j - j2;
            while (j3 > 0) {
                int iMin2 = (int) Math.min(this.f13121d, j3);
                long j4 = iMin2;
                j3 -= j4;
                m7873f(i, iMin2, (byte) 9, j3 == 0 ? (byte) 4 : (byte) 0);
                l42Var.mo142m(j4, c0802rj);
            }
        }
    }
}

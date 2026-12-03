package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class ko0 extends v41 {

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ int f6866v = 1;

    /* JADX INFO: renamed from: w */
    public final Object f6867w;

    /* JADX INFO: renamed from: x */
    public final Object f6868x;

    public ko0(f40 f40Var) {
        int iNextInt = new Random().nextInt();
        this.f6867w = new o01(f40Var);
        int i = n11.f8130a;
        this.f6868x = new ip1(iNextInt);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000.v41
    /* JADX INFO: renamed from: b */
    public final ak2 mo596b(re1 re1Var) {
        re1 re1VarM7204o;
        int i;
        int i2;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int i3 = this.f6866v;
        Object obj = this.f6867w;
        Object obj2 = this.f6868x;
        switch (i3) {
            case 0:
                lo0 lo0Var = (lo0) obj2;
                ((f40) obj).mo2973y(lo0Var.f7369b, lo0Var.f7370c);
                return lo0Var.f7371d;
            default:
                s32 s32Var = (s32) re1Var.f11488c;
                int i4 = s32Var.f11804a;
                List list = re1Var.f11486a;
                if (i4 >= list.size()) {
                    re1VarM7204o = re1Var;
                } else {
                    ArrayList arrayList = new ArrayList(list.size());
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            lg0 lg0Var = (lg0) it.next();
                            ip1 ip1Var = (ip1) obj2;
                            String string = ((SocketAddress) lg0Var.f7227a.get(0)).toString();
                            Charset charset = StandardCharsets.UTF_8;
                            ip1Var.getClass();
                            hp1 hp1Var = new hp1(ip1Var.f5712v);
                            byte[] bytes = string.toString().getBytes(charset);
                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bytes, 0, bytes.length).order(ByteOrder.LITTLE_ENDIAN);
                            int iRemaining = byteBufferOrder.remaining();
                            ByteBuffer byteBuffer = hp1Var.f5120a;
                            int i5 = 8;
                            if (iRemaining <= byteBuffer.remaining()) {
                                byteBuffer.put(byteBufferOrder);
                                if (byteBuffer.remaining() < 8) {
                                    hp1Var.m3818a();
                                }
                                i = 16;
                            } else {
                                int iPosition = hp1Var.f5121b - byteBuffer.position();
                                for (int i6 = 0; i6 < iPosition; i6++) {
                                    byteBuffer.put(byteBufferOrder.get());
                                }
                                i = 16;
                                hp1Var.m3818a();
                                while (byteBufferOrder.remaining() >= hp1Var.f5122c) {
                                    hp1Var.m3819b(byteBufferOrder);
                                }
                                byteBuffer.put(byteBufferOrder);
                            }
                            hp1Var.m3818a();
                            byteBuffer.flip();
                            if (byteBuffer.remaining() > 0) {
                                hp1Var.f5125f = byteBuffer.remaining() + hp1Var.f5125f;
                                char c = 24;
                                long j8 = 0;
                                switch (byteBuffer.remaining()) {
                                    case 1:
                                        i5 = 8;
                                        i2 = 0;
                                        j = 0;
                                        j7 = j ^ ((long) (byteBuffer.get(i2) & 255));
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 2:
                                        i5 = 8;
                                        j2 = 0;
                                        j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << i5);
                                        i2 = 0;
                                        j7 = j ^ ((long) (byteBuffer.get(i2) & 255));
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 3:
                                        i5 = 8;
                                        j3 = 0;
                                        j2 = j3 ^ (((long) (byteBuffer.get(2) & 255)) << i);
                                        j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << i5);
                                        i2 = 0;
                                        j7 = j ^ ((long) (byteBuffer.get(i2) & 255));
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 4:
                                        c = 24;
                                        i5 = 8;
                                        j4 = 0;
                                        j3 = j4 ^ (((long) (byteBuffer.get(3) & 255)) << c);
                                        j2 = j3 ^ (((long) (byteBuffer.get(2) & 255)) << i);
                                        j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << i5);
                                        i2 = 0;
                                        j7 = j ^ ((long) (byteBuffer.get(i2) & 255));
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 5:
                                        j5 = 0;
                                        j4 = j5 ^ (((long) (byteBuffer.get(4) & 255)) << 32);
                                        j3 = j4 ^ (((long) (byteBuffer.get(3) & 255)) << c);
                                        j2 = j3 ^ (((long) (byteBuffer.get(2) & 255)) << i);
                                        j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << i5);
                                        i2 = 0;
                                        j7 = j ^ ((long) (byteBuffer.get(i2) & 255));
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 6:
                                        j6 = 0;
                                        j5 = j6 ^ (((long) (byteBuffer.get(5) & 255)) << 40);
                                        j4 = j5 ^ (((long) (byteBuffer.get(4) & 255)) << 32);
                                        j3 = j4 ^ (((long) (byteBuffer.get(3) & 255)) << c);
                                        j2 = j3 ^ (((long) (byteBuffer.get(2) & 255)) << i);
                                        j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << i5);
                                        i2 = 0;
                                        j7 = j ^ ((long) (byteBuffer.get(i2) & 255));
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 7:
                                        j6 = ((long) (byteBuffer.get(6) & 255)) << 48;
                                        j5 = j6 ^ (((long) (byteBuffer.get(5) & 255)) << 40);
                                        j4 = j5 ^ (((long) (byteBuffer.get(4) & 255)) << 32);
                                        j3 = j4 ^ (((long) (byteBuffer.get(3) & 255)) << c);
                                        j2 = j3 ^ (((long) (byteBuffer.get(2) & 255)) << i);
                                        j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << i5);
                                        i2 = 0;
                                        j7 = j ^ ((long) (byteBuffer.get(i2) & 255));
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 8:
                                        j7 = byteBuffer.getLong();
                                        i5 = 8;
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 9:
                                        j8 ^= (long) (byteBuffer.get(8) & 255);
                                        j7 = byteBuffer.getLong();
                                        i5 = 8;
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 10:
                                        j8 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                                        j8 ^= (long) (byteBuffer.get(8) & 255);
                                        j7 = byteBuffer.getLong();
                                        i5 = 8;
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 11:
                                        j8 ^= ((long) (byteBuffer.get(10) & 255)) << i;
                                        j8 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                                        j8 ^= (long) (byteBuffer.get(8) & 255);
                                        j7 = byteBuffer.getLong();
                                        i5 = 8;
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 12:
                                        j8 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                                        j8 ^= ((long) (byteBuffer.get(10) & 255)) << i;
                                        j8 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                                        j8 ^= (long) (byteBuffer.get(8) & 255);
                                        j7 = byteBuffer.getLong();
                                        i5 = 8;
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 13:
                                        j8 ^= ((long) (byteBuffer.get(12) & 255)) << 32;
                                        j8 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                                        j8 ^= ((long) (byteBuffer.get(10) & 255)) << i;
                                        j8 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                                        j8 ^= (long) (byteBuffer.get(8) & 255);
                                        j7 = byteBuffer.getLong();
                                        i5 = 8;
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                                        j8 ^= ((long) (byteBuffer.get(13) & 255)) << 40;
                                        j8 ^= ((long) (byteBuffer.get(12) & 255)) << 32;
                                        j8 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                                        j8 ^= ((long) (byteBuffer.get(10) & 255)) << i;
                                        j8 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                                        j8 ^= (long) (byteBuffer.get(8) & 255);
                                        j7 = byteBuffer.getLong();
                                        i5 = 8;
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    case 15:
                                        j8 = ((long) (byteBuffer.get(14) & 255)) << 48;
                                        j8 ^= ((long) (byteBuffer.get(13) & 255)) << 40;
                                        j8 ^= ((long) (byteBuffer.get(12) & 255)) << 32;
                                        j8 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                                        j8 ^= ((long) (byteBuffer.get(10) & 255)) << i;
                                        j8 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                                        j8 ^= (long) (byteBuffer.get(8) & 255);
                                        j7 = byteBuffer.getLong();
                                        i5 = 8;
                                        hp1Var.f5123d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ hp1Var.f5123d;
                                        hp1Var.f5124e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                        byteBuffer.position(byteBuffer.limit());
                                        break;
                                    default:
                                        C0933v1.m7857d("Should never get here.");
                                        return null;
                                }
                            } else {
                                i5 = 8;
                            }
                            long j9 = hp1Var.f5123d;
                            long j10 = hp1Var.f5125f;
                            long j11 = hp1Var.f5124e ^ j10;
                            long j12 = (j9 ^ j10) + j11;
                            long j13 = j11 + j12;
                            long j14 = (j12 ^ (j12 >>> 33)) * (-49064778989728563L);
                            long j15 = (j14 ^ (j14 >>> 33)) * (-4265267296055464877L);
                            long j16 = (j13 ^ (j13 >>> 33)) * (-49064778989728563L);
                            long j17 = (j16 ^ (j16 >>> 33)) * (-4265267296055464877L);
                            long j18 = j17 ^ (j17 >>> 33);
                            long j19 = (j15 ^ (j15 >>> 33)) + j18;
                            hp1Var.f5123d = j19;
                            hp1Var.f5124e = j18 + j19;
                            byte[] bArrArray = ByteBuffer.wrap(new byte[i]).order(ByteOrder.LITTLE_ENDIAN).putLong(hp1Var.f5123d).putLong(hp1Var.f5124e).array();
                            bArrArray.getClass();
                            int i7 = i5;
                            wx0.m8391o(bArrArray.length, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArrArray.length >= i7);
                            long j20 = bArrArray[0] & 255;
                            int i8 = 1;
                            while (i8 < Math.min(bArrArray.length, i7)) {
                                j20 |= (((long) bArrArray[i8]) & 255) << (i8 * 8);
                                i8++;
                                i7 = 8;
                            }
                            arrayList.add(new r32(lg0Var, j20));
                        } else {
                            Collections.sort(arrayList, new kj2(16));
                            ArrayList arrayList2 = new ArrayList(i4);
                            for (int i9 = 0; i9 < i4; i9++) {
                                arrayList2.add(((r32) arrayList.get(i9)).f11355a);
                            }
                            s31 s31VarM6979a = re1Var.m6979a();
                            s31VarM6979a.f11802c = arrayList2;
                            re1VarM7204o = s31VarM6979a.m7204o();
                        }
                    }
                }
                s31 s31VarM6979a2 = re1VarM7204o.m6979a();
                s31VarM6979a2.f11803d = s32Var.f11805b;
                return ((o01) obj).mo596b(s31VarM6979a2.m7204o());
        }
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: o */
    public final void mo597o(ak2 ak2Var) {
        int i = this.f6866v;
        Object obj = this.f6867w;
        switch (i) {
            case 0:
                lo0 lo0Var = (lo0) this.f6868x;
                ((f40) obj).mo2973y(lo0Var.f7369b, lo0Var.f7370c);
                break;
            default:
                ((o01) obj).mo597o(ak2Var);
                break;
        }
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: v */
    public final void mo598v() {
        switch (this.f6866v) {
            case 0:
                break;
            default:
                ((o01) this.f6867w).mo598v();
                break;
        }
    }

    public ko0(lo0 lo0Var, f40 f40Var) {
        this.f6868x = lo0Var;
        this.f6867w = f40Var;
    }

    /* JADX INFO: renamed from: I */
    private final void m4842I() {
    }
}

package p000;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class nw2 {
    static {
        Logger.getLogger(nw2.class.getName());
    }

    /* JADX INFO: renamed from: a */
    public static byte[][] m5699a(ArrayList arrayList) {
        int size = arrayList.size() * 2;
        byte[][] bArr = new byte[size][];
        int size2 = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            o11 o11Var = (o11) obj;
            int i3 = i + 1;
            bArr[i] = o11Var.f8813a.mo1431F();
            i += 2;
            bArr[i3] = o11Var.f8814b.mo1431F();
        }
        byte[] bArr2 = ct2.f2565b;
        int i4 = 0;
        while (i4 < size) {
            byte[] bArr3 = bArr[i4];
            int i5 = i4 + 1;
            byte[] bArr4 = bArr[i5];
            if (ct2.m1892a(bArr3, bArr2)) {
                for (byte b : bArr4) {
                    if (b == 44) {
                        ArrayList arrayList2 = new ArrayList(size + 10);
                        for (int i6 = 0; i6 < i4; i6++) {
                            arrayList2.add(bArr[i6]);
                        }
                        while (i4 < size) {
                            byte[] bArr5 = bArr[i4];
                            byte[] bArr6 = bArr[i4 + 1];
                            if (ct2.m1892a(bArr5, bArr2)) {
                                int i7 = 0;
                                for (int i8 = 0; i8 <= bArr6.length; i8++) {
                                    if (i8 == bArr6.length || bArr6[i8] == 44) {
                                        byte[] bArrM5333a = C0605mg.f7763d.m5333a(new String(bArr6, i7, i8 - i7, StandardCharsets.US_ASCII));
                                        arrayList2.add(bArr5);
                                        arrayList2.add(bArrM5333a);
                                        i7 = i8 + 1;
                                    }
                                }
                            } else {
                                arrayList2.add(bArr5);
                                arrayList2.add(bArr6);
                            }
                            i4 += 2;
                        }
                        return (byte[][]) arrayList2.toArray(new byte[0][]);
                    }
                }
                bArr[i5] = C0605mg.f7763d.m5333a(new String(bArr4, StandardCharsets.US_ASCII));
            }
            i4 += 2;
        }
        return bArr;
    }
}

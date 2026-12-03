package p000;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class vh0 {

    /* JADX INFO: renamed from: a */
    public final int f13378a;

    /* JADX INFO: renamed from: b */
    public final int f13379b;

    /* JADX INFO: renamed from: c */
    public final long f13380c;

    /* JADX INFO: renamed from: d */
    public final byte[] f13381d;

    public vh0(long j, byte[] bArr, int i, int i2) {
        this.f13378a = i;
        this.f13379b = i2;
        this.f13380c = j;
        this.f13381d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static vh0 m7988a(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[zh0.f15501E[4]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putInt((int) jArr[0]);
        return new vh0(byteBufferWrap.array(), 4, 1);
    }

    /* JADX INFO: renamed from: b */
    public static vh0 m7989b(xh0 xh0Var, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[zh0.f15501E[5]]);
        byteBufferWrap.order(byteOrder);
        xh0 xh0Var2 = new xh0[]{xh0Var}[0];
        byteBufferWrap.putInt((int) xh0Var2.f14413a);
        byteBufferWrap.putInt((int) xh0Var2.f14414b);
        return new vh0(byteBufferWrap.array(), 5, 1);
    }

    /* JADX INFO: renamed from: c */
    public static vh0 m7990c(int i, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[zh0.f15501E[3]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putShort((short) new int[]{i}[0]);
        return new vh0(byteBufferWrap.array(), 3, 1);
    }

    /* JADX INFO: renamed from: d */
    public final double m7991d(ByteOrder byteOrder) throws Throwable {
        Object objM7994g = m7994g(byteOrder);
        if (objM7994g == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objM7994g instanceof String) {
            return Double.parseDouble((String) objM7994g);
        }
        if (objM7994g instanceof long[]) {
            long[] jArr = (long[]) objM7994g;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM7994g instanceof int[]) {
            int[] iArr = (int[]) objM7994g;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM7994g instanceof double[]) {
            double[] dArr = (double[]) objM7994g;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM7994g instanceof xh0[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        xh0[] xh0VarArr = (xh0[]) objM7994g;
        if (xh0VarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        xh0 xh0Var = xh0VarArr[0];
        return xh0Var.f14413a / xh0Var.f14414b;
    }

    /* JADX INFO: renamed from: e */
    public final int m7992e(ByteOrder byteOrder) throws Throwable {
        Object objM7994g = m7994g(byteOrder);
        if (objM7994g == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objM7994g instanceof String) {
            return Integer.parseInt((String) objM7994g);
        }
        if (objM7994g instanceof long[]) {
            long[] jArr = (long[]) objM7994g;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM7994g instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objM7994g;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    /* JADX INFO: renamed from: f */
    public final String m7993f(ByteOrder byteOrder) throws Throwable {
        Object objM7994g = m7994g(byteOrder);
        if (objM7994g == null) {
            return null;
        }
        if (objM7994g instanceof String) {
            return (String) objM7994g;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objM7994g instanceof long[]) {
            long[] jArr = (long[]) objM7994g;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objM7994g instanceof int[]) {
            int[] iArr = (int[]) objM7994g;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objM7994g instanceof double[]) {
            double[] dArr = (double[]) objM7994g;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objM7994g instanceof xh0[])) {
            return null;
        }
        xh0[] xh0VarArr = (xh0[]) objM7994g;
        while (i < xh0VarArr.length) {
            sb.append(xh0VarArr[i].f14413a);
            sb.append('/');
            sb.append(xh0VarArr[i].f14414b);
            i++;
            if (i != xh0VarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:51), block:B:17:0x0032 */
    /* JADX WARN: Type inference failed for: r13v14, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v15, types: [long[]] */
    /* JADX WARN: Type inference failed for: r13v16, types: [xh0[]] */
    /* JADX WARN: Type inference failed for: r13v17, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v18, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v19, types: [xh0[]] */
    /* JADX WARN: Type inference failed for: r13v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [double[]] */
    /* JADX INFO: renamed from: g */
    public final Serializable m7994g(ByteOrder byteOrder) throws Throwable {
        uh0 uh0Var;
        InputStream inputStream;
        String str;
        byte b;
        ?? r13;
        byte[] bArr = this.f13381d;
        InputStream inputStream2 = null;
        try {
            try {
                uh0Var = new uh0(bArr);
                try {
                    uh0Var.f12801b = byteOrder;
                    int i = this.f13378a;
                    int length = 0;
                    int i2 = this.f13379b;
                    switch (i) {
                        case 1:
                        case 6:
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                str = new String(bArr, zh0.f15510N);
                                try {
                                    uh0Var.close();
                                    return str;
                                } catch (IOException e) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    return str;
                                }
                            }
                            String str2 = new String(new char[]{(char) (b + 48)});
                            try {
                                uh0Var.close();
                                return str2;
                            } catch (IOException e2) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                return str2;
                            }
                        case 2:
                        case 7:
                            if (i2 >= zh0.f15502F.length) {
                                int i3 = 0;
                                while (true) {
                                    byte[] bArr2 = zh0.f15502F;
                                    if (i3 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (bArr[i3] == bArr2[i3]) {
                                        i3++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < i2) {
                                byte b2 = bArr[length];
                                if (b2 == 0) {
                                    str = sb.toString();
                                    uh0Var.close();
                                    return str;
                                }
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            str = sb.toString();
                            uh0Var.close();
                            return str;
                        case 3:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = uh0Var.readUnsignedShort();
                                length++;
                            }
                            try {
                                uh0Var.close();
                                return r13;
                            } catch (IOException e3) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                return r13;
                            }
                        case 4:
                            r13 = new long[i2];
                            while (length < i2) {
                                r13[length] = ((long) uh0Var.readInt()) & 4294967295L;
                                length++;
                            }
                            uh0Var.close();
                            return r13;
                        case 5:
                            r13 = new xh0[i2];
                            while (length < i2) {
                                r13[length] = new xh0(((long) uh0Var.readInt()) & 4294967295L, ((long) uh0Var.readInt()) & 4294967295L);
                                length++;
                            }
                            uh0Var.close();
                            return r13;
                        case 8:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = uh0Var.readShort();
                                length++;
                            }
                            uh0Var.close();
                            return r13;
                        case 9:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = uh0Var.readInt();
                                length++;
                            }
                            uh0Var.close();
                            return r13;
                        case 10:
                            r13 = new xh0[i2];
                            while (length < i2) {
                                r13[length] = new xh0(uh0Var.readInt(), uh0Var.readInt());
                                length++;
                            }
                            uh0Var.close();
                            return r13;
                        case 11:
                            r13 = new double[i2];
                            while (length < i2) {
                                r13[length] = uh0Var.readFloat();
                                length++;
                            }
                            uh0Var.close();
                            return r13;
                        case 12:
                            r13 = new double[i2];
                            while (length < i2) {
                                r13[length] = uh0Var.readDouble();
                                length++;
                            }
                            uh0Var.close();
                            return r13;
                        default:
                            try {
                                uh0Var.close();
                                return null;
                            } catch (IOException e4) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                return null;
                            }
                    }
                } catch (IOException e5) {
                    e = e5;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (uh0Var != null) {
                        try {
                            uh0Var.close();
                        } catch (IOException e6) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e7) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                    }
                }
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
            uh0Var = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(zh0.f15500D[this.f13378a]);
        sb.append(", data length:");
        return li2.m5070k(sb, this.f13381d.length, ")");
    }

    public vh0(byte[] bArr, int i, int i2) {
        this(-1L, bArr, i, i2);
    }
}

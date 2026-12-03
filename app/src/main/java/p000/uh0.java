package p000;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class uh0 extends InputStream implements DataInput {

    /* JADX INFO: renamed from: e */
    public static final ByteOrder f12798e = ByteOrder.LITTLE_ENDIAN;

    /* JADX INFO: renamed from: f */
    public static final ByteOrder f12799f = ByteOrder.BIG_ENDIAN;

    /* JADX INFO: renamed from: a */
    public final DataInputStream f12800a;

    /* JADX INFO: renamed from: b */
    public ByteOrder f12801b;

    /* JADX INFO: renamed from: c */
    public int f12802c;

    /* JADX INFO: renamed from: d */
    public byte[] f12803d;

    public uh0(InputStream inputStream, int i) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.f12801b = byteOrder;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f12800a = dataInputStream;
        dataInputStream.mark(0);
        this.f12802c = 0;
        this.f12801b = byteOrder;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f12800a.available();
    }

    /* JADX INFO: renamed from: f */
    public final void m7712f(int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int i3 = i - i2;
            DataInputStream dataInputStream = this.f12800a;
            int iSkip = (int) dataInputStream.skip(i3);
            if (iSkip <= 0) {
                if (this.f12803d == null) {
                    this.f12803d = new byte[8192];
                }
                iSkip = dataInputStream.read(this.f12803d, 0, Math.min(8192, i3));
                if (iSkip == -1) {
                    throw new EOFException(li2.m5066g("Reached EOF while skipping ", i, " bytes."));
                }
            }
            i2 += iSkip;
        }
        this.f12802c += i2;
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f12802c++;
        return this.f12800a.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f12802c++;
        return this.f12800a.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.f12802c++;
        int i = this.f12800a.read();
        if (i >= 0) {
            return (byte) i;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f12802c += 2;
        return this.f12800a.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.f12802c += bArr.length;
        this.f12800a.readFully(bArr);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.f12802c += 4;
        DataInputStream dataInputStream = this.f12800a;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        int i4 = dataInputStream.read();
        if ((i | i2 | i3 | i4) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f12801b;
        if (byteOrder == f12798e) {
            return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
        }
        if (byteOrder == f12799f) {
            return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
        }
        qm0.m6799j(this.f12801b, "Invalid byte order: ");
        return 0;
    }

    @Override // java.io.DataInput
    public final String readLine() {
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        this.f12802c += 8;
        DataInputStream dataInputStream = this.f12800a;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        int i6 = dataInputStream.read();
        int i7 = dataInputStream.read();
        int i8 = dataInputStream.read();
        if ((i | i2 | i3 | i4 | i5 | i6 | i7 | i8) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f12801b;
        if (byteOrder == f12798e) {
            return (((long) i8) << 56) + (((long) i7) << 48) + (((long) i6) << 40) + (((long) i5) << 32) + (((long) i4) << 24) + (((long) i3) << 16) + (((long) i2) << 8) + ((long) i);
        }
        if (byteOrder == f12799f) {
            return (((long) i) << 56) + (((long) i2) << 48) + (((long) i3) << 40) + (((long) i4) << 32) + (((long) i5) << 24) + (((long) i6) << 16) + (((long) i7) << 8) + ((long) i8);
        }
        qm0.m6799j(this.f12801b, "Invalid byte order: ");
        return 0L;
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        this.f12802c += 2;
        DataInputStream dataInputStream = this.f12800a;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        if ((i | i2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f12801b;
        if (byteOrder == f12798e) {
            return (short) ((i2 << 8) + i);
        }
        if (byteOrder == f12799f) {
            return (short) ((i << 8) + i2);
        }
        qm0.m6799j(this.f12801b, "Invalid byte order: ");
        return (short) 0;
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f12802c += 2;
        return this.f12800a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f12802c++;
        return this.f12800a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.f12802c += 2;
        DataInputStream dataInputStream = this.f12800a;
        int i = dataInputStream.read();
        int i2 = dataInputStream.read();
        if ((i | i2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f12801b;
        if (byteOrder == f12798e) {
            return (i2 << 8) + i;
        }
        if (byteOrder == f12799f) {
            return (i << 8) + i2;
        }
        qm0.m6799j(this.f12801b, "Invalid byte order: ");
        return 0;
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.f12802c += i2;
        this.f12800a.readFully(bArr, i, i2);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f12800a.read(bArr, i, i2);
        this.f12802c += i3;
        return i3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public uh0(InputStream inputStream) {
        this(inputStream, 0);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
    }

    public uh0(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this(byteArrayInputStream, 0);
    }
}

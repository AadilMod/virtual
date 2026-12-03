package p000;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class yz1 {

    /* JADX INFO: renamed from: a */
    public final int f15180a;

    /* JADX INFO: renamed from: b */
    public final int f15181b;

    /* JADX INFO: renamed from: c */
    public final long f15182c;

    /* JADX INFO: renamed from: d */
    public final long f15183d;

    public yz1(int i, int i2, long j, long j2) {
        this.f15180a = i;
        this.f15181b = i2;
        this.f15182c = j;
        this.f15183d = j2;
    }

    /* JADX INFO: renamed from: a */
    public static yz1 m8987a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            yz1 yz1Var = new yz1(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return yz1Var;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8988b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f15180a);
            dataOutputStream.writeInt(this.f15181b);
            dataOutputStream.writeLong(this.f15182c);
            dataOutputStream.writeLong(this.f15183d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof yz1)) {
            yz1 yz1Var = (yz1) obj;
            if (this.f15181b == yz1Var.f15181b && this.f15182c == yz1Var.f15182c && this.f15180a == yz1Var.f15180a && this.f15183d == yz1Var.f15183d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f15181b), Long.valueOf(this.f15182c), Integer.valueOf(this.f15180a), Long.valueOf(this.f15183d));
    }
}

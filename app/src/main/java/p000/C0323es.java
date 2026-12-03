package p000;

import java.io.File;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: renamed from: es */
/* JADX INFO: loaded from: classes.dex */
public class C0323es extends IOException {
    public C0323es(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        sb.append(": ".concat(str));
        super(sb.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0323es(long j, long j2, int i, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat("Pos: " + j + ", limit: " + j2 + ", len: " + i), indexOutOfBoundsException);
        Locale locale = Locale.US;
    }

    public /* synthetic */ C0323es(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public C0323es(String str, int i, IOException iOException) {
        super(str + ", status code: " + i, iOException);
    }

    public C0323es(int i, int i2, int i3, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("Pos: ");
        sb.append(i);
        sb.append(", limit: ");
        sb.append(i2);
        sb.append(", len: ");
        sb.append(i3);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sb.toString()), indexOutOfBoundsException);
    }
}

package p000;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class bj3 {

    /* JADX INFO: renamed from: d */
    public static final zi3 f1315d;

    /* JADX INFO: renamed from: a */
    public final yi3 f1316a;

    /* JADX INFO: renamed from: b */
    public final Character f1317b;

    /* JADX INFO: renamed from: c */
    public volatile bj3 f1318c;

    static {
        new aj3("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new aj3("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new bj3("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new bj3("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f1315d = new zi3(new yi3("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public bj3(yi3 yi3Var, Character ch) {
        this.f1316a = yi3Var;
        if (ch != null) {
            byte[] bArr = yi3Var.f14999g;
            if (bArr.length > 61 && bArr[61] != -1) {
                pt1.m6581o(e20.m2542e0("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.f1317b = ch;
    }

    /* JADX INFO: renamed from: a */
    public void mo233a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        AbstractC0694on.m6258z(0, i, bArr.length);
        while (i2 < i) {
            yi3 yi3Var = this.f1316a;
            m1068b(sb, bArr, i2, Math.min(yi3Var.f14998f, i - i2));
            i2 += yi3Var.f14998f;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1068b(StringBuilder sb, byte[] bArr, int i, int i2) {
        AbstractC0694on.m6258z(i, i + i2, bArr.length);
        yi3 yi3Var = this.f1316a;
        int i3 = yi3Var.f14998f;
        int i4 = yi3Var.f14996d;
        if (i2 > i3) {
            pt1.m6578l();
            return;
        }
        int i5 = 0;
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | ((long) (bArr[i + i6] & 255))) << 8;
        }
        int i7 = (i2 + 1) * 8;
        while (i5 < i2 * 8) {
            sb.append(yi3Var.f14994b[((int) (j >>> ((i7 - i4) - i5))) & yi3Var.f14995c]);
            i5 += i4;
        }
        if (this.f1317b != null) {
            while (i5 < yi3Var.f14998f * 8) {
                sb.append('=');
                i5 += i4;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m1069c(byte[] bArr, int i) {
        AbstractC0694on.m6258z(0, i, bArr.length);
        yi3 yi3Var = this.f1316a;
        int i2 = yi3Var.f14998f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(yi3Var.f14997e * ay0.m748U(i, i2));
        try {
            mo233a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            C0933v1.m7857d(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bj3) {
            bj3 bj3Var = (bj3) obj;
            if (this.f1316a.equals(bj3Var.f1316a) && Objects.equals(this.f1317b, bj3Var.f1317b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1317b) ^ this.f1316a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        yi3 yi3Var = this.f1316a;
        sb.append(yi3Var);
        if (8 % yi3Var.f14996d != 0) {
            Character ch = this.f1317b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public bj3(String str, String str2) {
        this(new yi3(str, str2.toCharArray()), (Character) '=');
    }
}

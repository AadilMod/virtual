package p000;

/* JADX INFO: renamed from: zh */
/* JADX INFO: loaded from: classes.dex */
public final class C1097zh {

    /* JADX INFO: renamed from: e */
    public static final byte[] f15492e = new byte[1792];

    /* JADX INFO: renamed from: a */
    public final String f15493a;

    /* JADX INFO: renamed from: b */
    public final int f15494b;

    /* JADX INFO: renamed from: c */
    public int f15495c;

    /* JADX INFO: renamed from: d */
    public char f15496d;

    static {
        for (int i = 0; i < 1792; i++) {
            f15492e[i] = Character.getDirectionality(i);
        }
    }

    public C1097zh(String str) {
        this.f15493a = str;
        this.f15494b = str.length();
    }

    /* JADX INFO: renamed from: a */
    public final byte m9188a() {
        int i = this.f15495c - 1;
        String str = this.f15493a;
        char cCharAt = str.charAt(i);
        this.f15496d = cCharAt;
        boolean zIsLowSurrogate = Character.isLowSurrogate(cCharAt);
        int i2 = this.f15495c;
        if (zIsLowSurrogate) {
            int iCodePointBefore = Character.codePointBefore(str, i2);
            this.f15495c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f15495c = i2 - 1;
        char c = this.f15496d;
        return c < 1792 ? f15492e[c] : Character.getDirectionality(c);
    }
}

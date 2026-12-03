package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class gw2 {

    /* JADX INFO: renamed from: a */
    public static final f40 f4714a;

    static {
        f4714a = (zu2.f15745e && zu2.f15744d && !AbstractC1047y4.m8733a()) ? new bw2(1) : new bw2(0);
    }

    /* JADX INFO: renamed from: a */
    public static int m3530a(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) < 128) {
            i++;
        }
        int i2 = length;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                int i3 = 0;
                while (i < length2) {
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 2048) {
                        i3 += (127 - cCharAt2) >>> 31;
                    } else {
                        i3 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i) < 65536) {
                                throw new ew2(i, length2);
                            }
                            i++;
                        }
                    }
                    i++;
                }
                i2 += i3;
                break;
            }
            i2 += (127 - cCharAt) >>> 31;
            i++;
        }
        if (i2 >= length) {
            return i2;
        }
        xv2.m8663f(((long) i2) + 4294967296L);
        return 0;
    }
}

package p000;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o21 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final String f8818a;

    /* JADX INFO: renamed from: b */
    public final int f8819b;

    public o21(String str, int i) {
        this.f8818a = str;
        this.f8819b = i;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX INFO: renamed from: a */
    public static o21 m5757a(String str) {
        String strSubstring;
        String strSubstring2;
        byte b;
        Long lValueOf;
        byte b2;
        Integer num;
        String[] strArr;
        str.getClass();
        if (str.startsWith("[")) {
            wx0.m8382f(str, "Bracketed host-port string must start with a bracket: %s", str.charAt(0) == '[');
            int iIndexOf = str.indexOf(58);
            int iLastIndexOf = str.lastIndexOf(93);
            wx0.m8382f(str, "Invalid bracketed host/port: %s", iIndexOf > -1 && iLastIndexOf > iIndexOf);
            String strSubstring3 = str.substring(1, iLastIndexOf);
            int i = iLastIndexOf + 1;
            if (i == str.length()) {
                strArr = new String[]{strSubstring3, ""};
            } else {
                wx0.m8382f(str, "Only a colon may follow a close bracket: %s", str.charAt(i) == ':');
                int i2 = iLastIndexOf + 2;
                for (int i3 = i2; i3 < str.length(); i3++) {
                    wx0.m8382f(str, "Port must be numeric: %s", Character.isDigit(str.charAt(i3)));
                }
                strArr = new String[]{strSubstring3, str.substring(i2)};
            }
            strSubstring = strArr[0];
            strSubstring2 = strArr[1];
        } else {
            int iIndexOf2 = str.indexOf(58);
            if (iIndexOf2 >= 0) {
                int i4 = iIndexOf2 + 1;
                if (str.indexOf(58, i4) == -1) {
                    strSubstring = str.substring(0, iIndexOf2);
                    strSubstring2 = str.substring(i4);
                } else {
                    strSubstring = str;
                    strSubstring2 = null;
                }
            } else {
                strSubstring = str;
                strSubstring2 = null;
            }
        }
        if (AbstractC0694on.m6247o(strSubstring2)) {
            num = -1;
        } else {
            strSubstring2.getClass();
            if (!strSubstring2.isEmpty()) {
                int i5 = strSubstring2.charAt(0) == '-' ? 1 : 0;
                if (i5 != strSubstring2.length()) {
                    int i6 = i5 + 1;
                    char cCharAt = strSubstring2.charAt(i5);
                    if (cCharAt < 128) {
                        b = kg1.f6775a[cCharAt];
                    } else {
                        byte[] bArr = kg1.f6775a;
                        b = -1;
                    }
                    if (b >= 0 && b < 10) {
                        long j = -b;
                        while (true) {
                            if (i6 >= strSubstring2.length()) {
                                if (i5 == 0) {
                                    if (j != Long.MIN_VALUE) {
                                        lValueOf = Long.valueOf(-j);
                                        break;
                                    }
                                    break;
                                }
                                lValueOf = Long.valueOf(j);
                                break;
                            }
                            int i7 = i6 + 1;
                            char cCharAt2 = strSubstring2.charAt(i6);
                            if (cCharAt2 < 128) {
                                b2 = kg1.f6775a[cCharAt2];
                            } else {
                                byte[] bArr2 = kg1.f6775a;
                                b2 = -1;
                            }
                            if (b2 >= 0 && b2 < 10 && j >= -922337203685477580L) {
                                long j2 = j * 10;
                                long j3 = b2;
                                if (j2 >= Long.MIN_VALUE + j3) {
                                    j = j2 - j3;
                                    i6 = i7;
                                }
                            }
                            lValueOf = null;
                            break;
                        }
                    }
                    lValueOf = null;
                    break;
                }
                lValueOf = null;
                break;
            }
            lValueOf = null;
            break;
            Integer numValueOf = (lValueOf == null || lValueOf.longValue() != ((long) lValueOf.intValue())) ? null : Integer.valueOf(lValueOf.intValue());
            wx0.m8382f(str, "Unparseable port number: %s", numValueOf != null);
            int iIntValue = numValueOf.intValue();
            wx0.m8382f(str, "Port number out of range: %s", iIntValue >= 0 && iIntValue <= 65535);
            num = numValueOf;
        }
        return new o21(strSubstring, num.intValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o21) {
            o21 o21Var = (o21) obj;
            if (Objects.equals(this.f8818a, o21Var.f8818a) && this.f8819b == o21Var.f8819b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8818a, Integer.valueOf(this.f8819b));
    }

    public final String toString() {
        String str = this.f8818a;
        StringBuilder sb = new StringBuilder(str.length() + 8);
        if (str.indexOf(58) >= 0) {
            sb.append('[');
            sb.append(str);
            sb.append(']');
        } else {
            sb.append(str);
        }
        int i = this.f8819b;
        if (i >= 0) {
            sb.append(':');
            sb.append(i);
        }
        return sb.toString();
    }
}

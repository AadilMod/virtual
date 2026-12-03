package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e62 {

    /* JADX INFO: renamed from: j */
    public static final e62[] f3346j = new e62[0];

    /* JADX INFO: renamed from: a */
    public int f3347a;

    /* JADX INFO: renamed from: b */
    public int f3348b;

    /* JADX INFO: renamed from: c */
    public e62[] f3349c;

    /* JADX INFO: renamed from: d */
    public int[] f3350d;

    /* JADX INFO: renamed from: e */
    public int f3351e;

    /* JADX INFO: renamed from: f */
    public int f3352f;

    /* JADX INFO: renamed from: g */
    public int f3353g;

    /* JADX INFO: renamed from: h */
    public String f3354h;

    /* JADX INFO: renamed from: i */
    public Map f3355i;

    public e62(int i) {
        this.f3347a = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m2600a(StringBuilder sb) {
        String str;
        int i = 0;
        switch (li2.m5079t(this.f3347a)) {
            case 0:
                sb.append("[^\\x00-\\x{10FFFF}]");
                break;
            case 1:
                sb.append("(?:)");
                break;
            case 2:
                if ((this.f3348b & 1) != 0) {
                    sb.append("(?i:");
                }
                int[] iArr = this.f3350d;
                int length = iArr.length;
                while (i < length) {
                    xk1.m8587e(iArr[i], sb);
                    i++;
                }
                if ((this.f3348b & 1) != 0) {
                    sb.append(')');
                }
                break;
            case 3:
                if (this.f3350d.length % 2 == 0) {
                    sb.append('[');
                    int[] iArr2 = this.f3350d;
                    if (iArr2.length == 0) {
                        sb.append("^\\x00-\\x{10FFFF}");
                    } else if (iArr2[0] == 0 && iArr2[iArr2.length - 1] == 1114111) {
                        sb.append('^');
                        int i2 = 1;
                        while (true) {
                            int[] iArr3 = this.f3350d;
                            if (i2 < iArr3.length - 1) {
                                int i3 = iArr3[i2] + 1;
                                int i4 = iArr3[i2 + 1] - 1;
                                if (i3 == 45) {
                                    sb.append('\\');
                                }
                                xk1.m8587e(i3, sb);
                                if (i3 != i4) {
                                    sb.append('-');
                                    if (i4 == 45) {
                                        sb.append('\\');
                                    }
                                    xk1.m8587e(i4, sb);
                                }
                                i2 += 2;
                            }
                        }
                    } else {
                        while (true) {
                            int[] iArr4 = this.f3350d;
                            if (i < iArr4.length) {
                                int i5 = iArr4[i];
                                int i6 = iArr4[i + 1];
                                if (i5 == 45) {
                                    sb.append('\\');
                                }
                                xk1.m8587e(i5, sb);
                                if (i5 != i6) {
                                    sb.append('-');
                                    if (i6 == 45) {
                                        sb.append('\\');
                                    }
                                    xk1.m8587e(i6, sb);
                                }
                                i += 2;
                            }
                        }
                    }
                    sb.append(']');
                } else {
                    sb.append("[invalid char class]");
                }
                break;
            case 4:
                sb.append("(?-s:.)");
                break;
            case 5:
                sb.append("(?s:.)");
                break;
            case 6:
                sb.append('^');
                break;
            case 7:
                sb.append('$');
                break;
            case 8:
                sb.append("\\A");
                break;
            case 9:
                if ((this.f3348b & 256) == 0) {
                    sb.append("\\z");
                } else {
                    sb.append("(?-m:$)");
                }
                break;
            case 10:
                sb.append("\\b");
                break;
            case 11:
                sb.append("\\B");
                break;
            case 12:
                String str2 = this.f3354h;
                if (str2 == null || str2.isEmpty()) {
                    sb.append('(');
                } else {
                    sb.append("(?P<");
                    sb.append(this.f3354h);
                    sb.append(">");
                }
                e62 e62Var = this.f3349c[0];
                if (e62Var.f3347a != 2) {
                    e62Var.m2600a(sb);
                }
                sb.append(')');
                break;
            case 13:
            case NativeBridge.STR_DF_PROJECT /* 14 */:
            case 15:
            case 16:
                e62 e62Var2 = this.f3349c[0];
                if (li2.m5079t(e62Var2.f3347a) > 12 || (e62Var2.f3347a == 3 && e62Var2.f3350d.length > 1)) {
                    sb.append("(?:");
                    e62Var2.m2600a(sb);
                    sb.append(')');
                } else {
                    e62Var2.m2600a(sb);
                }
                switch (li2.m5079t(this.f3347a)) {
                    case 13:
                        sb.append('*');
                        break;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        sb.append('+');
                        break;
                    case 15:
                        sb.append('?');
                        break;
                    case 16:
                        sb.append('{');
                        sb.append(this.f3351e);
                        if (this.f3351e != this.f3352f) {
                            sb.append(',');
                            int i7 = this.f3352f;
                            if (i7 >= 0) {
                                sb.append(i7);
                            }
                        }
                        sb.append('}');
                        break;
                }
                if ((this.f3348b & 32) != 0) {
                    sb.append('?');
                }
                break;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                e62[] e62VarArr = this.f3349c;
                int length2 = e62VarArr.length;
                while (i < length2) {
                    e62 e62Var3 = e62VarArr[i];
                    if (e62Var3.f3347a == 19) {
                        sb.append("(?:");
                        e62Var3.m2600a(sb);
                        sb.append(')');
                    } else {
                        e62Var3.m2600a(sb);
                    }
                    i++;
                }
                break;
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                e62[] e62VarArr2 = this.f3349c;
                int length3 = e62VarArr2.length;
                String str3 = "";
                while (i < length3) {
                    e62 e62Var4 = e62VarArr2[i];
                    sb.append(str3);
                    e62Var4.m2600a(sb);
                    i++;
                    str3 = "|";
                }
                break;
            default:
                switch (this.f3347a) {
                    case 1:
                        str = "NO_MATCH";
                        break;
                    case 2:
                        str = "EMPTY_MATCH";
                        break;
                    case 3:
                        str = "LITERAL";
                        break;
                    case 4:
                        str = "CHAR_CLASS";
                        break;
                    case 5:
                        str = "ANY_CHAR_NOT_NL";
                        break;
                    case 6:
                        str = "ANY_CHAR";
                        break;
                    case 7:
                        str = "BEGIN_LINE";
                        break;
                    case 8:
                        str = "END_LINE";
                        break;
                    case 9:
                        str = "BEGIN_TEXT";
                        break;
                    case 10:
                        str = "END_TEXT";
                        break;
                    case 11:
                        str = "WORD_BOUNDARY";
                        break;
                    case 12:
                        str = "NO_WORD_BOUNDARY";
                        break;
                    case 13:
                        str = "CAPTURE";
                        break;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        str = "STAR";
                        break;
                    case 15:
                        str = "PLUS";
                        break;
                    case 16:
                        str = "QUEST";
                        break;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        str = "REPEAT";
                        break;
                    case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        str = "CONCAT";
                        break;
                    case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                        str = "ALTERNATE";
                        break;
                    case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                        str = "LEFT_PAREN";
                        break;
                    case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                        str = "VERTICAL_BAR";
                        break;
                    default:
                        str = "null";
                        break;
                }
                sb.append(str);
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m2601b() {
        int i = this.f3347a == 13 ? this.f3353g : 0;
        e62[] e62VarArr = this.f3349c;
        if (e62VarArr != null) {
            for (e62 e62Var : e62VarArr) {
                int iM2601b = e62Var.m2601b();
                if (i < iM2601b) {
                    i = iM2601b;
                }
            }
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e62) {
            e62 e62Var = (e62) obj;
            int i = this.f3347a;
            if (i == e62Var.f3347a) {
                int iM5079t = li2.m5079t(i);
                if (iM5079t == 2 || iM5079t == 3) {
                    if (Arrays.equals(this.f3350d, e62Var.f3350d)) {
                        return true;
                    }
                } else if (iM5079t != 9) {
                    switch (iM5079t) {
                        case 12:
                            if (this.f3353g == e62Var.f3353g) {
                                String str = this.f3354h;
                                String str2 = e62Var.f3354h;
                                if (str != null ? str.equals(str2) : str2 == null) {
                                    if (this.f3349c[0].equals(e62Var.f3349c[0])) {
                                        return true;
                                    }
                                }
                            }
                            break;
                        case 13:
                        case NativeBridge.STR_DF_PROJECT /* 14 */:
                        case 15:
                            if ((this.f3348b & 32) == (e62Var.f3348b & 32) && this.f3349c[0].equals(e62Var.f3349c[0])) {
                                return true;
                            }
                            break;
                        case 16:
                            if ((this.f3348b & 32) == (e62Var.f3348b & 32) && this.f3351e == e62Var.f3351e && this.f3352f == e62Var.f3352f && this.f3349c[0].equals(e62Var.f3349c[0])) {
                                return true;
                            }
                            break;
                        case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                            if (this.f3349c.length == e62Var.f3349c.length) {
                                int i2 = 0;
                                while (true) {
                                    e62[] e62VarArr = this.f3349c;
                                    if (i2 >= e62VarArr.length) {
                                        return true;
                                    }
                                    if (e62VarArr[i2].equals(e62Var.f3349c[i2])) {
                                        i2++;
                                    }
                                }
                            }
                            break;
                        default:
                            return true;
                    }
                } else if ((this.f3348b & 256) == (e62Var.f3348b & 256)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iM5079t = li2.m5079t(this.f3347a);
        int iM5079t2 = li2.m5079t(this.f3347a);
        if (iM5079t2 == 2 || iM5079t2 == 3) {
            iHashCode = Arrays.hashCode(this.f3350d);
        } else if (iM5079t2 != 9) {
            switch (iM5079t2) {
                case 12:
                    int i = this.f3353g * 31;
                    String str = this.f3354h;
                    iHashCode3 = ((str != null ? str.hashCode() : 0) * 31) + i;
                    iHashCode4 = this.f3349c[0].hashCode();
                    iHashCode2 = (iHashCode4 * 31) + iHashCode3;
                    return iHashCode2 + iM5079t;
                case 13:
                case NativeBridge.STR_DF_PROJECT /* 14 */:
                case 15:
                    iHashCode2 = (this.f3349c[0].hashCode() * 31) + ((this.f3348b & 32) * 31);
                    return iHashCode2 + iM5079t;
                case 16:
                    iHashCode3 = (this.f3352f * 31) + (this.f3351e * 31);
                    iHashCode4 = this.f3349c[0].hashCode();
                    iHashCode2 = (iHashCode4 * 31) + iHashCode3;
                    return iHashCode2 + iM5079t;
                case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    iHashCode = Arrays.deepHashCode(this.f3349c);
                    break;
                default:
                    return iM5079t;
            }
        } else {
            iHashCode = this.f3348b & 256;
        }
        iHashCode2 = iHashCode * 31;
        return iHashCode2 + iM5079t;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        m2600a(sb);
        return sb.toString();
    }
}

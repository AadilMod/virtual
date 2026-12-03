package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class w91 {

    /* JADX INFO: renamed from: a */
    public static final Logger f13780a = Logger.getLogger(w91.class.getName());

    /* JADX INFO: renamed from: a */
    public static Object m8209a(x91 x91Var) throws IOException {
        String strM8503C;
        String str;
        double d;
        boolean zM8513y = x91Var.m8513y();
        char[] cArr = x91Var.f14286b;
        wx0.m8393q("unexpected end of JSON", zM8513y);
        int iM5079t = li2.m5079t(x91Var.m8505E());
        boolean z = false;
        if (iM5079t == 0) {
            int iM8510g = x91Var.f14291m;
            if (iM8510g == 0) {
                iM8510g = x91Var.m8510g();
            }
            if (iM8510g != 3) {
                throw x91Var.m8508H("BEGIN_ARRAY");
            }
            x91Var.m8506F(1);
            x91Var.f14298t[x91Var.f14296r - 1] = 0;
            x91Var.f14291m = 0;
            ArrayList arrayList = new ArrayList();
            while (x91Var.m8513y()) {
                arrayList.add(m8209a(x91Var));
            }
            wx0.m8393q("Bad token: ".concat(x91Var.m8512x()), x91Var.m8505E() == 2);
            int iM8510g2 = x91Var.f14291m;
            if (iM8510g2 == 0) {
                iM8510g2 = x91Var.m8510g();
            }
            if (iM8510g2 != 4) {
                throw x91Var.m8508H("END_ARRAY");
            }
            int i = x91Var.f14296r;
            x91Var.f14296r = i - 1;
            int[] iArr = x91Var.f14298t;
            int i2 = i - 2;
            iArr[i2] = iArr[i2] + 1;
            x91Var.f14291m = 0;
            return Collections.unmodifiableList(arrayList);
        }
        if (iM5079t == 2) {
            int iM8510g3 = x91Var.f14291m;
            if (iM8510g3 == 0) {
                iM8510g3 = x91Var.m8510g();
            }
            if (iM8510g3 != 1) {
                throw x91Var.m8508H("BEGIN_OBJECT");
            }
            x91Var.m8506F(3);
            x91Var.f14291m = 0;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (x91Var.m8513y()) {
                int iM8510g4 = x91Var.f14291m;
                if (iM8510g4 == 0) {
                    iM8510g4 = x91Var.m8510g();
                }
                if (iM8510g4 == 14) {
                    strM8503C = x91Var.m8504D();
                } else if (iM8510g4 == 12) {
                    strM8503C = x91Var.m8503C('\'');
                } else {
                    if (iM8510g4 != 13) {
                        throw x91Var.m8508H("a name");
                    }
                    strM8503C = x91Var.m8503C('\"');
                }
                x91Var.f14291m = 0;
                x91Var.f14297s[x91Var.f14296r - 1] = strM8503C;
                wx0.m8382f(strM8503C, "Duplicate key found: %s", !linkedHashMap.containsKey(strM8503C));
                linkedHashMap.put(strM8503C, m8209a(x91Var));
            }
            wx0.m8393q("Bad token: ".concat(x91Var.m8512x()), x91Var.m8505E() == 4);
            int iM8510g5 = x91Var.f14291m;
            if (iM8510g5 == 0) {
                iM8510g5 = x91Var.m8510g();
            }
            if (iM8510g5 != 2) {
                throw x91Var.m8508H("END_OBJECT");
            }
            int i3 = x91Var.f14296r;
            int i4 = i3 - 1;
            x91Var.f14296r = i4;
            x91Var.f14297s[i4] = null;
            int[] iArr2 = x91Var.f14298t;
            int i5 = i3 - 2;
            iArr2[i5] = iArr2[i5] + 1;
            x91Var.f14291m = 0;
            return Collections.unmodifiableMap(linkedHashMap);
        }
        if (iM5079t == 5) {
            int iM8510g6 = x91Var.f14291m;
            if (iM8510g6 == 0) {
                iM8510g6 = x91Var.m8510g();
            }
            if (iM8510g6 == 10) {
                str = x91Var.m8504D();
            } else if (iM8510g6 == 8) {
                str = x91Var.m8503C('\'');
            } else if (iM8510g6 == 9) {
                str = x91Var.m8503C('\"');
            } else if (iM8510g6 == 11) {
                str = x91Var.f14294p;
                x91Var.f14294p = null;
            } else if (iM8510g6 == 15) {
                str = Long.toString(x91Var.f14292n);
            } else {
                if (iM8510g6 != 16) {
                    throw x91Var.m8508H("a string");
                }
                str = new String(cArr, x91Var.f14287c, x91Var.f14293o);
                x91Var.f14287c += x91Var.f14293o;
            }
            x91Var.f14291m = 0;
            int[] iArr3 = x91Var.f14298t;
            int i6 = x91Var.f14296r - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return str;
        }
        if (iM5079t != 6) {
            if (iM5079t != 7) {
                if (iM5079t != 8) {
                    C0933v1.m7860g("Bad token: ".concat(x91Var.m8512x()));
                    return null;
                }
                int iM8510g7 = x91Var.f14291m;
                if (iM8510g7 == 0) {
                    iM8510g7 = x91Var.m8510g();
                }
                if (iM8510g7 != 7) {
                    throw x91Var.m8508H("null");
                }
                x91Var.f14291m = 0;
                int[] iArr4 = x91Var.f14298t;
                int i7 = x91Var.f14296r - 1;
                iArr4[i7] = iArr4[i7] + 1;
                return null;
            }
            int iM8510g8 = x91Var.f14291m;
            if (iM8510g8 == 0) {
                iM8510g8 = x91Var.m8510g();
            }
            if (iM8510g8 == 5) {
                x91Var.f14291m = 0;
                int[] iArr5 = x91Var.f14298t;
                int i8 = x91Var.f14296r - 1;
                iArr5[i8] = iArr5[i8] + 1;
                z = true;
            } else {
                if (iM8510g8 != 6) {
                    throw x91Var.m8508H("a boolean");
                }
                x91Var.f14291m = 0;
                int[] iArr6 = x91Var.f14298t;
                int i9 = x91Var.f14296r - 1;
                iArr6[i9] = iArr6[i9] + 1;
            }
            return Boolean.valueOf(z);
        }
        int iM8510g9 = x91Var.f14291m;
        if (iM8510g9 == 0) {
            iM8510g9 = x91Var.m8510g();
        }
        if (iM8510g9 == 15) {
            x91Var.f14291m = 0;
            int[] iArr7 = x91Var.f14298t;
            int i10 = x91Var.f14296r - 1;
            iArr7[i10] = iArr7[i10] + 1;
            d = x91Var.f14292n;
        } else {
            if (iM8510g9 == 16) {
                x91Var.f14294p = new String(cArr, x91Var.f14287c, x91Var.f14293o);
                x91Var.f14287c += x91Var.f14293o;
            } else if (iM8510g9 == 8 || iM8510g9 == 9) {
                x91Var.f14294p = x91Var.m8503C(iM8510g9 == 8 ? '\'' : '\"');
            } else if (iM8510g9 == 10) {
                x91Var.f14294p = x91Var.m8504D();
            } else if (iM8510g9 != 11) {
                throw x91Var.m8508H("a double");
            }
            x91Var.f14291m = 11;
            double d2 = Double.parseDouble(x91Var.f14294p);
            if (Double.isNaN(d2) || Double.isInfinite(d2)) {
                x91Var.m8507G("JSON forbids NaN and infinities: " + d2);
                throw null;
            }
            x91Var.f14294p = null;
            x91Var.f14291m = 0;
            int[] iArr8 = x91Var.f14298t;
            int i11 = x91Var.f14296r - 1;
            iArr8[i11] = iArr8[i11] + 1;
            d = d2;
        }
        return Double.valueOf(d);
    }
}

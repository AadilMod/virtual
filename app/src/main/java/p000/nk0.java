package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class nk0 extends AbstractC0836sg {

    /* JADX INFO: renamed from: b */
    public static final nk0 f8512b = new nk0(Collections.singletonList("__name__"));

    /* JADX INFO: renamed from: c */
    public static final nk0 f8513c = new nk0(Collections.singletonList("__update_time__"));

    /* JADX INFO: renamed from: d */
    public static final nk0 f8514d = new nk0(Collections.singletonList("__create_time__"));

    /* JADX INFO: renamed from: e */
    public static final nk0 f8515e = new nk0(Collections.EMPTY_LIST);

    /* JADX INFO: renamed from: y */
    public static nk0 m5641y(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        boolean z = false;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\\') {
                i++;
                if (i == str.length()) {
                    pt1.m6581o("Trailing escape character is not allowed");
                    return null;
                }
                sb.append(str.charAt(i));
            } else if (cCharAt == '.') {
                if (z) {
                    sb.append(cCharAt);
                } else {
                    String string = sb.toString();
                    if (string.isEmpty()) {
                        pt1.m6581o(hl0.m3742g("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
                        return null;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    arrayList.add(string);
                    sb = sb2;
                }
            } else if (cCharAt == '`') {
                z = !z;
            } else {
                sb.append(cCharAt);
            }
            i++;
        }
        String string2 = sb.toString();
        if (string2.isEmpty()) {
            pt1.m6581o(hl0.m3742g("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
            return null;
        }
        arrayList.add(string2);
        return new nk0(arrayList);
    }

    @Override // p000.AbstractC0836sg
    /* JADX INFO: renamed from: q */
    public final String mo5642q() {
        char cCharAt;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            List list = this.f11958a;
            if (i >= list.size()) {
                return sb.toString();
            }
            if (i > 0) {
                sb.append(".");
            }
            String strReplace = ((String) list.get(i)).replace("\\", "\\\\").replace("`", "\\`");
            if (strReplace.isEmpty() || ((cCharAt = strReplace.charAt(0)) != '_' && ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z')))) {
                strReplace = "`" + strReplace + '`';
                break;
                break;
            }
            for (int i2 = 1; i2 < strReplace.length(); i2++) {
                char cCharAt2 = strReplace.charAt(i2);
                if (cCharAt2 != '_' && ((cCharAt2 < 'a' || cCharAt2 > 'z') && ((cCharAt2 < 'A' || cCharAt2 > 'Z') && (cCharAt2 < '0' || cCharAt2 > '9')))) {
                    strReplace = "`" + strReplace + '`';
                    break;
                }
            }
            sb.append(strReplace);
            i++;
        }
    }

    @Override // p000.AbstractC0836sg
    /* JADX INFO: renamed from: t */
    public final AbstractC0836sg mo5643t(List list) {
        return new nk0(list);
    }
}

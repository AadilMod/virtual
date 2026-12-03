package p000;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ft2 {

    /* JADX INFO: renamed from: a */
    public final HashMap f4211a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final String m3149a(String str) {
        String strConcat = str.concat("<value>: null\n");
        HashMap map = this.f4211a;
        if (map.isEmpty()) {
            return li2.m5068i(strConcat, str, "<empty>");
        }
        for (Map.Entry entry : map.entrySet()) {
            strConcat = strConcat + str + entry.getKey() + ":\n" + ((ft2) entry.getValue()).m3149a(str.concat("\t")) + "\n";
        }
        return strConcat;
    }
}

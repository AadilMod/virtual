package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class dg1 {

    /* JADX INFO: renamed from: a */
    public final String f2993a;

    /* JADX INFO: renamed from: b */
    public final y31 f2994b;

    /* JADX INFO: renamed from: c */
    public final y31 f2995c;

    public dg1(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.f2993a = str;
        this.f2994b = y31.m8731y(arrayList);
        this.f2995c = y31.m8731y(arrayList2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName());
        sb.append("(");
        return li2.m5071l(sb, this.f2993a, ")");
    }
}

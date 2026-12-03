package p000;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class zk2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f15593a = 0;

    static {
        Pattern.compile("\\$\\{(.*?)\\}");
    }

    /* JADX INFO: renamed from: a */
    public static String m9217a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }
}

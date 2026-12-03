package p000;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class m03 {

    /* JADX INFO: renamed from: a */
    public static boolean f7574a;

    /* JADX INFO: renamed from: b */
    public static Method f7575b;

    /* JADX INFO: renamed from: c */
    public static final boolean f7576c;

    static {
        f7576c = Build.VERSION.SDK_INT >= 27;
    }
}

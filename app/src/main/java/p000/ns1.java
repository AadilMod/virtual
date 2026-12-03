package p000;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class ns1 {

    /* JADX INFO: renamed from: c */
    public static String f8669c;

    /* JADX INFO: renamed from: f */
    public static ms1 f8672f;

    /* JADX INFO: renamed from: a */
    public final NotificationManager f8673a;

    /* JADX INFO: renamed from: b */
    public static final Object f8668b = new Object();

    /* JADX INFO: renamed from: d */
    public static HashSet f8670d = new HashSet();

    /* JADX INFO: renamed from: e */
    public static final Object f8671e = new Object();

    public ns1(Context context) {
        this.f8673a = (NotificationManager) context.getSystemService("notification");
    }
}

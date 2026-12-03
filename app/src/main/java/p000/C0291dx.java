package p000;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.ContentInfo;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: dx */
/* JADX INFO: loaded from: classes.dex */
public final class C0291dx implements InterfaceC0255cx, InterfaceC0328ex {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3212a;

    /* JADX INFO: renamed from: b */
    public Object f3213b;

    /* JADX INFO: renamed from: c */
    public int f3214c;

    /* JADX INFO: renamed from: d */
    public int f3215d;

    /* JADX INFO: renamed from: e */
    public Comparable f3216e;

    /* JADX INFO: renamed from: f */
    public Object f3217f;

    public C0291dx(C0291dx c0291dx) {
        this.f3212a = 1;
        ClipData clipData = (ClipData) c0291dx.f3213b;
        clipData.getClass();
        this.f3213b = clipData;
        int i = c0291dx.f3214c;
        if (i < 0) {
            Locale locale = Locale.US;
            pt1.m6581o("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (i > 5) {
            Locale locale2 = Locale.US;
            pt1.m6581o("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.f3214c = i;
        int i2 = c0291dx.f3215d;
        if ((i2 & 1) != i2) {
            C0933v1.m7862i("Requested flags 0x", Integer.toHexString(i2), ", but only 0x", Integer.toHexString(1), " are allowed");
            throw null;
        }
        this.f3215d = i2;
        this.f3216e = (Uri) c0291dx.f3216e;
        this.f3217f = (Bundle) c0291dx.f3217f;
    }

    /* JADX INFO: renamed from: b */
    public static String m2408b(hm0 hm0Var) {
        hm0Var.m3763b();
        vn0 vn0Var = hm0Var.f5068c;
        String str = vn0Var.f13462e;
        if (str != null) {
            return str;
        }
        hm0Var.m3763b();
        String str2 = vn0Var.f13459b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m2409a() {
        try {
            if (((String) this.f3216e) == null) {
                m2415i();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (String) this.f3216e;
    }

    @Override // p000.InterfaceC0255cx
    public C0365fx build() {
        return new C0365fx(new C0291dx(this));
    }

    @Override // p000.InterfaceC0328ex
    /* JADX INFO: renamed from: c */
    public int mo2410c() {
        return this.f3214c;
    }

    @Override // p000.InterfaceC0255cx
    /* JADX INFO: renamed from: d */
    public void mo2056d(Uri uri) {
        this.f3216e = uri;
    }

    @Override // p000.InterfaceC0328ex
    /* JADX INFO: renamed from: e */
    public ClipData mo2411e() {
        return (ClipData) this.f3213b;
    }

    /* JADX INFO: renamed from: f */
    public synchronized int m2412f() {
        PackageInfo packageInfoM2413g;
        try {
            if (this.f3214c == 0 && (packageInfoM2413g = m2413g("com.google.android.gms")) != null) {
                this.f3214c = packageInfoM2413g.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f3214c;
    }

    /* JADX INFO: renamed from: g */
    public PackageInfo m2413g(String str) {
        try {
            return ((Context) this.f3213b).getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Failed to find package " + e);
            return null;
        }
    }

    @Override // p000.InterfaceC0328ex
    public int getFlags() {
        return this.f3215d;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004c A[Catch: all -> 0x0027, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x000a, B:10:0x001d, B:15:0x0029, B:17:0x002f, B:19:0x0041, B:21:0x0047, B:24:0x004c, B:26:0x005f, B:28:0x0065, B:31:0x006a, B:33:0x0077, B:35:0x007c, B:34:0x007a), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x006a A[Catch: all -> 0x0027, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x000a, B:10:0x001d, B:15:0x0029, B:17:0x002f, B:19:0x0041, B:21:0x0047, B:24:0x004c, B:26:0x005f, B:28:0x0065, B:31:0x006a, B:33:0x0077, B:35:0x007c, B:34:0x007a), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[Catch: all -> 0x0027, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x000a, B:10:0x001d, B:15:0x0029, B:17:0x002f, B:19:0x0041, B:21:0x0047, B:24:0x004c, B:26:0x005f, B:28:0x0065, B:31:0x006a, B:33:0x0077, B:35:0x007c, B:34:0x007a), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007a A[Catch: all -> 0x0027, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x000a, B:10:0x001d, B:15:0x0029, B:17:0x002f, B:19:0x0041, B:21:0x0047, B:24:0x004c, B:26:0x005f, B:28:0x0065, B:31:0x006a, B:33:0x0077, B:35:0x007c, B:34:0x007a), top: B:42:0x0001 }] */
    /* JADX INFO: renamed from: h */
    public boolean m2414h() {
        int i;
        List<ResolveInfo> listQueryBroadcastReceivers;
        synchronized (this) {
            i = this.f3215d;
            if (i == 0) {
                PackageManager packageManager = ((Context) this.f3213b).getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
                    i = 0;
                } else if (e20.m2509B()) {
                    Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent.setPackage("com.google.android.gms");
                    listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (listQueryBroadcastReceivers != null) {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        if (e20.m2509B()) {
                            this.f3215d = 2;
                        } else {
                            this.f3215d = 1;
                        }
                        i = this.f3215d;
                    } else {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        if (e20.m2509B()) {
                            this.f3215d = 2;
                        } else {
                            this.f3215d = 1;
                        }
                        i = this.f3215d;
                    }
                } else {
                    Intent intent2 = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent2.setPackage("com.google.android.gms");
                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent2, 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
                        Intent intent3 = new Intent("com.google.iid.TOKEN_REQUEST");
                        intent3.setPackage("com.google.android.gms");
                        listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent3, 0);
                        if (listQueryBroadcastReceivers != null || listQueryBroadcastReceivers.size() <= 0) {
                            Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                            if (e20.m2509B()) {
                                this.f3215d = 2;
                            } else {
                                this.f3215d = 1;
                            }
                            i = this.f3215d;
                        } else {
                            this.f3215d = 2;
                            i = 2;
                        }
                    } else {
                        this.f3215d = 1;
                        i = 1;
                    }
                }
            }
        }
        return i != 0;
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m2415i() {
        PackageInfo packageInfoM2413g = m2413g(((Context) this.f3213b).getPackageName());
        if (packageInfoM2413g != null) {
            this.f3216e = Integer.toString(packageInfoM2413g.versionCode);
            this.f3217f = packageInfoM2413g.versionName;
        }
    }

    @Override // p000.InterfaceC0328ex
    /* JADX INFO: renamed from: j */
    public ContentInfo mo2416j() {
        return null;
    }

    @Override // p000.InterfaceC0255cx
    /* JADX INFO: renamed from: l */
    public void mo2057l(int i) {
        this.f3215d = i;
    }

    @Override // p000.InterfaceC0255cx
    public void setExtras(Bundle bundle) {
        this.f3217f = bundle;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.f3212a) {
            case 1:
                Uri uri = (Uri) this.f3216e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.f3213b).getDescription());
                sb.append(", source=");
                int i = this.f3214c;
                if (i == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i != 4) {
                    strValueOf = i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i2 = this.f3215d;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return li2.m5071l(sb, ((Bundle) this.f3217f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public C0291dx(Context context) {
        this.f3212a = 2;
        this.f3215d = 0;
        this.f3213b = context;
    }

    public /* synthetic */ C0291dx() {
        this.f3212a = 0;
    }
}

package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: mk */
/* JADX INFO: loaded from: classes.dex */
public final class C0609mk {

    /* JADX INFO: renamed from: a */
    public int f7885a;

    /* JADX INFO: renamed from: b */
    public int f7886b;

    /* JADX INFO: renamed from: c */
    public Object f7887c;

    public C0609mk(Context context, XmlResourceParser xmlResourceParser) {
        this.f7887c = new ArrayList();
        this.f7886b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), c32.f1560h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.f7885a = typedArrayObtainStyledAttributes.getResourceId(index, this.f7885a);
            } else if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f7886b);
                this.f7886b = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new C0927uw().m7823a(context, resourceId);
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public C0490jc m5376a() {
        return ((lg0) ((List) this.f7887c).get(this.f7885a)).f7228b;
    }

    /* JADX INFO: renamed from: b */
    public void m5377b() {
        this.f7885a = 0;
        this.f7886b = 0;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050 A[Catch: all -> 0x002e, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0025, B:14:0x0030, B:16:0x0037, B:18:0x0049, B:26:0x006a, B:21:0x0050, B:23:0x0063, B:29:0x006e, B:33:0x007d), top: B:38:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX INFO: renamed from: c */
    public synchronized int m5378c() {
        List<ResolveInfo> listQueryBroadcastReceivers;
        int i = this.f7886b;
        if (i != 0) {
            return i;
        }
        Context context = (Context) this.f7887c;
        PackageManager packageManager = context.getPackageManager();
        if (w33.m8130a(context).f8298b.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i2 = 1;
        if (e20.m2509B()) {
            Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
            intent.setPackage("com.google.android.gms");
            listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers != null) {
            }
            Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
            if (true != e20.m2509B()) {
                i2 = 2;
            }
            this.f7886b = i2;
            return i2;
        }
        Intent intent2 = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent2, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            Intent intent3 = new Intent("com.google.iid.TOKEN_REQUEST");
            intent3.setPackage("com.google.android.gms");
            listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent3, 0);
            if (listQueryBroadcastReceivers != null || listQueryBroadcastReceivers.isEmpty()) {
                Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
                if (true != e20.m2509B()) {
                    i2 = 2;
                }
                this.f7886b = i2;
                return i2;
            }
            i2 = 2;
        }
        this.f7886b = i2;
        return i2;
    }

    /* JADX INFO: renamed from: d */
    public synchronized int m5379d() {
        PackageInfo packageInfo;
        if (this.f7885a == 0) {
            try {
                packageInfo = w33.m8130a((Context) this.f7887c).f8298b.getPackageManager().getPackageInfo("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("Metadata", "Failed to find package ".concat(e.toString()));
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.f7885a = packageInfo.versionCode;
            }
        }
        return this.f7885a;
    }

    public C0609mk() {
        this.f7887c = new C0609mk[256];
        this.f7885a = 0;
        this.f7886b = 0;
    }
}

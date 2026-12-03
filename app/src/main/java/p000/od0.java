package p000;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class od0 {

    /* JADX INFO: renamed from: c */
    public static Boolean f8942c = null;

    /* JADX INFO: renamed from: d */
    public static String f8943d = null;

    /* JADX INFO: renamed from: e */
    public static boolean f8944e = false;

    /* JADX INFO: renamed from: f */
    public static int f8945f = -1;

    /* JADX INFO: renamed from: g */
    public static Boolean f8946g;

    /* JADX INFO: renamed from: k */
    public static wm3 f8950k;

    /* JADX INFO: renamed from: l */
    public static kn3 f8951l;

    /* JADX INFO: renamed from: a */
    public final Context f8952a;

    /* JADX INFO: renamed from: h */
    public static final ThreadLocal f8947h = new ThreadLocal();

    /* JADX INFO: renamed from: i */
    public static final gj0 f8948i = new gj0(8);

    /* JADX INFO: renamed from: j */
    public static final vh1 f8949j = new vh1(23);

    /* JADX INFO: renamed from: b */
    public static final rk3 f8941b = new rk3(3);

    public od0(Context context) {
        this.f8952a = context;
    }

    /* JADX INFO: renamed from: a */
    public static int m5846a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(str.length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (gf2.m3360n(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + str.length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(str.length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e0 A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01e8 A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01f0 A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01fa A[Catch: all -> 0x01f8, TRY_ENTER, TryCatch #4 {, blocks: (B:38:0x00bc, B:40:0x00c2, B:41:0x00c4, B:108:0x01fa, B:109:0x0201), top: B:156:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:126:0x025c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0262  */
    /* JADX WARN: Code duplicated, block: B:130:0x026b  */
    /* JADX WARN: Code duplicated, block: B:135:0x027c A[Catch: all -> 0x0085, TryCatch #3 {all -> 0x0085, blocks: (B:7:0x0049, B:11:0x007e, B:18:0x008a, B:22:0x0091, B:35:0x00b7, B:112:0x0204, B:113:0x020b, B:116:0x020e, B:117:0x020f, B:118:0x0216, B:119:0x0217, B:121:0x023d, B:123:0x024c, B:133:0x0274, B:134:0x027b, B:135:0x027c, B:136:0x029a, B:137:0x029b, B:138:0x02da), top: B:155:0x0049, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0091 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #3 {all -> 0x0085, blocks: (B:7:0x0049, B:11:0x007e, B:18:0x008a, B:22:0x0091, B:35:0x00b7, B:112:0x0204, B:113:0x020b, B:116:0x020e, B:117:0x020f, B:118:0x0216, B:119:0x0217, B:121:0x023d, B:123:0x024c, B:133:0x0274, B:134:0x027b, B:135:0x027c, B:136:0x029a, B:137:0x029b, B:138:0x02da), top: B:155:0x0049, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2 A[Catch: all -> 0x01f8, TryCatch #4 {, blocks: (B:38:0x00bc, B:40:0x00c2, B:41:0x00c4, B:108:0x01fa, B:109:0x0201), top: B:156:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:80:0x015a A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0165 A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:87:0x017f A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0191 A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0199 A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01a8 A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01b2 A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01c2 A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01d7 A[Catch: all -> 0x011c, ld0 -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, ld0 -> 0x011f, all -> 0x011c, blocks: (B:37:0x00bb, B:43:0x00c7, B:45:0x00ce, B:46:0x00e4, B:50:0x00ea, B:52:0x00f2, B:54:0x00f6, B:55:0x0102, B:62:0x010f, B:70:0x0138, B:72:0x0140, B:73:0x0147, B:74:0x014e, B:69:0x0125, B:77:0x0151, B:78:0x0152, B:79:0x0159, B:80:0x015a, B:81:0x0161, B:84:0x0164, B:85:0x0165, B:87:0x017f, B:89:0x0191, B:91:0x0199, B:97:0x01d1, B:99:0x01d7, B:100:0x01e0, B:101:0x01e7, B:92:0x01a8, B:93:0x01af, B:95:0x01b2, B:96:0x01c2, B:102:0x01e8, B:103:0x01ef, B:104:0x01f0, B:105:0x01f7, B:111:0x0203), top: B:161:0x00bb }] */
    /* JADX INFO: renamed from: b */
    public static od0 m5847b(Context context, rk3 rk3Var) throws Throwable {
        long j;
        od0 od0Var;
        Cursor cursor;
        int i;
        Boolean bool;
        wm3 wm3VarM5851f;
        int i2;
        IObjectWrapper iObjectWrapperM8289k;
        Object objUnwrap;
        hm3 hm3Var;
        kn3 kn3Var;
        hm3 hm3Var2;
        boolean z;
        IObjectWrapper iObjectWrapperM4840k;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new ld0("null application Context");
        }
        ThreadLocal threadLocal = f8947h;
        hm3 hm3Var3 = (hm3) threadLocal.get();
        hm3 hm3Var4 = new hm3();
        threadLocal.set(hm3Var4);
        gj0 gj0Var = f8948i;
        Long l = (Long) gj0Var.get();
        long jLongValue = l.longValue();
        try {
            gj0Var.set(Long.valueOf(SystemClock.uptimeMillis()));
            nd0 nd0VarM7042a = rk3Var.m7042a(context, f8949j);
            j = jLongValue;
            try {
                new StringBuilder("com.google.android.gms.providerinstaller.dynamite".length() + 26 + String.valueOf(nd0VarM7042a.f8388a).length() + 19 + "com.google.android.gms.providerinstaller.dynamite".length() + 1 + String.valueOf(nd0VarM7042a.f8389b).length());
                int i3 = nd0VarM7042a.f8390c;
                if (i3 != 0) {
                    if (i3 != -1) {
                        if (i3 == 1 || nd0VarM7042a.f8389b != 0) {
                            if (i3 == -1) {
                                "Selected local version of ".concat("com.google.android.gms.providerinstaller.dynamite");
                                od0 od0Var2 = new od0(applicationContext);
                                if (j == 0) {
                                    gj0Var.remove();
                                } else {
                                    gj0Var.set(l);
                                }
                                cursor2 = hm3Var4.f5077a;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                threadLocal.set(hm3Var3);
                                return od0Var2;
                            }
                            if (i3 == 1) {
                                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 36);
                                sb.append("VersionPolicy returned invalid code:");
                                sb.append(i3);
                                throw new ld0(sb.toString());
                            }
                            try {
                                i = nd0VarM7042a.f8389b;
                                try {
                                    synchronized (od0.class) {
                                        if (m5848c(context)) {
                                            throw new ld0("Remote loading disabled");
                                        }
                                        bool = f8942c;
                                    }
                                    if (bool != null) {
                                        throw new ld0("Failed to determine which loading route to use.");
                                    }
                                    if (bool.booleanValue()) {
                                        new StringBuilder("com.google.android.gms.providerinstaller.dynamite".length() + 40 + String.valueOf(i).length());
                                        synchronized (od0.class) {
                                            kn3Var = f8951l;
                                        }
                                        if (kn3Var != null) {
                                            throw new ld0("DynamiteLoaderV2 was not cached.");
                                        }
                                        hm3Var2 = (hm3) threadLocal.get();
                                        if (hm3Var2 != null || hm3Var2.f5077a == null) {
                                            throw new ld0("No result cursor");
                                        }
                                        Context applicationContext2 = context.getApplicationContext();
                                        Cursor cursor3 = hm3Var2.f5077a;
                                        ObjectWrapper.wrap(null);
                                        synchronized (od0.class) {
                                            z = f8945f >= 2;
                                        }
                                        if (z) {
                                            iObjectWrapperM4840k = kn3Var.m4841l(ObjectWrapper.wrap(applicationContext2), i, ObjectWrapper.wrap(cursor3));
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                            iObjectWrapperM4840k = kn3Var.m4840k(ObjectWrapper.wrap(applicationContext2), i, ObjectWrapper.wrap(cursor3));
                                        }
                                        Context context2 = (Context) ObjectWrapper.unwrap(iObjectWrapperM4840k);
                                        if (context2 == null) {
                                            throw new ld0("Failed to get module context");
                                        }
                                        od0Var = new od0(context2);
                                    } else {
                                        new StringBuilder("com.google.android.gms.providerinstaller.dynamite".length() + 40 + String.valueOf(i).length());
                                        wm3VarM5851f = m5851f(context);
                                        if (wm3VarM5851f != null) {
                                            throw new ld0("Failed to create IDynamiteLoader.");
                                        }
                                        Parcel parcelM7637g = wm3VarM5851f.m7637g(wm3VarM5851f.m7638h(), 6);
                                        i2 = parcelM7637g.readInt();
                                        parcelM7637g.recycle();
                                        if (i2 >= 3) {
                                            hm3Var = (hm3) threadLocal.get();
                                            if (hm3Var != null) {
                                                throw new ld0("No cached result cursor holder");
                                            }
                                            iObjectWrapperM8289k = wm3VarM5851f.m8292n(ObjectWrapper.wrap(context), i, ObjectWrapper.wrap(hm3Var.f5077a));
                                        } else if (i2 == 2) {
                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                            iObjectWrapperM8289k = wm3VarM5851f.m8290l(ObjectWrapper.wrap(context), i);
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                            iObjectWrapperM8289k = wm3VarM5851f.m8289k(ObjectWrapper.wrap(context), i);
                                        }
                                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperM8289k);
                                        if (objUnwrap != null) {
                                            throw new ld0("Failed to load remote module.");
                                        }
                                        od0Var = new od0((Context) objUnwrap);
                                    }
                                    if (j == 0) {
                                        f8948i.remove();
                                    } else {
                                        f8948i.set(l);
                                    }
                                    cursor = hm3Var4.f5077a;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    f8947h.set(hm3Var3);
                                    return od0Var;
                                } catch (RemoteException e) {
                                    throw new ld0("Failed to load remote module.", e);
                                } catch (ld0 e2) {
                                    throw e2;
                                } catch (Throwable th) {
                                    throw new ld0("Failed to load remote module.", th);
                                }
                            } catch (ld0 e3) {
                                String message = e3.getMessage();
                                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb2.append("Failed to load remote module: ");
                                sb2.append(message);
                                Log.w("DynamiteModule", sb2.toString());
                                int i4 = nd0VarM7042a.f8388a;
                                if (i4 == 0 || rk3Var.m7042a(context, new dv1(i4, 3, (byte) 0)).f8390c != -1) {
                                    throw new ld0("Remote load failed. No local fallback found.", e3);
                                }
                                "Selected local version of ".concat("com.google.android.gms.providerinstaller.dynamite");
                                od0Var = new od0(applicationContext);
                            }
                        }
                    } else if (nd0VarM7042a.f8388a != 0) {
                        i3 = -1;
                        if (i3 == 1) {
                        }
                        if (i3 == -1) {
                            "Selected local version of ".concat("com.google.android.gms.providerinstaller.dynamite");
                            od0 od0Var3 = new od0(applicationContext);
                            if (j == 0) {
                                gj0Var.remove();
                            } else {
                                gj0Var.set(l);
                            }
                            cursor2 = hm3Var4.f5077a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(hm3Var3);
                            return od0Var3;
                        }
                        if (i3 == 1) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i3).length() + 36);
                            sb3.append("VersionPolicy returned invalid code:");
                            sb3.append(i3);
                            throw new ld0(sb3.toString());
                        }
                        i = nd0VarM7042a.f8389b;
                        synchronized (od0.class) {
                            if (m5848c(context)) {
                                throw new ld0("Remote loading disabled");
                            }
                            bool = f8942c;
                            if (bool != null) {
                                throw new ld0("Failed to determine which loading route to use.");
                            }
                            if (bool.booleanValue()) {
                                new StringBuilder("com.google.android.gms.providerinstaller.dynamite".length() + 40 + String.valueOf(i).length());
                                synchronized (od0.class) {
                                    kn3Var = f8951l;
                                    if (kn3Var != null) {
                                        throw new ld0("DynamiteLoaderV2 was not cached.");
                                    }
                                    hm3Var2 = (hm3) threadLocal.get();
                                    if (hm3Var2 != null) {
                                    }
                                    throw new ld0("No result cursor");
                                }
                            }
                            new StringBuilder("com.google.android.gms.providerinstaller.dynamite".length() + 40 + String.valueOf(i).length());
                            wm3VarM5851f = m5851f(context);
                            if (wm3VarM5851f != null) {
                                throw new ld0("Failed to create IDynamiteLoader.");
                            }
                            Parcel parcelM7637g2 = wm3VarM5851f.m7637g(wm3VarM5851f.m7638h(), 6);
                            i2 = parcelM7637g2.readInt();
                            parcelM7637g2.recycle();
                            if (i2 >= 3) {
                                hm3Var = (hm3) threadLocal.get();
                                if (hm3Var != null) {
                                    throw new ld0("No cached result cursor holder");
                                }
                                iObjectWrapperM8289k = wm3VarM5851f.m8292n(ObjectWrapper.wrap(context), i, ObjectWrapper.wrap(hm3Var.f5077a));
                            } else if (i2 == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                iObjectWrapperM8289k = wm3VarM5851f.m8290l(ObjectWrapper.wrap(context), i);
                            } else {
                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                iObjectWrapperM8289k = wm3VarM5851f.m8289k(ObjectWrapper.wrap(context), i);
                            }
                            objUnwrap = ObjectWrapper.unwrap(iObjectWrapperM8289k);
                            if (objUnwrap != null) {
                                throw new ld0("Failed to load remote module.");
                            }
                            od0Var = new od0((Context) objUnwrap);
                            if (j == 0) {
                                f8948i.remove();
                            } else {
                                f8948i.set(l);
                            }
                            cursor = hm3Var4.f5077a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            f8947h.set(hm3Var3);
                            return od0Var;
                        }
                    }
                }
                int i5 = nd0VarM7042a.f8388a;
                int i6 = nd0VarM7042a.f8389b;
                StringBuilder sb4 = new StringBuilder("com.google.android.gms.providerinstaller.dynamite".length() + 46 + String.valueOf(i5).length() + 23 + String.valueOf(i6).length() + 1);
                sb4.append("No acceptable module com.google.android.gms.providerinstaller.dynamite found. Local version is ");
                sb4.append(i5);
                sb4.append(" and remote version is ");
                sb4.append(i6);
                sb4.append(".");
                throw new ld0(sb4.toString());
            } catch (Throwable th2) {
                th = th2;
                if (j == 0) {
                    f8948i.remove();
                } else {
                    f8948i.set(l);
                }
                Cursor cursor4 = hm3Var4.f5077a;
                if (cursor4 != null) {
                    cursor4.close();
                }
                f8947h.set(hm3Var3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j = jLongValue;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5848c(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f8946g)) {
            return true;
        }
        boolean z = false;
        if (f8946g == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? 268435456 : 0);
            if (xy0.f14629b.m8698c(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            f8946g = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                f8944e = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x013a A[PHI: r3
      0x013a: PHI (r3v7 boolean) = (r3v6 boolean), (r3v9 boolean) binds: [B:58:0x00f1, B:83:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: d */
    public static int m5849d(Context context, boolean z, boolean z2) throws Throwable {
        Exception exc;
        Throwable th;
        MatrixCursor matrixCursor;
        boolean z3;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z4 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath("com.google.android.gms.providerinstaller.dynamite").appendQueryParameter("requestStartUptime", String.valueOf(((Long) f8948i.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z5 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i = 0; i < count; i++) {
                                    if (!cursorQuery.moveToPosition(i)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i2 = 0; i2 < columnCount; i2++) {
                                        int type = cursorQuery.getType(i2);
                                        if (type == 0) {
                                            objArr[i2] = null;
                                        } else if (type == 1) {
                                            objArr[i2] = Long.valueOf(cursorQuery.getLong(i2));
                                        } else if (type == 2) {
                                            objArr[i2] = Double.valueOf(cursorQuery.getDouble(i2));
                                        } else if (type == 3) {
                                            objArr[i2] = cursorQuery.getString(i2);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i2] = cursorQuery.getBlob(i2);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th2) {
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i3 = matrixCursor.getInt(0);
                            if (i3 > 0) {
                                synchronized (od0.class) {
                                    try {
                                        f8943d = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f8945f = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z3 = matrixCursor.getInt(columnIndex2) != 0;
                                            f8944e = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                hm3 hm3Var = (hm3) f8947h.get();
                                if (hm3Var == null || hm3Var.f5077a != null) {
                                    z4 = false;
                                } else {
                                    hm3Var.f5077a = matrixCursor;
                                }
                                z5 = z3;
                                matrixCursor2 = z4 ? null : matrixCursor;
                            }
                            if (z2 && z5) {
                                throw new ld0("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor2 != null) {
                                matrixCursor2.close();
                            }
                            return i3;
                        }
                    } catch (Exception e) {
                        exc = e;
                        if (exc instanceof ld0) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new ld0(sb.toString(), exc);
                    } catch (Throwable th6) {
                        th = th6;
                        matrixCursor2 = matrixCursor;
                        if (matrixCursor2 == null) {
                            throw th;
                        }
                        matrixCursor2.close();
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new ld0("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e2) {
            exc = e2;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m5850e(ClassLoader classLoader) throws ld0 {
        try {
            kn3 kn3Var = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                kn3Var = iInterfaceQueryLocalInterface instanceof kn3 ? (kn3) iInterfaceQueryLocalInterface : new kn3(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 3);
            }
            f8951l = kn3Var;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new ld0("Failed to instantiate dynamite loader", e);
        }
    }

    /* JADX INFO: renamed from: f */
    public static wm3 m5851f(Context context) {
        wm3 wm3Var;
        synchronized (od0.class) {
            wm3 wm3Var2 = f8950k;
            if (wm3Var2 != null) {
                return wm3Var2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    wm3Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    wm3Var = iInterfaceQueryLocalInterface instanceof wm3 ? (wm3) iInterfaceQueryLocalInterface : new wm3(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 3);
                }
                if (wm3Var != null) {
                    f8950k = wm3Var;
                    return wm3Var;
                }
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }
}

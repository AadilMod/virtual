package p000;

import android.accounts.AuthenticatorDescription;
import android.content.Context;
import android.os.Bundle;
import com.aadil.gamespace.GameSpaceCore;
import com.aadil.gamespace.core.env.BEnvironment;
import com.aadil.gamespace.core.system.accounts.IBAccountManagerService;
import com.aadil.gamespace.fake.frameworks.BUserManager;
import com.aadil.virtual.helper.VaGoogle$startAddAccountImpl$response$1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zz0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15784a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ i01 f15785b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f15786c;

    public /* synthetic */ zz0(int i, i01 i01Var) {
        this.f15784a = 3;
        this.f15786c = i;
        this.f15785b = i01Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:102:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:103:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:104:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:108:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:110:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:117:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:121:0x0310  */
    /* JADX WARN: Code duplicated, block: B:123:0x0314  */
    /* JADX WARN: Code duplicated, block: B:125:0x0318  */
    /* JADX WARN: Code duplicated, block: B:127:0x031e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0339  */
    /* JADX WARN: Code duplicated, block: B:131:0x0341  */
    /* JADX WARN: Code duplicated, block: B:133:0x0345  */
    /* JADX WARN: Code duplicated, block: B:135:0x0350  */
    /* JADX WARN: Code duplicated, block: B:137:0x0356  */
    /* JADX WARN: Code duplicated, block: B:138:0x036c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0370  */
    /* JADX WARN: Code duplicated, block: B:142:0x0376  */
    /* JADX WARN: Code duplicated, block: B:145:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:147:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:233:0x0267 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:29:0x0105  */
    /* JADX WARN: Code duplicated, block: B:33:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0112 A[Catch: all -> 0x010b, TryCatch #3 {all -> 0x010b, blocks: (B:27:0x00f9, B:34:0x0112, B:35:0x011f, B:38:0x0132, B:40:0x0138, B:41:0x013a), top: B:225:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x011f A[Catch: all -> 0x010b, TRY_LEAVE, TryCatch #3 {all -> 0x010b, blocks: (B:27:0x00f9, B:34:0x0112, B:35:0x011f, B:38:0x0132, B:40:0x0138, B:41:0x013a), top: B:225:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0132 A[Catch: all -> 0x010b, TRY_ENTER, TryCatch #3 {all -> 0x010b, blocks: (B:27:0x00f9, B:34:0x0112, B:35:0x011f, B:38:0x0132, B:40:0x0138, B:41:0x013a), top: B:225:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0138 A[Catch: all -> 0x010b, TryCatch #3 {all -> 0x010b, blocks: (B:27:0x00f9, B:34:0x0112, B:35:0x011f, B:38:0x0132, B:40:0x0138, B:41:0x013a), top: B:225:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0144  */
    /* JADX WARN: Code duplicated, block: B:50:0x015f A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:45:0x0146, B:48:0x0155, B:50:0x015f, B:51:0x017a, B:55:0x01b5, B:58:0x01cb, B:59:0x01d0, B:60:0x01d1, B:61:0x01d9), top: B:221:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x017a A[Catch: all -> 0x0152, TRY_LEAVE, TryCatch #0 {all -> 0x0152, blocks: (B:45:0x0146, B:48:0x0155, B:50:0x015f, B:51:0x017a, B:55:0x01b5, B:58:0x01cb, B:59:0x01d0, B:60:0x01d1, B:61:0x01d9), top: B:221:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x01cb A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:45:0x0146, B:48:0x0155, B:50:0x015f, B:51:0x017a, B:55:0x01b5, B:58:0x01cb, B:59:0x01d0, B:60:0x01d1, B:61:0x01d9), top: B:221:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01d1 A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:45:0x0146, B:48:0x0155, B:50:0x015f, B:51:0x017a, B:55:0x01b5, B:58:0x01cb, B:59:0x01d0, B:60:0x01d1, B:61:0x01d9), top: B:221:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0207  */
    /* JADX WARN: Code duplicated, block: B:69:0x0214  */
    /* JADX WARN: Code duplicated, block: B:71:0x0218  */
    /* JADX WARN: Code duplicated, block: B:72:0x023c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0240  */
    /* JADX WARN: Code duplicated, block: B:77:0x0245  */
    /* JADX WARN: Code duplicated, block: B:79:0x024b  */
    /* JADX WARN: Code duplicated, block: B:90:0x026d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0273  */
    /* JADX WARN: Code duplicated, block: B:93:0x0286  */
    /* JADX WARN: Code duplicated, block: B:95:0x028a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0292  */
    /* JADX WARN: Code duplicated, block: B:99:0x0298  */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x031e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:137:0x0356, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x0376, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x00c9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x0112, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x015f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0218, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x0273, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:99:0x0298, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    @Override // p000.tt0
    public final Object invoke() throws InterruptedException {
        boolean z;
        String strM3743h;
        cx2 cx2Var;
        Context context;
        ?? r21;
        String strM3743h2;
        ?? r22;
        String str;
        File file;
        int i;
        Context context2;
        Context context3;
        Context context4;
        String strM3922a0;
        Context context5;
        int i2;
        String str2;
        String str3;
        StringBuilder sb;
        Context context6;
        Context context7;
        boolean zM2430o;
        IBAccountManagerService iBAccountManagerServiceAsInterface;
        AuthenticatorDescription[] authenticatorTypes;
        ArrayList arrayList;
        int length;
        int i3;
        ?? r23;
        VaGoogle$startAddAccountImpl$response$1 vaGoogle$startAddAccountImpl$response$1;
        Bundle bundle;
        IBAccountManagerService iBAccountManagerServiceAsInterface2;
        int i4 = 6;
        String str4 = null;
        int i5 = 0;
        switch (this.f15784a) {
            case 0:
                bx2 bx2Var = bx2.f1481b;
                i01 i01Var = this.f15785b;
                int i6 = this.f15786c;
                dx2 dx2Var = dx2.f3223a;
                Context context8 = i01Var.f5309f0;
                if (context8 == null) {
                    mb1.m5284A("appCtx");
                    throw null;
                }
                if (i6 == 0) {
                    strM3743h = "Slot 0 can't be removed";
                } else {
                    bx2 bx2VarM2437v = dx2.m2437v(context8, i6);
                    if (bx2VarM2437v != bx2Var || dx2.m2439x(context8).size() > 1) {
                        try {
                            BUserManager.get().deleteUser(i6);
                            z = !e20.m2531Y().contains(Integer.valueOf(i6));
                        } catch (Throwable unused) {
                            z = false;
                        }
                        try {
                            if (z) {
                                context8.getApplicationContext().getSharedPreferences("va_prefs", 0).edit().remove("slot_kind_" + i6).remove("slot_name_" + i6).apply();
                                if (bx2VarM2437v == bx2.f1480a && dx2.m2418b(context8) == i6) {
                                    context8.getApplicationContext().getSharedPreferences("va_prefs", 0).edit().putInt("active_slot", 0).apply();
                                }
                                if (bx2VarM2437v == bx2Var && dx2.m2417a(context8) == i6 && (cx2Var = (cx2) AbstractC0617ms.m5427M(dx2.m2439x(context8))) != null) {
                                    dx2 dx2Var2 = dx2.f3223a;
                                    dx2.m2435t(context8, cx2Var.f2749a);
                                }
                                strM3743h = "Removed slot " + i6;
                            } else {
                                strM3743h = "Could not remove slot " + i6;
                            }
                        } catch (Throwable th) {
                            File file2 = C0661nz.f8742a;
                            String strM5066g = li2.m5066g("Remove slot ", i6, " failed");
                            File file3 = C0661nz.f8742a;
                            if (file3 != null) {
                                C0661nz.m5721S(file3, "SLOT", strM5066g, th);
                            }
                            strM3743h = hl0.m3743h("Remove slot failed: ", th.getClass().getSimpleName(), " ", th.getMessage());
                        }
                    } else {
                        strM3743h = "The last developer slot can't be removed";
                    }
                }
                i01Var.m3931j0(strM3743h);
                i01Var.m3928g0(true);
                return fu2.f4218a;
            case 1:
                i01 i01Var2 = this.f15785b;
                int i7 = this.f15786c;
                i01Var2.m3919X("delete", "Remove Google services?", li2.m5066g("Google services will be removed from slot ", i7, ". Games in this slot will not be able to sign in until you add them again."), new zz0(i01Var2, i7, i4));
                return fu2.f4218a;
            case 2:
                i01 i01Var3 = this.f15785b;
                int i8 = this.f15786c;
                i01Var3.m3919X("delete", li2.m5066g("Remove slot ", i8, "?"), "This deletes the slot and everything in it.", new zz0(i01Var3, i8, 5));
                return fu2.f4218a;
            case 3:
                int i9 = this.f15786c;
                i01 i01Var4 = this.f15785b;
                dx2 dx2Var3 = dx2.f3223a;
                List list = dx2.f3229g;
                StringBuilder sb2 = new StringBuilder();
                Iterator it = dx2.m2424i(i9).iterator();
                while (it.hasNext()) {
                    sb2.append(dx2.m2434s(i9, (String) it.next()));
                    sb2.append('\n');
                }
                ArrayList arrayListM5434T = AbstractC0617ms.m5434T(list, "com.google.android.play.games");
                int size = arrayListM5434T.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayListM5434T.get(i10);
                    i10++;
                    dx2.m2431p(i9, (String) obj);
                }
                try {
                    Thread.sleep(500L);
                    break;
                } catch (InterruptedException unused2) {
                }
                ArrayList arrayListM5434T2 = AbstractC0617ms.m5434T(list, "com.google.android.play.games");
                int size2 = arrayListM5434T2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayListM5434T2.get(i11);
                    i11++;
                    String str5 = (String) obj2;
                    try {
                        if (dx2.m2430o(i9, str5)) {
                            GameSpaceCore gameSpaceCore = GameSpaceCore.get();
                            gameSpaceCore.getClass();
                            gameSpaceCore.uninstallPackageAsUser(str5, i9);
                            sb2.append("removed " + str5 + " from slot " + i9 + ": " + (!dx2.m2430o(i9, str5)));
                            sb2.append('\n');
                        }
                        File dataDir = BEnvironment.getDataDir(str5, i9);
                        dataDir.getClass();
                        yl0.m8883X(dataDir);
                    } catch (Throwable th2) {
                        String simpleName = th2.getClass().getSimpleName();
                        String message = th2.getMessage();
                        StringBuilder sbM5074o = li2.m5074o("remove ", str5, ": ", simpleName, " ");
                        sbM5074o.append(message);
                        sb2.append(sbM5074o.toString());
                        sb2.append('\n');
                    }
                }
                String string = al2.m275d0(sb2.toString()).toString();
                File file4 = C0661nz.f8742a;
                String str6 = "Remove Google services, slot " + i9 + ":\n" + string;
                File file5 = C0661nz.f8742a;
                if (file5 != null) {
                    C0661nz.m5721S(file5, "GOOGLE SERVICES", str6, null);
                }
                i01Var4.m3931j0(i01Var4.m3930i0(string, "Google services removed"));
                i01Var4.m3928g0(true);
                return fu2.f4218a;
            case 4:
                i01 i01Var5 = this.f15785b;
                int i12 = this.f15786c;
                i01Var5.m3932k0(new wz0(i4, i01Var5));
                b62 b62Var = ag1.f268a;
                Context context9 = i01Var5.f5309f0;
                if (context9 == null) {
                    mb1.m5284A("appCtx");
                    throw null;
                }
                context9.getSharedPreferences("login_problems", 0).edit().remove("lastTime").apply();
                dx2 dx2Var4 = dx2.f3223a;
                if (dx2.m2433r(i12).isEmpty()) {
                    dx2.m2423g(i12);
                    File file6 = C0661nz.f8742a;
                    context = i01Var5.f5309f0;
                    if (context != null) {
                        mb1.m5284A("appCtx");
                        throw null;
                    }
                    C0661nz.m5742s(context, "ADD ACCOUNT", "Add account requested in slot " + i12 + " (Google services missing: " + dx2.m2433r(i12) + ")", null);
                    i01Var5.m3932k0(new wz0(9, i01Var5));
                    try {
                        dx2.f3230h = false;
                        zM2430o = dx2.m2430o(i12, "com.google.android.gms");
                        if (dx2.f3230h) {
                            strM3743h2 = "The app engine stopped responding. Close the app completely and open it again.";
                        } else {
                            if (zM2430o) {
                                GameSpaceCore gameSpaceCore2 = GameSpaceCore.get();
                                gameSpaceCore2.getClass();
                                iBAccountManagerServiceAsInterface = IBAccountManagerService.Stub.asInterface(gameSpaceCore2.getService("account_manager"));
                                try {
                                    if (iBAccountManagerServiceAsInterface != null) {
                                        throw new IllegalStateException("account service is not running");
                                    }
                                    authenticatorTypes = iBAccountManagerServiceAsInterface.getAuthenticatorTypes(i12);
                                    if (authenticatorTypes == null) {
                                        authenticatorTypes = new AuthenticatorDescription[0];
                                    }
                                    arrayList = new ArrayList(authenticatorTypes.length);
                                    length = authenticatorTypes.length;
                                    i3 = 0;
                                    while (i3 < length) {
                                        int i13 = i5;
                                        arrayList.add(authenticatorTypes[i3].type);
                                        i3++;
                                        i5 = i13;
                                    }
                                    r23 = i5;
                                    if (arrayList.contains("com.google")) {
                                        dx2.f3224b = "no callback yet";
                                        dx2.f3225c = r23;
                                        dx2.f3226d = r23;
                                        dx2.f3227e = r23 == true ? 1 : 0;
                                        dx2.f3228f = null;
                                        vaGoogle$startAddAccountImpl$response$1 = new VaGoogle$startAddAccountImpl$response$1(i12);
                                        bundle = new Bundle();
                                        bundle.putString("androidPackageName", "android");
                                        GameSpaceCore gameSpaceCore3 = GameSpaceCore.get();
                                        gameSpaceCore3.getClass();
                                        iBAccountManagerServiceAsInterface2 = IBAccountManagerService.Stub.asInterface(gameSpaceCore3.getService("account_manager"));
                                        if (iBAccountManagerServiceAsInterface2 != null) {
                                            throw new IllegalStateException("account service is not running");
                                        }
                                        try {
                                            iBAccountManagerServiceAsInterface2.addAccount(vaGoogle$startAddAccountImpl$response$1, "com.google", (String) null, (String[]) null, true, bundle, i12);
                                            strM3743h2 = "Requested add-account in slot " + i12;
                                            r22 = r23;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            i12 = i12;
                                            r21 = r23;
                                            strM3743h2 = hl0.m3743h("Failed: ", th.getClass().getSimpleName(), " ", th.getMessage());
                                            r22 = r21;
                                        }
                                    } else {
                                        strM3743h2 = "No com.google authenticator registered in slot " + i12 + ". Registered: " + arrayList;
                                        r22 = r23;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } else {
                                strM3743h2 = "Google services are not installed in slot " + i12;
                            }
                            File file7 = C0661nz.f8742a;
                            str = "Add account, slot " + i12 + ": " + strM3743h2;
                            file = C0661nz.f8742a;
                            if (file != null) {
                                C0661nz.m5721S(file, "ADD ACCOUNT", str, null);
                            }
                            if (il2.m4153G(strM3743h2, "Requested", r22)) {
                                for (i = 0; i < 20000; i += 100) {
                                    dx2 dx2Var5 = dx2.f3223a;
                                    if (dx2.f3225c && dx2.f3227e == 0 && dx2.f3228f == null && (dx2.f3224b.equals("no callback yet") || dx2.f3226d)) {
                                        Thread.sleep(100L);
                                    } else {
                                        dx2 dx2Var6 = dx2.f3223a;
                                        if (dx2.f3225c) {
                                            File file8 = C0661nz.f8742a;
                                            context6 = i01Var5.f5309f0;
                                            if (context6 != null) {
                                                mb1.m5284A("appCtx");
                                                throw null;
                                            }
                                            C0661nz.m5742s(context6, "ADD ACCOUNT", "Sign-in screen opened in slot " + i12, null);
                                        } else if (dx2.f3227e != 0) {
                                            File file9 = C0661nz.f8742a;
                                            context5 = i01Var5.f5309f0;
                                            if (context5 != null) {
                                                mb1.m5284A("appCtx");
                                                throw null;
                                            }
                                            C0661nz.m5742s(context5, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3224b, null);
                                            i2 = dx2.f3227e;
                                            str2 = dx2.f3228f;
                                            switch (i2) {
                                                case 1:
                                                    str3 = "Google services crashed (remote exception)";
                                                    break;
                                                case 2:
                                                default:
                                                    str3 = "Google services failed";
                                                    break;
                                                case 3:
                                                    str3 = "No network. Check the internet connection";
                                                    break;
                                                case 4:
                                                    str3 = "You closed the Google sign-in screen before finishing";
                                                    break;
                                                case 5:
                                                    str3 = "Google services sent back an invalid response";
                                                    break;
                                                case 6:
                                                    str3 = "Google services does not support this on this device";
                                                    break;
                                                case 7:
                                                case 8:
                                                    str3 = "Google services rejected the request (bad request)";
                                                    break;
                                                case 9:
                                                    str3 = "Google rejected the sign-in (bad authentication)";
                                                    break;
                                            }
                                            if (str2 != null && !al2.m260O(str2) && !str2.equalsIgnoreCase("null")) {
                                                str4 = str2;
                                            }
                                            if (str4 != null) {
                                                sb = new StringBuilder();
                                                sb.append(str3);
                                                sb.append(" (code ");
                                                sb.append(i2);
                                                sb.append(": ");
                                                sb.append(str4);
                                            } else {
                                                sb = new StringBuilder();
                                                sb.append(str3);
                                                sb.append(" (code ");
                                                sb.append(i2);
                                            }
                                            sb.append(")");
                                            i01Var5.m3921Z("Google sign-in failed", sb.toString());
                                        } else if (dx2.f3228f != null) {
                                            File file10 = C0661nz.f8742a;
                                            context4 = i01Var5.f5309f0;
                                            if (context4 != null) {
                                                mb1.m5284A("appCtx");
                                                throw null;
                                            }
                                            C0661nz.m5742s(context4, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3228f, null);
                                            strM3922a0 = dx2.f3228f;
                                            if (strM3922a0 == null) {
                                                strM3922a0 = i01Var5.m3922a0();
                                            }
                                            i01Var5.m3921Z("Google sign-in failed", strM3922a0);
                                        } else if (il2.m4153G(dx2.f3224b, "onResult", false)) {
                                            File file11 = C0661nz.f8742a;
                                            context3 = i01Var5.f5309f0;
                                            if (context3 != null) {
                                                mb1.m5284A("appCtx");
                                                throw null;
                                            }
                                            C0661nz.m5742s(context3, "ADD ACCOUNT", "Add account finished without a sign-in screen in slot " + i12, null);
                                            i01Var5.m3928g0(true);
                                        } else {
                                            File file12 = C0661nz.f8742a;
                                            context2 = i01Var5.f5309f0;
                                            if (context2 != null) {
                                                mb1.m5284A("appCtx");
                                                throw null;
                                            }
                                            C0661nz.m5742s(context2, "ADD ACCOUNT", "No answer from Google services after 20 s in slot " + i12, null);
                                            i01Var5.m3921Z("Google services didn't respond", "Google services in slot " + i12 + " didn't answer within 20 seconds. Tap Restart services, then add the account again.");
                                        }
                                    }
                                }
                                dx2 dx2Var7 = dx2.f3223a;
                                if (dx2.f3225c) {
                                    File file13 = C0661nz.f8742a;
                                    context6 = i01Var5.f5309f0;
                                    if (context6 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context6, "ADD ACCOUNT", "Sign-in screen opened in slot " + i12, null);
                                } else if (dx2.f3227e != 0) {
                                    File file14 = C0661nz.f8742a;
                                    context5 = i01Var5.f5309f0;
                                    if (context5 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context5, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3224b, null);
                                    i2 = dx2.f3227e;
                                    str2 = dx2.f3228f;
                                    switch (i2) {
                                        case 1:
                                            str3 = "Google services crashed (remote exception)";
                                            break;
                                        case 2:
                                        default:
                                            str3 = "Google services failed";
                                            break;
                                        case 3:
                                            str3 = "No network. Check the internet connection";
                                            break;
                                        case 4:
                                            str3 = "You closed the Google sign-in screen before finishing";
                                            break;
                                        case 5:
                                            str3 = "Google services sent back an invalid response";
                                            break;
                                        case 6:
                                            str3 = "Google services does not support this on this device";
                                            break;
                                        case 7:
                                        case 8:
                                            str3 = "Google services rejected the request (bad request)";
                                            break;
                                        case 9:
                                            str3 = "Google rejected the sign-in (bad authentication)";
                                            break;
                                    }
                                    if (str2 != null) {
                                        str4 = str2;
                                    }
                                    if (str4 != null) {
                                        sb = new StringBuilder();
                                        sb.append(str3);
                                        sb.append(" (code ");
                                        sb.append(i2);
                                        sb.append(": ");
                                        sb.append(str4);
                                    } else {
                                        sb = new StringBuilder();
                                        sb.append(str3);
                                        sb.append(" (code ");
                                        sb.append(i2);
                                    }
                                    sb.append(")");
                                    i01Var5.m3921Z("Google sign-in failed", sb.toString());
                                } else if (dx2.f3228f != null) {
                                    File file15 = C0661nz.f8742a;
                                    context4 = i01Var5.f5309f0;
                                    if (context4 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context4, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3228f, null);
                                    strM3922a0 = dx2.f3228f;
                                    if (strM3922a0 == null) {
                                        strM3922a0 = i01Var5.m3922a0();
                                    }
                                    i01Var5.m3921Z("Google sign-in failed", strM3922a0);
                                } else if (il2.m4153G(dx2.f3224b, "onResult", false)) {
                                    File file16 = C0661nz.f8742a;
                                    context3 = i01Var5.f5309f0;
                                    if (context3 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context3, "ADD ACCOUNT", "Add account finished without a sign-in screen in slot " + i12, null);
                                    i01Var5.m3928g0(true);
                                } else {
                                    File file17 = C0661nz.f8742a;
                                    context2 = i01Var5.f5309f0;
                                    if (context2 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context2, "ADD ACCOUNT", "No answer from Google services after 20 s in slot " + i12, null);
                                    i01Var5.m3921Z("Google services didn't respond", "Google services in slot " + i12 + " didn't answer within 20 seconds. Tap Restart services, then add the account again.");
                                }
                            } else {
                                context7 = i01Var5.f5309f0;
                                if (context7 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context7, "ADD ACCOUNT", "Could not start add-account in slot " + i12 + ": " + al2.m273b0(500, strM3743h2), null);
                                i01Var5.m3921Z("Google sign-in couldn't start", strM3743h2);
                            }
                        }
                        r22 = 0;
                    } catch (Throwable th5) {
                        th = th5;
                        r21 = 0;
                    }
                    File file18 = C0661nz.f8742a;
                    str = "Add account, slot " + i12 + ": " + strM3743h2;
                    file = C0661nz.f8742a;
                    if (file != null) {
                        C0661nz.m5721S(file, "ADD ACCOUNT", str, null);
                    }
                    if (il2.m4153G(strM3743h2, "Requested", r22)) {
                        context7 = i01Var5.f5309f0;
                        if (context7 != null) {
                            mb1.m5284A("appCtx");
                            throw null;
                        }
                        C0661nz.m5742s(context7, "ADD ACCOUNT", "Could not start add-account in slot " + i12 + ": " + al2.m273b0(500, strM3743h2), null);
                        i01Var5.m3921Z("Google sign-in couldn't start", strM3743h2);
                    } else {
                        while (i < 20000) {
                            dx2 dx2Var8 = dx2.f3223a;
                            if (dx2.f3225c) {
                            }
                            dx2 dx2Var9 = dx2.f3223a;
                            if (dx2.f3225c) {
                                File file19 = C0661nz.f8742a;
                                context6 = i01Var5.f5309f0;
                                if (context6 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context6, "ADD ACCOUNT", "Sign-in screen opened in slot " + i12, null);
                            } else if (dx2.f3227e != 0) {
                                File file110 = C0661nz.f8742a;
                                context5 = i01Var5.f5309f0;
                                if (context5 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context5, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3224b, null);
                                i2 = dx2.f3227e;
                                str2 = dx2.f3228f;
                                switch (i2) {
                                    case 1:
                                        str3 = "Google services crashed (remote exception)";
                                        break;
                                    case 2:
                                    default:
                                        str3 = "Google services failed";
                                        break;
                                    case 3:
                                        str3 = "No network. Check the internet connection";
                                        break;
                                    case 4:
                                        str3 = "You closed the Google sign-in screen before finishing";
                                        break;
                                    case 5:
                                        str3 = "Google services sent back an invalid response";
                                        break;
                                    case 6:
                                        str3 = "Google services does not support this on this device";
                                        break;
                                    case 7:
                                    case 8:
                                        str3 = "Google services rejected the request (bad request)";
                                        break;
                                    case 9:
                                        str3 = "Google rejected the sign-in (bad authentication)";
                                        break;
                                }
                                if (str2 != null) {
                                    str4 = str2;
                                }
                                if (str4 != null) {
                                    sb = new StringBuilder();
                                    sb.append(str3);
                                    sb.append(" (code ");
                                    sb.append(i2);
                                    sb.append(": ");
                                    sb.append(str4);
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(str3);
                                    sb.append(" (code ");
                                    sb.append(i2);
                                }
                                sb.append(")");
                                i01Var5.m3921Z("Google sign-in failed", sb.toString());
                            } else if (dx2.f3228f != null) {
                                File file111 = C0661nz.f8742a;
                                context4 = i01Var5.f5309f0;
                                if (context4 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context4, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3228f, null);
                                strM3922a0 = dx2.f3228f;
                                if (strM3922a0 == null) {
                                    strM3922a0 = i01Var5.m3922a0();
                                }
                                i01Var5.m3921Z("Google sign-in failed", strM3922a0);
                            } else if (il2.m4153G(dx2.f3224b, "onResult", false)) {
                                File file112 = C0661nz.f8742a;
                                context3 = i01Var5.f5309f0;
                                if (context3 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context3, "ADD ACCOUNT", "Add account finished without a sign-in screen in slot " + i12, null);
                                i01Var5.m3928g0(true);
                            } else {
                                File file113 = C0661nz.f8742a;
                                context2 = i01Var5.f5309f0;
                                if (context2 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context2, "ADD ACCOUNT", "No answer from Google services after 20 s in slot " + i12, null);
                                i01Var5.m3921Z("Google services didn't respond", "Google services in slot " + i12 + " didn't answer within 20 seconds. Tap Restart services, then add the account again.");
                            }
                        }
                        dx2 dx2Var10 = dx2.f3223a;
                        if (dx2.f3225c) {
                            File file114 = C0661nz.f8742a;
                            context6 = i01Var5.f5309f0;
                            if (context6 != null) {
                                mb1.m5284A("appCtx");
                                throw null;
                            }
                            C0661nz.m5742s(context6, "ADD ACCOUNT", "Sign-in screen opened in slot " + i12, null);
                        } else if (dx2.f3227e != 0) {
                            File file115 = C0661nz.f8742a;
                            context5 = i01Var5.f5309f0;
                            if (context5 != null) {
                                mb1.m5284A("appCtx");
                                throw null;
                            }
                            C0661nz.m5742s(context5, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3224b, null);
                            i2 = dx2.f3227e;
                            str2 = dx2.f3228f;
                            switch (i2) {
                                case 1:
                                    str3 = "Google services crashed (remote exception)";
                                    break;
                                case 2:
                                default:
                                    str3 = "Google services failed";
                                    break;
                                case 3:
                                    str3 = "No network. Check the internet connection";
                                    break;
                                case 4:
                                    str3 = "You closed the Google sign-in screen before finishing";
                                    break;
                                case 5:
                                    str3 = "Google services sent back an invalid response";
                                    break;
                                case 6:
                                    str3 = "Google services does not support this on this device";
                                    break;
                                case 7:
                                case 8:
                                    str3 = "Google services rejected the request (bad request)";
                                    break;
                                case 9:
                                    str3 = "Google rejected the sign-in (bad authentication)";
                                    break;
                            }
                            if (str2 != null) {
                                str4 = str2;
                            }
                            if (str4 != null) {
                                sb = new StringBuilder();
                                sb.append(str3);
                                sb.append(" (code ");
                                sb.append(i2);
                                sb.append(": ");
                                sb.append(str4);
                            } else {
                                sb = new StringBuilder();
                                sb.append(str3);
                                sb.append(" (code ");
                                sb.append(i2);
                            }
                            sb.append(")");
                            i01Var5.m3921Z("Google sign-in failed", sb.toString());
                        } else if (dx2.f3228f != null) {
                            File file116 = C0661nz.f8742a;
                            context4 = i01Var5.f5309f0;
                            if (context4 != null) {
                                mb1.m5284A("appCtx");
                                throw null;
                            }
                            C0661nz.m5742s(context4, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3228f, null);
                            strM3922a0 = dx2.f3228f;
                            if (strM3922a0 == null) {
                                strM3922a0 = i01Var5.m3922a0();
                            }
                            i01Var5.m3921Z("Google sign-in failed", strM3922a0);
                        } else if (il2.m4153G(dx2.f3224b, "onResult", false)) {
                            File file117 = C0661nz.f8742a;
                            context3 = i01Var5.f5309f0;
                            if (context3 != null) {
                                mb1.m5284A("appCtx");
                                throw null;
                            }
                            C0661nz.m5742s(context3, "ADD ACCOUNT", "Add account finished without a sign-in screen in slot " + i12, null);
                            i01Var5.m3928g0(true);
                        } else {
                            File file118 = C0661nz.f8742a;
                            context2 = i01Var5.f5309f0;
                            if (context2 != null) {
                                mb1.m5284A("appCtx");
                                throw null;
                            }
                            C0661nz.m5742s(context2, "ADD ACCOUNT", "No answer from Google services after 20 s in slot " + i12, null);
                            i01Var5.m3921Z("Google services didn't respond", "Google services in slot " + i12 + " didn't answer within 20 seconds. Tap Restart services, then add the account again.");
                        }
                    }
                } else {
                    Context context10 = i01Var5.f5309f0;
                    if (context10 == null) {
                        mb1.m5284A("appCtx");
                        throw null;
                    }
                    String strM2419c = dx2.m2419c(context10, i12, new e01(2, i01Var5));
                    if (dx2.m2433r(i12).isEmpty()) {
                        i01Var5.m3932k0(new wz0(8, i01Var5));
                        dx2.m2423g(i12);
                        File file20 = C0661nz.f8742a;
                        context = i01Var5.f5309f0;
                        if (context != null) {
                            mb1.m5284A("appCtx");
                            throw null;
                        }
                        C0661nz.m5742s(context, "ADD ACCOUNT", "Add account requested in slot " + i12 + " (Google services missing: " + dx2.m2433r(i12) + ")", null);
                        i01Var5.m3932k0(new wz0(9, i01Var5));
                        dx2.f3230h = false;
                        zM2430o = dx2.m2430o(i12, "com.google.android.gms");
                        if (dx2.f3230h) {
                            strM3743h2 = "The app engine stopped responding. Close the app completely and open it again.";
                        } else {
                            if (zM2430o) {
                                strM3743h2 = "Google services are not installed in slot " + i12;
                            } else {
                                GameSpaceCore gameSpaceCore4 = GameSpaceCore.get();
                                gameSpaceCore4.getClass();
                                iBAccountManagerServiceAsInterface = IBAccountManagerService.Stub.asInterface(gameSpaceCore4.getService("account_manager"));
                                if (iBAccountManagerServiceAsInterface != null) {
                                    throw new IllegalStateException("account service is not running");
                                }
                                authenticatorTypes = iBAccountManagerServiceAsInterface.getAuthenticatorTypes(i12);
                                if (authenticatorTypes == null) {
                                    authenticatorTypes = new AuthenticatorDescription[0];
                                }
                                arrayList = new ArrayList(authenticatorTypes.length);
                                length = authenticatorTypes.length;
                                i3 = 0;
                                while (i3 < length) {
                                    int i14 = i5;
                                    arrayList.add(authenticatorTypes[i3].type);
                                    i3++;
                                    i5 = i14;
                                }
                                r23 = i5;
                                if (arrayList.contains("com.google")) {
                                    strM3743h2 = "No com.google authenticator registered in slot " + i12 + ". Registered: " + arrayList;
                                    r22 = r23;
                                } else {
                                    dx2.f3224b = "no callback yet";
                                    dx2.f3225c = r23;
                                    dx2.f3226d = r23;
                                    dx2.f3227e = r23 == true ? 1 : 0;
                                    dx2.f3228f = null;
                                    vaGoogle$startAddAccountImpl$response$1 = new VaGoogle$startAddAccountImpl$response$1(i12);
                                    bundle = new Bundle();
                                    bundle.putString("androidPackageName", "android");
                                    GameSpaceCore gameSpaceCore5 = GameSpaceCore.get();
                                    gameSpaceCore5.getClass();
                                    iBAccountManagerServiceAsInterface2 = IBAccountManagerService.Stub.asInterface(gameSpaceCore5.getService("account_manager"));
                                    if (iBAccountManagerServiceAsInterface2 != null) {
                                        throw new IllegalStateException("account service is not running");
                                    }
                                    iBAccountManagerServiceAsInterface2.addAccount(vaGoogle$startAddAccountImpl$response$1, "com.google", (String) null, (String[]) null, true, bundle, i12);
                                    strM3743h2 = "Requested add-account in slot " + i12;
                                    r22 = r23;
                                }
                            }
                            File file119 = C0661nz.f8742a;
                            str = "Add account, slot " + i12 + ": " + strM3743h2;
                            file = C0661nz.f8742a;
                            if (file != null) {
                                C0661nz.m5721S(file, "ADD ACCOUNT", str, null);
                            }
                            if (il2.m4153G(strM3743h2, "Requested", r22)) {
                                context7 = i01Var5.f5309f0;
                                if (context7 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context7, "ADD ACCOUNT", "Could not start add-account in slot " + i12 + ": " + al2.m273b0(500, strM3743h2), null);
                                i01Var5.m3921Z("Google sign-in couldn't start", strM3743h2);
                            } else {
                                while (i < 20000) {
                                    dx2 dx2Var11 = dx2.f3223a;
                                    if (dx2.f3225c) {
                                    }
                                    dx2 dx2Var12 = dx2.f3223a;
                                    if (dx2.f3225c) {
                                        File file1110 = C0661nz.f8742a;
                                        context6 = i01Var5.f5309f0;
                                        if (context6 != null) {
                                            mb1.m5284A("appCtx");
                                            throw null;
                                        }
                                        C0661nz.m5742s(context6, "ADD ACCOUNT", "Sign-in screen opened in slot " + i12, null);
                                    } else if (dx2.f3227e != 0) {
                                        File file1111 = C0661nz.f8742a;
                                        context5 = i01Var5.f5309f0;
                                        if (context5 != null) {
                                            mb1.m5284A("appCtx");
                                            throw null;
                                        }
                                        C0661nz.m5742s(context5, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3224b, null);
                                        i2 = dx2.f3227e;
                                        str2 = dx2.f3228f;
                                        switch (i2) {
                                            case 1:
                                                str3 = "Google services crashed (remote exception)";
                                                break;
                                            case 2:
                                            default:
                                                str3 = "Google services failed";
                                                break;
                                            case 3:
                                                str3 = "No network. Check the internet connection";
                                                break;
                                            case 4:
                                                str3 = "You closed the Google sign-in screen before finishing";
                                                break;
                                            case 5:
                                                str3 = "Google services sent back an invalid response";
                                                break;
                                            case 6:
                                                str3 = "Google services does not support this on this device";
                                                break;
                                            case 7:
                                            case 8:
                                                str3 = "Google services rejected the request (bad request)";
                                                break;
                                            case 9:
                                                str3 = "Google rejected the sign-in (bad authentication)";
                                                break;
                                        }
                                        if (str2 != null) {
                                            str4 = str2;
                                        }
                                        if (str4 != null) {
                                            sb = new StringBuilder();
                                            sb.append(str3);
                                            sb.append(" (code ");
                                            sb.append(i2);
                                            sb.append(": ");
                                            sb.append(str4);
                                        } else {
                                            sb = new StringBuilder();
                                            sb.append(str3);
                                            sb.append(" (code ");
                                            sb.append(i2);
                                        }
                                        sb.append(")");
                                        i01Var5.m3921Z("Google sign-in failed", sb.toString());
                                    } else if (dx2.f3228f != null) {
                                        File file1112 = C0661nz.f8742a;
                                        context4 = i01Var5.f5309f0;
                                        if (context4 != null) {
                                            mb1.m5284A("appCtx");
                                            throw null;
                                        }
                                        C0661nz.m5742s(context4, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3228f, null);
                                        strM3922a0 = dx2.f3228f;
                                        if (strM3922a0 == null) {
                                            strM3922a0 = i01Var5.m3922a0();
                                        }
                                        i01Var5.m3921Z("Google sign-in failed", strM3922a0);
                                    } else if (il2.m4153G(dx2.f3224b, "onResult", false)) {
                                        File file1113 = C0661nz.f8742a;
                                        context3 = i01Var5.f5309f0;
                                        if (context3 != null) {
                                            mb1.m5284A("appCtx");
                                            throw null;
                                        }
                                        C0661nz.m5742s(context3, "ADD ACCOUNT", "Add account finished without a sign-in screen in slot " + i12, null);
                                        i01Var5.m3928g0(true);
                                    } else {
                                        File file1114 = C0661nz.f8742a;
                                        context2 = i01Var5.f5309f0;
                                        if (context2 != null) {
                                            mb1.m5284A("appCtx");
                                            throw null;
                                        }
                                        C0661nz.m5742s(context2, "ADD ACCOUNT", "No answer from Google services after 20 s in slot " + i12, null);
                                        i01Var5.m3921Z("Google services didn't respond", "Google services in slot " + i12 + " didn't answer within 20 seconds. Tap Restart services, then add the account again.");
                                    }
                                }
                                dx2 dx2Var13 = dx2.f3223a;
                                if (dx2.f3225c) {
                                    File file1115 = C0661nz.f8742a;
                                    context6 = i01Var5.f5309f0;
                                    if (context6 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context6, "ADD ACCOUNT", "Sign-in screen opened in slot " + i12, null);
                                } else if (dx2.f3227e != 0) {
                                    File file1116 = C0661nz.f8742a;
                                    context5 = i01Var5.f5309f0;
                                    if (context5 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context5, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3224b, null);
                                    i2 = dx2.f3227e;
                                    str2 = dx2.f3228f;
                                    switch (i2) {
                                        case 1:
                                            str3 = "Google services crashed (remote exception)";
                                            break;
                                        case 2:
                                        default:
                                            str3 = "Google services failed";
                                            break;
                                        case 3:
                                            str3 = "No network. Check the internet connection";
                                            break;
                                        case 4:
                                            str3 = "You closed the Google sign-in screen before finishing";
                                            break;
                                        case 5:
                                            str3 = "Google services sent back an invalid response";
                                            break;
                                        case 6:
                                            str3 = "Google services does not support this on this device";
                                            break;
                                        case 7:
                                        case 8:
                                            str3 = "Google services rejected the request (bad request)";
                                            break;
                                        case 9:
                                            str3 = "Google rejected the sign-in (bad authentication)";
                                            break;
                                    }
                                    if (str2 != null) {
                                        str4 = str2;
                                    }
                                    if (str4 != null) {
                                        sb = new StringBuilder();
                                        sb.append(str3);
                                        sb.append(" (code ");
                                        sb.append(i2);
                                        sb.append(": ");
                                        sb.append(str4);
                                    } else {
                                        sb = new StringBuilder();
                                        sb.append(str3);
                                        sb.append(" (code ");
                                        sb.append(i2);
                                    }
                                    sb.append(")");
                                    i01Var5.m3921Z("Google sign-in failed", sb.toString());
                                } else if (dx2.f3228f != null) {
                                    File file1117 = C0661nz.f8742a;
                                    context4 = i01Var5.f5309f0;
                                    if (context4 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context4, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3228f, null);
                                    strM3922a0 = dx2.f3228f;
                                    if (strM3922a0 == null) {
                                        strM3922a0 = i01Var5.m3922a0();
                                    }
                                    i01Var5.m3921Z("Google sign-in failed", strM3922a0);
                                } else if (il2.m4153G(dx2.f3224b, "onResult", false)) {
                                    File file1118 = C0661nz.f8742a;
                                    context3 = i01Var5.f5309f0;
                                    if (context3 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context3, "ADD ACCOUNT", "Add account finished without a sign-in screen in slot " + i12, null);
                                    i01Var5.m3928g0(true);
                                } else {
                                    File file1119 = C0661nz.f8742a;
                                    context2 = i01Var5.f5309f0;
                                    if (context2 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context2, "ADD ACCOUNT", "No answer from Google services after 20 s in slot " + i12, null);
                                    i01Var5.m3921Z("Google services didn't respond", "Google services in slot " + i12 + " didn't answer within 20 seconds. Tap Restart services, then add the account again.");
                                }
                            }
                        }
                        r22 = 0;
                        File file1120 = C0661nz.f8742a;
                        str = "Add account, slot " + i12 + ": " + strM3743h2;
                        file = C0661nz.f8742a;
                        if (file != null) {
                            C0661nz.m5721S(file, "ADD ACCOUNT", str, null);
                        }
                        if (il2.m4153G(strM3743h2, "Requested", r22)) {
                            context7 = i01Var5.f5309f0;
                            if (context7 != null) {
                                mb1.m5284A("appCtx");
                                throw null;
                            }
                            C0661nz.m5742s(context7, "ADD ACCOUNT", "Could not start add-account in slot " + i12 + ": " + al2.m273b0(500, strM3743h2), null);
                            i01Var5.m3921Z("Google sign-in couldn't start", strM3743h2);
                        } else {
                            while (i < 20000) {
                                dx2 dx2Var14 = dx2.f3223a;
                                if (dx2.f3225c) {
                                }
                                dx2 dx2Var15 = dx2.f3223a;
                                if (dx2.f3225c) {
                                    File file11110 = C0661nz.f8742a;
                                    context6 = i01Var5.f5309f0;
                                    if (context6 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context6, "ADD ACCOUNT", "Sign-in screen opened in slot " + i12, null);
                                } else if (dx2.f3227e != 0) {
                                    File file11111 = C0661nz.f8742a;
                                    context5 = i01Var5.f5309f0;
                                    if (context5 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context5, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3224b, null);
                                    i2 = dx2.f3227e;
                                    str2 = dx2.f3228f;
                                    switch (i2) {
                                        case 1:
                                            str3 = "Google services crashed (remote exception)";
                                            break;
                                        case 2:
                                        default:
                                            str3 = "Google services failed";
                                            break;
                                        case 3:
                                            str3 = "No network. Check the internet connection";
                                            break;
                                        case 4:
                                            str3 = "You closed the Google sign-in screen before finishing";
                                            break;
                                        case 5:
                                            str3 = "Google services sent back an invalid response";
                                            break;
                                        case 6:
                                            str3 = "Google services does not support this on this device";
                                            break;
                                        case 7:
                                        case 8:
                                            str3 = "Google services rejected the request (bad request)";
                                            break;
                                        case 9:
                                            str3 = "Google rejected the sign-in (bad authentication)";
                                            break;
                                    }
                                    if (str2 != null) {
                                        str4 = str2;
                                    }
                                    if (str4 != null) {
                                        sb = new StringBuilder();
                                        sb.append(str3);
                                        sb.append(" (code ");
                                        sb.append(i2);
                                        sb.append(": ");
                                        sb.append(str4);
                                    } else {
                                        sb = new StringBuilder();
                                        sb.append(str3);
                                        sb.append(" (code ");
                                        sb.append(i2);
                                    }
                                    sb.append(")");
                                    i01Var5.m3921Z("Google sign-in failed", sb.toString());
                                } else if (dx2.f3228f != null) {
                                    File file11112 = C0661nz.f8742a;
                                    context4 = i01Var5.f5309f0;
                                    if (context4 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context4, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3228f, null);
                                    strM3922a0 = dx2.f3228f;
                                    if (strM3922a0 == null) {
                                        strM3922a0 = i01Var5.m3922a0();
                                    }
                                    i01Var5.m3921Z("Google sign-in failed", strM3922a0);
                                } else if (il2.m4153G(dx2.f3224b, "onResult", false)) {
                                    File file11113 = C0661nz.f8742a;
                                    context3 = i01Var5.f5309f0;
                                    if (context3 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context3, "ADD ACCOUNT", "Add account finished without a sign-in screen in slot " + i12, null);
                                    i01Var5.m3928g0(true);
                                } else {
                                    File file11114 = C0661nz.f8742a;
                                    context2 = i01Var5.f5309f0;
                                    if (context2 != null) {
                                        mb1.m5284A("appCtx");
                                        throw null;
                                    }
                                    C0661nz.m5742s(context2, "ADD ACCOUNT", "No answer from Google services after 20 s in slot " + i12, null);
                                    i01Var5.m3921Z("Google services didn't respond", "Google services in slot " + i12 + " didn't answer within 20 seconds. Tap Restart services, then add the account again.");
                                }
                            }
                            dx2 dx2Var16 = dx2.f3223a;
                            if (dx2.f3225c) {
                                File file11115 = C0661nz.f8742a;
                                context6 = i01Var5.f5309f0;
                                if (context6 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context6, "ADD ACCOUNT", "Sign-in screen opened in slot " + i12, null);
                            } else if (dx2.f3227e != 0) {
                                File file11116 = C0661nz.f8742a;
                                context5 = i01Var5.f5309f0;
                                if (context5 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context5, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3224b, null);
                                i2 = dx2.f3227e;
                                str2 = dx2.f3228f;
                                switch (i2) {
                                    case 1:
                                        str3 = "Google services crashed (remote exception)";
                                        break;
                                    case 2:
                                    default:
                                        str3 = "Google services failed";
                                        break;
                                    case 3:
                                        str3 = "No network. Check the internet connection";
                                        break;
                                    case 4:
                                        str3 = "You closed the Google sign-in screen before finishing";
                                        break;
                                    case 5:
                                        str3 = "Google services sent back an invalid response";
                                        break;
                                    case 6:
                                        str3 = "Google services does not support this on this device";
                                        break;
                                    case 7:
                                    case 8:
                                        str3 = "Google services rejected the request (bad request)";
                                        break;
                                    case 9:
                                        str3 = "Google rejected the sign-in (bad authentication)";
                                        break;
                                }
                                if (str2 != null) {
                                    str4 = str2;
                                }
                                if (str4 != null) {
                                    sb = new StringBuilder();
                                    sb.append(str3);
                                    sb.append(" (code ");
                                    sb.append(i2);
                                    sb.append(": ");
                                    sb.append(str4);
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(str3);
                                    sb.append(" (code ");
                                    sb.append(i2);
                                }
                                sb.append(")");
                                i01Var5.m3921Z("Google sign-in failed", sb.toString());
                            } else if (dx2.f3228f != null) {
                                File file11117 = C0661nz.f8742a;
                                context4 = i01Var5.f5309f0;
                                if (context4 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context4, "ADD ACCOUNT", "Add account failed in slot " + i12 + ": " + dx2.f3228f, null);
                                strM3922a0 = dx2.f3228f;
                                if (strM3922a0 == null) {
                                    strM3922a0 = i01Var5.m3922a0();
                                }
                                i01Var5.m3921Z("Google sign-in failed", strM3922a0);
                            } else if (il2.m4153G(dx2.f3224b, "onResult", false)) {
                                File file11118 = C0661nz.f8742a;
                                context3 = i01Var5.f5309f0;
                                if (context3 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context3, "ADD ACCOUNT", "Add account finished without a sign-in screen in slot " + i12, null);
                                i01Var5.m3928g0(true);
                            } else {
                                File file11119 = C0661nz.f8742a;
                                context2 = i01Var5.f5309f0;
                                if (context2 != null) {
                                    mb1.m5284A("appCtx");
                                    throw null;
                                }
                                C0661nz.m5742s(context2, "ADD ACCOUNT", "No answer from Google services after 20 s in slot " + i12, null);
                                i01Var5.m3921Z("Google services didn't respond", "Google services in slot " + i12 + " didn't answer within 20 seconds. Tap Restart services, then add the account again.");
                            }
                        }
                    } else {
                        File file21 = C0661nz.f8742a;
                        Context context11 = i01Var5.f5309f0;
                        if (context11 == null) {
                            mb1.m5284A("appCtx");
                            throw null;
                        }
                        C0661nz.m5742s(context11, "ADD ACCOUNT", "Add account: Google services could not be installed in slot " + i12 + ":\n" + strM2419c, null);
                        i01Var5.m3932k0(new wz0(7, i01Var5));
                    }
                }
                return fu2.f4218a;
            case 5:
                i01 i01Var6 = this.f15785b;
                i01Var6.m3918W("Removing slot...", new zz0(i01Var6, this.f15786c, i5));
                return fu2.f4218a;
            default:
                i01 i01Var7 = this.f15785b;
                i01Var7.m3918W("Removing Google services...", new zz0(this.f15786c, i01Var7));
                return fu2.f4218a;
        }
    }

    public /* synthetic */ zz0(i01 i01Var, int i, int i2) {
        this.f15784a = i2;
        this.f15785b = i01Var;
        this.f15786c = i;
    }
}

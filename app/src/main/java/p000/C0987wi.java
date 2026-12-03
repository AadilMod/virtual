package p000;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.widget.Toast;
import com.aadil.virtual.helper.BootActivity;
import com.aadil.virtual.helper.RemoteLib;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: wi */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0987wi implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13903a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f13904b;

    public /* synthetic */ C0987wi(Context context, int i) {
        this.f13903a = i;
        this.f13904b = context;
    }

    @Override // p000.tt0
    public final Object invoke() throws IOException {
        Integer numM3756z;
        int i = this.f13903a;
        Context context = this.f13904b;
        switch (i) {
            case 0:
                int i2 = BootActivity.f1811d;
                RemoteLib remoteLib = RemoteLib.INSTANCE;
                context.getClass();
                RemoteLib.sync$default(remoteLib, context, null, 2, null);
                return fu2.f4218a;
            case 1:
                File file = new File(context.getFilesDir(), "dev");
                file.mkdirs();
                File file2 = new File(file, "seccomp.cfg");
                int i3 = 0;
                if (file2.isFile()) {
                    ArrayList arrayListM8884Y = yl0.m8884Y(file2);
                    ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(arrayListM8884Y, 10));
                    int size = arrayListM8884Y.size();
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < size) {
                        Object obj = arrayListM8884Y.get(i4);
                        i4++;
                        String str = (String) obj;
                        int iM257L = al2.m257L(str, '=', 0, 6);
                        String string = iM257L > 0 ? al2.m275d0(str.substring(0, iM257L)).toString() : "";
                        if (iM257L > 0 && mb1.m5298b(string, "*") && (numM3756z = hl2.m3756z(al2.m275d0(str.substring(iM257L + 1)).toString())) != null && numM3756z.intValue() == 2) {
                            i5++;
                            str = string + "=1";
                        }
                        arrayList.add(str);
                    }
                    if (i5 <= 0 || zx0.m9283E(file2, AbstractC0617ms.m5431Q(arrayList, "\n", null, null, null, 62))) {
                        i3 = i5;
                    }
                }
                return Integer.valueOf(i3);
            case 2:
                do0.m2317y(context, "https://discord.gg/cnw8tYRRbN");
                return fu2.f4218a;
            case 3:
                do0.m2317y(context, "https://instagram.com/aadilmods");
                return fu2.f4218a;
            case 4:
                do0.m2317y(context, "https://github.com/aadilmodsofficial");
                return fu2.f4218a;
            case 5:
                do0.m2317y(context, "https://t.me/aadilmodsofficial");
                return fu2.f4218a;
            default:
                try {
                    try {
                        context.startActivity(dy0.m2470w().setPackage("com.google.android.gm"));
                    } catch (ActivityNotFoundException unused) {
                        context.startActivity(dy0.m2470w());
                    }
                    break;
                } catch (ActivityNotFoundException unused2) {
                    File file3 = C0661nz.f8742a;
                    File file4 = C0661nz.f8742a;
                    if (file4 != null) {
                        C0661nz.m5721S(file4, "MAIL", "No e-mail app on this phone", null);
                    }
                    Toast.makeText(context, "No email app found. Write to gameraadilmods@gmail.com", 1).show();
                }
                return fu2.f4218a;
        }
    }
}

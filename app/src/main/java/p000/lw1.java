package p000;

import android.content.res.Resources;
import com.aadil.virtual.data.model.Payments;
import com.aadil.virtual.helper.RemoteLib;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lw1 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7546a;

    public /* synthetic */ lw1(int i) {
        this.f7546a = i;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        switch (this.f7546a) {
            case 0:
                return Payments.sortedMethods$lambda$1((Map.Entry) obj);
            case 1:
                cj2 cj2Var = (cj2) obj;
                cj2Var.getClass();
                return cj2Var.mo1410b();
            case 2:
                return RemoteLib.sync$lambda$0((String) obj);
            case 3:
                return RemoteLib.download$lambda$3(((Byte) obj).byteValue());
            case 4:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return entry.getKey() + "=" + entry.getValue();
            case 5:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 6:
                av1 av1Var = (av1) obj;
                av1Var.getClass();
                return av1Var.f1018a.mo4133a().concat(av1Var.f1019b == zu1.f15737b ? "asc" : "desc");
            case 7:
                ((Resources) obj).getClass();
                return Boolean.TRUE;
            default:
                Resources resources = (Resources) obj;
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
        }
    }
}

package p000;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d83 extends Fragment implements dc1 {

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap f2890b = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final d10 f2891a = new d10(8, (byte) 0);

    @Override // p000.dc1
    /* JADX INFO: renamed from: c */
    public final void mo2198c(String str, zb1 zb1Var) {
        this.f2891a.m2149g(str, zb1Var);
    }

    @Override // p000.dc1
    /* JADX INFO: renamed from: d */
    public final zb1 mo2199d(Class cls, String str) {
        return (zb1) cls.cast(((Map) this.f2891a.f2810c).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f2891a.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // p000.dc1
    /* JADX INFO: renamed from: h */
    public final Activity mo2200h() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.f2891a.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2891a.m2150h(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        d10 d10Var = this.f2891a;
        d10Var.f2809b = 5;
        Iterator it = ((Map) d10Var.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        d10 d10Var = this.f2891a;
        d10Var.f2809b = 3;
        Iterator it = ((Map) d10Var.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).onResume();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f2891a.m2151i(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        d10 d10Var = this.f2891a;
        d10Var.f2809b = 2;
        Iterator it = ((Map) d10Var.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        d10 d10Var = this.f2891a;
        d10Var.f2809b = 4;
        Iterator it = ((Map) d10Var.f2810c).values().iterator();
        while (it.hasNext()) {
            ((zb1) it.next()).onStop();
        }
    }
}

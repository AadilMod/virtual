package p000;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class m20 extends cn2 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7591a;

    /* JADX INFO: renamed from: b */
    public int f7592b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7593c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m20(Object obj, InterfaceC0659nx interfaceC0659nx, int i) {
        super(1, interfaceC0659nx);
        this.f7591a = i;
        this.f7593c = obj;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(InterfaceC0659nx interfaceC0659nx) {
        int i = this.f7591a;
        Object obj = this.f7593c;
        switch (i) {
            case 0:
                return new m20((gg2) obj, interfaceC0659nx, 0);
            default:
                return new m20((o30) obj, interfaceC0659nx, 1);
        }
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        int i = this.f7591a;
        fu2 fu2Var = fu2.f4218a;
        InterfaceC0659nx interfaceC0659nx = (InterfaceC0659nx) obj;
        switch (i) {
            case 0:
                break;
        }
        return ((m20) create(interfaceC0659nx)).invokeSuspend(fu2Var);
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) throws IOException {
        Context context;
        int i = this.f7591a;
        Object obj2 = this.f7593c;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        switch (i) {
            case 0:
                int i2 = this.f7592b;
                fu2 fu2Var = fu2.f4218a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        iw2.m4236H(obj);
                        return fu2Var;
                    }
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iw2.m4236H(obj);
                gg2 gg2Var = (gg2) obj2;
                this.f7592b = 1;
                SharedPreferences.Editor editorEdit = ((SharedPreferences) gg2Var.f4509e.m4182a()).edit();
                Set set = gg2Var.f4510f;
                if (set == null) {
                    editorEdit.clear();
                } else {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        editorEdit.remove((String) it.next());
                    }
                }
                if (!editorEdit.commit()) {
                    qm0.m6795e("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) gg2Var.f4509e.m4182a()).getAll().isEmpty() && (context = gg2Var.f4507c) != null) {
                    eg2.m2697a(context, gg2Var.f4508d);
                }
                if (set != null) {
                    set.clear();
                }
                if (fu2Var == enumC0475iy) {
                    return enumC0475iy;
                }
                return fu2Var;
            default:
                int i3 = this.f7592b;
                if (i3 == 0) {
                    iw2.m4236H(obj);
                    this.f7592b = 1;
                    Object objInvoke = ((o30) obj2).invoke(this);
                    return objInvoke == enumC0475iy ? enumC0475iy : objInvoke;
                }
                if (i3 == 1) {
                    iw2.m4236H(obj);
                    return obj;
                }
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}

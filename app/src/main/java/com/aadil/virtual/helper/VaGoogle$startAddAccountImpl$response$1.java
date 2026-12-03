package com.aadil.virtual.helper;

import android.accounts.IAccountManagerResponse;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import com.aadil.gamespace.fake.frameworks.BActivityManager;
import java.io.File;
import java.util.Set;
import p000.C0661nz;
import p000.RunnableC0867t9;
import p000.dx2;

/* JADX INFO: loaded from: classes.dex */
public final class VaGoogle$startAddAccountImpl$response$1 extends IAccountManagerResponse.Stub {
    final /* synthetic */ int $userId;

    public VaGoogle$startAddAccountImpl$response$1(int i) {
        this.$userId = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResult$lambda$0(Intent intent, int i) {
        try {
            intent.getClass();
            BActivityManager.get().startActivity(intent, i);
            dx2 dx2Var = dx2.f3223a;
            dx2.f3225c = true;
            dx2.f3226d = false;
        } catch (Throwable th) {
            try {
                dx2 dx2Var2 = dx2.f3223a;
                String message = th.getMessage();
                if (message == null) {
                    message = th.getClass().getSimpleName();
                }
                dx2.f3228f = "Could not open the Google sign-in screen: ".concat(message);
                File file = C0661nz.f8742a;
                String str = "Could not open the Google sign-in screen in slot " + i;
                File file2 = C0661nz.f8742a;
                if (file2 != null) {
                    C0661nz.m5721S(file2, "ADD ACCOUNT", str, th);
                }
            } finally {
                dx2 dx2Var3 = dx2.f3223a;
                dx2.f3226d = false;
            }
        }
    }

    public void onError(int i, String str) {
        dx2 dx2Var = dx2.f3223a;
        dx2.f3224b = "onError code=" + i + " msg=" + str;
        dx2.f3227e = i;
        dx2.f3228f = str;
        File file = C0661nz.f8742a;
        String strConcat = "Add-account error: ".concat(dx2.f3224b);
        File file2 = C0661nz.f8742a;
        if (file2 == null) {
            return;
        }
        C0661nz.m5721S(file2, "ADD ACCOUNT", strConcat, null);
    }

    public void onResult(Bundle bundle) {
        String action;
        String str;
        ComponentName component;
        Intent intent = bundle != null ? (Intent) bundle.getParcelable("intent") : null;
        int i = bundle != null ? bundle.getInt("errorCode", 0) : 0;
        String string = bundle != null ? bundle.getString("errorMessage") : null;
        dx2 dx2Var = dx2.f3223a;
        Set<String> setKeySet = bundle != null ? bundle.keySet() : null;
        if (intent == null || (component = intent.getComponent()) == null || (action = component.flattenToShortString()) == null) {
            action = intent != null ? intent.getAction() : null;
        }
        if (i == 0 && string == null) {
            str = "";
        } else {
            str = " errorCode=" + i + " errorMessage=" + string;
        }
        dx2.f3224b = "onResult keys=" + setKeySet + " screen=" + action + str;
        File file = C0661nz.f8742a;
        String strConcat = "Add-account callback: ".concat(dx2.f3224b);
        File file2 = C0661nz.f8742a;
        if (file2 != null) {
            C0661nz.m5721S(file2, "ADD ACCOUNT", strConcat, null);
        }
        if (i != 0 && intent == null) {
            dx2.f3227e = i;
            dx2.f3228f = string;
        }
        if (intent != null) {
            dx2.f3226d = true;
            intent.addFlags(268435456);
            new Thread(new RunnableC0867t9(this.$userId, intent, 5)).start();
        }
    }
}

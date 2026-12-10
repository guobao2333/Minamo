package io.github.guobao2333.minamo.shizuku;

oneway interface ILSPrivilegeCallback {
    void onLog(String line);
    void onComplete(int exitCode);
}

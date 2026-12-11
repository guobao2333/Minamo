package io.github.guobao2333.minamo.shizuku;

import io.github.guobao2333.minamo.shizuku.IMinamoCallback;
import io.github.guobao2333.minamo.shizuku.IMinamoStatusCallback;

interface IMinamoUserService {
    void destroy() = 16777114;
    void runExploit(int primaryCpu, int consumerCpu, boolean safeMode, boolean forceAttack, in byte[] profileBlob, @nullable String debugDir, IMinamoCallback callback, IMinamoStatusCallback statusCallback) = 2;
    void runExploitAsManager(int primaryCpu, int consumerCpu, boolean safeMode, boolean forceAttack, in byte[] profileBlob, @nullable String debugDir, @nullable String managerPackage, IMinamoCallback callback, IMinamoStatusCallback statusCallback) = 3;
}

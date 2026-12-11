# Shizuku binds MinamoUserService by component name and talks over the
# generated AIDL stubs; R8 must keep both sides in release builds.
-keep class io.github.guobao2333.minamo.shizuku.MinamoUserService { *; }
-keep interface io.github.guobao2333.minamo.shizuku.IMinamoUserService { *; }
-keep interface io.github.guobao2333.minamo.shizuku.IMinamoCallback { *; }
-keep class io.github.guobao2333.minamo.shizuku.IMinamoUserService$Stub { *; }
-keep class io.github.guobao2333.minamo.shizuku.IMinamoCallback$Stub { *; }

# Copyright (c) 2026 nobodyPerfecZ
# Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
# SPDX-License-Identifier: CC-BY-NC-SA-4.0

-optimizationpasses 5
-overloadaggressively
-dontpreverify
-repackageclasses 'o'
-allowaccessmodification

-keep class **.R
-keep class **.R$* {
    <fields>;
}

# Keep the source line when using ProGuard
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
